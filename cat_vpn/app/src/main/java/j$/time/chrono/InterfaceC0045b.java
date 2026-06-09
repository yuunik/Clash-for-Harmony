package j$.time.chrono;

/* JADX INFO: renamed from: j$.time.chrono.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC0045b extends j$.time.temporal.m, j$.time.temporal.n, Comparable {
    InterfaceC0045b B(j$.time.s sVar);

    default int M() {
        return P() ? 366 : 365;
    }

    default ChronoLocalDateTime N(j$.time.l lVar) {
        return C0049f.r(this, lVar);
    }

    default boolean P() {
        return i().E(h(j$.time.temporal.a.YEAR));
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: X */
    default int compareTo(InterfaceC0045b interfaceC0045b) {
        int iCompare = Long.compare(u(), interfaceC0045b.u());
        if (iCompare != 0) {
            return iCompare;
        }
        return ((AbstractC0044a) i()).compareTo(interfaceC0045b.i());
    }

    @Override // j$.time.temporal.m, j$.time.chrono.InterfaceC0052i
    default InterfaceC0045b a(long j, j$.time.temporal.b bVar) {
        return AbstractC0047d.p(i(), super.a(j, bVar));
    }

    @Override // j$.time.temporal.TemporalAccessor, j$.time.chrono.InterfaceC0052i
    default Object b(j$.time.temporal.t tVar) {
        if (tVar == j$.time.temporal.s.g() || tVar == j$.time.temporal.s.f() || tVar == j$.time.temporal.s.d() || tVar == j$.time.temporal.s.c()) {
            return null;
        }
        return tVar == j$.time.temporal.s.a() ? i() : tVar == j$.time.temporal.s.e() ? j$.time.temporal.b.DAYS : tVar.a(this);
    }

    @Override // j$.time.temporal.m
    InterfaceC0045b c(long j, j$.time.temporal.q qVar);

    @Override // j$.time.temporal.n
    default j$.time.temporal.m d(j$.time.temporal.m mVar) {
        return mVar.c(u(), j$.time.temporal.a.EPOCH_DAY);
    }

    boolean equals(Object obj);

    @Override // j$.time.temporal.m
    InterfaceC0045b f(long j, j$.time.temporal.u uVar);

    @Override // j$.time.temporal.TemporalAccessor
    default boolean g(j$.time.temporal.q qVar) {
        return qVar instanceof j$.time.temporal.a ? qVar.o() : qVar != null && qVar.Y(this);
    }

    int hashCode();

    l i();

    InterfaceC0045b l(j$.time.temporal.n nVar);

    default m t() {
        return i().Q(k(j$.time.temporal.a.ERA));
    }

    String toString();

    default long u() {
        return h(j$.time.temporal.a.EPOCH_DAY);
    }
}
