import { Preferences } from '../common/Preferences';
import { ClashProfile, ClashProfileUpdater } from '../model/ClashModels';
import { CoreService } from './CoreService';
import { CoreErrors } from './CoreErrors';
import { ProfileUpdaterNotifications } from './ProfileUpdaterNotifications';
import { ProfileUpdaterSettings } from './ProfileUpdaterSettings';

/** How often due profiles are looked for while the app is in the foreground. */
const TICK_MS: number = 60000;
/** Preference key prefix holding the last automatic update of one profile. */
const LAST_RUN_PREFIX: string = 'profile.autoUpdate.';
/** Wait before the second attempt, multiplied by the attempt number. */
const RETRY_DELAY_MS: number = 2000;

interface CronField {
  values: number[];
}

/**
 * Runs the automatic profile updates the editor stores as `updateExpr`.
 *
 * Supported expressions are the ones the editor can compose: `@every 1h15m`,
 * `@daily`, `@weekly` and a five-field cron line (`minute hour day-of-month
 * month day-of-week`) with `*`, numbers, `a,b` lists and `*​/n` steps.
 *
 * HarmonyOS has no place to run this without the app, so the timer only lives
 * while the app is in the foreground and a missed window is caught up on the
 * next foreground; the schedule itself is computed from the last run, not from
 * the moment the timer happens to fire.
 */
export class ProfileScheduler {
  private static instance: ProfileScheduler | null = null;
  private timer: number = -1;
  private running: boolean = false;

  static get(): ProfileScheduler {
    if (ProfileScheduler.instance === null) {
      ProfileScheduler.instance = new ProfileScheduler();
    }
    return ProfileScheduler.instance;
  }

  /** Starts the timer; repeated calls keep a single timer. */
  start(): void {
    if (this.timer !== -1) {
      return;
    }
    this.timer = setInterval(() => {
      this.runDue().catch((error: Error) => {
        console.warn(`Profile auto update failed: ${error.message}`);
      });
    }, TICK_MS);
  }

  stop(): void {
    if (this.timer !== -1) {
      clearInterval(this.timer);
      this.timer = -1;
    }
  }

  /** Updates every profile whose schedule has come due. Returns how many ran. */
  async runDue(): Promise<number> {
    // Updates also run while the tunnel is down: the fetch then goes out
    // directly, which is what the reference client does too.
    if (this.running) {
      return 0;
    }
    this.running = true;
    let updated = 0;
    try {
      const profiles: ClashProfile[] = await CoreService.get().getProfiles();
      const updater: ClashProfileUpdater = await ProfileUpdaterSettings.get();
      const now = Date.now();
      for (const profile of profiles) {
        if (!await ProfileScheduler.isDue(profile, now)) {
          continue;
        }
        if (await ProfileScheduler.updateOne(profile, updater)) {
          updated++;
        }
      }
    } finally {
      this.running = false;
    }
    return updated;
  }

  /**
   * Updates one profile, honouring the retry count from the settings page.
   *
   * A failed attempt is retried on the spot rather than at the next tick: a
   * subscription host that just timed out usually answers the second time, and
   * waiting a minute would leave the profile stale for no reason. The outcome is
   * reported through a notification when the user asked for one.
   */
  private static async updateOne(profile: ClashProfile, updater: ClashProfileUpdater): Promise<boolean> {
    const attempts = updater.maxRetryCount + 1;
    let lastError: Error = new Error('update failed');
    for (let attempt = 1; attempt <= attempts; attempt++) {
      try {
        await CoreService.get().store.updateProfile(profile.id);
        await Preferences.get().putString(
          LAST_RUN_PREFIX + profile.id, new Date().toISOString());
        if (updater.notify.onSuccess) {
          await ProfileUpdaterNotifications.notifySuccess(profile.attributes.name);
        }
        return true;
      } catch (error) {
        lastError = error as Error;
        if (attempt < attempts) {
          await ProfileScheduler.delay(RETRY_DELAY_MS * attempt);
        }
      }
    }
    const reason = CoreErrors.describe(lastError);
    console.warn(`Auto update of ${profile.attributes.name} failed: ${reason}`);
    if (updater.notify.onFailure) {
      await ProfileUpdaterNotifications.notifyFailure(profile.attributes.name, reason);
    }
    return false;
  }

  private static delay(ms: number): Promise<void> {
    return new Promise<void>((resolve: () => void) => {
      setTimeout(() => {
        resolve();
      }, ms);
    });
  }

