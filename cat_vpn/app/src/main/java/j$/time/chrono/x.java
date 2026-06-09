package j$.time.chrono;

import j$.time.DateTimeException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class x extends AbstractC0047d {
    static final j$.time.h d = j$.time.h.f0(1873, 1, 1);
    private static final long serialVersionUID = -305327627230580483L;
    private final transient j$.time.h a;
    private transient y b;
    private transient int c;

    x(y yVar, int i, j$.time.h hVar) {
        if (hVar.b0(d)) {
            throw new DateTimeException("JapaneseDate before Meiji 6 is not supported");
        }
        this.b = yVar;
        this.c = i;
        this.a = hVar;
    }

    x(j$.time.h hVar) {
        if (hVar.b0(d)) {
            throw new DateTimeException("JapaneseDate before Meiji 6 is not supported");
        }
        this.b = y.p(hVar);
        this.c = (hVar.a0() - this.b.r().a0()) + 1;
        this.a = hVar;
    }

    private x a0(j$.time.h hVar) {
        return hVar.equals(this.a) ? this : new x(hVar);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new E((byte) 4, this);
    }

    @Override // j$.time.chrono.AbstractC0047d, j$.time.chrono.InterfaceC0045b
    public final InterfaceC0045b B(j$.time.s sVar) {
        return (x) super.B(sVar);
    }

    @Override // j$.time.chrono.AbstractC0047d
    final InterfaceC0045b C(long j) {
        return a0(this.a.l0(j));
    }

    @Override // j$.time.chrono.AbstractC0047d
    final InterfaceC0045b J(long j) {
        return a0(this.a.n0(j));
    }

    public final y L() {
        return this.b;
    }

    @Override // j$.time.chrono.InterfaceC0045b
    public final int M() {
        y yVarS = this.b.s();
        int iM = (yVarS == null || yVarS.r().a0() != this.a.a0()) ? this.a.M() : yVarS.r().R() - 1;
        return this.c == 1 ? iM - (this.b.r().R() - 1) : iM;
    }

    @Override // j$.time.chrono.InterfaceC0045b
    public final ChronoLocalDateTime N(j$.time.l lVar) {
        return C0049f.r(this, lVar);
    }

    @Override // j$.time.chrono.AbstractC0047d, j$.time.temporal.m
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public final x f(long j, j$.time.temporal.u uVar) {
        return (x) super.f(j, uVar);
    }

    @Override // j$.time.chrono.AbstractC0047d, j$.time.temporal.m
    /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
    public final x c(long j, j$.time.temporal.q qVar) {
        if (!(qVar instanceof j$.time.temporal.a)) {
            return (x) super.c(j, qVar);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
        if (h(aVar) == j) {
            return this;
        }
        int[] iArr = w.a;
        int i = iArr[aVar.ordinal()];
        if (i == 3 || i == 8 || i == 9) {
            v vVar = v.d;
            int iA = vVar.W(aVar).a(j, aVar);
            int i2 = iArr[aVar.ordinal()];
            if (i2 == 3) {
                return a0(this.a.s0(vVar.v(this.b, iA)));
            }
            if (i2 == 8) {
                return a0(this.a.s0(vVar.v(y.v(iA), this.c)));
            }
            if (i2 == 9) {
                return a0(this.a.s0(iA));
            }
        }
        return a0(this.a.c(j, qVar));
    }

    @Override // j$.time.chrono.AbstractC0047d, j$.time.chrono.InterfaceC0045b, j$.time.temporal.m, j$.time.chrono.InterfaceC0052i
    public final InterfaceC0045b a(long j, j$.time.temporal.b bVar) {
        return (x) super.a(j, bVar);
    }

    @Override // j$.time.chrono.AbstractC0047d, j$.time.temporal.m, j$.time.chrono.InterfaceC0052i
    public final j$.time.temporal.m a(long j, j$.time.temporal.b bVar) {
        return (x) super.a(j, bVar);
    }

    @Override // j$.time.chrono.AbstractC0047d, j$.time.chrono.InterfaceC0045b
    /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
    public final x l(j$.time.temporal.n nVar) {
        return (x) super.l(nVar);
    }

    @Override // j$.time.chrono.AbstractC0047d, j$.time.chrono.InterfaceC0045b
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof x) {
            return this.a.equals(((x) obj).a);
        }
        return false;
    }

    @Override // j$.time.chrono.InterfaceC0045b, j$.time.temporal.TemporalAccessor
    public final boolean g(j$.time.temporal.q qVar) {
        if (qVar == j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_MONTH || qVar == j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_YEAR || qVar == j$.time.temporal.a.ALIGNED_WEEK_OF_MONTH || qVar == j$.time.temporal.a.ALIGNED_WEEK_OF_YEAR) {
            return false;
        }
        return qVar instanceof j$.time.temporal.a ? qVar.o() : qVar != null && qVar.Y(this);
    }

    @Override // j$.time.temporal.TemporalAccessor, j$.time.chrono.InterfaceC0052i
    public final long h(j$.time.temporal.q qVar) {
        if (!(qVar instanceof j$.time.temporal.a)) {
            return qVar.r(this);
        }
        switch (w.a[((j$.time.temporal.a) qVar).ordinal()]) {
            case 2:
                return this.c == 1 ? (this.a.R() - this.b.r().R()) + 1 : this.a.R();
            case 3:
                return this.c;
            case 4:
            case 5:
            case 6:
            case 7:
                throw new j$.time.temporal.v(j$.time.b.a("Unsupported field: ", qVar));
            case 8:
                return this.b.o();
            default:
                return this.a.h(qVar);
        }
    }

    @Override // j$.time.chrono.AbstractC0047d, j$.time.chrono.InterfaceC0045b
    public final int hashCode() {
        v.d.getClass();
        return this.a.hashCode() ^ (-688086063);
    }

    @Override // j$.time.chrono.InterfaceC0045b
    public final l i() {
        return v.d;
    }

    @Override // j$.time.temporal.TemporalAccessor, j$.time.chrono.InterfaceC0052i
    public final j$.time.temporal.w j(j$.time.temporal.q qVar) {
        int iC0;
        long jA0;
        if (!(qVar instanceof j$.time.temporal.a)) {
            return qVar.L(this);
        }
        if (!g(qVar)) {
            throw new j$.time.temporal.v(j$.time.b.a("Unsupported field: ", qVar));
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
        int i = w.a[aVar.ordinal()];
        if (i == 1) {
            iC0 = this.a.c0();
        } else {
            if (i != 2) {
                if (i != 3) {
                    return v.d.W(aVar);
                }
                int iA0 = this.b.r().a0();
                y yVarS = this.b.s();
                jA0 = yVarS != null ? (yVarS.r().a0() - iA0) + 1 : 999999999 - iA0;
                return j$.time.temporal.w.j(1L, jA0);
            }
            iC0 = M();
        }
        jA0 = iC0;
        return j$.time.temporal.w.j(1L, jA0);
    }

    @Override // j$.time.chrono.AbstractC0047d
    final InterfaceC0045b r(long j) {
        return a0(this.a.k0(j));
    }

    @Override // j$.time.chrono.InterfaceC0045b
    public final m t() {
        return this.b;
    }

    @Override // j$.time.chrono.InterfaceC0045b
    public final long u() {
        return this.a.u();
    }
}
