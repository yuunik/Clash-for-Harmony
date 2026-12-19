/**
 * Models of the Clash configuration document.
 *
 * The reference client receives these structures from the core, which parses
 * the YAML configuration on the fly. The HarmonyOS port parses the very same
 * document in process, so the models mirror the YAML layout exactly.
 */

/** A single proxy entry of the `proxies` section. */
export interface ClashConfigProxy {
  /** Display name of the proxy, unique inside the configuration. */
  name: string;
  /** Protocol of the proxy, e.g. `ss`, `vmess`, `trojan`. */
  type: string;
  /** Server address of the proxy. */
  server: string;
  /** Server port of the proxy. */
  port: number;
  /** Whether the proxy is able to carry UDP traffic. */
  udp: boolean;
}

/** A single entry of the `proxy-groups` section. */
export interface ClashConfigGroup {
  /** Display name of the group, unique inside the configuration. */
  name: string;
  /** Type of the group, e.g. `select`, `url-test`, `fallback`. */
  type: string;
  /** Names of the members of the group. */
  proxies: string[];
  /** Names of the proxy providers the group draws from. */
  use: string[];
}

/** A single entry of the `proxy-providers` or `rule-providers` section. */
export interface ClashConfigProvider {
  /** Display name of the provider. */
  name: string;
  /** Vehicle type, e.g. `http`, `file`, `inline`. */
  type: string;
  /** Remote address the provider is downloaded from. */
  url: string;
  /** Local path the provider is cached in. */
  path: string;
  /** Rule matching behaviour, only meaningful for rule providers. */
  behavior: string;
}

/** The parsed representation of a Clash configuration document. */
export interface ClashConfigModel {
  /** The `mode` of the configuration, e.g. `rule`. */
  mode: string;
  /** The `proxies` section. */
  proxies: ClashConfigProxy[];
  /** The `proxy-groups` section. */
  groups: ClashConfigGroup[];
  /** The `proxy-providers` section. */
  proxyProviders: ClashConfigProvider[];
  /** The `rule-providers` section. */
  ruleProviders: ClashConfigProvider[];
}
