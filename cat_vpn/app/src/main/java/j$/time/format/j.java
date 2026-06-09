package j$.time.format;

/* JADX INFO: loaded from: classes2.dex */
final class j implements InterfaceC0060g {
    public final /* synthetic */ int a;
    private final Object b;

    public /* synthetic */ j(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    private static void a(StringBuilder sb, int i) {
        sb.append((char) ((i / 10) + 48));
        sb.append((char) ((i % 10) + 48));
    }

    static int b(CharSequence charSequence, int i) {
        char cCharAt = charSequence.charAt(i);
        if (cCharAt < '0' || cCharAt > '9') {
            return -1;
        }
        return cCharAt - '0';
    }

    @Override // j$.time.format.InterfaceC0060g
    public final boolean o(A a, StringBuilder sb) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                Long lE = a.e(j$.time.temporal.a.OFFSET_SECONDS);
                if (lE != null) {
                    sb.append("GMT");
                    int intExact = Math.toIntExact(lE.longValue());
                    if (intExact != 0) {
                        int iAbs = Math.abs((intExact / 3600) % 100);
                        int iAbs2 = Math.abs((intExact / 60) % 60);
                        int iAbs3 = Math.abs(intExact % 60);
                        sb.append(intExact < 0 ? "-" : "+");
                        if (((H) obj) == H.FULL) {
                            a(sb, iAbs);
                            sb.append(':');
                            a(sb, iAbs2);
                            if (iAbs3 == 0) {
                            }
                        } else {
                            if (iAbs >= 10) {
                                sb.append((char) ((iAbs / 10) + 48));
                            }
                            sb.append((char) ((iAbs % 10) + 48));
                            if (iAbs2 != 0 || iAbs3 != 0) {
                                sb.append(':');
                                a(sb, iAbs2);
                                if (iAbs3 == 0) {
                                }
                            }
                        }
                        sb.append(':');
                        a(sb, iAbs3);
                    }
                    break;
                }
                break;
            default:
                sb.append((String) obj);
                break;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x00da A[PHI: r0 r3 r6 r7 r13
  0x00da: PHI (r0v7 int) = (r0v5 int), (r0v12 int) binds: [B:60:0x00d8, B:35:0x0082] A[DONT_GENERATE, DONT_INLINE]
  0x00da: PHI (r3v13 int) = (r3v8 int), (r3v16 int) binds: [B:60:0x00d8, B:35:0x0082] A[DONT_GENERATE, DONT_INLINE]
  0x00da: PHI (r6v9 int) = (r6v5 int), (r6v14 int) binds: [B:60:0x00d8, B:35:0x0082] A[DONT_GENERATE, DONT_INLINE]
  0x00da: PHI (r7v11 int) = (r7v8 int), (r7v14 int) binds: [B:60:0x00d8, B:35:0x0082] A[DONT_GENERATE, DONT_INLINE]
  0x00da: PHI (r13v5 int) = (r13v2 int), (r13v6 int) binds: [B:60:0x00d8, B:35:0x0082] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // j$.time.format.InterfaceC0060g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int p(j$.time.format.y r12, java.lang.CharSequence r13, int r14) {
        /*
            Method dump skipped, instruction units count: 310
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j$.time.format.j.p(j$.time.format.y, java.lang.CharSequence, int):int");
    }

    public final String toString() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                return "LocalizedOffset(" + ((H) obj) + ")";
            default:
                return "'" + ((String) obj).replace("'", "''") + "'";
        }
    }
}
