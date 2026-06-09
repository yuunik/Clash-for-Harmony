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
public final class s extends AbstractC0044a implements Serializable {
    public static final s d = new s();
    private static final long serialVersionUID = -1440403870442975015L;

    private s() {
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override // j$.time.chrono.l
    public final List D() {
        return j$.time.d.b(t.values());
    }

    @Override // j$.time.chrono.l
    public final boolean E(long j) {
        return (3 & j) == 0 && (j % 100 != 0 || j % 400 == 0);
    }

    @Override // j$.time.chrono.l
    public final InterfaceC0045b H(int i, int i2, int i3) {
        return j$.time.h.f0(i, i2, i3);
    }

    @Override // j$.time.chrono.AbstractC0044a
    final void L(Map map, j$.time.format.F f) {
        j$.time.temporal.a aVar = j$.time.temporal.a.PROLEPTIC_MONTH;
        HashMap map2 = (HashMap) map;
        Long l = (Long) map2.remove(aVar);
        if (l != null) {
            if (f != j$.time.format.F.LENIENT) {
                aVar.b0(l.longValue());
            }
            AbstractC0044a.o(map2, j$.time.temporal.a.MONTH_OF_YEAR, j$.time.d.a(l.longValue(), 12) + 1);
            AbstractC0044a.o(map2, j$.time.temporal.a.YEAR, Math.floorDiv(l.longValue(), 12));
        }
    }

    @Override // j$.time.chrono.l
    public final InterfaceC0045b O() {
        return j$.time.h.C(j$.time.h.e0(Clock.c()));
    }

    @Override // j$.time.chrono.l
    public final m Q(int i) {
        if (i == 0) {
            return t.BCE;
        }
        if (i == 1) {
            return t.CE;
        }
        throw new DateTimeException("Invalid era: " + i);
    }

    @Override // j$.time.chrono.AbstractC0044a
    final InterfaceC0045b R(Map map, j$.time.format.F f) {
        int iR;
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR;
        int iA0 = aVar.a0(((Long) map.remove(aVar)).longValue());
        boolean z = true;
        if (f == j$.time.format.F.LENIENT) {
            return j$.time.h.f0(iA0, 1, 1).l0(Math.subtractExact(((Long) map.remove(j$.time.temporal.a.MONTH_OF_YEAR)).longValue(), 1L)).k0(Math.subtractExact(((Long) map.remove(j$.time.temporal.a.DAY_OF_MONTH)).longValue(), 1L));
        }
        j$.time.temporal.a aVar2 = j$.time.temporal.a.MONTH_OF_YEAR;
        int iA02 = aVar2.a0(((Long) map.remove(aVar2)).longValue());
        j$.time.temporal.a aVar3 = j$.time.temporal.a.DAY_OF_MONTH;
        int iA03 = aVar3.a0(((Long) map.remove(aVar3)).longValue());
        if (f == j$.time.format.F.SMART) {
            if (iA02 == 4 || iA02 == 6 || iA02 == 9 || iA02 == 11) {
                iR = 30;
            } else if (iA02 == 2) {
                j$.time.n nVar = j$.time.n.FEBRUARY;
                long j = iA0;
                int i = j$.time.v.b;
                if ((3 & j) != 0 || (j % 100 == 0 && j % 400 != 0)) {
                    z = false;
                }
                iR = nVar.r(z);
            }
            iA03 = Math.min(iA03, iR);
        }
        return j$.time.h.f0(iA0, iA02, iA03);
    }

    @Override // j$.time.chrono.AbstractC0044a, j$.time.chrono.l
    public final InterfaceC0045b T(Map map, j$.time.format.F f) {
        return (j$.time.h) super.T(map, f);
    }

    @Override // j$.time.chrono.l
    public final String V() {
        return "iso8601";
    }

    @Override // j$.time.chrono.l
    public final j$.time.temporal.w W(j$.time.temporal.a aVar) {
        return aVar.C();
    }

    @Override // j$.time.chrono.AbstractC0044a
    final InterfaceC0045b Y(Map map, j$.time.format.F f) {
        j$.time.temporal.a aVar;
        long jSubtractExact;
        long jLongValue;
        j$.time.temporal.a aVar2 = j$.time.temporal.a.YEAR_OF_ERA;
        HashMap map2 = (HashMap) map;
        Long l = (Long) map2.remove(aVar2);
        if (l == null) {
            j$.time.temporal.a aVar3 = j$.time.temporal.a.ERA;
            if (!map2.containsKey(aVar3)) {
                return null;
            }
            aVar3.b0(((Long) map2.get(aVar3)).longValue());
            return null;
        }
        if (f != j$.time.format.F.LENIENT) {
            aVar2.b0(l.longValue());
        }
        Long l2 = (Long) map2.remove(j$.time.temporal.a.ERA);
        if (l2 != null) {
            if (l2.longValue() == 1) {
                aVar = j$.time.temporal.a.YEAR;
                jSubtractExact = l.longValue();
            } else {
                if (l2.longValue() != 0) {
                    throw new DateTimeException("Invalid value for era: " + l2);
                }
                aVar = j$.time.temporal.a.YEAR;
                jSubtractExact = Math.subtractExact(1L, l.longValue());
            }
            AbstractC0044a.o(map2, aVar, jSubtractExact);
            return null;
        }
        j$.time.temporal.a aVar4 = j$.time.temporal.a.YEAR;
        Long l3 = (Long) map2.get(aVar4);
        if (f == j$.time.format.F.STRICT) {
            if (l3 == null) {
                map2.put(aVar2, l);
                return null;
            }
            long jLongValue2 = l3.longValue();
            jLongValue = l.longValue();
            if (jLongValue2 <= 0) {
                jLongValue = Math.subtractExact(1L, jLongValue);
            }
        } else if (l3 == null || l3.longValue() > 0) {
            jLongValue = l.longValue();
        } else {
            jLongValue = l.longValue();
            jLongValue = Math.subtractExact(1L, jLongValue);
        }
        AbstractC0044a.o(map2, aVar4, jLongValue);
        return null;
    }

    @Override // j$.time.chrono.l
    public final String getId() {
        return "ISO";
    }

    @Override // j$.time.chrono.l
    public final InterfaceC0045b q(long j) {
        return j$.time.h.h0(j);
    }

    @Override // j$.time.chrono.l
    public final InterfaceC0045b s(TemporalAccessor temporalAccessor) {
        return j$.time.h.C(temporalAccessor);
    }

    @Override // j$.time.chrono.l
    public final int v(m mVar, int i) {
        if (mVar instanceof t) {
            return mVar == t.CE ? i : 1 - i;
        }
        throw new ClassCastException("Era must be IsoEra");
    }

    @Override // j$.time.chrono.l
    public final ChronoLocalDateTime w(LocalDateTime localDateTime) {
        return LocalDateTime.r(localDateTime);
    }

    Object writeReplace() {
        return new E((byte) 1, this);
    }

    @Override // j$.time.chrono.l
    public final InterfaceC0052i x(Instant instant, ZoneId zoneId) {
        return j$.time.A.r(instant, zoneId);
    }

    @Override // j$.time.chrono.l
    public final InterfaceC0045b z(int i, int i2) {
        return j$.time.h.i0(i, i2);
    }
}
