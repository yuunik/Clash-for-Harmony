/**
 * A tolerant parser for the YAML subset used by Clash / mihomo configuration
 * documents.
 *
 * The parser understands block mappings, block sequences, flow mappings
 * (`{name: a, type: select}`), flow sequences (`[a, b]`), comments and
 * quoted scalars. Unknown keys are ignored and malformed input never
 * throws: a broken document simply yields an empty model so that the
 * profile importer can always recover.
 */

import { ClashConfigGroup, ClashConfigModel, ClashConfigProvider, ClashConfigProxy } from './ClashConfigModels';

/** Kind discriminator of a parsed YAML node. */
const YAML_KIND_SCALAR: number = 0;
const YAML_KIND_MAPPING: number = 1;
const YAML_KIND_SEQUENCE: number = 2;

/** A single `key: value` pair of a mapping node. */
interface YamlEntry {
  key: string;
  value: YamlNode;
}

/** A node of the intermediate YAML tree. */
interface YamlNode {
  kind: number;
  text: string;
  entries: YamlEntry[];
  items: YamlNode[];
}

/** A source line with its indentation already measured. */
interface YamlLine {
  indent: number;
  content: string;
}

/** A `key: value` pair split off a single line. */
interface KeyValuePair {
  key: string;
  value: string;
  hasKey: boolean;
}

/** Creates an empty scalar node. */
function createScalar(text: string): YamlNode {
  const entries: YamlEntry[] = [];
  const items: YamlNode[] = [];
  const node: YamlNode = { kind: YAML_KIND_SCALAR, text: text, entries: entries, items: items };
  return node;
}

/** Creates a mapping node holding the given entries. */
function createMapping(entries: YamlEntry[]): YamlNode {
  const items: YamlNode[] = [];
  const node: YamlNode = { kind: YAML_KIND_MAPPING, text: '', entries: entries, items: items };
  return node;
}

/** Creates a sequence node holding the given items. */
function createSequence(items: YamlNode[]): YamlNode {
  const entries: YamlEntry[] = [];
  const node: YamlNode = { kind: YAML_KIND_SEQUENCE, text: '', entries: entries, items: items };
  return node;
}

/** Tells whether the given character is whitespace. */
function isWhitespace(ch: string): boolean {
  return ch === ' ' || ch === '\t' || ch === '\r' || ch === '\n';
}

/** Removes the leading whitespace of the given text. */
function trimLeft(text: string): string {
  let start: number = 0;
  while (start < text.length && isWhitespace(text.charAt(start))) {
    start++;
  }
  return text.substring(start);
}

/** Removes the trailing whitespace of the given text. */
function trimRight(text: string): string {
  let end: number = text.length;
  while (end > 0 && isWhitespace(text.charAt(end - 1))) {
    end--;
  }
  return text.substring(0, end);
}

/** Counts the leading whitespace of the given text, a tab counts as two columns. */
function measureIndent(text: string): number {
  let width: number = 0;
  for (let i = 0; i < text.length; i++) {
    const ch: string = text.charAt(i);
    if (ch === ' ') {
      width++;
    } else if (ch === '\t') {
      width += 2;
    } else {
      break;
    }
  }
  return width;
}

/**
 * Removes the trailing comment of a line. A `#` only starts a comment when it
 * is not inside a quoted scalar and when it is preceded by whitespace.
 */
function stripComment(line: string): string {
  let quote: string = '';
  let result: string = '';
  for (let i = 0; i < line.length; i++) {
    const ch: string = line.charAt(i);
    if (quote.length > 0) {
      result += ch;
      if (ch === '\\' && quote === '"' && i + 1 < line.length) {
        result += line.charAt(i + 1);
        i++;
        continue;
      }
      if (ch === quote) {
        quote = '';
      }
      continue;
    }
    if (ch === '"' || ch === "'") {
      quote = ch;
      result += ch;
      continue;
    }
    if (ch === '#' && (i === 0 || isWhitespace(line.charAt(i - 1)))) {
      break;
    }
    result += ch;
  }
  return result;
}

