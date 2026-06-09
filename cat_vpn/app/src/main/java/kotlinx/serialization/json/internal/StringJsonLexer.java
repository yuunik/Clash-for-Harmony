package kotlinx.serialization.json.internal;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import kotlin.UnsignedKt;
import kotlin.text.StringsKt__StringsKt;
import okio.Utf8;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class StringJsonLexer {
    public int currentPosition;
    public String peekedString;
    public final String source;
    public final JsonPath path = new JsonPath();
    public final StringBuilder escapedString = new StringBuilder();

    public StringJsonLexer(String str) {
        this.source = str;
    }

    public static /* synthetic */ void fail$default(StringJsonLexer stringJsonLexer, String str, int i, String str2, int i2) {
        if ((i2 & 2) != 0) {
            i = stringJsonLexer.currentPosition;
        }
        if ((i2 & 4) != 0) {
            str2 = "";
        }
        stringJsonLexer.fail(i, str, str2);
        throw null;
    }

    public final int appendHex(String str, int i) {
        int i2 = i + 4;
        if (i2 < str.length()) {
            this.escapedString.append((char) (fromHexChar(str, i + 3) + (fromHexChar(str, i) << 12) + (fromHexChar(str, i + 1) << 8) + (fromHexChar(str, i + 2) << 4)));
            return i2;
        }
        this.currentPosition = i;
        if (i2 < str.length()) {
            return appendHex(str, this.currentPosition);
        }
        fail$default(this, "Unexpected EOF during unicode escape", 0, null, 6);
        throw null;
    }

    public final boolean canConsumeValue() {
        int i = this.currentPosition;
        if (i == -1) {
            return false;
        }
        while (true) {
            String str = this.source;
            if (i >= str.length()) {
                this.currentPosition = i;
                return false;
            }
            char cCharAt = str.charAt(i);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.currentPosition = i;
                return !(((cCharAt == '}' || cCharAt == ']') || cCharAt == ':') || cCharAt == ',');
            }
            i++;
        }
    }

    public final boolean consumeBoolean(int i) {
        int iPrefetchOrEof = prefetchOrEof(i);
        String str = this.source;
        if (iPrefetchOrEof >= str.length() || iPrefetchOrEof == -1) {
            fail$default(this, "EOF", 0, null, 6);
            throw null;
        }
        int i2 = iPrefetchOrEof + 1;
        int iCharAt = str.charAt(iPrefetchOrEof) | ' ';
        if (iCharAt == 102) {
            consumeBooleanLiteral("alse", i2);
            return false;
        }
        if (iCharAt == 116) {
            consumeBooleanLiteral("rue", i2);
            return true;
        }
        fail$default(this, "Expected valid boolean literal prefix, but had '" + consumeStringLenient() + '\'', 0, null, 6);
        throw null;
    }

    public final void consumeBooleanLiteral(String str, int i) {
        String str2 = this.source;
        if (str2.length() - i < str.length()) {
            fail$default(this, "Unexpected end of boolean literal", 0, null, 6);
            throw null;
        }
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            if (str.charAt(i2) != (str2.charAt(i + i2) | ' ')) {
                fail$default(this, "Expected valid boolean literal prefix, but had '" + consumeStringLenient() + '\'', 0, null, 6);
                throw null;
            }
        }
        this.currentPosition = str.length() + i;
    }

    public final String consumeKeyString() {
        String string;
        consumeNextToken('\"');
        int i = this.currentPosition;
        String str = this.source;
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, '\"', i, false, 4);
        if (iIndexOf$default == -1) {
            fail$kotlinx_serialization_json((byte) 1);
            throw null;
        }
        int i2 = i;
        while (i2 < iIndexOf$default) {
            if (str.charAt(i2) == '\\') {
                int iPrefetchOrEof = this.currentPosition;
                char cCharAt = str.charAt(i2);
                boolean z = false;
                while (true) {
                    StringBuilder sb = this.escapedString;
                    if (cCharAt == '\"') {
                        if (z) {
                            sb.append((CharSequence) str, iPrefetchOrEof, i2);
                            string = sb.toString();
                            sb.setLength(0);
                        } else {
                            string = str.subSequence(iPrefetchOrEof, i2).toString();
                        }
                        this.currentPosition = i2 + 1;
                        return string;
                    }
                    if (cCharAt == '\\') {
                        sb.append((CharSequence) str, iPrefetchOrEof, i2);
                        int iPrefetchOrEof2 = prefetchOrEof(i2 + 1);
                        if (iPrefetchOrEof2 == -1) {
                            fail$default(this, "Expected escape sequence to continue, got EOF", 0, null, 6);
                            throw null;
                        }
                        int iAppendHex = iPrefetchOrEof2 + 1;
                        char cCharAt2 = str.charAt(iPrefetchOrEof2);
                        if (cCharAt2 == 'u') {
                            iAppendHex = appendHex(str, iAppendHex);
                        } else {
                            char c = cCharAt2 < 'u' ? CharMappings.ESCAPE_2_CHAR[cCharAt2] : (char) 0;
                            if (c == 0) {
                                fail$default(this, "Invalid escaped char '" + cCharAt2 + '\'', 0, null, 6);
                                throw null;
                            }
                            sb.append(c);
                        }
                        iPrefetchOrEof = prefetchOrEof(iAppendHex);
                        if (iPrefetchOrEof == -1) {
                            fail$default(this, "EOF", iPrefetchOrEof, null, 4);
                            throw null;
                        }
                    } else {
                        i2++;
                        if (i2 >= str.length()) {
                            sb.append((CharSequence) str, iPrefetchOrEof, i2);
                            iPrefetchOrEof = prefetchOrEof(i2);
                            if (iPrefetchOrEof == -1) {
                                fail$default(this, "EOF", iPrefetchOrEof, null, 4);
                                throw null;
                            }
                        } else {
                            continue;
                            cCharAt = str.charAt(i2);
                        }
                    }
                    i2 = iPrefetchOrEof;
                    z = true;
                    cCharAt = str.charAt(i2);
                }
            } else {
                i2++;
            }
        }
        this.currentPosition = iIndexOf$default + 1;
        return str.substring(i, iIndexOf$default);
    }

    public final byte consumeNextToken() {
        byte bCharToTokenClass;
        do {
            int i = this.currentPosition;
            if (i == -1) {
                return (byte) 10;
            }
            String str = this.source;
            if (i >= str.length()) {
                return (byte) 10;
            }
            int i2 = this.currentPosition;
            this.currentPosition = i2 + 1;
            bCharToTokenClass = Utf8.charToTokenClass(str.charAt(i2));
        } while (bCharToTokenClass == 3);
        return bCharToTokenClass;
    }

    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.String, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.String, java.lang.Throwable] */
    public final long consumeNumericLiteral() {
        boolean z;
        int iPrefetchOrEof = prefetchOrEof(skipWhitespaces());
        String str = this.source;
        int i = 6;
        int i2 = 0;
        ?? r7 = 0;
        if (iPrefetchOrEof >= str.length() || iPrefetchOrEof == -1) {
            fail$default(this, "EOF", 0, null, 6);
            throw null;
        }
        if (str.charAt(iPrefetchOrEof) == '\"') {
            iPrefetchOrEof++;
            if (iPrefetchOrEof == str.length()) {
                fail$default(this, "EOF", 0, null, 6);
                throw null;
            }
            z = true;
        } else {
            z = false;
        }
        int i3 = iPrefetchOrEof;
        boolean z2 = false;
        long j = 0;
        int i4 = 1;
        while (i4 != 0) {
            char cCharAt = str.charAt(i3);
            if (cCharAt != '-') {
                if (Utf8.charToTokenClass(cCharAt) != 0) {
                    break;
                }
                i3++;
                i4 = i3 != str.length() ? 1 : i2;
                int i5 = cCharAt - '0';
                if (((i5 < 0 || i5 >= 10) ? i2 : 1) == 0) {
                    ?? r9 = r7;
                    fail$default(this, "Unexpected symbol '" + cCharAt + "' in numeric literal", i2, r9, 6);
                    throw r9;
                }
                j = (j * ((long) 10)) - ((long) i5);
                if (j > 0) {
                    fail$default(this, "Numeric value overflow", 0, null, 6);
                    throw null;
                }
                i = 6;
                i2 = 0;
                r7 = 0;
            } else {
                if (i3 != iPrefetchOrEof) {
                    fail$default(this, "Unexpected symbol '-' in numeric literal", i2, r7, i);
                    throw r7;
                }
                i3++;
                z2 = true;
            }
        }
        if (iPrefetchOrEof == i3 || (z2 && iPrefetchOrEof == i3 - 1)) {
            fail$default(this, "Expected numeric literal", 0, null, 6);
            throw null;
        }
        if (z) {
            if (i4 == 0) {
                fail$default(this, "EOF", 0, null, 6);
                throw null;
            }
            if (str.charAt(i3) != '\"') {
                fail$default(this, "Expected closing quotation mark", 0, null, 6);
                throw null;
            }
            i3++;
        }
        this.currentPosition = i3;
        if (z2) {
            return j;
        }
        if (j != Long.MIN_VALUE) {
            return -j;
        }
        fail$default(this, "Numeric value overflow", 0, null, 6);
        throw null;
    }

    public final String consumeString$1() {
        String str = this.peekedString;
        if (str == null) {
            return consumeKeyString();
        }
        this.peekedString = null;
        return str;
    }

    public final String consumeStringLenient() {
        String string;
        String str = this.peekedString;
        if (str != null) {
            this.peekedString = null;
            return str;
        }
        int iSkipWhitespaces = skipWhitespaces();
        String str2 = this.source;
        if (iSkipWhitespaces >= str2.length() || iSkipWhitespaces == -1) {
            fail$default(this, "EOF", iSkipWhitespaces, null, 4);
            throw null;
        }
        byte bCharToTokenClass = Utf8.charToTokenClass(str2.charAt(iSkipWhitespaces));
        if (bCharToTokenClass == 1) {
            return consumeString$1();
        }
        if (bCharToTokenClass != 0) {
            fail$default(this, "Expected beginning of the string, but got " + str2.charAt(iSkipWhitespaces), 0, null, 6);
            throw null;
        }
        boolean z = false;
        while (true) {
            byte bCharToTokenClass2 = Utf8.charToTokenClass(str2.charAt(iSkipWhitespaces));
            StringBuilder sb = this.escapedString;
            if (bCharToTokenClass2 != 0) {
                int i = this.currentPosition;
                if (z) {
                    sb.append((CharSequence) str2, i, iSkipWhitespaces);
                    string = sb.toString();
                    sb.setLength(0);
                } else {
                    string = str2.subSequence(i, iSkipWhitespaces).toString();
                }
                this.currentPosition = iSkipWhitespaces;
                return string;
            }
            iSkipWhitespaces++;
            if (iSkipWhitespaces >= str2.length()) {
                sb.append((CharSequence) str2, this.currentPosition, iSkipWhitespaces);
                int iPrefetchOrEof = prefetchOrEof(iSkipWhitespaces);
                if (iPrefetchOrEof == -1) {
                    this.currentPosition = iSkipWhitespaces;
                    sb.append((CharSequence) str2, 0, 0);
                    String string2 = sb.toString();
                    sb.setLength(0);
                    return string2;
                }
                iSkipWhitespaces = iPrefetchOrEof;
                z = true;
            }
        }
    }

    public final String consumeStringLenientNotNull() {
        String strConsumeStringLenient = consumeStringLenient();
        if (UnsignedKt.areEqual(strConsumeStringLenient, "null")) {
            if (this.source.charAt(this.currentPosition - 1) != '\"') {
                fail$default(this, "Unexpected 'null' value instead of string literal", 0, null, 6);
                throw null;
            }
        }
        return strConsumeStringLenient;
    }

    public final void fail(int i, String str, String str2) {
        throw Sui.JsonDecodingException(str + " at path: " + this.path.getPath() + (str2.length() == 0 ? "" : "\n".concat(str2)), this.source, i);
    }

    public final void fail$kotlinx_serialization_json(byte b) {
        int i;
        String str = b == 1 ? "quotation mark '\"'" : b == 4 ? "comma ','" : b == 5 ? "colon ':'" : b == 6 ? "start of the object '{'" : b == 7 ? "end of the object '}'" : b == 8 ? "start of the array '['" : b == 9 ? "end of the array ']'" : "valid token";
        int i2 = this.currentPosition;
        String str2 = this.source;
        fail$default(this, "Expected " + str + ", but had '" + ((i2 == str2.length() || (i = this.currentPosition) <= 0) ? "EOF" : String.valueOf(str2.charAt(i - 1))) + "' instead", this.currentPosition - 1, null, 4);
        throw null;
    }

    public final int fromHexChar(String str, int i) {
        char cCharAt = str.charAt(i);
        if ('0' <= cCharAt && cCharAt < ':') {
            return cCharAt - '0';
        }
        char c = 'a';
        if (!('a' <= cCharAt && cCharAt < 'g')) {
            c = 'A';
            if (!('A' <= cCharAt && cCharAt < 'G')) {
                fail$default(this, "Invalid toHexChar char '" + cCharAt + "' in unicode escape", 0, null, 6);
                throw null;
            }
        }
        return (cCharAt - c) + 10;
    }

    public final byte peekNextToken() {
        int i = this.currentPosition;
        while (true) {
            int iPrefetchOrEof = prefetchOrEof(i);
            if (iPrefetchOrEof == -1) {
                this.currentPosition = iPrefetchOrEof;
                return (byte) 10;
            }
            char cCharAt = this.source.charAt(iPrefetchOrEof);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.currentPosition = iPrefetchOrEof;
                return Utf8.charToTokenClass(cCharAt);
            }
            i = iPrefetchOrEof + 1;
        }
    }

    public final int prefetchOrEof(int i) {
        if (i < this.source.length()) {
            return i;
        }
        return -1;
    }

    public final int skipWhitespaces() {
        char cCharAt;
        int i = this.currentPosition;
        if (i == -1) {
            return i;
        }
        while (true) {
            String str = this.source;
            if (i >= str.length() || !((cCharAt = str.charAt(i)) == ' ' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == '\t')) {
                break;
            }
            i++;
        }
        this.currentPosition = i;
        return i;
    }

    /* JADX INFO: renamed from: toString$kotlinx$serialization$json$internal$AbstractJsonLexer, reason: merged with bridge method [inline-methods] */
    public final String toString() {
        StringBuilder sb = new StringBuilder("JsonReader(source='");
        sb.append((Object) this.source);
        sb.append("', currentPosition=");
        return _BOUNDARY$$ExternalSyntheticOutline0.m(sb, this.currentPosition, ')');
    }

    public final boolean tryConsumeComma() {
        int iSkipWhitespaces = skipWhitespaces();
        String str = this.source;
        if (iSkipWhitespaces == str.length() || iSkipWhitespaces == -1 || str.charAt(iSkipWhitespaces) != ',') {
            return false;
        }
        this.currentPosition++;
        return true;
    }

    public final boolean tryConsumeNull(boolean z) {
        int iPrefetchOrEof = prefetchOrEof(skipWhitespaces());
        String str = this.source;
        int length = str.length() - iPrefetchOrEof;
        if (length < 4 || iPrefetchOrEof == -1) {
            return false;
        }
        for (int i = 0; i < 4; i++) {
            if ("null".charAt(i) != str.charAt(iPrefetchOrEof + i)) {
                return false;
            }
        }
        if (length > 4 && Utf8.charToTokenClass(str.charAt(iPrefetchOrEof + 4)) == 0) {
            return false;
        }
        if (z) {
            this.currentPosition = iPrefetchOrEof + 4;
        }
        return true;
    }

    public final void unexpectedToken(char c) {
        int i = this.currentPosition - 1;
        this.currentPosition = i;
        if (i >= 0 && c == '\"' && UnsignedKt.areEqual(consumeStringLenient(), "null")) {
            fail(this.currentPosition - 4, "Expected string literal but 'null' literal was found", "Use 'coerceInputValues = true' in 'Json {}` builder to coerce nulls to default values.");
            throw null;
        }
        fail$kotlinx_serialization_json(Utf8.charToTokenClass(c));
        throw null;
    }

    public final byte consumeNextToken(byte b) {
        byte bConsumeNextToken = consumeNextToken();
        if (bConsumeNextToken == b) {
            return bConsumeNextToken;
        }
        fail$kotlinx_serialization_json(b);
        throw null;
    }

    public final void consumeNextToken(char c) {
        if (this.currentPosition == -1) {
            unexpectedToken(c);
            throw null;
        }
        while (true) {
            int i = this.currentPosition;
            String str = this.source;
            if (i >= str.length()) {
                unexpectedToken(c);
                throw null;
            }
            int i2 = this.currentPosition;
            this.currentPosition = i2 + 1;
            char cCharAt = str.charAt(i2);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                if (cCharAt == c) {
                    return;
                }
                unexpectedToken(c);
                throw null;
            }
        }
    }
}
