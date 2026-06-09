package j$.time.format;

/* JADX INFO: loaded from: classes2.dex */
enum s implements InterfaceC0060g {
    SENSITIVE,
    INSENSITIVE,
    STRICT,
    LENIENT;

    @Override // j$.time.format.InterfaceC0060g
    public final boolean o(A a2, StringBuilder sb) {
        return true;
    }

    @Override // j$.time.format.InterfaceC0060g
    public final int p(y yVar, CharSequence charSequence, int i) {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            yVar.m(true);
        } else if (iOrdinal == 1) {
            yVar.m(false);
        } else if (iOrdinal == 2) {
            yVar.q(true);
        } else if (iOrdinal == 3) {
            yVar.q(false);
        }
        return i;
    }

    @Override // java.lang.Enum
    public final String toString() {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return "ParseCaseSensitive(true)";
        }
        if (iOrdinal == 1) {
            return "ParseCaseSensitive(false)";
        }
        if (iOrdinal == 2) {
            return "ParseStrict(true)";
        }
        if (iOrdinal == 3) {
            return "ParseStrict(false)";
        }
        throw new IllegalStateException("Unreachable");
    }
}