/** Removes the surrounding quotes of a scalar, if any. */
function unquote(text: string): string {
  const trimmed: string = trimRight(trimLeft(text));
  if (trimmed.length >= 2) {
    const first: string = trimmed.charAt(0);
    const last: string = trimmed.charAt(trimmed.length - 1);
    if ((first === '"' && last === '"') || (first === "'" && last === "'")) {
      const inner: string = trimmed.substring(1, trimmed.length - 1);
      if (first === '"') {
        return inner.split('\\"').join('"');
      }
      return inner.split("''").join("'");
    }
  }
  return trimmed;
}

/** Tells whether the given line starts a sequence item. */
function isSequenceItem(content: string): boolean {
  if (!content.startsWith('-')) {
    return false;
  }
  if (content.length === 1) {
    return true;
  }
  const next: string = content.charAt(1);
  return next === ' ' || next === '\t';
}

/**
 * Finds the colon separating a key from its value. The colon has to sit
 * outside quotes and outside of any flow collection.
 *
 * In block context a key is only separated by a colon that is followed by
 * whitespace or by the end of the line, which keeps plain scalars such as
 * `1.1.1.1:8080` intact. In flow context a colon always separates a key,
 * so `{name:PROXY}` is understood as well.
 */
function findKeySeparator(text: string, allowTightKey: boolean): number {
  let quote: string = '';
  let depth: number = 0;
  let fallback: number = -1;
  for (let i = 0; i < text.length; i++) {
    const ch: string = text.charAt(i);
    if (quote.length > 0) {
      if (ch === '\\' && quote === '"') {
        i++;
        continue;
      }
      if (ch === quote) {
        quote = '';
      }
      continue;
    }
    if (ch === '"' || ch === "'") {
      quote = ch;
      continue;
    }
    if (ch === '{' || ch === '[') {
      depth++;
      continue;
    }
    if (ch === '}' || ch === ']') {
      depth--;
      continue;
    }
    if (ch === ':' && depth === 0) {
      const next: string = i + 1 < text.length ? text.charAt(i + 1) : '';
      if (next === '' || next === ' ' || next === '\t') {
        return i;
      }
      if (allowTightKey && fallback < 0 && looksLikeKey(text.substring(0, i))) {
        fallback = i;
      }
    }
  }
  return fallback;
}

/** Tells whether the given text can be used as a plain mapping key. */
function looksLikeKey(text: string): boolean {
  const trimmed: string = trimRight(trimLeft(text));
  if (trimmed.length === 0) {
    return false;
  }
  const first: string = trimmed.charAt(0);
  if (!isLetter(first) && first !== '_' && first !== '-') {
    return false;
  }
  for (let i = 0; i < trimmed.length; i++) {
    const ch: string = trimmed.charAt(i);
    if (ch === ' ' || ch === '\t' || ch === ',' || ch === '#') {
      return false;
    }
  }
  return true;
}

