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
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class A extends AbstractC0044a implements Serializable {
    public static final A d = new A();
    private static final long serialVersionUID = 1039765215346859963L;

    private A() {
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override // j$.time.chrono.l
    public final List D() {
        return j$.time.d.b(D.values());
    }

    @Override // j$.time.chrono.l
    public final boolean E(long j) {
        return s.d.E(j + 1911);
    }

    @Override // j$.time.chrono.l
    public final InterfaceC0045b H(int i, int i2, int i3) {
        return new C(j$.time.h.f0(i + 1911, i2, i3));
    }

    @Override // j$.time.chrono.l
    public final InterfaceC0045b O() {
        TemporalAccessor temporalAccessorE0 = j$.time.h.e0(Clock.c());
        return temporalAccessorE0 instanceof C ? (C) temporalAccessorE0 : new C(j$.time.h.C(temporalAccessorE0));
    }

    @Override // j$.time.chrono.l
    public final m Q(int i) {
        if (i == 0) {
            return D.BEFORE_ROC;
        }
        if (i == 1) {
            return D.ROC;
        }
        throw new DateTimeException("Invalid era: " + i);
    }

    @Override // j$.time.chrono.AbstractC0044a, j$.time.chrono.l
    public final InterfaceC0045b T(Map map, j$.time.format.F f) {
        return (C) super.T(map, f);
    }

    @Override // j$.time.chrono.l
    public final String V() {
        return "roc";
    }

    @Override // j$.time.chrono.l
    public final j$.time.temporal.w W(j$.time.temporal.a aVar) {
        int i = z.a[aVar.ordinal()];
        if (i == 1) {
            j$.time.temporal.w wVarC = j$.time.temporal.a.PROLEPTIC_MONTH.C();
            return j$.time.temporal.w.j(wVarC.e() - 22932, wVarC.d() - 22932);
        }
        if (i == 2) {
            j$.time.temporal.w wVarC2 = j$.time.temporal.a.YEAR.C();
            return j$.time.temporal.w.l(wVarC2.d() - 1911, (-wVarC2.e()) + 1 + 1911);
        }
        if (i != 3) {
            return aVar.C();
        }
        j$.time.temporal.w wVarC3 = j$.time.temporal.a.YEAR.C();
        return j$.time.temporal.w.j(wVarC3.e() - 1911, wVarC3.d() - 1911);
    }

    @Override // j$.time.chrono.l
    public final String getId() {
        return "Minguo";
    }

    @Override // j$.time.chrono.l
    public final InterfaceC0045b q(long j) {
        return new C(j$.time.h.h0(j));
    }

    @Override // j$.time.chrono.l
    public final InterfaceC0045b s(TemporalAccessor temporalAccessor) {
        return temporalAccessor instanceof C ? (C) temporalAccessor : new C(j$.time.h.C(temporalAccessor));
    }

    @Override // j$.time.chrono.l
    public final int v(m mVar, int i) {
        if (mVar instanceof D) {
            return mVar == D.ROC ? i : 1 - i;
        }
        throw new ClassCastException("Era must be MinguoEra");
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
        return new C(j$.time.h.i0(i + 1911, i2));
    }
}
