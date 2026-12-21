/**
 * Bridge to the Clash kernel (`libclash.so`).
 *
 * The JavaScript surface is intentionally tiny: the kernel is started once per
 * tunnel and everything else goes through its REST controller.
 */

/**
 * Starts the kernel on an established tunnel.
 *
 * @param configPath absolute path of the profile YAML inside the sandbox.
 * @param profileId identifier reported back by `/status`.
 * @param apiPort port the adapter listens on (the controller uses `apiPort + 1`).
 * @param secret bearer token the adapter and the controller require.
 * @param tunFd descriptor of the VPN interface the kernel reads packets from.
 * @param diagnostics `1` keeps a DEBUG kernel log and probes the descriptor,
 * `0` writes the plain log; see the diagnostics setting.
 * @returns `0` on success, otherwise a non-zero reason code readable through
 * {@link lastError}.
 */
export const startCore: (configPath: string, profileId: string, apiPort: number,
  secret: string, tunFd: number, diagnostics: number) => number;

/** Stops the kernel and releases the tunnel descriptor. */
export const stopCore: () => number;

/** Whether a kernel is currently running in this process. */
export const isCoreRunning: () => boolean;

/** Human-readable reason of the last failed {@link startCore}. */
export const lastError: () => string;
