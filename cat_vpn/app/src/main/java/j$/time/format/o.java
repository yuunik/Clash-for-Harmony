package j$.time.format;

/* JADX INFO: loaded from: classes2.dex */
final class o extends p {
    o() {
        super("", null, null, 0);
    }

    private o(String str, String str2, p pVar) {
        super(str, str2, pVar, 0);
    }

    @Override // j$.time.format.p
    protected final boolean c(char c, char c2) {
        return y.c(c, c2);
    }

    @Override // j$.time.format.p
    protected final p e(String str, String str2, p pVar) {
        return new o(str, str2, pVar);
    }

    @Override // j$.time.format.p
    protected final boolean h(CharSequence charSequence, int i, int i2) {
        int length = this.a.length();
        if (length > i2 - i) {
            return false;
        }
        int i3 = 0;
        while (true) {
            int i4 = length - 1;
            if (length <= 0) {
                return true;
            }
            int i5 = i3 + 1;
            int i6 = i + 1;
            if (!y.c(this.a.charAt(i3), charSequence.charAt(i))) {
                return false;
            }
            i = i6;
            length = i4;
            i3 = i5;
        }
    }
}
