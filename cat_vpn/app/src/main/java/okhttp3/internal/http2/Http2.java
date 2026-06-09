package okhttp3.internal.http2;

import kotlin.UnsignedKt;
import okhttp3.internal.Util;
import okio.ByteString;
import okio.Options;

/* JADX INFO: loaded from: classes.dex */
public abstract class Http2 {
    public static final String[] BINARY;
    public static final ByteString CONNECTION_PREFACE;
    public static final String[] FLAGS;
    public static final String[] FRAME_NAMES;

    static {
        ByteString byteString = ByteString.EMPTY;
        CONNECTION_PREFACE = Options.Companion.encodeUtf8("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");
        FRAME_NAMES = new String[]{"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};
        FLAGS = new String[64];
        String[] strArr = new String[256];
        int i = 0;
        for (int i2 = 0; i2 < 256; i2++) {
            strArr[i2] = Util.format("%8s", Integer.toBinaryString(i2)).replace(' ', '0');
        }
        BINARY = strArr;
        String[] strArr2 = FLAGS;
        strArr2[0] = "";
        strArr2[1] = "END_STREAM";
        int[] iArr = {1};
        strArr2[8] = "PADDED";
        strArr2[9] = UnsignedKt.stringPlus("|PADDED", "END_STREAM");
        strArr2[4] = "END_HEADERS";
        strArr2[32] = "PRIORITY";
        strArr2[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        int i3 = 0;
        while (i3 < 3) {
            int i4 = iArr2[i3];
            i3++;
            int i5 = iArr[0];
            String[] strArr3 = FLAGS;
            int i6 = i5 | i4;
            StringBuilder sb = new StringBuilder();
            sb.append((Object) strArr3[i5]);
            sb.append('|');
            sb.append((Object) strArr3[i4]);
            strArr3[i6] = sb.toString();
            strArr3[i6 | 8] = ((Object) strArr3[i5]) + '|' + ((Object) strArr3[i4]) + "|PADDED";
        }
        int length = FLAGS.length;
        while (i < length) {
            int i7 = i + 1;
            String[] strArr4 = FLAGS;
            if (strArr4[i] == null) {
                strArr4[i] = BINARY[i];
            }
            i = i7;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String frameLog(boolean r10, int r11, int r12, int r13, int r14) {
        /*
            java.lang.String[] r0 = okhttp3.internal.http2.Http2.FRAME_NAMES
            int r1 = r0.length
            r2 = 0
            r3 = 1
            if (r13 >= r1) goto La
            r0 = r0[r13]
            goto L18
        La:
            java.lang.Object[] r0 = new java.lang.Object[r3]
            java.lang.Integer r1 = java.lang.Integer.valueOf(r13)
            r0[r2] = r1
            java.lang.String r1 = "0x%02x"
            java.lang.String r0 = okhttp3.internal.Util.format(r1, r0)
        L18:
            r1 = 4
            r4 = 5
            r5 = 3
            r6 = 2
            if (r14 != 0) goto L21
            java.lang.String r13 = ""
            goto L63
        L21:
            java.lang.String[] r7 = okhttp3.internal.http2.Http2.BINARY
            if (r13 == r6) goto L61
            if (r13 == r5) goto L61
            if (r13 == r1) goto L59
            r8 = 6
            if (r13 == r8) goto L59
            r8 = 7
            if (r13 == r8) goto L61
            r8 = 8
            if (r13 == r8) goto L61
            java.lang.String[] r8 = okhttp3.internal.http2.Http2.FLAGS
            int r9 = r8.length
            if (r14 >= r9) goto L3b
            r7 = r8[r14]
            goto L3d
        L3b:
            r7 = r7[r14]
        L3d:
            if (r13 != r4) goto L48
            r8 = r14 & 4
            if (r8 == 0) goto L48
            java.lang.String r13 = "HEADERS"
            java.lang.String r14 = "PUSH_PROMISE"
            goto L52
        L48:
            if (r13 != 0) goto L57
            r13 = r14 & 32
            if (r13 == 0) goto L57
            java.lang.String r13 = "PRIORITY"
            java.lang.String r14 = "COMPRESSED"
        L52:
            java.lang.String r13 = kotlin.text.StringsKt__StringsKt.replace$default(r7, r13, r14)
            goto L63
        L57:
            r13 = r7
            goto L63
        L59:
            if (r14 != r3) goto L5e
            java.lang.String r13 = "ACK"
            goto L63
        L5e:
            r13 = r7[r14]
            goto L63
        L61:
            r13 = r7[r14]
        L63:
            if (r10 == 0) goto L68
            java.lang.String r10 = "<<"
            goto L6a
        L68:
            java.lang.String r10 = ">>"
        L6a:
            java.lang.Object[] r14 = new java.lang.Object[r4]
            r14[r2] = r10
            java.lang.Integer r10 = java.lang.Integer.valueOf(r11)
            r14[r3] = r10
            java.lang.Integer r10 = java.lang.Integer.valueOf(r12)
            r14[r6] = r10
            r14[r5] = r0
            r14[r1] = r13
            java.lang.String r10 = "%s 0x%08x %5d %-13s %s"
            java.lang.String r10 = okhttp3.internal.Util.format(r10, r14)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2.frameLog(boolean, int, int, int, int):java.lang.String");
    }
}
