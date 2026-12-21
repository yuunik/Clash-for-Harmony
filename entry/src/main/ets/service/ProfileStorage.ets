import { common } from '@kit.AbilityKit';
import { fileIo } from '@kit.CoreFileKit';
import { util } from '@kit.ArkTS';

/**
 * A configuration profile that lives in the application sandbox.
 *
 * The reference client keeps the uploaded configuration inside the core; the
 * HarmonyOS port keeps the very same bytes in the application sandbox so that
 * an imported profile survives a restart even before the real Clash core is
 * wired in.
 */
export interface StoredProfile {
  /** Stable identifier of the profile. */
  id: string;
  /** Display name shown in the profile list. */
  name: string;
  /** Remote link the profile can be refreshed from. */
  remoteURL: string;
  /** Auto update expression of the profile. */
  updateExpr: string;
  /** ISO-8601 timestamp of the last update. */
  updatedAt: string;
  /** The raw configuration text. */
  content: string;
}

/** Metadata of a stored profile, kept in the sidecar `.json` file. */
export interface ProfileMeta {
  name: string;
  remoteURL: string;
  updateExpr: string;
  updatedAt: string;
}

/**
 * File backed storage of the imported profiles.
 *
 * Every profile is stored as a pair of files inside the `profiles` directory
 * of the application sandbox:
 *   - `<id>.yaml` holds the raw configuration,
 *   - `<id>.json` holds the metadata of the profile.
 */
export class ProfileStorage {
  private static instance: ProfileStorage = new ProfileStorage();

  static get(): ProfileStorage {
    return ProfileStorage.instance;
  }

  /** Scans the profile directory and returns the known entries. */
  async list(context: common.Context): Promise<StoredProfile[]> {
    const directory = ProfileStorage.directory(context);
    const result: StoredProfile[] = [];
    let names: string[] = [];
    try {
      names = fileIo.listFileSync(directory);
    } catch (error) {
      // An empty directory is the normal state on the first run.
      return result;
    }
    for (const name of names) {
      if (!name.endsWith('.yaml')) {
        continue;
      }
      const id = name.substring(0, name.length - 5);
      const profile = this.read(context, id);
      if (profile !== null) {
        result.push(profile);
      }
    }
    return result;
  }

  /** Reads a single profile, or null when it does not exist. */
  read(context: common.Context, id: string): StoredProfile | null {
    const directory = ProfileStorage.directory(context);
    let content: string;
    try {
      content = ProfileStorage.readText(`${directory}/${id}.yaml`);
    } catch (error) {
      return null;
    }
    const meta = ProfileStorage.readMeta(`${directory}/${id}.json`);
    const profile: StoredProfile = {
      id: id,
      name: meta.name.length > 0 ? meta.name : id,
      remoteURL: meta.remoteURL,
      updateExpr: meta.updateExpr,
      updatedAt: meta.updatedAt,
      content: content
    };
    return profile;
  }

  /** Writes a profile into the sandbox. */
  async put(context: common.Context, profile: StoredProfile): Promise<void> {
    const directory = ProfileStorage.directory(context);
    try {
      if (!fileIo.accessSync(directory)) {
        fileIo.mkdirSync(directory, true);
      }
    } catch (error) {
      // The write below reports a directory it cannot use.
    }
    ProfileStorage.writeText(`${directory}/${profile.id}.yaml`, profile.content);
    const meta = JSON.stringify({
      name: profile.name,
      remoteURL: profile.remoteURL,
      updateExpr: profile.updateExpr,
      updatedAt: profile.updatedAt
    });
    ProfileStorage.writeText(`${directory}/${profile.id}.json`, meta);
  }

  /** Removes a profile. */
  async remove(context: common.Context, id: string): Promise<void> {
    const directory = ProfileStorage.directory(context);
    try {
      fileIo.unlinkSync(`${directory}/${id}.yaml`);
    } catch (error) {
      // The file is already gone.
    }
    try {
      fileIo.unlinkSync(`${directory}/${id}.json`);
    } catch (error) {
      // The file is already gone.
    }
    ProfileStorage.removeScript(context, id);
  }

  /**
   * Script sidecar of a profile, empty when none is attached.
   *
   * A remote subscription cannot carry a `script:` block — the provider rewrites
   * the whole document on every refresh — so the script lives in its own file
   * next to the profile and the kernel reads it when it starts.
   */
  readScript(context: common.Context, id: string): string {
    const path = ProfileStorage.scriptPath(context, id);
    try {
      return ProfileStorage.readText(path);
    } catch (error) {
      return '';
    }
  }

  /** Attaches a script to a profile, replacing the previous one. */
  writeScript(context: common.Context, id: string, content: string): void {
    const directory = ProfileStorage.directory(context);
    try {
      if (!fileIo.accessSync(directory)) {
        fileIo.mkdirSync(directory, true);
      }
    } catch (error) {
      // The write below reports a directory it cannot use.
    }
    ProfileStorage.writeText(ProfileStorage.scriptPath(context, id), content);
  }

  /** Detaches the script of a profile, if any. */
  static removeScript(context: common.Context, id: string): void {
    try {
      fileIo.unlinkSync(ProfileStorage.scriptPath(context, id));
    } catch (error) {
      // No script was attached.
    }
  }

  /** Absolute path of the script sidecar the kernel reads. */
  static scriptPath(context: common.Context, id: string): string {
    return `${ProfileStorage.directory(context)}/${id}.script.js`;
  }

  /** Returns the directory holding the profiles. */
  static directory(context: common.Context): string {
    const files = context.filesDir;
    if (files.length === 0) {
      return '/data/storage/el2/base/files/profiles';
    }
    return `${files}/profiles`;
  }

  /** Reads the metadata document of a profile. */
  private static readMeta(path: string): ProfileMeta {
    const empty: ProfileMeta = {
      name: '',
      remoteURL: '',
      updateExpr: '',
      updatedAt: ''
    };
    let raw: string;
    try {
      raw = ProfileStorage.readText(path);
    } catch (error) {
      return empty;
    }
    try {
      const parsed = JSON.parse(raw) as ProfileMeta;
      return {
        name: parsed.name ?? '',
        remoteURL: parsed.remoteURL ?? '',
        updateExpr: parsed.updateExpr ?? '',
        updatedAt: parsed.updatedAt ?? ''
      };
    } catch (error) {
      return empty;
    }
  }

  /** Reads a file as text. */
  private static readText(path: string): string {
    try {
      // One call instead of open/stat/read/close: fewer descriptors to leak
      // and fewer APIs that can throw halfway.
      return fileIo.readTextSync(path);
    } catch (error) {
      throw error as Error;
    }
  }

  /** Writes a file as text. */
  private static writeText(path: string, content: string): void {
    try {
      const file = fileIo.openSync(path, fileIo.OpenMode.CREATE | fileIo.OpenMode.READ_WRITE |
        fileIo.OpenMode.TRUNC);
      try {
        const bytes = new util.TextEncoder().encodeInto(content);
        fileIo.writeSync(file.fd, bytes.buffer as ArrayBuffer);
      } finally {
        fileIo.closeSync(file);
      }
    } catch (error) {
      throw error as Error;
    }
  }
}
