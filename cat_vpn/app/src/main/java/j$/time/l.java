package j$.time;

import j$.time.temporal.TemporalAccessor;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class l implements j$.time.temporal.m, j$.time.temporal.n, Comparable, Serializable {
    public static final l e;
    public static final l f;
    public static final l g;
    private static final l[] h = new l[24];
    private static final long serialVersionUID = 6414437269572265201L;
    private final byte a;
    private final byte b;
    private final byte c;
    private final int d;

    static {
        int i = 0;
        while (true) {
            l[] lVarArr = h;
            if (i >= lVarArr.length) {
                l lVar = lVarArr[0];
                g = lVar;
                l lVar2 = lVarArr[12];
                e = lVar;
                f = new l(23, 59, 59, 999999999);
                return;
            }
            lVarArr[i] = new l(i, 0, 0, 0);
            i++;
        }
    }

    private l(int i, int i2, int i3, int i4) {
        this.a = (byte) i;
        this.b = (byte) i2;
        this.c = (byte) i3;
        this.d = i4;
    }

    public static l C(TemporalAccessor temporalAccessor) {
        Objects.requireNonNull(temporalAccessor, "temporal");
        l lVar = (l) temporalAccessor.b(j$.time.temporal.s.c());
        if (lVar != null) {
            return lVar;
        }
        throw new DateTimeException("Unable to obtain LocalTime from TemporalAccessor: " + temporalAccessor + " of type " + temporalAccessor.getClass().getName());
    }

    private int J(j$.time.temporal.q qVar) {
        switch (k.a[((j$.time.temporal.a) qVar).ordinal()]) {
            case 1:
                return this.d;
            case 2:
                throw new j$.time.temporal.v("Invalid field 'NanoOfDay' for get() method, use getLong() instead");
            case 3:
                return this.d / 1000;
            case 4:
                throw new j$.time.temporal.v("Invalid field 'MicroOfDay' for get() method, use getLong() instead");
            case 5:
                return this.d / 1000000;
            case 6:
                return (int) (k0() / 1000000);
            case 7:
                return this.c;
            case 8:
                return l0();
            case 9:
                return this.b;
            case 10:
                return (this.a * 60) + this.b;
            case 11:
                return this.a % 12;
            case 12:
                int i = this.a % 12;
                if (i % 12 == 0) {
                    return 12;
                }
                return i;
            case 13:
                return this.a;
            case 14:
                byte b = this.a;
                if (b == 0) {
                    return 24;
                }
                return b;
            case 15:
                return this.a / 12;
            default:
                throw new j$.time.temporal.v(b.a("Unsupported field: ", qVar));
        }
    }

    public static l a0(int i) {
        j$.time.temporal.a.HOUR_OF_DAY.b0(i);
        return h[i];
    }

    public static l b0(int i, int i2, int i3, int i4) {
        j$.time.temporal.a.HOUR_OF_DAY.b0(i);
        j$.time.temporal.a.MINUTE_OF_HOUR.b0(i2);
        j$.time.temporal.a.SECOND_OF_MINUTE.b0(i3);
        j$.time.temporal.a.NANO_OF_SECOND.b0(i4);
        return r(i, i2, i3, i4);
    }

    public static l c0(long j) {
        j$.time.temporal.a.NANO_OF_DAY.b0(j);
        int i = (int) (j / 3600000000000L);
        long j2 = j - (((long) i) * 3600000000000L);
        int i2 = (int) (j2 / 60000000000L);
        long j3 = j2 - (((long) i2) * 60000000000L);
        int i3 = (int) (j3 / 1000000000);
        return r(i, i2, i3, (int) (j3 - (((long) i3) * 1000000000)));
    }

    public static l d0(long j) {
        j$.time.temporal.a.SECOND_OF_DAY.b0(j);
        int i = (int) (j / 3600);
        long j2 = j - ((long) (i * 3600));
        int i2 = (int) (j2 / 60);
        return r(i, i2, (int) (j2 - ((long) (i2 * 60))), 0);
    }

    static l j0(DataInput dataInput) throws IOException {
        int i;
        int i2;
        int i3 = dataInput.readByte();
        int i4 = 0;
        if (i3 < 0) {
            i3 = ~i3;
            i = 0;
            i2 = 0;
        } else {
            byte b = dataInput.readByte();
            if (b < 0) {
                int i5 = ~b;
                i2 = 0;
                i4 = i5;
                i = 0;
            } else {
                byte b2 = dataInput.readByte();
                if (b2 < 0) {
                    i = ~b2;
                } else {
                    i4 = dataInput.readInt();
                    i = b2;
                }
                i2 = i4;
                i4 = b;
            }
        }
        return b0(i3, i4, i, i2);
    }

    private static l r(int i, int i2, int i3, int i4) {
        return ((i2 | i3) | i4) == 0 ? h[i] : new l(i, i2, i3, i4);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new t((byte) 4, this);
    }

    public final int L() {
        return this.a;
    }

    public final int R() {
        return this.d;
    }

    public final int Y() {
        return this.c;
    }

    @Override // j$.time.temporal.m, j$.time.chrono.InterfaceC0052i
    public final j$.time.temporal.m a(long j, j$.time.temporal.b bVar) {
        return j == Long.MIN_VALUE ? f(Long.MAX_VALUE, bVar).f(1L, bVar) : f(-j, bVar);
    }

    @Override // j$.time.temporal.TemporalAccessor, j$.time.chrono.InterfaceC0052i
    public final Object b(j$.time.temporal.t tVar) {
        if (tVar == j$.time.temporal.s.a() || tVar == j$.time.temporal.s.g() || tVar == j$.time.temporal.s.f() || tVar == j$.time.temporal.s.d()) {
            return null;
        }
        if (tVar == j$.time.temporal.s.c()) {
            return this;
        }
        if (tVar == j$.time.temporal.s.b()) {
            return null;
        }
        return tVar == j$.time.temporal.s.e() ? j$.time.temporal.b.NANOS : tVar.a(this);
    }

    @Override // j$.time.temporal.n
    public final j$.time.temporal.m d(j$.time.temporal.m mVar) {
        return mVar.c(k0(), j$.time.temporal.a.NANO_OF_DAY);
    }

    @Override // j$.time.temporal.m, j$.time.chrono.InterfaceC0052i
    /* JADX INFO: renamed from: e */
    public final j$.time.temporal.m l(h hVar) {
        boolean z = hVar instanceof l;
        Object objD = hVar;
        if (!z) {
            objD = hVar.d(this);
        }
        return (l) objD;
    }

    @Override // j$.time.temporal.m
    /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] */
    public final l f(long j, j$.time.temporal.u uVar) {
        if (!(uVar instanceof j$.time.temporal.b)) {
            return (l) uVar.p(this, j);
        }
        switch (k.b[((j$.time.temporal.b) uVar).ordinal()]) {
            case 1:
                return h0(j);
            case 2:
                return h0((j % 86400000000L) * 1000);
            case 3:
                return h0((j % 86400000) * 1000000);
            case 4:
                return i0(j);
            case 5:
                return g0(j);
            case 6:
                return f0(j);
            case 7:
                return f0((j % 2) * 12);
            default:
                throw new j$.time.temporal.v("Unsupported unit: " + uVar);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.a == lVar.a && this.b == lVar.b && this.c == lVar.c && this.d == lVar.d;
    }

    public final l f0(long j) {
        return j == 0 ? this : r(((((int) (j % 24)) + this.a) + 24) % 24, this.b, this.c, this.d);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean g(j$.time.temporal.q qVar) {
        return qVar instanceof j$.time.temporal.a ? qVar.J() : qVar != null && qVar.Y(this);
    }

    public final l g0(long j) {
        if (j == 0) {
            return this;
        }
        int i = (this.a * 60) + this.b;
        int i2 = ((((int) (j % 1440)) + i) + 1440) % 1440;
        return i == i2 ? this : r(i2 / 60, i2 % 60, this.c, this.d);
    }

    @Override // j$.time.temporal.TemporalAccessor, j$.time.chrono.InterfaceC0052i
    public final long h(j$.time.temporal.q qVar) {
        return qVar instanceof j$.time.temporal.a ? qVar == j$.time.temporal.a.NANO_OF_DAY ? k0() : qVar == j$.time.temporal.a.MICRO_OF_DAY ? k0() / 1000 : J(qVar) : qVar.r(this);
    }

    public final l h0(long j) {
        if (j == 0) {
            return this;
        }
        long jK0 = k0();
        long j2 = (((j % 86400000000000L) + jK0) + 86400000000000L) % 86400000000000L;
        return jK0 == j2 ? this : r((int) (j2 / 3600000000000L), (int) ((j2 / 60000000000L) % 60), (int) ((j2 / 1000000000) % 60), (int) (j2 % 1000000000));
    }

    public final int hashCode() {
        long jK0 = k0();
        return (int) (jK0 ^ (jK0 >>> 32));
    }

    public final l i0(long j) {
        if (j == 0) {
            return this;
        }
        int i = (this.b * 60) + (this.a * 3600) + this.c;
        int i2 = ((((int) (j % 86400)) + i) + 86400) % 86400;
        return i == i2 ? this : r(i2 / 3600, (i2 / 60) % 60, i2 % 60, this.d);
    }

    @Override // j$.time.temporal.TemporalAccessor, j$.time.chrono.InterfaceC0052i
    public final j$.time.temporal.w j(j$.time.temporal.q qVar) {
        return super.j(qVar);
    }

    @Override // j$.time.temporal.TemporalAccessor, j$.time.chrono.InterfaceC0052i
    public final int k(j$.time.temporal.q qVar) {
        return qVar instanceof j$.time.temporal.a ? J(qVar) : super.k(qVar);
    }

    public final long k0() {
        return (((long) this.c) * 1000000000) + (((long) this.b) * 60000000000L) + (((long) this.a) * 3600000000000L) + ((long) this.d);
    }

    public final int l0() {
        return (this.b * 60) + (this.a * 3600) + this.c;
    }

    @Override // j$.time.temporal.m
    /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
    public final l c(long j, j$.time.temporal.q qVar) {
        if (!(qVar instanceof j$.time.temporal.a)) {
            return (l) qVar.p(this, j);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
        aVar.b0(j);
        switch (k.a[aVar.ordinal()]) {
            case 1:
                return n0((int) j);
            case 2:
                return c0(j);
            case 3:
                return n0(((int) j) * 1000);
            case 4:
                return c0(j * 1000);
            case 5:
                return n0(((int) j) * 1000000);
            case 6:
                return c0(j * 1000000);
            case 7:
                int i = (int) j;
                if (this.c == i) {
                    return this;
                }
                j$.time.temporal.a.SECOND_OF_MINUTE.b0(i);
                return r(this.a, this.b, i, this.d);
            case 8:
                return i0(j - ((long) l0()));
            case 9:
                int i2 = (int) j;
                if (this.b == i2) {
                    return this;
                }
                j$.time.temporal.a.MINUTE_OF_HOUR.b0(i2);
                return r(this.a, i2, this.c, this.d);
            case 10:
                return g0(j - ((long) ((this.a * 60) + this.b)));
            case 11:
                return f0(j - ((long) (this.a % 12)));
            case 12:
                if (j == 12) {
                    j = 0;
                }
                return f0(j - ((long) (this.a % 12)));
            case 13:
                int i3 = (int) j;
                if (this.a == i3) {
                    return this;
                }
                j$.time.temporal.a.HOUR_OF_DAY.b0(i3);
                return r(i3, this.b, this.c, this.d);
            case 14:
                if (j == 24) {
                    j = 0;
                }
                int i4 = (int) j;
                if (this.a == i4) {
                    return this;
                }
                j$.time.temporal.a.HOUR_OF_DAY.b0(i4);
                return r(i4, this.b, this.c, this.d);
            case 15:
                return f0((j - ((long) (this.a / 12))) * 12);
            default:
                throw new j$.time.temporal.v(b.a("Unsupported field: ", qVar));
        }
    }

    public final l n0(int i) {
        if (this.d == i) {
            return this;
        }
        j$.time.temporal.a.NANO_OF_SECOND.b0(i);
        return r(this.a, this.b, this.c, i);
    }

    final void o0(DataOutput dataOutput) throws IOException {
        byte b;
        if (this.d != 0) {
            dataOutput.writeByte(this.a);
            dataOutput.writeByte(this.b);
            dataOutput.writeByte(this.c);
            dataOutput.writeInt(this.d);
            return;
        }
        if (this.c != 0) {
            dataOutput.writeByte(this.a);
            dataOutput.writeByte(this.b);
            b = this.c;
        } else if (this.b == 0) {
            b = this.a;
        } else {
            dataOutput.writeByte(this.a);
            b = this.b;
        }
        dataOutput.writeByte(~b);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public final int compareTo(l lVar) {
        int iCompare = Integer.compare(this.a, lVar.a);
        if (iCompare != 0) {
            return iCompare;
        }
        int iCompare2 = Integer.compare(this.b, lVar.b);
        if (iCompare2 != 0) {
            return iCompare2;
        }
        int iCompare3 = Integer.compare(this.c, lVar.c);
        return iCompare3 == 0 ? Integer.compare(this.d, lVar.d) : iCompare3;
    }

    public final String toString() {
        int i;
        StringBuilder sb = new StringBuilder(18);
        byte b = this.a;
        byte b2 = this.b;
        byte b3 = this.c;
        int i2 = this.d;
        sb.append(b < 10 ? "0" : "");
        sb.append((int) b);
        sb.append(b2 < 10 ? ":0" : ":");
        sb.append((int) b2);
        if (b3 > 0 || i2 > 0) {
            sb.append(b3 >= 10 ? ":" : ":0");
            sb.append((int) b3);
            if (i2 > 0) {
                sb.append('.');
                int i3 = 1000000;
                if (i2 % 1000000 == 0) {
                    i = (i2 / 1000000) + 1000;
                } else {
                    if (i2 % 1000 == 0) {
                        i2 /= 1000;
                    } else {
                        i3 = 1000000000;
                    }
                    i = i2 + i3;
                }
                sb.append(Integer.toString(i).substring(1));
            }
        }
        return sb.toString();
    }
}
