package j$.time.format;

import j$.time.DateTimeException;

/* JADX INFO: loaded from: classes2.dex */
final class n implements InterfaceC0060g {
    private final InterfaceC0060g a;
    private final int b;
    private final char c;

    n(InterfaceC0060g interfaceC0060g, int i, char c) {
        this.a = interfaceC0060g;
        this.b = i;
        this.c = c;
    }

    @Override // j$.time.format.InterfaceC0060g
    public final boolean o(A a, StringBuilder sb) {
        int length = sb.length();
        if (!this.a.o(a, sb)) {
            return false;
        }
        int length2 = sb.length() - length;
        int i = this.b;
        if (length2 <= i) {
            for (int i2 = 0; i2 < i - length2; i2++) {
                sb.insert(length, this.c);
            }
            return true;
        }
        throw new DateTimeException("Cannot print as output of " + length2 + " characters exceeds pad width of " + i);
    }

    @Override // j$.time.format.InterfaceC0060g
    public final int p(y yVar, CharSequence charSequence, int i) {
        boolean zL = yVar.l();
        if (i > charSequence.length()) {
            throw new IndexOutOfBoundsException();
        }
        if (i == charSequence.length()) {
            return ~i;
        }
        int length = this.b + i;
        if (length > charSequence.length()) {
            if (zL) {
                return ~i;
            }
            length = charSequence.length();
        }
        int i2 = i;
        while (i2 < length && yVar.b(charSequence.charAt(i2), this.c)) {
            i2++;
        }
        int iP = this.a.p(yVar, charSequence.subSequence(0, length), i2);
        return (iP == length || !zL) ? iP : ~(i + i2);
    }

    public final String toString() {
        String str;
        char c = this.c;
        if (c == ' ') {
            str = ")";
        } else {
            str = ",'" + c + "')";
        }
        return "Pad(" + this.a + "," + this.b + str;
    }
}
