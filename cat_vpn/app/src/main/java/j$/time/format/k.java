package j$.time.format;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes2.dex */
final class k implements InterfaceC0060g {
    private static final ConcurrentMap c = new ConcurrentHashMap(16, 0.75f, 2);
    private final FormatStyle a;
    private final FormatStyle b;

    k(FormatStyle formatStyle, FormatStyle formatStyle2) {
        this.a = formatStyle;
        this.b = formatStyle2;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private j$.time.format.DateTimeFormatter a(java.util.Locale r11, j$.time.chrono.l r12) {
        /*
            Method dump skipped, instruction units count: 248
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j$.time.format.k.a(java.util.Locale, j$.time.chrono.l):j$.time.format.DateTimeFormatter");
    }

    @Override // j$.time.format.InterfaceC0060g
    public final boolean o(A a, StringBuilder sb) {
        a(a.c(), j$.time.chrono.l.G(a.d())).g().o(a, sb);
        return true;
    }

    @Override // j$.time.format.InterfaceC0060g
    public final int p(y yVar, CharSequence charSequence, int i) {
        return a(yVar.i(), yVar.h()).g().p(yVar, charSequence, i);
    }

    public final String toString() {
        Object obj = this.a;
        if (obj == null) {
            obj = "";
        }
        FormatStyle formatStyle = this.b;
        return "Localized(" + obj + "," + (formatStyle != null ? formatStyle : "") + ")";
    }
}
