package j$.time.format;

import j$.time.DateTimeException;

/* JADX INFO: loaded from: classes2.dex */
class l implements InterfaceC0060g {
    static final long[] f = {0, 10, 100, 1000, 10000, 100000, 1000000, 10000000, 100000000, 1000000000, 10000000000L};
    final j$.time.temporal.q a;
    final int b;
    final int c;
    private final G d;
    final int e;

    l(j$.time.temporal.q qVar, int i, int i2, G g) {
        this.a = qVar;
        this.b = i;
        this.c = i2;
        this.d = g;
        this.e = 0;
    }

    protected l(j$.time.temporal.q qVar, int i, int i2, G g, int i3) {
        this.a = qVar;
        this.b = i;
        this.c = i2;
        this.d = g;
        this.e = i3;
    }

    long b(A a, long j) {
        return j;
    }

    boolean c(y yVar) {
        int i = this.e;
        return i == -1 || (i > 0 && this.b == this.c && this.d == G.NOT_NEGATIVE);
    }

    int d(y yVar, long j, int i, int i2) {
        return yVar.o(this.a, j, i, i2);
    }

    l e() {
        return this.e == -1 ? this : new l(this.a, this.b, this.c, this.d, -1);
    }

    l f(int i) {
        return new l(this.a, this.b, this.c, this.d, this.e + i);
    }

    @Override // j$.time.format.InterfaceC0060g
    public boolean o(A a, StringBuilder sb) {
        j$.time.temporal.q qVar = this.a;
        Long lE = a.e(qVar);
        if (lE == null) {
            return false;
        }
        long jB = b(a, lE.longValue());
        D dB = a.b();
        String string = jB == Long.MIN_VALUE ? "9223372036854775808" : Long.toString(Math.abs(jB));
        int length = string.length();
        int i = this.c;
        if (length > i) {
            throw new DateTimeException("Field " + qVar + " cannot be printed as the value " + jB + " exceeds the maximum print width of " + i);
        }
        dB.getClass();
        int i2 = this.b;
        G g = this.d;
        if (jB >= 0) {
            int i3 = AbstractC0057d.a[g.ordinal()];
            if (i3 == 1 ? !(i2 >= 19 || jB < f[i2]) : i3 == 2) {
                sb.append('+');
            }
        } else {
            int i4 = AbstractC0057d.a[g.ordinal()];
            if (i4 == 1 || i4 == 2 || i4 == 3) {
                sb.append('-');
            } else if (i4 == 4) {
                throw new DateTimeException("Field " + qVar + " cannot be printed as the value " + jB + " cannot be negative according to the SignStyle");
            }
        }
        for (int i5 = 0; i5 < i2 - string.length(); i5++) {
            sb.append('0');
        }
        sb.append(string);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0186  */
    @Override // j$.time.format.InterfaceC0060g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int p(j$.time.format.y r21, java.lang.CharSequence r22, int r23) {
        /*
            Method dump skipped, instruction units count: 400
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j$.time.format.l.p(j$.time.format.y, java.lang.CharSequence, int):int");
    }

    public String toString() {
        int i = this.c;
        G g = this.d;
        j$.time.temporal.q qVar = this.a;
        int i2 = this.b;
        if (i2 == 1 && i == 19 && g == G.NORMAL) {
            return "Value(" + qVar + ")";
        }
        if (i2 == i && g == G.NOT_NEGATIVE) {
            return "Value(" + qVar + "," + i2 + ")";
        }
        return "Value(" + qVar + "," + i2 + "," + i + "," + g + ")";
    }
}
