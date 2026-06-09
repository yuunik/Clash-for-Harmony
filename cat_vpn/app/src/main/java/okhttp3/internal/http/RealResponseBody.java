package okhttp3.internal.http;

import java.util.regex.Pattern;
import kotlin.UInt;
import okhttp3.MediaType;
import okhttp3.ResponseBody;
import okio.Buffer;
import okio.BufferedSource;
import okio.RealBufferedSource;

/* JADX INFO: loaded from: classes.dex */
public final class RealResponseBody extends ResponseBody {
    public final /* synthetic */ int $r8$classId = 1;
    public final long contentLength;
    public final Object contentTypeString;
    public final BufferedSource source;

    public RealResponseBody(long j, MediaType mediaType, Buffer buffer) {
        this.contentTypeString = mediaType;
        this.contentLength = j;
        this.source = buffer;
    }

    @Override // okhttp3.ResponseBody
    public final MediaType contentType() {
        int i = this.$r8$classId;
        Object obj = this.contentTypeString;
        switch (i) {
            case 0:
                String str = (String) obj;
                if (str == null) {
                    return null;
                }
                Pattern pattern = MediaType.TYPE_SUBTYPE;
                return UInt.Companion.parse(str);
            default:
                return (MediaType) obj;
        }
    }

    @Override // okhttp3.ResponseBody
    public final BufferedSource source() {
        return this.source;
    }

    public RealResponseBody(String str, long j, RealBufferedSource realBufferedSource) {
        this.contentTypeString = str;
        this.contentLength = j;
        this.source = realBufferedSource;
    }
}
