/**
 * Formatting helpers mirroring the Android app's `SizeKt.formatSize` and
 * the `i18n_unit_*` string catalogue.
 */

import { I18n } from './I18n';

const UNIT_BYTES: number = 1;
const UNIT_KIB: number = 1024;
const UNIT_MIB: number = 1024 * 1024;
const UNIT_GIB: number = 1024 * 1024 * 1024;
const UNIT_TIB: number = 1024 * 1024 * 1024 * 1024;

/**
 * Resolves a unit resource, falling back to the English literal while the
 * resource manager is not bound yet (the very first frame of the ability).
 */
function unit(resource: Resource, fallback: string): string {
  const text = I18n.text(resource);
  return text.length > 0 ? text : fallback;
}

/**
 * Formats a byte count using binary units, matching the Android client's
 * "1.5 MiB" style output.
 */
export function formatSize(bytes: number, perSecond: boolean = false): string {
  const abs: number = Math.abs(bytes);
  if (abs < UNIT_KIB) {
    return `${Math.round(bytes)} ${unit(
      perSecond ? $r('app.string.i18n_unit_bytes_ps') : $r('app.string.i18n_unit_bytes'), 'Bytes/s')}`;
  }
  if (abs < UNIT_MIB) {
    return `${(bytes / UNIT_KIB).toFixed(1)} ${unit(
      perSecond ? $r('app.string.i18n_unit_kib_ps') : $r('app.string.i18n_unit_kib'), 'KiB/s')}`;
  }
  if (abs < UNIT_GIB) {
    return `${(bytes / UNIT_MIB).toFixed(1)} ${unit(
      perSecond ? $r('app.string.i18n_unit_mib_ps') : $r('app.string.i18n_unit_mib'), 'MiB/s')}`;
  }
  if (abs < UNIT_TIB) {
    return `${(bytes / UNIT_GIB).toFixed(1)} ${unit(
      perSecond ? $r('app.string.i18n_unit_gib_ps') : $r('app.string.i18n_unit_gib'), 'GiB/s')}`;
  }
  return `${(bytes / UNIT_TIB).toFixed(1)} ${unit(
    perSecond ? $r('app.string.i18n_unit_tib_ps') : $r('app.string.i18n_unit_tib'), 'TiB/s')}`;
}

/** Formats a delay in the Android client's "123ms(100ms)" layout. */
export function formatDelay(delay: number, meanDelay: number): string {
  // The kernel leaves `meanDelay` out of many history entries; showing
  // "651ms(undefinedms)" is worse than showing the last probe alone.
  if (!Number.isFinite(meanDelay) || meanDelay <= 0) {
    return `${delay}ms`;
  }
  return `${delay}ms(${meanDelay}ms)`;
}

/**
 * Formats an ISO-8601 timestamp. The Android client shows a short date for
 * profiles older than a day and a short time otherwise.
 */
export function formatTimestamp(iso: string): string {
  const date = new Date(iso);
  if (isNaN(date.getTime())) {
    return iso;
  }
  const now = new Date();
  const elapsedMs = now.getTime() - date.getTime();
  const dayMs = 24 * 60 * 60 * 1000;
  const pad = (value: number): string => (value < 10 ? `0${value}` : `${value}`);
  if (elapsedMs > dayMs) {
    return `${date.getFullYear()}-${pad(date.getMonth() + 1)}-${pad(date.getDate())}`;
  }
  return `${pad(date.getHours())}:${pad(date.getMinutes())}`;
}

/** Formats a timestamp with date and time, used by the provider manager. */
export function formatDateTime(iso: string): string {
  const date = new Date(iso);
  if (isNaN(date.getTime())) {
    return iso;
  }
  const pad = (value: number): string => (value < 10 ? `0${value}` : `${value}`);
  return `${date.getFullYear()}-${pad(date.getMonth() + 1)}-${pad(date.getDate())} ` +
    `${pad(date.getHours())}:${pad(date.getMinutes())}:${pad(date.getSeconds())}`;
}

/** Renders a duration expression such as "1h15m30s" for display. */
export function formatDuration(seconds: number): string {
  const hour = unit($r('app.string.i18n_unit_hour'), 'h');
  const minute = unit($r('app.string.i18n_unit_min'), 'm');
  const second = unit($r('app.string.i18n_unit_sec'), 's');
  if (seconds <= 0) {
    return `0${second}`;
  }
  const hours = Math.floor(seconds / 3600);
  const minutes = Math.floor((seconds % 3600) / 60);
  const secs = Math.floor(seconds % 60);
  let result: string = '';
  if (hours > 0) {
    result += `${hours}${hour}`;
  }
  if (minutes > 0) {
    result += `${minutes}${minute}`;
  }
  if (secs > 0 || result.length === 0) {
    result += `${secs}${second}`;
  }
  return result;
}
