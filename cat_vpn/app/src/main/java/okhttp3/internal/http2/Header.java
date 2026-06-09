package okhttp3.internal.http2;

import kotlin.UnsignedKt;
import okio.ByteString;
import okio.Options;

/* JADX INFO: loaded from: classes.dex */
public final class Header {
    public static final ByteString PSEUDO_PREFIX;
    public static final ByteString RESPONSE_STATUS;
    public static final ByteString TARGET_AUTHORITY;
    public static final ByteString TARGET_METHOD;
    public static final ByteString TARGET_PATH;
    public static final ByteString TARGET_SCHEME;
    public final int hpackSize;
    public final ByteString name;
    public final ByteString value;

    static {
        ByteString byteString = ByteString.EMPTY;
        PSEUDO_PREFIX = Options.Companion.encodeUtf8(":");
        RESPONSE_STATUS = Options.Companion.encodeUtf8(":status");
        TARGET_METHOD = Options.Companion.encodeUtf8(":method");
        TARGET_PATH = Options.Companion.encodeUtf8(":path");
        TARGET_SCHEME = Options.Companion.encodeUtf8(":scheme");
        TARGET_AUTHORITY = Options.Companion.encodeUtf8(":authority");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Header(String str, String str2) {
        this(Options.Companion.encodeUtf8(str), Options.Companion.encodeUtf8(str2));
        ByteString byteString = ByteString.EMPTY;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Header)) {
            return false;
        }
        Header header = (Header) obj;
        return UnsignedKt.areEqual(this.name, header.name) && UnsignedKt.areEqual(this.value, header.value);
    }

    public final int hashCode() {
        return this.value.hashCode() + (this.name.hashCode() * 31);
    }

    public final String toString() {
        return this.name.utf8() + ": " + this.value.utf8();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Header(ByteString byteString, String str) {
        this(byteString, Options.Companion.encodeUtf8(str));
        ByteString byteString2 = ByteString.EMPTY;
    }

    public Header(ByteString byteString, ByteString byteString2) {
        this.name = byteString;
        this.value = byteString2;
        this.hpackSize = byteString2.getSize$okio() + byteString.getSize$okio() + 32;
    }
}
