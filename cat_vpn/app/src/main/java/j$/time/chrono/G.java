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
public final class G extends AbstractC0044a implements Serializable {
    public static final G d = new G();
    private static final long serialVersionUID = 2775954514031616474L;

    static {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        map.put("en", new String[]{"BB", "BE"});
        map.put("th", new String[]{"BB", "BE"});
        map2.put("en", new String[]{"B.B.", "B.E."});
        map2.put("th", new String[]{"พ.ศ.", "ปีก่อนคริสต์กาลที่"});
        map3.put("en", new String[]{"Before Buddhist", "Budhhist Era"});
        map3.put("th", new String[]{"พุทธศักราช", "ปีก่อนคริสต์กาลที่"});
    }

    private G() {
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override // j$.time.chrono.l
    public final List D() {
        return j$.time.d.b(J.values());
    }

    @Override // j$.time.chrono.l
    public final boolean E(long j) {
        return s.d.E(j - 543);
    }

    @Override // j$.time.chrono.l
    public final InterfaceC0045b H(int i, int i2, int i3) {
        return new I(j$.time.h.f0(i - 543, i2, i3));
    }

    @Override // j$.time.chrono.l
    public final InterfaceC0045b O() {
        TemporalAccessor temporalAccessorE0 = j$.time.h.e0(Clock.c());
        return temporalAccessorE0 instanceof I ? (I) temporalAccessorE0 : new I(j$.time.h.C(temporalAccessorE0));
    }

    @Override // j$.time.chrono.l
    public final m Q(int i) {
        if (i == 0) {
            return J.BEFORE_BE;
        }
        if (i == 1) {
            return J.BE;
        }
        throw new DateTimeException("Invalid era: " + i);
    }

    @Override // j$.time.chrono.AbstractC0044a, j$.time.chrono.l
    public final InterfaceC0045b T(Map map, j$.time.format.F f) {
        return (I) super.T(map, f);
    }

    @Override // j$.time.chrono.l
    public final String V() {
        return "buddhist";
    }

    @Override // j$.time.chrono.l
    public final j$.time.temporal.w W(j$.time.temporal.a aVar) {
        int i = F.a[aVar.ordinal()];
        if (i == 1) {
            j$.time.temporal.w wVarC = j$.time.temporal.a.PROLEPTIC_MONTH.C();
            return j$.time.temporal.w.j(wVarC.e() + 6516, wVarC.d() + 6516);
        }
        if (i == 2) {
            j$.time.temporal.w wVarC2 = j$.time.temporal.a.YEAR.C();
            return j$.time.temporal.w.l((-(wVarC2.e() + 543)) + 1, wVarC2.d() + 543);
        }
        if (i != 3) {
            return aVar.C();
        }
        j$.time.temporal.w wVarC3 = j$.time.temporal.a.YEAR.C();
        return j$.time.temporal.w.j(wVarC3.e() + 543, wVarC3.d() + 543);
    }

    @Override // j$.time.chrono.l
    public final String getId() {
        return "ThaiBuddhist";
    }

    @Override // j$.time.chrono.l
    public final InterfaceC0045b q(long j) {
        return new I(j$.time.h.h0(j));
    }

    @Override // j$.time.chrono.l
    public final InterfaceC0045b s(TemporalAccessor temporalAccessor) {
        return temporalAccessor instanceof I ? (I) temporalAccessor : new I(j$.time.h.C(temporalAccessor));
    }

    @Override // j$.time.chrono.l
    public final int v(m mVar, int i) {
        if (mVar instanceof J) {
            return mVar == J.BE ? i : 1 - i;
        }
        throw new ClassCastException("Era must be BuddhistEra");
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
        return new I(j$.time.h.i0(i - 543, i2));
    }
}