/** Tells whether the given character is an ASCII letter. */
function isLetter(ch: string): boolean {
  return (ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z');
}

/** Splits a `key: value` line into its two parts. */
function splitKeyValue(text: string, allowTightKey: boolean): KeyValuePair {
  const separator: number = findKeySeparator(text, allowTightKey);
  if (separator < 0) {
    const none: KeyValuePair = { key: '', value: '', hasKey: false };
    return none;
  }
  const key: string = unquote(trimRight(trimLeft(text.substring(0, separator))));
  const value: string = trimLeft(text.substring(separator + 1));
  const pair: KeyValuePair = { key: key, value: value, hasKey: key.length > 0 };
  return pair;
}

/**
 * Splits a flow collection body on the given separator, honouring quotes and
 * nested collections.
 */
function splitFlowItems(body: string): string[] {
  const parts: string[] = [];
  let quote: string = '';
  let depth: number = 0;
  let current: string = '';
  for (let i = 0; i < body.length; i++) {
    const ch: string = body.charAt(i);
    if (quote.length > 0) {
      current += ch;
      if (ch === '\\' && quote === '"') {
        if (i + 1 < body.length) {
          current += body.charAt(i + 1);
          i++;
        }
        continue;
      }
      if (ch === quote) {
        quote = '';
      }
      continue;
    }
    if (ch === '"' || ch === "'") {
      quote = ch;
      current += ch;
      continue;
    }
    if (ch === '{' || ch === '[') {
      depth++;
      current += ch;
      continue;
    }
    if (ch === '}' || ch === ']') {
      depth--;
      current += ch;
      continue;
    }
    if (ch === ',' && depth === 0) {
      parts.push(current);
      current = '';
      continue;
    }
    current += ch;
  }
  parts.push(current);
  return parts;
}

/** Returns the body of a flow collection, dropping the outer brackets. */
function flowBody(text: string, open: string, close: string): string {
  const trimmed: string = trimRight(trimLeft(text));
  if (!trimmed.startsWith(open)) {
    return trimmed;
  }
  let quote: string = '';
  let depth: number = 0;
  for (let i = 0; i < trimmed.length; i++) {
    const ch: string = trimmed.charAt(i);
    if (quote.length > 0) {
      if (ch === '\\' && quote === '"') {
        i++;
        continue;
      }
      if (ch === quote) {
        quote = '';
      }
      continue;
    }
    if (ch === '"' || ch === "'") {
      quote = ch;
      continue;
    }
    if (ch === '{' || ch === '[') {
      depth++;
      continue;
    }
    if (ch === '}' || ch === ']') {
      depth--;
      if (depth === 0 && ch === close) {
        return trimmed.substring(1, i);
      }
    }
  }
  return trimmed.substring(1);
}

/** Parses a flow mapping such as `{name: a, type: select}`. */
function parseFlowMapping(text: string): YamlNode {
  const entries: YamlEntry[] = [];
  const body: string = flowBody(text, '{', '}');
  const parts: string[] = splitFlowItems(body);
  for (const part of parts) {
    const trimmed: string = trimRight(trimLeft(part));
    if (trimmed.length === 0) {
      continue;
    }
    const pair: KeyValuePair = splitKeyValue(trimmed, true);
    if (!pair.hasKey) {
      continue;
    }
    const entry: YamlEntry = { key: pair.key, value: parseInlineValue(pair.value) };
    entries.push(entry);
  }
  return createMapping(entries);
}

/** Parses a flow sequence such as `[a, b]`. */
function parseFlowSequence(text: string): YamlNode {
  const items: YamlNode[] = [];
  const body: string = flowBody(text, '[', ']');
  const parts: string[] = splitFlowItems(body);
  for (const part of parts) {
    const trimmed: string = trimRight(trimLeft(part));
    if (trimmed.length === 0) {
      continue;
    }
    items.push(parseInlineValue(trimmed));
  }
  return createSequence(items);
}

/** Parses a value written on a single line. */
function parseInlineValue(raw: string): YamlNode {
  const text: string = trimRight(trimLeft(raw));
  if (text.startsWith('{')) {
    return parseFlowMapping(text);
  }
  if (text.startsWith('[')) {
    return parseFlowSequence(text);
  }
  return createScalar(unquote(text));
}

/** Splits the document into meaningful lines, dropping blanks and comments. */
function tokenize(content: string): YamlLine[] {
  const result: YamlLine[] = [];
  const rawLines: string[] = content.split('\n');
  for (const rawLine of rawLines) {
    const withoutComment: string = stripComment(rawLine);
    const trimmed: string = trimRight(trimLeft(withoutComment));
    if (trimmed.length === 0) {
      continue;
    }
    const line: YamlLine = { indent: measureIndent(withoutComment), content: trimmed };
    result.push(line);
  }
  return result;
}

/** A recursive descent parser over the tokenized lines. */
class YamlSubsetParser {
  private lines: YamlLine[] = [];
  private cursor: number = 0;

  /** Parses the whole document and returns its root node. */
  parse(content: string): YamlNode {
    this.lines = tokenize(content);
    this.cursor = 0;
    if (this.lines.length === 0) {
      return createScalar('');
    }
    return this.parseBlock(this.lines[0].indent);
  }

  /** Tells whether every line has been consumed. */
  private atEnd(): boolean {
    return this.cursor >= this.lines.length;
  }

  /** Returns the line the cursor currently points at. */
  private current(): YamlLine {
    return this.lines[this.cursor];
  }

  /** Parses a block of lines sharing the given indentation. */
  private parseBlock(indent: number): YamlNode {
    if (this.atEnd()) {
      return createScalar('');
    }
    const line: YamlLine = this.current();
    if (line.indent < indent) {
      return createScalar('');
    }
    if (isSequenceItem(line.content)) {
      return this.parseSequence(indent);
    }
    return this.parseMapping(indent);
  }

  /** Parses a block mapping, collecting the entries of the given node. */
  private parseMapping(indent: number): YamlNode {
    const entries: YamlEntry[] = [];
    this.parseMappingEntries(indent, entries);
    return createMapping(entries);
  }

  /** Reads the `key: value` entries of a mapping at the given indentation. */
  private parseMappingEntries(indent: number, entries: YamlEntry[]): void {
    while (!this.atEnd()) {
      const line: YamlLine = this.current();
      if (line.indent !== indent || isSequenceItem(line.content)) {
        break;
      }
      const pair: KeyValuePair = splitKeyValue(line.content, false);
      if (!pair.hasKey) {
        this.cursor++;
        continue;
      }
      this.cursor++;
      const entry: YamlEntry = { key: pair.key, value: this.parseValue(pair, indent) };
      entries.push(entry);
    }
  }

  /** Parses a block sequence, collecting the items of the given node. */
  private parseSequence(indent: number): YamlNode {
    const items: YamlNode[] = [];
    while (!this.atEnd()) {
      const line: YamlLine = this.current();
      if (line.indent !== indent || !isSequenceItem(line.content)) {
        break;
      }
      const rest: string = line.content.substring(1);
      const childIndent: number = indent + 1 + measureIndent(rest);
      const content: string = trimRight(trimLeft(rest));
      this.cursor++;
      if (content.length === 0) {
        items.push(this.parseNestedBlock(indent));
        continue;
      }
      if (content.startsWith('{') || content.startsWith('[')) {
        const inline: YamlNode = parseInlineValue(content);
        if (inline.kind === YAML_KIND_MAPPING) {
          // A flow mapping may still be followed by block style keys.
          this.parseMappingEntries(childIndent, inline.entries);
        }
        items.push(inline);
        continue;
      }
      const pair: KeyValuePair = splitKeyValue(content, false);
      if (!pair.hasKey) {
        items.push(createScalar(unquote(content)));
        continue;
      }
      const entries: YamlEntry[] = [];
      const entry: YamlEntry = { key: pair.key, value: this.parseValue(pair, childIndent) };
      entries.push(entry);
      this.parseMappingEntries(childIndent, entries);
      items.push(createMapping(entries));
    }
    return createSequence(items);
  }

  /** Parses the value of a `key: value` pair. */
  private parseValue(pair: KeyValuePair, keyIndent: number): YamlNode {
    const raw: string = trimRight(trimLeft(pair.value));
    if (raw.length > 0) {
      return parseInlineValue(raw);
    }
    return this.parseNestedBlock(keyIndent);
  }

  /**
   * Parses the block belonging to a key without an inline value. The block
   * is either indented deeper than the key or a sequence sitting at the very
   * same indentation.
   */
  private parseNestedBlock(keyIndent: number): YamlNode {
    if (this.atEnd()) {
      return createScalar('');
    }
    const next: YamlLine = this.current();
    if (next.indent > keyIndent) {
      return this.parseBlock(next.indent);
    }
    if (next.indent === keyIndent && isSequenceItem(next.content)) {
      return this.parseSequence(keyIndent);
    }
    return createScalar('');
  }
}

/** Returns the index of the entry with the given key, or -1. */
function findEntryIndex(node: YamlNode, key: string): number {
  if (node.kind !== YAML_KIND_MAPPING) {
    return -1;
  }
  for (let i = 0; i < node.entries.length; i++) {
    if (node.entries[i].key === key) {
      return i;
    }
  }
  return -1;
}

/** Reads the textual value of a node. */
function nodeText(node: YamlNode): string {
  if (node.kind === YAML_KIND_SCALAR) {
    return node.text;
  }
  return '';
}

/** Reads a numeric value of a node, an invalid number becomes 0. */
function nodeNumber(node: YamlNode): number {
  const text: string = trimRight(trimLeft(nodeText(node)));
  if (text.length === 0) {
    return 0;
  }
  const value: number = Number(text);
  if (Number.isNaN(value)) {
    return 0;
  }
  return value;
}

/** Reads a boolean value of a node, an unknown value keeps the fallback. */
function nodeBoolean(node: YamlNode, fallback: boolean): boolean {
  const text: string = trimRight(trimLeft(nodeText(node))).toLowerCase();
  if (text.length === 0) {
    return fallback;
  }
  if (text === 'true' || text === 'yes' || text === 'on' || text === '1') {
    return true;
  }
  if (text === 'false' || text === 'no' || text === 'off' || text === '0') {
    return false;
  }
  return fallback;
}

/** Reads a list of strings of a node. */
function nodeStringList(node: YamlNode): string[] {
  const values: string[] = [];
  if (node.kind === YAML_KIND_SEQUENCE) {
    for (const item of node.items) {
      const text: string = trimRight(trimLeft(nodeText(item)));
      if (text.length > 0) {
        values.push(text);
      }
    }
    return values;
  }
  const text: string = trimRight(trimLeft(nodeText(node)));
  if (text.length > 0) {
    values.push(text);
  }
  return values;
}

/** Reads a string entry of a mapping node. */
function entryText(node: YamlNode, key: string, fallback: string): string {
  const index: number = findEntryIndex(node, key);
  if (index < 0) {
    return fallback;
  }
  const text: string = nodeText(node.entries[index].value);
  return text.length > 0 ? text : fallback;
}

/** Reads a numeric entry of a mapping node. */
function entryNumber(node: YamlNode, key: string): number {
  const index: number = findEntryIndex(node, key);
  if (index < 0) {
    return 0;
  }
  return nodeNumber(node.entries[index].value);
}

/** Reads a boolean entry of a mapping node. */
function entryBoolean(node: YamlNode, key: string, fallback: boolean): boolean {
  const index: number = findEntryIndex(node, key);
  if (index < 0) {
    return fallback;
  }
  return nodeBoolean(node.entries[index].value, fallback);
}

/** Reads a list of strings of a mapping node. */
function entryStringList(node: YamlNode, key: string): string[] {
  const index: number = findEntryIndex(node, key);
  if (index < 0) {
    return [];
  }
  return nodeStringList(node.entries[index].value);
}

/** Builds a proxy entry out of a mapping node. */
function buildProxy(node: YamlNode): ClashConfigProxy {
  const proxy: ClashConfigProxy = {
    name: entryText(node, 'name', ''),
    type: entryText(node, 'type', ''),
    server: entryText(node, 'server', ''),
    port: entryNumber(node, 'port'),
    udp: entryBoolean(node, 'udp', true),
  };
  return proxy;
}

/** Builds a proxy group entry out of a mapping node. */
function buildGroup(node: YamlNode): ClashConfigGroup {
  const group: ClashConfigGroup = {
    name: entryText(node, 'name', ''),
    type: entryText(node, 'type', ''),
    proxies: entryStringList(node, 'proxies'),
    use: entryStringList(node, 'use'),
  };
  return group;
}

/** Builds the provider entries of a provider mapping node. */
function buildProviders(node: YamlNode): ClashConfigProvider[] {
  const providers: ClashConfigProvider[] = [];
  if (node.kind !== YAML_KIND_MAPPING) {
    return providers;
  }
  for (const entry of node.entries) {
    const value: YamlNode = entry.value;
    const provider: ClashConfigProvider = {
      name: entry.key.length > 0 ? entry.key : entryText(value, 'name', ''),
      type: entryText(value, 'type', ''),
      url: entryText(value, 'url', ''),
      path: entryText(value, 'path', ''),
      behavior: entryText(value, 'behavior', ''),
    };
    providers.push(provider);
  }
  return providers;
}

/** Reads the proxies section of a mapping node. */
function readProxies(node: YamlNode): ClashConfigProxy[] {
  const proxies: ClashConfigProxy[] = [];
  const index: number = findEntryIndex(node, 'proxies');
  if (index < 0) {
    return proxies;
  }
  const section: YamlNode = node.entries[index].value;
  if (section.kind !== YAML_KIND_SEQUENCE) {
    return proxies;
  }
  for (const item of section.items) {
    proxies.push(buildProxy(item));
  }
  return proxies;
}

/** Reads the proxy groups section of a mapping node. */
function readGroups(node: YamlNode): ClashConfigGroup[] {
  const groups: ClashConfigGroup[] = [];
  const index: number = findEntryIndex(node, 'proxy-groups');
  if (index < 0) {
    return groups;
  }
  const section: YamlNode = node.entries[index].value;
  if (section.kind !== YAML_KIND_SEQUENCE) {
    return groups;
  }
  for (const item of section.items) {
    groups.push(buildGroup(item));
  }
  return groups;
}

/** Reads a provider section of a mapping node. */
function readProviders(node: YamlNode, key: string): ClashConfigProvider[] {
  const index: number = findEntryIndex(node, key);
  if (index < 0) {
    return [];
  }
  return buildProviders(node.entries[index].value);
}

/** Creates the model used for empty and broken documents. */
function createEmptyModel(): ClashConfigModel {
  const proxies: ClashConfigProxy[] = [];
  const groups: ClashConfigGroup[] = [];
  const proxyProviders: ClashConfigProvider[] = [];
  const ruleProviders: ClashConfigProvider[] = [];
  const model: ClashConfigModel = {
    mode: 'rule',
    proxies: proxies,
    groups: groups,
    proxyProviders: proxyProviders,
    ruleProviders: ruleProviders,
  };
  return model;
}

export class ClashConfigParser {
  /**
   * Parses the configuration text and reports why it is unusable.
   *
   * `parse` cannot tell a broken document from an empty one because it returns
   * the same empty model for both; the save flow needs the reason, so it uses
   * this variant and gets the parser's own message.
   */
  static validate(content: string): ClashConfigModel {
    const parser: YamlSubsetParser = new YamlSubsetParser();
    const root: YamlNode = parser.parse(content);
    if (root.kind !== YAML_KIND_MAPPING) {
      throw new Error('not a mapping document');
    }
    return ClashConfigParser.parse(content);
  }

  /** Parses the given configuration text. Never throws: malformed input yields an empty model. */
  static parse(content: string): ClashConfigModel {
    const model: ClashConfigModel = createEmptyModel();
    try {
      const parser: YamlSubsetParser = new YamlSubsetParser();
      const root: YamlNode = parser.parse(content);
      if (root.kind !== YAML_KIND_MAPPING) {
        return model;
      }
      const mode: string = entryText(root, 'mode', 'rule');
      model.mode = mode.length > 0 ? mode : 'rule';
      model.proxies = readProxies(root);
      model.groups = readGroups(root);
      model.proxyProviders = readProviders(root, 'proxy-providers');
      model.ruleProviders = readProviders(root, 'rule-providers');
    } catch (error) {
      return createEmptyModel();
    }
    return model;
  }
}
