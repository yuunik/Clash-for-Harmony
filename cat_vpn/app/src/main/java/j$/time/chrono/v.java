package j$.time.chrono;

import j$.time.Clock;
import j$.time.DateTimeException;
import j$.time.Instant;
import j$.time.LocalDateTime;
import j$.time.ZoneId;
import j$.time.temporal.TemporalAccessor;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class v extends AbstractC0044a implements Serializable {
    public static final v d = new v();
    private static final long serialVersionUID = 459996390165777884L;

    private v() {
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override // j$.time.chrono.l
    public final List D() {
        return j$.time.d.b(y.z());
    }

    @Override // j$.time.chrono.l
    public final boolean E(long j) {
        return s.d.E(j);
    }

    @Override // j$.time.chrono.l
    public final InterfaceC0045b H(int i, int i2, int i3) {
        return new x(j$.time.h.f0(i, i2, i3));
    }

    @Override // j$.time.chrono.l
    public final InterfaceC0045b O() {
        TemporalAccessor temporalAccessorE0 = j$.time.h.e0(Clock.c());
        return temporalAccessorE0 instanceof x ? (x) temporalAccessorE0 : new x(j$.time.h.C(temporalAccessorE0));
    }

    @Override // j$.time.chrono.l
    public final m Q(int i) {
        return y.v(i);
    }

    @Override // j$.time.chrono.AbstractC0044a, j$.time.chrono.l
    public final InterfaceC0045b T(Map map, j$.time.format.F f) {
        return (x) super.T(map, f);
    }

    @Override // j$.time.chrono.l
    public final String V() {
        return "japanese";
    }

    @Override // j$.time.chrono.l
    public final j$.time.temporal.w W(j$.time.temporal.a aVar) {
        switch (u.a[aVar.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
                throw new j$.time.temporal.v("Unsupported field: " + aVar);
            case 5:
                return j$.time.temporal.w.l(y.x(), 999999999 - y.q().r().a0());
            case 6:
                return j$.time.temporal.w.l(y.w(), j$.time.temporal.a.DAY_OF_YEAR.C().d());
            case 7:
                return j$.time.temporal.w.j(x.d.a0(), 999999999L);
            case 8:
                return j$.time.temporal.w.j(y.d.o(), y.q().o());
            default:
                return aVar.C();
        }
    }

    @Override // j$.time.chrono.AbstractC0044a
    final InterfaceC0045b Y(Map map, j$.time.format.F f) {
        x xVarB0;
        j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
        HashMap map2 = (HashMap) map;
        Long l = (Long) map2.get(aVar);
        y yVarV = l != null ? y.v(W(aVar).a(l.longValue(), aVar)) : null;
        j$.time.temporal.a aVar2 = j$.time.temporal.a.YEAR_OF_ERA;
        Long l2 = (Long) map2.get(aVar2);
        int iA = l2 != null ? W(aVar2).a(l2.longValue(), aVar2) : 0;
        if (yVarV == null && l2 != null && !map2.containsKey(j$.time.temporal.a.YEAR) && f != j$.time.format.F.STRICT) {
            yVarV = y.z()[y.z().length - 1];
        }
        if (l2 != null && yVarV != null) {
            j$.time.temporal.a aVar3 = j$.time.temporal.a.MONTH_OF_YEAR;
            if (map2.containsKey(aVar3)) {
                j$.time.temporal.a aVar4 = j$.time.temporal.a.DAY_OF_MONTH;
                if (map2.containsKey(aVar4)) {
                    map2.remove(aVar);
                    map2.remove(aVar2);
                    if (f == j$.time.format.F.LENIENT) {
                        return new x(j$.time.h.f0((yVarV.r().a0() + iA) - 1, 1, 1)).f(Math.subtractExact(((Long) map2.remove(aVar3)).longValue(), 1L), j$.time.temporal.b.MONTHS).f(Math.subtractExact(((Long) map2.remove(aVar4)).longValue(), 1L), j$.time.temporal.b.DAYS);
                    }
                    int iA2 = W(aVar3).a(((Long) map2.remove(aVar3)).longValue(), aVar3);
                    int iA3 = W(aVar4).a(((Long) map2.remove(aVar4)).longValue(), aVar4);
                    if (f != j$.time.format.F.SMART) {
                        j$.time.h hVar = x.d;
                        j$.time.h hVarF0 = j$.time.h.f0((yVarV.r().a0() + iA) - 1, iA2, iA3);
                        if (hVarF0.b0(yVarV.r()) || yVarV != y.p(hVarF0)) {
                            throw new DateTimeException("year, month, and day not valid for Era");
                        }
                        return new x(yVarV, iA, hVarF0);
                    }
                    if (iA < 1) {
                        throw new DateTimeException("Invalid YearOfEra: " + iA);
                    }
                    int iA0 = (yVarV.r().a0() + iA) - 1;
                    try {
                        xVarB0 = new x(j$.time.h.f0(iA0, iA2, iA3));
                    } catch (DateTimeException unused) {
                        xVarB0 = new x(j$.time.h.f0(iA0, iA2, 1)).l(new j$.time.temporal.p());
                    }
                    if (xVarB0.L() == yVarV || xVarB0.k(j$.time.temporal.a.YEAR_OF_ERA) <= 1 || iA <= 1) {
                        return xVarB0;
                    }
                    throw new DateTimeException("Invalid YearOfEra for Era: " + yVarV + " " + iA);
                }
            }
            j$.time.temporal.a aVar5 = j$.time.temporal.a.DAY_OF_YEAR;
            if (map2.containsKey(aVar5)) {
                map2.remove(aVar);
                map2.remove(aVar2);
                if (f == j$.time.format.F.LENIENT) {
                    return new x(j$.time.h.i0((yVarV.r().a0() + iA) - 1, 1)).f(Math.subtractExact(((Long) map2.remove(aVar5)).longValue(), 1L), j$.time.temporal.b.DAYS);
                }
                int iA4 = W(aVar5).a(((Long) map2.remove(aVar5)).longValue(), aVar5);
                j$.time.h hVar2 = x.d;
                int iA02 = yVarV.r().a0();
                j$.time.h hVarI0 = iA == 1 ? j$.time.h.i0(iA02, (yVarV.r().R() + iA4) - 1) : j$.time.h.i0((iA02 + iA) - 1, iA4);
                if (hVarI0.b0(yVarV.r()) || yVarV != y.p(hVarI0)) {
                    throw new DateTimeException("Invalid parameters");
                }
                return new x(yVarV, iA, hVarI0);
            }
        }
        return null;
    }

    @Override // j$.time.chrono.l
    public final String getId() {
        return "Japanese";
    }

    @Override // j$.time.chrono.l
    public final InterfaceC0045b q(long j) {
        return new x(j$.time.h.h0(j));
    }

    @Override // j$.time.chrono.l
    public final InterfaceC0045b s(TemporalAccessor temporalAccessor) {
        return temporalAccessor instanceof x ? (x) temporalAccessor : new x(j$.time.h.C(temporalAccessor));
    }

    @Override // j$.time.chrono.l
    public final int v(m mVar, int i) {
        if (!(mVar instanceof y)) {
            throw new ClassCastException("Era must be JapaneseEra");
        }
        y yVar = (y) mVar;
        int iA0 = (yVar.r().a0() + i) - 1;
        if (i == 1) {
            return iA0;
        }
        if (iA0 < -999999999 || iA0 > 999999999 || iA0 < yVar.r().a0() || mVar != y.p(j$.time.h.f0(iA0, 1, 1))) {
            throw new DateTimeException("Invalid yearOfEra value");
        }
        return iA0;
    }

    @Override // j$.time.chrono.l
    public final ChronoLocalDateTime w(LocalDateTime localDateTime) {
        return super.w(localDateTime);
    }

    Object writeReplace() {
        return new E((byte) 1, this);
    }

    @Override // j$.time.chrono.l
    public final InterfaceC0052i x(Instant instant, ZoneId zoneId) {
        return k.C(this, instant, zoneId);
    }

    @Override // j$.time.chrono.l
    public final InterfaceC0045b z(int i, int i2) {
        return new x(j$.time.h.i0(i, i2));
    }
}
