package j$.time.format;

import j$.time.ZoneId;
import j$.time.temporal.TemporalAccessor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
final class y {
    private DateTimeFormatter a;
    private boolean b = true;
    private boolean c = true;
    private final ArrayList d;
    private ArrayList e;

    y(DateTimeFormatter dateTimeFormatter) {
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.e = null;
        this.a = dateTimeFormatter;
        arrayList.add(new E());
    }

    static boolean c(char c, char c2) {
        return c == c2 || Character.toUpperCase(c) == Character.toUpperCase(c2) || Character.toLowerCase(c) == Character.toLowerCase(c2);
    }

    private E e() {
        return (E) this.d.get(r0.size() - 1);
    }

    final void a(q qVar) {
        if (this.e == null) {
            this.e = new ArrayList();
        }
        this.e.add(qVar);
    }

    final boolean b(char c, char c2) {
        return this.b ? c == c2 : c(c, c2);
    }

    final y d() {
        y yVar = new y(this.a);
        yVar.b = this.b;
        yVar.c = this.c;
        return yVar;
    }

    final void f(boolean z) {
        this.d.remove(z ? r0.size() - 2 : r0.size() - 1);
    }

    final D g() {
        return this.a.b();
    }

    final j$.time.chrono.l h() {
        j$.time.chrono.l lVar = e().c;
        if (lVar != null) {
            return lVar;
        }
        j$.time.chrono.l lVarA = this.a.a();
        return lVarA == null ? j$.time.chrono.s.d : lVarA;
    }

    final Locale i() {
        return this.a.c();
    }

    final Long j(j$.time.temporal.a aVar) {
        return (Long) ((HashMap) e().a).get(aVar);
    }

    final boolean k() {
        return this.b;
    }

    final boolean l() {
        return this.c;
    }

    final void m(boolean z) {
        this.b = z;
    }

    final void n(ZoneId zoneId) {
        Objects.requireNonNull(zoneId, "zone");
        e().b = zoneId;
    }

    final int o(j$.time.temporal.q qVar, long j, int i, int i2) {
        Objects.requireNonNull(qVar, "field");
        Long l = (Long) ((HashMap) e().a).put(qVar, Long.valueOf(j));
        return (l == null || l.longValue() == j) ? i2 : ~i;
    }

    final void p() {
        e().getClass();
    }

    final void q(boolean z) {
        this.c = z;
    }

    final void r() {
        ArrayList arrayList = this.d;
        E e = e();
        e.getClass();
        E e2 = new E();
        ((HashMap) e2.a).putAll(e.a);
        e2.b = e.b;
        e2.c = e.c;
        arrayList.add(e2);
    }

    final boolean s(CharSequence charSequence, int i, CharSequence charSequence2, int i2, int i3) {
        if (i + i3 > charSequence.length() || i2 + i3 > charSequence2.length()) {
            return false;
        }
        if (this.b) {
            for (int i4 = 0; i4 < i3; i4++) {
                if (charSequence.charAt(i + i4) != charSequence2.charAt(i2 + i4)) {
                    return false;
                }
            }
            return true;
        }
        for (int i5 = 0; i5 < i3; i5++) {
            char cCharAt = charSequence.charAt(i + i5);
            char cCharAt2 = charSequence2.charAt(i2 + i5);
            if (cCharAt != cCharAt2 && Character.toUpperCase(cCharAt) != Character.toUpperCase(cCharAt2) && Character.toLowerCase(cCharAt) != Character.toLowerCase(cCharAt2)) {
                return false;
            }
        }
        return true;
    }

    final TemporalAccessor t(F f, Set set) {
        E e = e();
        e.c = h();
        ZoneId zoneIdD = e.b;
        if (zoneIdD == null) {
            zoneIdD = this.a.d();
        }
        e.b = zoneIdD;
        e.q(f, set);
        return e;
    }

    public final String toString() {
        return e().toString();
    }
}
