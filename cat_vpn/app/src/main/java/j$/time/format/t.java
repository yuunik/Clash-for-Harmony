package j$.time.format;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class t implements InterfaceC0060g {
    private final j$.time.temporal.q a;
    private final H b;
    private final C c;
    private volatile l d;

    t(j$.time.temporal.q qVar, H h, C c) {
        this.a = qVar;
        this.b = h;
        this.c = c;
    }

    @Override // j$.time.format.InterfaceC0060g
    public final boolean o(A a, StringBuilder sb) {
        Long lE = a.e(this.a);
        if (lE == null) {
            return false;
        }
        j$.time.chrono.l lVar = (j$.time.chrono.l) a.d().b(j$.time.temporal.s.a());
        String strF = (lVar == null || lVar == j$.time.chrono.s.d) ? this.c.f(this.a, lE.longValue(), this.b, a.c()) : this.c.e(lVar, this.a, lE.longValue(), this.b, a.c());
        if (strF != null) {
            sb.append(strF);
            return true;
        }
        if (this.d == null) {
            this.d = new l(this.a, 1, 19, G.NORMAL);
        }
        return this.d.o(a, sb);
    }

    @Override // j$.time.format.InterfaceC0060g
    public final int p(y yVar, CharSequence charSequence, int i) {
        j$.time.temporal.q qVar;
        long jO;
        int length;
        int length2 = charSequence.length();
        if (i < 0 || i > length2) {
            throw new IndexOutOfBoundsException();
        }
        H h = yVar.l() ? this.b : null;
        j$.time.chrono.l lVarH = yVar.h();
        C c = this.c;
        j$.time.temporal.q qVar2 = this.a;
        Iterator itH = (lVarH == null || lVarH == j$.time.chrono.s.d) ? c.h(qVar2, h, yVar.i()) : c.g(lVarH, qVar2, h, yVar.i());
        if (itH != null) {
            while (true) {
                if (itH.hasNext()) {
                    Map.Entry entry = (Map.Entry) itH.next();
                    String str = (String) entry.getKey();
                    if (yVar.s(str, 0, charSequence, i, str.length())) {
                        qVar = this.a;
                        jO = ((Long) entry.getValue()).longValue();
                        length = str.length();
                        break;
                    }
                } else {
                    if (qVar2 == j$.time.temporal.a.ERA && !yVar.l()) {
                        for (j$.time.chrono.m mVar : lVarH.D()) {
                            String string = mVar.toString();
                            if (yVar.s(string, 0, charSequence, i, string.length())) {
                                qVar = this.a;
                                jO = mVar.o();
                                length = string.length();
                            }
                        }
                    }
                    if (yVar.l()) {
                        return ~i;
                    }
                }
            }
            return yVar.o(qVar, jO, i, length + i);
        }
        if (this.d == null) {
            this.d = new l(this.a, 1, 19, G.NORMAL);
        }
        return this.d.p(yVar, charSequence, i);
    }

    public final String toString() {
        H h = H.FULL;
        j$.time.temporal.q qVar = this.a;
        H h2 = this.b;
        if (h2 == h) {
            return "Text(" + qVar + ")";
        }
        return "Text(" + qVar + "," + h2 + ")";
    }
}
