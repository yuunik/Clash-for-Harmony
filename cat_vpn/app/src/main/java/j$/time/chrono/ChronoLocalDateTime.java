package j$.time.chrono;

import j$.time.ZoneId;
import j$.time.ZoneOffset;
import j$.time.chrono.InterfaceC0045b;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public interface ChronoLocalDateTime<D extends InterfaceC0045b> extends j$.time.temporal.m, j$.time.temporal.n, Comparable<ChronoLocalDateTime<?>> {
    InterfaceC0052i I(ZoneId zoneId);

    default long Z(ZoneOffset zoneOffset) {
        Objects.requireNonNull(zoneOffset, "offset");
        return ((n().u() * 86400) + ((long) m().l0())) - ((long) zoneOffset.Y());
    }

    @Override // j$.time.temporal.m, j$.time.chrono.InterfaceC0052i
    default ChronoLocalDateTime a(long j, j$.time.temporal.b bVar) {
        return C0049f.p(i(), super.a(j, bVar));
    }

    @Override // j$.time.temporal.TemporalAccessor, j$.time.chrono.InterfaceC0052i
    default Object b(j$.time.temporal.t tVar) {
        if (tVar == j$.time.temporal.s.g() || tVar == j$.time.temporal.s.f() || tVar == j$.time.temporal.s.d()) {
            return null;
        }
        return tVar == j$.time.temporal.s.c() ? m() : tVar == j$.time.temporal.s.a() ? i() : tVar == j$.time.temporal.s.e() ? j$.time.temporal.b.NANOS : tVar.a(this);
    }

    @Override // j$.time.temporal.m
    ChronoLocalDateTime c(long j, j$.time.temporal.q qVar);

    /* JADX WARN: Can't rename method to resolve collision */
    default int compareTo(ChronoLocalDateTime chronoLocalDateTime) {
        int iCompareTo = n().compareTo(chronoLocalDateTime.n());
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        int iCompareTo2 = m().compareTo(chronoLocalDateTime.m());
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        return ((AbstractC0044a) i()).compareTo(chronoLocalDateTime.i());
    }

    @Override // java.lang.Comparable
    /* bridge */ /* synthetic */ default int compareTo(ChronoLocalDateTime<?> chronoLocalDateTime) {
        return compareTo((ChronoLocalDateTime) chronoLocalDateTime);
    }

    @Override // j$.time.temporal.n
    default j$.time.temporal.m d(j$.time.temporal.m mVar) {
        return mVar.c(n().u(), j$.time.temporal.a.EPOCH_DAY).c(m().k0(), j$.time.temporal.a.NANO_OF_DAY);
    }

    @Override // j$.time.temporal.m, j$.time.chrono.InterfaceC0052i
    /* JADX INFO: renamed from: e */
    default ChronoLocalDateTime l(j$.time.h hVar) {
        return C0049f.p(i(), hVar.d(this));
    }

    @Override // j$.time.temporal.m
    ChronoLocalDateTime f(long j, j$.time.temporal.u uVar);

    default l i() {
        return n().i();
    }

    j$.time.l m();

    InterfaceC0045b n();
}
