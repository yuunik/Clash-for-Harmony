package j$.time.chrono;

import j$.time.ZoneId;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: renamed from: j$.time.chrono.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C0049f implements ChronoLocalDateTime, j$.time.temporal.m, j$.time.temporal.n, Serializable {
    private static final long serialVersionUID = 4556003607393004514L;
    private final transient InterfaceC0045b a;
    private final transient j$.time.l b;

    private C0049f(InterfaceC0045b interfaceC0045b, j$.time.l lVar) {
        Objects.requireNonNull(interfaceC0045b, "date");
        Objects.requireNonNull(lVar, "time");
        this.a = interfaceC0045b;
        this.b = lVar;
    }

    private C0049f L(InterfaceC0045b interfaceC0045b, long j, long j2, long j3, long j4) {
        j$.time.l lVarC0;
        InterfaceC0045b interfaceC0045bF = interfaceC0045b;
        if ((j | j2 | j3 | j4) == 0) {
            lVarC0 = this.b;
        } else {
            long j5 = j / 24;
            long j6 = ((j % 24) * 3600000000000L) + ((j2 % 1440) * 60000000000L) + ((j3 % 86400) * 1000000000) + (j4 % 86400000000000L);
            long jK0 = this.b.k0();
            long j7 = j6 + jK0;
            long jFloorDiv = Math.floorDiv(j7, 86400000000000L) + j5 + (j2 / 1440) + (j3 / 86400) + (j4 / 86400000000000L);
            long jFloorMod = Math.floorMod(j7, 86400000000000L);
            lVarC0 = jFloorMod == jK0 ? this.b : j$.time.l.c0(jFloorMod);
            interfaceC0045bF = interfaceC0045bF.f(jFloorDiv, (j$.time.temporal.u) j$.time.temporal.b.DAYS);
        }
        return a0(interfaceC0045bF, lVarC0);
    }

    private C0049f a0(j$.time.temporal.m mVar, j$.time.l lVar) {
        InterfaceC0045b interfaceC0045b = this.a;
        return (interfaceC0045b == mVar && this.b == lVar) ? this : new C0049f(AbstractC0047d.p(interfaceC0045b.i(), mVar), lVar);
    }

    static C0049f p(l lVar, j$.time.temporal.m mVar) {
        C0049f c0049f = (C0049f) mVar;
        AbstractC0044a abstractC0044a = (AbstractC0044a) lVar;
        if (abstractC0044a.equals(c0049f.i())) {
            return c0049f;
        }
        throw new ClassCastException("Chronology mismatch, required: " + abstractC0044a.getId() + ", actual: " + c0049f.i().getId());
    }

    static C0049f r(InterfaceC0045b interfaceC0045b, j$.time.l lVar) {
        return new C0049f(interfaceC0045b, lVar);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new E((byte) 2, this);
    }

    @Override // j$.time.chrono.ChronoLocalDateTime, j$.time.temporal.m
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public final C0049f f(long j, j$.time.temporal.u uVar) {
        if (!(uVar instanceof j$.time.temporal.b)) {
            return p(this.a.i(), uVar.p(this, j));
        }
        switch (AbstractC0048e.a[((j$.time.temporal.b) uVar).ordinal()]) {
            case 1:
                return L(this.a, 0L, 0L, 0L, j);
            case 2:
                C0049f c0049fA0 = a0(this.a.f(j / 86400000000L, (j$.time.temporal.u) j$.time.temporal.b.DAYS), this.b);
                return c0049fA0.L(c0049fA0.a, 0L, 0L, 0L, (j % 86400000000L) * 1000);
            case 3:
                C0049f c0049fA02 = a0(this.a.f(j / 86400000, (j$.time.temporal.u) j$.time.temporal.b.DAYS), this.b);
                return c0049fA02.L(c0049fA02.a, 0L, 0L, 0L, (j % 86400000) * 1000000);
            case 4:
                return J(j);
            case 5:
                return L(this.a, 0L, j, 0L, 0L);
            case 6:
                return L(this.a, j, 0L, 0L, 0L);
            case 7:
                C0049f c0049fA03 = a0(this.a.f(j / 256, (j$.time.temporal.u) j$.time.temporal.b.DAYS), this.b);
                return c0049fA03.L(c0049fA03.a, (j % 256) * 12, 0L, 0L, 0L);
            default:
                return a0(this.a.f(j, uVar), this.b);
        }
    }

    @Override // j$.time.chrono.ChronoLocalDateTime
    public final InterfaceC0052i I(ZoneId zoneId) {
        return k.r(zoneId, null, this);
    }

    final C0049f J(long j) {
        return L(this.a, 0L, 0L, j, 0L);
    }

    @Override // j$.time.chrono.ChronoLocalDateTime, j$.time.temporal.m
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public final C0049f c(long j, j$.time.temporal.q qVar) {
        return qVar instanceof j$.time.temporal.a ? ((j$.time.temporal.a) qVar).J() ? a0(this.a, this.b.c(j, qVar)) : a0(this.a.c(j, qVar), this.b) : p(this.a.i(), qVar.p(this, j));
    }

    @Override // j$.time.chrono.ChronoLocalDateTime, j$.time.temporal.m, j$.time.chrono.InterfaceC0052i
    /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
    public final C0049f l(j$.time.h hVar) {
        return a0(hVar, this.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ChronoLocalDateTime) && compareTo((ChronoLocalDateTime) obj) == 0;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean g(j$.time.temporal.q qVar) {
        if (!(qVar instanceof j$.time.temporal.a)) {
            return qVar != null && qVar.Y(this);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
        return aVar.o() || aVar.J();
    }

    @Override // j$.time.temporal.TemporalAccessor, j$.time.chrono.InterfaceC0052i
    public final long h(j$.time.temporal.q qVar) {
        return qVar instanceof j$.time.temporal.a ? ((j$.time.temporal.a) qVar).J() ? this.b.h(qVar) : this.a.h(qVar) : qVar.r(this);
    }

    public final int hashCode() {
        return this.a.hashCode() ^ this.b.hashCode();
    }

    @Override // j$.time.temporal.TemporalAccessor, j$.time.chrono.InterfaceC0052i
    public final j$.time.temporal.w j(j$.time.temporal.q qVar) {
        return qVar instanceof j$.time.temporal.a ? ((j$.time.temporal.a) qVar).J() ? this.b.j(qVar) : this.a.j(qVar) : qVar.L(this);
    }

    @Override // j$.time.temporal.TemporalAccessor, j$.time.chrono.InterfaceC0052i
    public final int k(j$.time.temporal.q qVar) {
        return qVar instanceof j$.time.temporal.a ? ((j$.time.temporal.a) qVar).J() ? this.b.k(qVar) : this.a.k(qVar) : j(qVar).a(h(qVar), qVar);
    }

    @Override // j$.time.chrono.ChronoLocalDateTime
    public final j$.time.l m() {
        return this.b;
    }

    @Override // j$.time.chrono.ChronoLocalDateTime
    public final InterfaceC0045b n() {
        return this.a;
    }

    public final String toString() {
        return this.a.toString() + "T" + this.b.toString();
    }

    final void writeExternal(ObjectOutput objectOutput) throws IOException {
        objectOutput.writeObject(this.a);
        objectOutput.writeObject(this.b);
    }
}
