package okhttp3.internal.http1;

import java.util.ArrayList;
import kotlin.text.StringsKt__StringsKt;
import okhttp3.Headers;
import okio.BufferedSource;

/* JADX INFO: loaded from: classes.dex */
public final class HeadersReader {
    public long headerLimit = 262144;
    public final BufferedSource source;

    public HeadersReader(BufferedSource bufferedSource) {
        this.source = bufferedSource;
    }

    public final Headers readHeaders() {
        ArrayList arrayList = new ArrayList(20);
        while (true) {
            String utf8LineStrict = this.source.readUtf8LineStrict(this.headerLimit);
            this.headerLimit -= (long) utf8LineStrict.length();
            if (utf8LineStrict.length() == 0) {
                break;
            }
            int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) utf8LineStrict, ':', 1, false, 4);
            if (iIndexOf$default != -1) {
                String strSubstring = utf8LineStrict.substring(0, iIndexOf$default);
                utf8LineStrict = utf8LineStrict.substring(iIndexOf$default + 1);
                arrayList.add(strSubstring);
            } else {
                if (utf8LineStrict.charAt(0) == ':') {
                    utf8LineStrict = utf8LineStrict.substring(1);
                }
                arrayList.add("");
            }
            arrayList.add(StringsKt__StringsKt.trim(utf8LineStrict).toString());
        }
        Object[] array = arrayList.toArray(new String[0]);
        if (array != null) {
            return new Headers((String[]) array);
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
    }
}
