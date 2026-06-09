package okhttp3.internal.http2;

import java.io.IOException;
import kotlin.UnsignedKt;

/* JADX INFO: loaded from: classes.dex */
public final class StreamResetException extends IOException {
    public final ErrorCode errorCode;

    public StreamResetException(ErrorCode errorCode) {
        super(UnsignedKt.stringPlus(errorCode, "stream was reset: "));
        this.errorCode = errorCode;
    }
}