  /** True when the profile has a remote URL, a schedule, and that schedule passed. */
  static async isDue(profile: ClashProfile, now: number): Promise<boolean> {
    const expr = (profile.attributes.updateExpr ?? '').trim();
    if (expr.length === 0 || (profile.attributes.remoteURL ?? '').trim().length === 0) {
      return false;
    }
    const lastRun = await ProfileScheduler.lastRunOf(profile);
    const next = ProfileScheduler.nextAfter(expr, lastRun);
    return next > 0 && next <= now;
  }

  private static async lastRunOf(profile: ClashProfile): Promise<number> {
    const stored = await Preferences.get().getString(LAST_RUN_PREFIX + profile.id, '');
    if (stored.length > 0) {
      const parsed = Date.parse(stored);
      if (!isNaN(parsed)) {
        return parsed;
      }
    }
    const updated = Date.parse(profile.attributes.updatedAt);
    return isNaN(updated) ? Date.now() : updated;
  }

  /** First moment after `from` at which the expression fires; 0 when unsupported. */
  static nextAfter(expr: string, from: number): number {
    const text = expr.trim();
    if (text.startsWith('@every ')) {
      const period = ProfileScheduler.durationOf(text.substring(7).trim());
      return period > 0 ? from + period : 0;
    }
    if (text === '@daily' || text === '@weekly') {
      const date = new Date(from);
      date.setHours(0, 0, 0, 0);
      const step = text === '@daily' ? 1 : 7;
      date.setDate(date.getDate() + step);
      return date.getTime();
    }
    if (text.startsWith('@')) {
      return 0;
    }
    return ProfileScheduler.nextCron(text, from);
  }

  /** `1h15m30s` → milliseconds; 0 when the text does not match. */
  static durationOf(text: string): number {
    const parts = text.match(/(\d+)([smh])/g);
    if (parts === null) {
      return 0;
    }
    let total = 0;
    for (const part of parts) {
      const unit = part.substring(part.length - 1);
      const amount = parseInt(part.substring(0, part.length - 1), 10);
      if (unit === 's') {
        total += amount * 1000;
      } else if (unit === 'm') {
        total += amount * 60000;
      } else {
        total += amount * 3600000;
      }
    }
    return total;
  }

  private static nextCron(text: string, from: number): number {
    const fields = text.split(' ').filter((item: string) => item.length > 0);
    if (fields.length !== 5) {
      return 0;
    }
    const minutes = ProfileScheduler.parseField(fields[0], 0, 59);
    const hours = ProfileScheduler.parseField(fields[1], 0, 23);
    const days = ProfileScheduler.parseField(fields[2], 1, 31);
    const months = ProfileScheduler.parseField(fields[3], 1, 12);
    const weekdays = ProfileScheduler.parseField(fields[4], 0, 6);
    if (minutes.length === 0 || hours.length === 0 || days.length === 0
      || months.length === 0 || weekdays.length === 0) {
      return 0;
    }
    // Walk forward minute by minute for at most a year; a cron line this sparse
    // is cheap to scan and avoids a full cron iterator.
    const cursor = new Date(from);
    cursor.setSeconds(0, 0);
    cursor.setMinutes(cursor.getMinutes() + 1);
    const limit = from + 366 * 24 * 3600000;
    while (cursor.getTime() <= limit) {
      if (minutes.indexOf(cursor.getMinutes()) >= 0
        && hours.indexOf(cursor.getHours()) >= 0
        && months.indexOf(cursor.getMonth() + 1) >= 0
        && days.indexOf(cursor.getDate()) >= 0
        && weekdays.indexOf(cursor.getDay()) >= 0) {
        return cursor.getTime();
      }
      cursor.setMinutes(cursor.getMinutes() + 1);
    }
    return 0;
  }

  private static parseField(text: string, min: number, max: number): number[] {
    const values: number[] = [];
    const parts = text.split(',');
    for (const part of parts) {
      const stepAt = part.indexOf('/');
      if (stepAt > 0) {
        const base = part.substring(0, stepAt);
        const step = parseInt(part.substring(stepAt + 1), 10);
        if (isNaN(step) || step <= 0) {
          return [];
        }
        const start = base === '*' ? min : parseInt(base, 10);
        if (isNaN(start)) {
          return [];
        }
        for (let value = start; value <= max; value += step) {
          values.push(value);
        }
        continue;
      }
      if (part === '*') {
        for (let value = min; value <= max; value++) {
          values.push(value);
        }
        continue;
      }
      const single = parseInt(part, 10);
      if (isNaN(single) || single < min || single > max) {
        return [];
      }
      values.push(single);
    }
    return values;
  }
}
