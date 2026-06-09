package j$.time;

import j$.time.chrono.ChronoLocalDateTime;
import j$.time.chrono.InterfaceC0045b;
import j$.time.temporal.TemporalAccessor;
import java.io.DataOutput;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class h implements j$.time.temporal.m, j$.time.temporal.n, InterfaceC0045b, Serializable {
    public static final h d = f0(-999999999, 1, 1);
    public static final h e = f0(999999999, 12, 31);
    private static final long serialVersionUID = 2942565459149668126L;
    private final int a;
    private final short b;
    private final short c;

    static {
        f0(1970, 1, 1);
    }

    private h(int i, int i2, int i3) {
        this.a = i;
        this.b = (short) i2;
        this.c = (short) i3;
    }

    public static h C(TemporalAccessor temporalAccessor) {
        Objects.requireNonNull(temporalAccessor, "temporal");
        h hVar = (h) temporalAccessor.b(j$.time.temporal.s.b());
        if (hVar != null) {
            return hVar;
        }
        throw new DateTimeException("Unable to obtain LocalDate from TemporalAccessor: " + temporalAccessor + " of type " + temporalAccessor.getClass().getName());
    }

    private int J(j$.time.temporal.q qVar) {
        switch (g.a[((j$.time.temporal.a) qVar).ordinal()]) {
            case 1:
                return this.c;
            case 2:
                return R();
            case 3:
                return ((this.c - 1) / 7) + 1;
            case 4:
                int i = this.a;
                return i >= 1 ? i : 1 - i;
            case 5:
                return L().o();
            case 6:
                return ((this.c - 1) % 7) + 1;
            case 7:
                return ((R() - 1) % 7) + 1;
            case 8:
                throw new j$.time.temporal.v("Invalid field 'EpochDay' for get() method, use getLong() instead");
            case 9:
                return ((R() - 1) / 7) + 1;
            case 10:
                return this.b;
            case 11:
                throw new j$.time.temporal.v("Invalid field 'ProlepticMonth' for get() method, use getLong() instead");
            case 12:
                return this.a;
            case 13:
                return this.a >= 1 ? 1 : 0;
            default:
                throw new j$.time.temporal.v(b.a("Unsupported field: ", qVar));
        }
    }

    public static h e0(Clock clock) {
        Instant instant = clock.instant();
        ZoneId zoneIdA = clock.a();
        Objects.requireNonNull(instant, "instant");
        Objects.requireNonNull(zoneIdA, "zone");
        return h0(Math.floorDiv(instant.getEpochSecond() + ((long) zoneIdA.getRules().d(instant).Y()), 86400));
    }

    public static h f0(int i, int i2, int i3) {
        j$.time.temporal.a.YEAR.b0(i);
        j$.time.temporal.a.MONTH_OF_YEAR.b0(i2);
        j$.time.temporal.a.DAY_OF_MONTH.b0(i3);
        return r(i, i2, i3);
    }

    public static h g0(int i, n nVar, int i2) {
        j$.time.temporal.a.YEAR.b0(i);
        Objects.requireNonNull(nVar, "month");
        j$.time.temporal.a.DAY_OF_MONTH.b0(i2);
        return r(i, nVar.o(), i2);
    }

    public static h h0(long j) {
        long j2;
        j$.time.temporal.a.EPOCH_DAY.b0(j);
        long j3 = (j + 719528) - 60;
        if (j3 < 0) {
            long j4 = ((j3 + 1) / 146097) - 1;
            j2 = j4 * 400;
            j3 += (-j4) * 146097;
        } else {
            j2 = 0;
        }
        long j5 = ((j3 * 400) + 591) / 146097;
        long j6 = j3 - ((j5 / 400) + (((j5 / 4) + (j5 * 365)) - (j5 / 100)));
        if (j6 < 0) {
            j5--;
            j6 = j3 - ((j5 / 400) + (((j5 / 4) + (365 * j5)) - (j5 / 100)));
        }
        int i = (int) j6;
        int i2 = ((i * 5) + 2) / 153;
        return new h(j$.time.temporal.a.YEAR.a0(j5 + j2 + ((long) (i2 / 10))), ((i2 + 2) % 12) + 1, (i - (((i2 * 306) + 5) / 10)) + 1);
    }

    public static h i0(int i, int i2) {
        long j = i;
        j$.time.temporal.a.YEAR.b0(j);
        j$.time.temporal.a.DAY_OF_YEAR.b0(i2);
        boolean zE = j$.time.chrono.s.d.E(j);
        if (i2 == 366 && !zE) {
            throw new DateTimeException("Invalid date 'DayOfYear 366' as '" + i + "' is not a leap year");
        }
        n nVarJ = n.J(((i2 - 1) / 31) + 1);
        if (i2 > (nVarJ.r(zE) + nVarJ.p(zE)) - 1) {
            nVarJ = nVarJ.L();
        }
        return new h(i, nVarJ.o(), (i2 - nVarJ.p(zE)) + 1);
    }

    private static h o0(int i, int i2, int i3) {
        int i4;
        if (i2 != 2) {
            if (i2 == 4 || i2 == 6 || i2 == 9 || i2 == 11) {
                i4 = 30;
            }
            return new h(i, i2, i3);
        }
        i4 = j$.time.chrono.s.d.E((long) i) ? 29 : 28;
        i3 = Math.min(i3, i4);
        return new h(i, i2, i3);
    }

    private static h r(int i, int i2, int i3) {
        int i4 = 28;
        if (i3 > 28) {
            if (i2 != 2) {
                i4 = (i2 == 4 || i2 == 6 || i2 == 9 || i2 == 11) ? 30 : 31;
            } else if (j$.time.chrono.s.d.E(i)) {
                i4 = 29;
            }
            if (i3 > i4) {
                if (i3 == 29) {
                    throw new DateTimeException("Invalid date 'February 29' as '" + i + "' is not a leap year");
                }
                throw new DateTimeException("Invalid date '" + n.J(i2).name() + " " + i3 + "'");
            }
        }
        return new h(i, i2, i3);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new t((byte) 3, this);
    }

    @Override // j$.time.chrono.InterfaceC0045b
    public final InterfaceC0045b B(s sVar) {
        if (sVar instanceof s) {
            return l0(sVar.e()).k0(sVar.b());
        }
        Objects.requireNonNull(sVar, "amountToAdd");
        return (h) sVar.a(this);
    }

    public final c L() {
        return c.p(d.a(u() + 3, 7) + 1);
    }

    @Override // j$.time.chrono.InterfaceC0045b
    public final int M() {
        return P() ? 366 : 365;
    }

    @Override // j$.time.chrono.InterfaceC0045b
    public final ChronoLocalDateTime N(l lVar) {
        return LocalDateTime.c0(this, lVar);
    }

    @Override // j$.time.chrono.InterfaceC0045b
    public final boolean P() {
        return j$.time.chrono.s.d.E(this.a);
    }

    public final int R() {
        return (n.J(this.b).p(P()) + this.c) - 1;
    }

    @Override // j$.time.chrono.InterfaceC0045b, java.lang.Comparable
    /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
    public final int compareTo(InterfaceC0045b interfaceC0045b) {
        return interfaceC0045b instanceof h ? p((h) interfaceC0045b) : super.compareTo(interfaceC0045b);
    }

    public final int Y() {
        return this.b;
    }

    public final int a0() {
        return this.a;
    }

    @Override // j$.time.temporal.TemporalAccessor, j$.time.chrono.InterfaceC0052i
    public final Object b(j$.time.temporal.t tVar) {
        return tVar == j$.time.temporal.s.b() ? this : super.b(tVar);
    }

    public final boolean b0(h hVar) {
        return hVar instanceof h ? p(hVar) < 0 : u() < hVar.u();
    }

    public final int c0() {
        short s = this.b;
        return s != 2 ? (s == 4 || s == 6 || s == 9 || s == 11) ? 30 : 31 : P() ? 29 : 28;
    }

    @Override // j$.time.temporal.n
    public final j$.time.temporal.m d(j$.time.temporal.m mVar) {
        return super.d(mVar);
    }

    @Override // j$.time.temporal.m, j$.time.chrono.InterfaceC0052i
    /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
    public final h a(long j, j$.time.temporal.b bVar) {
        return j == Long.MIN_VALUE ? f(Long.MAX_VALUE, bVar).f(1L, bVar) : f(-j, bVar);
    }

    @Override // j$.time.chrono.InterfaceC0045b
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && p((h) obj) == 0;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean g(j$.time.temporal.q qVar) {
        return super.g(qVar);
    }

    @Override // j$.time.temporal.TemporalAccessor, j$.time.chrono.InterfaceC0052i
    public final long h(j$.time.temporal.q qVar) {
        return qVar instanceof j$.time.temporal.a ? qVar == j$.time.temporal.a.EPOCH_DAY ? u() : qVar == j$.time.temporal.a.PROLEPTIC_MONTH ? ((((long) this.a) * 12) + ((long) this.b)) - 1 : J(qVar) : qVar.r(this);
    }

    @Override // j$.time.chrono.InterfaceC0045b
    public final int hashCode() {
        int i = this.a;
        return (((i << 11) + (this.b << 6)) + this.c) ^ (i & (-2048));
    }

    @Override // j$.time.chrono.InterfaceC0045b
    public final j$.time.chrono.l i() {
        return j$.time.chrono.s.d;
    }

    @Override // j$.time.temporal.TemporalAccessor, j$.time.chrono.InterfaceC0052i
    public final j$.time.temporal.w j(j$.time.temporal.q qVar) {
        int iC0;
        if (!(qVar instanceof j$.time.temporal.a)) {
            return qVar.L(this);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
        if (!aVar.o()) {
            throw new j$.time.temporal.v(b.a("Unsupported field: ", qVar));
        }
        int i = g.a[aVar.ordinal()];
        if (i == 1) {
            iC0 = c0();
        } else {
            if (i != 2) {
                if (i == 3) {
                    return j$.time.temporal.w.j(1L, (n.J(this.b) != n.FEBRUARY || P()) ? 5L : 4L);
                }
                if (i != 4) {
                    return qVar.C();
                }
                return j$.time.temporal.w.j(1L, this.a <= 0 ? 1000000000L : 999999999L);
            }
            iC0 = M();
        }
        return j$.time.temporal.w.j(1L, iC0);
    }

    @Override // j$.time.temporal.m
    /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
    public final h f(long j, j$.time.temporal.u uVar) {
        if (!(uVar instanceof j$.time.temporal.b)) {
            return (h) uVar.p(this, j);
        }
        switch (g.b[((j$.time.temporal.b) uVar).ordinal()]) {
            case 1:
                return k0(j);
            case 2:
                return m0(j);
            case 3:
                return l0(j);
            case 4:
                return n0(j);
            case 5:
                return n0(Math.multiplyExact(j, 10));
            case 6:
                return n0(Math.multiplyExact(j, 100));
            case 7:
                return n0(Math.multiplyExact(j, 1000));
            case 8:
                j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
                return c(Math.addExact(h(aVar), j), aVar);
            default:
                throw new j$.time.temporal.v("Unsupported unit: " + uVar);
        }
    }

    @Override // j$.time.temporal.TemporalAccessor, j$.time.chrono.InterfaceC0052i
    public final int k(j$.time.temporal.q qVar) {
        return qVar instanceof j$.time.temporal.a ? J(qVar) : super.k(qVar);
    }

    public final h k0(long j) {
        if (j == 0) {
            return this;
        }
        long j2 = ((long) this.c) + j;
        if (j2 > 0) {
            if (j2 <= 28) {
                return new h(this.a, this.b, (int) j2);
            }
            if (j2 <= 59) {
                long jC0 = c0();
                if (j2 <= jC0) {
                    return new h(this.a, this.b, (int) j2);
                }
                short s = this.b;
                if (s < 12) {
                    return new h(this.a, s + 1, (int) (j2 - jC0));
                }
                j$.time.temporal.a.YEAR.b0(this.a + 1);
                return new h(this.a + 1, 1, (int) (j2 - jC0));
            }
        }
        return h0(Math.addExact(u(), j));
    }

    public final h l0(long j) {
        if (j == 0) {
            return this;
        }
        long j2 = (((long) this.a) * 12) + ((long) (this.b - 1)) + j;
        return o0(j$.time.temporal.a.YEAR.a0(Math.floorDiv(j2, 12)), d.a(j2, 12) + 1, this.c);
    }

    public final h m0(long j) {
        return k0(Math.multiplyExact(j, 7));
    }

    public final h n0(long j) {
        return j == 0 ? this : o0(j$.time.temporal.a.YEAR.a0(((long) this.a) + j), this.b, this.c);
    }

    final int p(h hVar) {
        int i = this.a - hVar.a;
        if (i != 0) {
            return i;
        }
        int i2 = this.b - hVar.b;
        return i2 == 0 ? this.c - hVar.c : i2;
    }

    @Override // j$.time.temporal.m
    /* JADX INFO: renamed from: p0, reason: merged with bridge method [inline-methods] */
    public final h c(long j, j$.time.temporal.q qVar) {
        if (!(qVar instanceof j$.time.temporal.a)) {
            return (h) qVar.p(this, j);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
        aVar.b0(j);
        switch (g.a[aVar.ordinal()]) {
            case 1:
                int i = (int) j;
                return this.c == i ? this : f0(this.a, this.b, i);
            case 2:
                return r0((int) j);
            case 3:
                return m0(j - h(j$.time.temporal.a.ALIGNED_WEEK_OF_MONTH));
            case 4:
                if (this.a < 1) {
                    j = 1 - j;
                }
                return s0((int) j);
            case 5:
                return k0(j - ((long) L().o()));
            case 6:
                return k0(j - h(j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_MONTH));
            case 7:
                return k0(j - h(j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_YEAR));
            case 8:
                return h0(j);
            case 9:
                return m0(j - h(j$.time.temporal.a.ALIGNED_WEEK_OF_YEAR));
            case 10:
                int i2 = (int) j;
                if (this.b == i2) {
                    return this;
                }
                j$.time.temporal.a.MONTH_OF_YEAR.b0(i2);
                return o0(this.a, i2, this.c);
            case 11:
                return l0(j - (((((long) this.a) * 12) + ((long) this.b)) - 1));
            case 12:
                return s0((int) j);
            case 13:
                return h(j$.time.temporal.a.ERA) == j ? this : s0(1 - this.a);
            default:
                throw new j$.time.temporal.v(b.a("Unsupported field: ", qVar));
        }
    }

    @Override // j$.time.chrono.InterfaceC0045b
    /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final h l(j$.time.temporal.n nVar) {
        return nVar instanceof h ? (h) nVar : (h) nVar.d(this);
    }

    public final h r0(int i) {
        return R() == i ? this : i0(this.a, i);
    }

    public final h s0(int i) {
        if (this.a == i) {
            return this;
        }
        j$.time.temporal.a.YEAR.b0(i);
        return o0(i, this.b, this.c);
    }

    @Override // j$.time.chrono.InterfaceC0045b
    public final j$.time.chrono.m t() {
        return this.a >= 1 ? j$.time.chrono.t.CE : j$.time.chrono.t.BCE;
    }

    final void t0(DataOutput dataOutput) throws IOException {
        dataOutput.writeInt(this.a);
        dataOutput.writeByte(this.b);
        dataOutput.writeByte(this.c);
    }

    @Override // j$.time.chrono.InterfaceC0045b
    public final String toString() {
        int i;
        int i2 = this.a;
        short s = this.b;
        short s2 = this.c;
        int iAbs = Math.abs(i2);
        StringBuilder sb = new StringBuilder(10);
        if (iAbs < 1000) {
            if (i2 < 0) {
                sb.append(i2 - 10000);
                i = 1;
            } else {
                sb.append(i2 + 10000);
                i = 0;
            }
            sb.deleteCharAt(i);
        } else {
            if (i2 > 9999) {
                sb.append('+');
            }
            sb.append(i2);
        }
        sb.append(s < 10 ? "-0" : "-");
        sb.append((int) s);
        sb.append(s2 >= 10 ? "-" : "-0");
        sb.append((int) s2);
        return sb.toString();
    }

    @Override // j$.time.chrono.InterfaceC0045b
    public final long u() {
        long j;
        long j2 = this.a;
        long j3 = this.b;
        long j4 = (365 * j2) + 0;
        if (j2 >= 0) {
            j = ((j2 + 399) / 400) + (((3 + j2) / 4) - ((99 + j2) / 100)) + j4;
        } else {
            j = j4 - ((j2 / (-400)) + ((j2 / (-4)) - (j2 / (-100))));
        }
        long j5 = (((367 * j3) - 362) / 12) + j + ((long) (this.c - 1));
        if (j3 > 2) {
            j5--;
            if (!P()) {
                j5--;
            }
        }
        return j5 - 719528;
    }
}
