package okhttp3.internal.http2;

/* JADX INFO: loaded from: classes.dex */
public enum ErrorCode {
    NO_ERROR("NO_ERROR"),
    PROTOCOL_ERROR("PROTOCOL_ERROR"),
    INTERNAL_ERROR("INTERNAL_ERROR"),
    FLOW_CONTROL_ERROR("FLOW_CONTROL_ERROR"),
    /* JADX INFO: Fake field, exist only in values array */
    EF7("SETTINGS_TIMEOUT"),
    /* JADX INFO: Fake field, exist only in values array */
    EF9("STREAM_CLOSED"),
    /* JADX INFO: Fake field, exist only in values array */
    EF11("FRAME_SIZE_ERROR"),
    REFUSED_STREAM("REFUSED_STREAM"),
    CANCEL("CANCEL"),
    /* JADX INFO: Fake field, exist only in values array */
    EF91("COMPRESSION_ERROR"),
    /* JADX INFO: Fake field, exist only in values array */
    EF100("CONNECT_ERROR"),
    /* JADX INFO: Fake field, exist only in values array */
    EF109("ENHANCE_YOUR_CALM"),
    /* JADX INFO: Fake field, exist only in values array */
    EF118("INADEQUATE_SECURITY"),
    /* JADX INFO: Fake field, exist only in values array */
    EF127("HTTP_1_1_REQUIRED");

    public final int httpCode;

    ErrorCode(String str) {
        this.httpCode = i;
    }
}
