package kotlin.io;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.UnsignedKt;
import kotlin.collections.ArrayAsCollection;
import kotlin.collections.EmptyList;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public abstract class FilesKt__UtilsKt extends Utf8 {
    public static void copyInto$default(int[] iArr, int[] iArr2, int i, int i2) {
        if ((i2 & 8) != 0) {
            i = iArr.length;
        }
        System.arraycopy(iArr, 0, iArr2, 0, i - 0);
    }

    public static final int indexOf(Object[] objArr, Object obj) {
        int i = 0;
        if (obj == null) {
            int length = objArr.length;
            while (i < length) {
                if (objArr[i] == null) {
                    return i;
                }
                i++;
            }
            return -1;
        }
        int length2 = objArr.length;
        while (i < length2) {
            if (UnsignedKt.areEqual(obj, objArr[i])) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static String joinToString$default(Object[] objArr, String str, int i) {
        if ((i & 1) != 0) {
            str = ", ";
        }
        CharSequence charSequence = (i & 2) != 0 ? "" : null;
        String str2 = (i & 4) == 0 ? null : "";
        int i2 = (i & 8) != 0 ? -1 : 0;
        String str3 = (i & 16) != 0 ? "..." : null;
        StringBuilder sb = new StringBuilder();
        sb.append(charSequence);
        int i3 = 0;
        for (Object obj : objArr) {
            i3++;
            if (i3 > 1) {
                sb.append((CharSequence) str);
            }
            if (i2 >= 0 && i3 > i2) {
                break;
            }
            Utf8.appendElement(sb, obj, null);
        }
        if (i2 >= 0 && i3 > i2) {
            sb.append((CharSequence) str3);
        }
        sb.append((CharSequence) str2);
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0041 A[PHI: r1
  0x0041: PHI (r1v10 int) = (r1v1 int), (r1v25 int) binds: [B:17:0x003f, B:11:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.io.File resolve(java.io.File r6, java.lang.String r7) {
        /*
            java.io.File r0 = new java.io.File
            r0.<init>(r7)
            java.lang.String r7 = r0.getPath()
            char r1 = java.io.File.separatorChar
            r2 = 0
            r3 = 4
            int r1 = kotlin.text.StringsKt__StringsKt.indexOf$default(r7, r1, r2, r2, r3)
            r4 = 1
            if (r1 != 0) goto L35
            int r1 = r7.length()
            if (r1 <= r4) goto L33
            char r1 = r7.charAt(r4)
            char r5 = java.io.File.separatorChar
            if (r1 != r5) goto L33
            r1 = 2
            int r1 = kotlin.text.StringsKt__StringsKt.indexOf$default(r7, r5, r1, r2, r3)
            if (r1 < 0) goto L33
            char r5 = java.io.File.separatorChar
            int r1 = r1 + r4
            int r1 = kotlin.text.StringsKt__StringsKt.indexOf$default(r7, r5, r1, r2, r3)
            if (r1 < 0) goto L5f
            goto L41
        L33:
            r1 = r4
            goto L65
        L35:
            r3 = 58
            if (r1 <= 0) goto L43
            int r5 = r1 + (-1)
            char r5 = r7.charAt(r5)
            if (r5 != r3) goto L43
        L41:
            int r1 = r1 + r4
            goto L65
        L43:
            r5 = -1
            if (r1 != r5) goto L64
            int r1 = r7.length()
            if (r1 <= 0) goto L5c
            int r1 = kotlin.text.StringsKt__StringsKt.getLastIndex(r7)
            char r1 = r7.charAt(r1)
            boolean r1 = kotlin.UnsignedKt.equals(r1, r3, r2)
            if (r1 == 0) goto L5c
            r1 = r4
            goto L5d
        L5c:
            r1 = r2
        L5d:
            if (r1 == 0) goto L64
        L5f:
            int r1 = r7.length()
            goto L65
        L64:
            r1 = r2
        L65:
            if (r1 <= 0) goto L69
            r7 = r4
            goto L6a
        L69:
            r7 = r2
        L6a:
            if (r7 == 0) goto L6d
            goto Lc5
        L6d:
            java.lang.String r6 = r6.toString()
            int r7 = r6.length()
            if (r7 != 0) goto L79
            r7 = r4
            goto L7a
        L79:
            r7 = r2
        L7a:
            if (r7 != 0) goto Lb0
            char r7 = java.io.File.separatorChar
            int r1 = r6.length()
            if (r1 <= 0) goto L93
            int r1 = kotlin.text.StringsKt__StringsKt.getLastIndex(r6)
            char r1 = r6.charAt(r1)
            boolean r7 = kotlin.UnsignedKt.equals(r1, r7, r2)
            if (r7 == 0) goto L93
            r2 = r4
        L93:
            if (r2 == 0) goto L96
            goto Lb0
        L96:
            java.io.File r7 = new java.io.File
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r6)
            char r6 = java.io.File.separatorChar
            r1.append(r6)
            r1.append(r0)
            java.lang.String r6 = r1.toString()
            r7.<init>(r6)
            goto Lc4
        Lb0:
            java.io.File r7 = new java.io.File
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r6)
            r1.append(r0)
            java.lang.String r6 = r1.toString()
            r7.<init>(r6)
        Lc4:
            r0 = r7
        Lc5:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.io.FilesKt__UtilsKt.resolve(java.io.File, java.lang.String):java.io.File");
    }

    public static final List toList(Object[] objArr) {
        int length = objArr.length;
        return length != 0 ? length != 1 ? new ArrayList(new ArrayAsCollection(objArr, false)) : Collections.singletonList(objArr[0]) : EmptyList.INSTANCE;
    }

    public static final ArrayList toMutableList(int[] iArr) {
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i : iArr) {
            arrayList.add(Integer.valueOf(i));
        }
        return arrayList;
    }

    public static void copyInto$default(Object[] objArr, Object[] objArr2, int i, int i2, int i3) {
        if ((i3 & 4) != 0) {
            i = 0;
        }
        if ((i3 & 8) != 0) {
            i2 = objArr.length;
        }
        System.arraycopy(objArr, i, objArr2, 0, i2 - i);
    }
}
