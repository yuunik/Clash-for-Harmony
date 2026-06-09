package kotlin.text;

import kotlin.UnsignedKt;

/* JADX INFO: loaded from: classes.dex */
public abstract class StringsKt__StringNumberConversionsKt extends StringsKt__StringBuilderKt {
    public static final void numberFormatError(String str) {
        throw new NumberFormatException("Invalid number format: '" + str + '\'');
    }

    public static final Integer toIntOrNull(String str) {
        boolean z;
        int i;
        int i2;
        UnsignedKt.checkRadix(10);
        int length = str.length();
        if (length != 0) {
            int i3 = 0;
            char cCharAt = str.charAt(0);
            int i4 = -2147483647;
            if (UnsignedKt.compare(cCharAt, 48) < 0) {
                i = 1;
                if (length != 1) {
                    if (cCharAt == '-') {
                        i4 = Integer.MIN_VALUE;
                        z = true;
                    } else if (cCharAt == '+') {
                        z = false;
                    }
                }
            } else {
                z = false;
                i = 0;
            }
            int i5 = -59652323;
            while (i < length) {
                int iDigit = Character.digit((int) str.charAt(i), 10);
                if (iDigit >= 0 && ((i3 >= i5 || (i5 == -59652323 && i3 >= (i5 = i4 / 10))) && (i2 = i3 * 10) >= i4 + iDigit)) {
                    i3 = i2 - iDigit;
                    i++;
                }
            }
            return z ? Integer.valueOf(i3) : Integer.valueOf(-i3);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x005c A[PHI: r12
  0x005c: PHI (r12v2 long) = (r12v1 long), (r12v5 long) binds: [B:23:0x004e, B:27:0x0059] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Long toLongOrNull(java.lang.String r19) {
        /*
            r0 = r19
            r1 = 10
            kotlin.UnsignedKt.checkRadix(r1)
            int r2 = r19.length()
            if (r2 != 0) goto Le
            goto L65
        Le:
            r3 = 0
            char r4 = r0.charAt(r3)
            r5 = 48
            int r5 = kotlin.UnsignedKt.compare(r4, r5)
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r5 >= 0) goto L36
            r5 = 1
            if (r2 != r5) goto L24
            goto L65
        L24:
            r8 = 45
            if (r4 != r8) goto L2c
            r6 = -9223372036854775808
            r3 = r5
            goto L37
        L2c:
            r8 = 43
            if (r4 != r8) goto L65
            r18 = r5
            r5 = r3
            r3 = r18
            goto L37
        L36:
            r5 = r3
        L37:
            r8 = -256204778801521550(0xfc71c71c71c71c72, double:-2.772000429909333E291)
            r10 = 0
            r12 = r8
        L3f:
            if (r3 >= r2) goto L6b
            char r4 = r0.charAt(r3)
            int r4 = java.lang.Character.digit(r4, r1)
            if (r4 >= 0) goto L4c
            goto L65
        L4c:
            int r14 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r14 >= 0) goto L5c
            int r12 = (r12 > r8 ? 1 : (r12 == r8 ? 0 : -1))
            if (r12 != 0) goto L65
            long r12 = (long) r1
            long r12 = r6 / r12
            int r14 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r14 >= 0) goto L5c
            goto L65
        L5c:
            long r14 = (long) r1
            long r10 = r10 * r14
            long r14 = (long) r4
            long r16 = r6 + r14
            int r4 = (r10 > r16 ? 1 : (r10 == r16 ? 0 : -1))
            if (r4 >= 0) goto L67
        L65:
            r0 = 0
            goto L77
        L67:
            long r10 = r10 - r14
            int r3 = r3 + 1
            goto L3f
        L6b:
            if (r5 == 0) goto L72
            java.lang.Long r0 = java.lang.Long.valueOf(r10)
            goto L77
        L72:
            long r0 = -r10
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
        L77:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.text.StringsKt__StringNumberConversionsKt.toLongOrNull(java.lang.String):java.lang.Long");
    }
}
