package j$.time.chrono;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class C extends AbstractC0047d {
    private static final long serialVersionUID = 1300372329181994526L;
    private final transient j$.time.h a;

    C(j$.time.h hVar) {
        Objects.requireNonNull(hVar, "isoDate");
        this.a = hVar;
    }

    private int L() {
        return this.a.a0() - 1911;
    }

    private C Y(j$.time.h hVar) {
        return hVar.equals(this.a) ? this : new C(hVar);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new E((byte) 7, this);
    }

    @Override // j$.time.chrono.AbstractC0047d, j$.time.chrono.InterfaceC0045b
    public final InterfaceC0045b B(j$.time.s sVar) {
        return (C) super.B(sVar);
    }

    @Override // j$.time.chrono.AbstractC0047d
    final InterfaceC0045b C(long j) {
        return Y(this.a.l0(j));
    }

    @Override // j$.time.chrono.AbstractC0047d
    final InterfaceC0045b J(long j) {
        return Y(this.a.n0(j));
    }

    @Override // j$.time.chrono.InterfaceC0045b
    public final ChronoLocalDateTime N(j$.time.l lVar) {
        return C0049f.r(this, lVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004d  */
    @Override // j$.time.chrono.AbstractC0047d, j$.time.temporal.m
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final j$.time.chrono.C c(long r8, j$.time.temporal.q r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof j$.time.temporal.a
            if (r0 == 0) goto La5
            r0 = r10
            j$.time.temporal.a r0 = (j$.time.temporal.a) r0
            long r1 = r7.h(r0)
            int r1 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            if (r1 != 0) goto L10
            return r7
        L10:
            int[] r1 = j$.time.chrono.B.a
            int r2 = r0.ordinal()
            r2 = r1[r2]
            r3 = 7
            r4 = 6
            r5 = 4
            if (r2 == r5) goto L4d
            r6 = 5
            if (r2 == r6) goto L25
            if (r2 == r4) goto L4d
            if (r2 == r3) goto L4d
            goto L64
        L25:
            j$.time.chrono.A r10 = j$.time.chrono.A.d
            j$.time.temporal.w r10 = r10.W(r0)
            r10.b(r8, r0)
            int r10 = r7.L()
            long r0 = (long) r10
            r2 = 12
            long r0 = r0 * r2
            j$.time.h r10 = r7.a
            int r10 = r10.Y()
            long r2 = (long) r10
            long r0 = r0 + r2
            r2 = 1
            long r0 = r0 - r2
            long r8 = r8 - r0
            j$.time.h r10 = r7.a
            j$.time.h r8 = r10.l0(r8)
            j$.time.chrono.C r8 = r7.Y(r8)
            return r8
        L4d:
            j$.time.chrono.A r2 = j$.time.chrono.A.d
            j$.time.temporal.w r2 = r2.W(r0)
            int r2 = r2.a(r8, r0)
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 1
            if (r0 == r5) goto L8e
            if (r0 == r4) goto L81
            if (r0 == r3) goto L6f
        L64:
            j$.time.h r0 = r7.a
            j$.time.h r8 = r0.c(r8, r10)
            j$.time.chrono.C r8 = r7.Y(r8)
            return r8
        L6f:
            j$.time.h r8 = r7.a
            int r9 = r7.L()
            int r1 = r1 - r9
            int r1 = r1 + 1911
            j$.time.h r8 = r8.s0(r1)
            j$.time.chrono.C r8 = r7.Y(r8)
            return r8
        L81:
            j$.time.h r8 = r7.a
            int r2 = r2 + 1911
            j$.time.h r8 = r8.s0(r2)
            j$.time.chrono.C r8 = r7.Y(r8)
            return r8
        L8e:
            j$.time.h r8 = r7.a
            int r9 = r7.L()
            if (r9 < r1) goto L99
            int r2 = r2 + 1911
            goto L9c
        L99:
            int r1 = r1 - r2
            int r2 = r1 + 1911
        L9c:
            j$.time.h r8 = r8.s0(r2)
            j$.time.chrono.C r8 = r7.Y(r8)
            return r8
        La5:
            j$.time.chrono.b r8 = super.c(r8, r10)
            j$.time.chrono.C r8 = (j$.time.chrono.C) r8
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: j$.time.chrono.C.c(long, j$.time.temporal.q):j$.time.chrono.C");
    }

    @Override // j$.time.chrono.AbstractC0047d, j$.time.chrono.InterfaceC0045b, j$.time.temporal.m, j$.time.chrono.InterfaceC0052i
    public final InterfaceC0045b a(long j, j$.time.temporal.b bVar) {
        return (C) super.a(j, bVar);
    }

    @Override // j$.time.chrono.AbstractC0047d, j$.time.temporal.m, j$.time.chrono.InterfaceC0052i
    public final j$.time.temporal.m a(long j, j$.time.temporal.b bVar) {
        return (C) super.a(j, bVar);
    }

    @Override // j$.time.chrono.AbstractC0047d, j$.time.temporal.m, j$.time.chrono.InterfaceC0052i
    /* JADX INFO: renamed from: e */
    public final j$.time.temporal.m l(j$.time.h hVar) {
        return (C) super.l(hVar);
    }

    @Override // j$.time.chrono.AbstractC0047d, j$.time.chrono.InterfaceC0045b
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C) {
            return this.a.equals(((C) obj).a);
        }
        return false;
    }

    @Override // j$.time.chrono.AbstractC0047d, j$.time.chrono.InterfaceC0045b, j$.time.temporal.m
    public final InterfaceC0045b f(long j, j$.time.temporal.u uVar) {
        return (C) super.f(j, uVar);
    }

    @Override // j$.time.chrono.AbstractC0047d, j$.time.temporal.m
    public final j$.time.temporal.m f(long j, j$.time.temporal.u uVar) {
        return (C) super.f(j, uVar);
    }

    @Override // j$.time.temporal.TemporalAccessor, j$.time.chrono.InterfaceC0052i
    public final long h(j$.time.temporal.q qVar) {
        if (!(qVar instanceof j$.time.temporal.a)) {
            return qVar.r(this);
        }
        int i = B.a[((j$.time.temporal.a) qVar).ordinal()];
        if (i == 4) {
            int iL = L();
            if (iL < 1) {
                iL = 1 - iL;
            }
            return iL;
        }
        if (i == 5) {
            return ((((long) L()) * 12) + ((long) this.a.Y())) - 1;
        }
        if (i == 6) {
            return L();
        }
        if (i != 7) {
            return this.a.h(qVar);
        }
        return L() < 1 ? 0 : 1;
    }

    @Override // j$.time.chrono.AbstractC0047d, j$.time.chrono.InterfaceC0045b
    public final int hashCode() {
        A.d.getClass();
        return this.a.hashCode() ^ (-1990173233);
    }

    @Override // j$.time.chrono.InterfaceC0045b
    public final l i() {
        return A.d;
    }

    @Override // j$.time.temporal.TemporalAccessor, j$.time.chrono.InterfaceC0052i
    public final j$.time.temporal.w j(j$.time.temporal.q qVar) {
        if (!(qVar instanceof j$.time.temporal.a)) {
            return qVar.L(this);
        }
        if (!g(qVar)) {
            throw new j$.time.temporal.v(j$.time.b.a("Unsupported field: ", qVar));
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
        int i = B.a[aVar.ordinal()];
        if (i == 1 || i == 2 || i == 3) {
            return this.a.j(qVar);
        }
        if (i != 4) {
            return A.d.W(aVar);
        }
        j$.time.temporal.w wVarC = j$.time.temporal.a.YEAR.C();
        return j$.time.temporal.w.j(1L, L() <= 0 ? (-wVarC.e()) + 1 + 1911 : wVarC.d() - 1911);
    }

    @Override // j$.time.chrono.AbstractC0047d, j$.time.chrono.InterfaceC0045b
    public final InterfaceC0045b l(j$.time.temporal.n nVar) {
        return (C) super.l(nVar);
    }

    @Override // j$.time.chrono.AbstractC0047d
    final InterfaceC0045b r(long j) {
        return Y(this.a.k0(j));
    }

    @Override // j$.time.chrono.InterfaceC0045b
    public final m t() {
        return L() >= 1 ? D.ROC : D.BEFORE_ROC;
    }

    @Override // j$.time.chrono.InterfaceC0045b
    public final long u() {
        return this.a.u();
    }
}
