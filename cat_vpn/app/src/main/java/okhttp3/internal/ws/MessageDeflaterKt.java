package okhttp3.internal.ws;

import okio.ByteString;
import okio.Options;

/* JADX INFO: loaded from: classes.dex */
public abstract class MessageDeflaterKt {
    public static final ByteString EMPTY_DEFLATE_BLOCK;

    static {
        ByteString byteString = ByteString.EMPTY;
        EMPTY_DEFLATE_BLOCK = Options.Companion.decodeHex("000000ffff");
    }
}
