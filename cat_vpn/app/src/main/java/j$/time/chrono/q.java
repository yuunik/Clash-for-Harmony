package j$.time.chrono;

import j$.time.DateTimeException;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;

/* JADX INFO: loaded from: classes2.dex */
public final class q extends AbstractC0047d {
    private static final long serialVersionUID = -5207853542612002020L;
    private final transient o a;
    private final transient int b;
    private final transient int c;
    private final transient int d;

    private q(o oVar, int i, int i2, int i3) {
        oVar.d0(i, i2, i3);
        this.a = oVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    private q(o oVar, long j) {
        int[] iArrE0 = oVar.e0((int) j);
        this.a = oVar;
        this.b = iArrE0[0];
        this.c = iArrE0[1];
        this.d = iArrE0[2];
    }

    private int L() {
        return this.a.c0(this.b, this.c) + this.d;
    }

    static q R(o oVar, int i, int i2, int i3) {
        return new q(oVar, i, i2, i3);
    }

    static q Y(o oVar, long j) {
        return new q(oVar, j);
    }

    private q c0(int i, int i2, int i3) {
        int iH0 = this.a.h0(i, i2);
        if (i3 > iH0) {
            i3 = iH0;
        }
        return new q(this.a, i, i2, i3);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new E((byte) 6, this);
    }

    @Override // j$.time.chrono.AbstractC0047d, j$.time.chrono.InterfaceC0045b
    public final InterfaceC0045b B(j$.time.s sVar) {
        return (q) super.B(sVar);
    }

    @Override // j$.time.chrono.AbstractC0047d
    final InterfaceC0045b J(long j) {
        return j == 0 ? this : c0(Math.addExact(this.b, (int) j), this.c, this.d);
    }

    @Override // j$.time.chrono.InterfaceC0045b
    public final int M() {
        return this.a.i0(this.b);
    }

    @Override // j$.time.chrono.InterfaceC0045b
    public final ChronoLocalDateTime N(j$.time.l lVar) {
        return C0049f.r(this, lVar);
    }

    @Override // j$.time.chrono.InterfaceC0045b
    public final boolean P() {
        return this.a.E(this.b);
    }

    @Override // j$.time.chrono.AbstractC0047d, j$.time.chrono.InterfaceC0045b, j$.time.temporal.m, j$.time.chrono.InterfaceC0052i
    public final InterfaceC0045b a(long j, j$.time.temporal.b bVar) {
        return (q) super.a(j, bVar);
    }

    @Override // j$.time.chrono.AbstractC0047d, j$.time.temporal.m, j$.time.chrono.InterfaceC0052i
    public final j$.time.temporal.m a(long j, j$.time.temporal.b bVar) {
        return (q) super.a(j, bVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // j$.time.chrono.AbstractC0047d
    /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
    public final q r(long j) {
        return new q(this.a, u() + j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // j$.time.chrono.AbstractC0047d
    /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
    public final q C(long j) {
        if (j == 0) {
            return this;
        }
        long j2 = (((long) this.b) * 12) + ((long) (this.c - 1)) + j;
        o oVar = this.a;
        long jFloorDiv = Math.floorDiv(j2, 12L);
        if (jFloorDiv >= oVar.g0() && jFloorDiv <= oVar.f0()) {
            return c0((int) jFloorDiv, ((int) Math.floorMod(j2, 12L)) + 1, this.d);
        }
        throw new DateTimeException("Invalid Hijrah year: " + jFloorDiv);
    }

    @Override // j$.time.chrono.AbstractC0047d, j$.time.temporal.m
    /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
    public final q c(long j, j$.time.temporal.q qVar) {
        if (!(qVar instanceof j$.time.temporal.a)) {
            return (q) super.c(j, qVar);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
        this.a.W(aVar).b(j, aVar);
        int i = (int) j;
        switch (p.a[aVar.ordinal()]) {
            case 1:
                return c0(this.b, this.c, i);
            case 2:
                return r(Math.min(i, M()) - L());
            case 3:
                return r((j - h(j$.time.temporal.a.ALIGNED_WEEK_OF_MONTH)) * 7);
            case 4:
                return r(j - ((long) (j$.time.d.a(u() + 3, 7) + 1)));
            case 5:
                return r(j - h(j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_MONTH));
            case 6:
                return r(j - h(j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_YEAR));
            case 7:
                return new q(this.a, j);
            case 8:
                return r((j - h(j$.time.temporal.a.ALIGNED_WEEK_OF_YEAR)) * 7);
            case 9:
                return c0(this.b, i, this.d);
            case 10:
                return C(j - (((((long) this.b) * 12) + ((long) this.c)) - 1));
            case 11:
                if (this.b < 1) {
                    i = 1 - i;
                }
                return c0(i, this.c, this.d);
            case 12:
                return c0(i, this.c, this.d);
            case 13:
                return c0(1 - this.b, this.c, this.d);
            default:
                throw new j$.time.temporal.v(j$.time.b.a("Unsupported field: ", qVar));
        }
    }

    @Override // j$.time.chrono.AbstractC0047d, j$.time.temporal.m, j$.time.chrono.InterfaceC0052i
    /* JADX INFO: renamed from: e */
    public final j$.time.temporal.m l(j$.time.h hVar) {
        return (q) super.l(hVar);
    }

    @Override // j$.time.chrono.AbstractC0047d, j$.time.chrono.InterfaceC0045b
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return this.b == qVar.b && this.c == qVar.c && this.d == qVar.d && this.a.equals(qVar.a);
    }

    @Override // j$.time.chrono.AbstractC0047d, j$.time.chrono.InterfaceC0045b, j$.time.temporal.m
    public final InterfaceC0045b f(long j, j$.time.temporal.u uVar) {
        return (q) super.f(j, uVar);
    }

    @Override // j$.time.chrono.AbstractC0047d, j$.time.temporal.m
    public final j$.time.temporal.m f(long j, j$.time.temporal.u uVar) {
        return (q) super.f(j, uVar);
    }

    @Override // j$.time.temporal.TemporalAccessor, j$.time.chrono.InterfaceC0052i
    public final long h(j$.time.temporal.q qVar) {
        int iL;
        int iL2;
        int iA;
        int iL3;
        if (!(qVar instanceof j$.time.temporal.a)) {
            return qVar.r(this);
        }
        switch (p.a[((j$.time.temporal.a) qVar).ordinal()]) {
            case 1:
                iL = this.d;
                return iL;
            case 2:
                iL = L();
                return iL;
            case 3:
                iL2 = this.d;
                iA = (iL2 - 1) / 7;
                iL = iA + 1;
                return iL;
            case 4:
                iA = j$.time.d.a(u() + 3, 7);
                iL = iA + 1;
                return iL;
            case 5:
                iL3 = this.d;
                iA = (iL3 - 1) % 7;
                iL = iA + 1;
                return iL;
            case 6:
                iL3 = L();
                iA = (iL3 - 1) % 7;
                iL = iA + 1;
                return iL;
            case 7:
                return u();
            case 8:
                iL2 = L();
                iA = (iL2 - 1) / 7;
                iL = iA + 1;
                return iL;
            case 9:
                iL = this.c;
                return iL;
            case 10:
                return ((((long) this.b) * 12) + ((long) this.c)) - 1;
            case 11:
            case 12:
                iL = this.b;
                return iL;
            case 13:
                return this.b <= 1 ? 0 : 1;
            default:
                throw new j$.time.temporal.v(j$.time.b.a("Unsupported field: ", qVar));
        }
    }

    @Override // j$.time.chrono.AbstractC0047d, j$.time.chrono.InterfaceC0045b
    public final int hashCode() {
        int i = this.b;
        int i2 = this.c;
        int i3 = this.d;
        return (((i << 11) + (i2 << 6)) + i3) ^ (this.a.getId().hashCode() ^ (i & (-2048)));
    }

    @Override // j$.time.chrono.InterfaceC0045b
    public final l i() {
        return this.a;
    }

    @Override // j$.time.temporal.TemporalAccessor, j$.time.chrono.InterfaceC0052i
    public final j$.time.temporal.w j(j$.time.temporal.q qVar) {
        int iH0;
        long j;
        if (!(qVar instanceof j$.time.temporal.a)) {
            return qVar.L(this);
        }
        if (!g(qVar)) {
            throw new j$.time.temporal.v(j$.time.b.a("Unsupported field: ", qVar));
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
        int i = p.a[aVar.ordinal()];
        if (i == 1) {
            iH0 = this.a.h0(this.b, this.c);
        } else {
            if (i != 2) {
                if (i != 3) {
                    return this.a.W(aVar);
                }
                j = 5;
                return j$.time.temporal.w.j(1L, j);
            }
            iH0 = M();
        }
        j = iH0;
        return j$.time.temporal.w.j(1L, j);
    }

    @Override // j$.time.chrono.AbstractC0047d, j$.time.chrono.InterfaceC0045b
    public final InterfaceC0045b l(j$.time.temporal.n nVar) {
        return (q) super.l(nVar);
    }

    @Override // j$.time.chrono.InterfaceC0045b
    public final m t() {
        return r.AH;
    }

    @Override // j$.time.chrono.InterfaceC0045b
    public final long u() {
        return this.a.d0(this.b, this.c, this.d);
    }

    final void writeExternal(ObjectOutput objectOutput) throws IOException {
        objectOutput.writeObject(this.a);
        objectOutput.writeInt(k(j$.time.temporal.a.YEAR));
        objectOutput.writeByte(k(j$.time.temporal.a.MONTH_OF_YEAR));
        objectOutput.writeByte(k(j$.time.temporal.a.DAY_OF_MONTH));
    }
}
