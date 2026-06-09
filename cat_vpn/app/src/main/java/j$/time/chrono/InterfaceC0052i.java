package j$.time.chrono;

import j$.time.ZoneId;
import j$.time.ZoneOffset;

/* JADX INFO: renamed from: j$.time.chrono.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC0052i extends j$.time.temporal.m, Comparable {
    ChronoLocalDateTime A();

    ZoneOffset F();

    InterfaceC0052i K(ZoneId zoneId);

    default long S() {
        return ((n().u() * 86400) + ((long) m().l0())) - ((long) F().Y());
    }

    ZoneId U();

    default InterfaceC0052i a(long j, j$.time.temporal.b bVar) {
        return k.p(i(), super.a(j, bVar));
    }

    default Object b(j$.time.temporal.t tVar) {
        return (tVar == j$.time.temporal.s.f() || tVar == j$.time.temporal.s.g()) ? U() : tVar == j$.time.temporal.s.d() ? F() : tVar == j$.time.temporal.s.c() ? m() : tVar == j$.time.temporal.s.a() ? i() : tVar == j$.time.temporal.s.e() ? j$.time.temporal.b.NANOS : tVar.a(this);
    }

    default long h(j$.time.temporal.q qVar) {
        if (!(qVar instanceof j$.time.temporal.a)) {
            return qVar.r(this);
        }
        int i = AbstractC0051h.a[((j$.time.temporal.a) qVar).ordinal()];
        return i != 1 ? i != 2 ? A().h(qVar) : F().Y() : S();
    }

    default l i() {
        return n().i();
    }

    default j$.time.temporal.w j(j$.time.temporal.q qVar) {
        return qVar instanceof j$.time.temporal.a ? (qVar == j$.time.temporal.a.INSTANT_SECONDS || qVar == j$.time.temporal.a.OFFSET_SECONDS) ? qVar.C() : A().j(qVar) : qVar.L(this);
    }

    default int k(j$.time.temporal.q qVar) {
        if (!(qVar instanceof j$.time.temporal.a)) {
            return super.k(qVar);
        }
        int i = AbstractC0051h.a[((j$.time.temporal.a) qVar).ordinal()];
        if (i != 1) {
            return i != 2 ? A().k(qVar) : F().Y();
        }
        throw new j$.time.temporal.v("Invalid field 'InstantSeconds' for get() method, use getLong() instead");
    }

    @Override // 
    default InterfaceC0052i l(j$.time.temporal.n nVar) {
        return k.p(i(), nVar.d(this));
    }

    default j$.time.l m() {
        return A().m();
    }

    default InterfaceC0045b n() {
        return A().n();
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    default int compareTo(InterfaceC0052i interfaceC0052i) {
        int iCompare = Long.compare(S(), interfaceC0052i.S());
        if (iCompare != 0) {
            return iCompare;
        }
        int iR = m().R() - interfaceC0052i.m().R();
        if (iR != 0) {
            return iR;
        }
        int iCompareTo = A().compareTo(interfaceC0052i.A());
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        int iCompareTo2 = U().getId().compareTo(interfaceC0052i.U().getId());
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        return ((AbstractC0044a) i()).compareTo(interfaceC0052i.i());
    }
}
