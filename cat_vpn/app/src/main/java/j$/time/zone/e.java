package j$.time.zone;

import j$.time.LocalDateTime;
import j$.time.ZoneOffset;
import j$.time.chrono.s;
import j$.time.l;
import j$.time.n;
import j$.time.temporal.o;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements Serializable {
    private static final long serialVersionUID = 6889046316657758795L;
    private final n a;
    private final byte b;
    private final j$.time.c c;
    private final l d;
    private final boolean e;
    private final d f;
    private final ZoneOffset g;
    private final ZoneOffset h;
    private final ZoneOffset i;

    e(n nVar, int i, j$.time.c cVar, l lVar, boolean z, d dVar, ZoneOffset zoneOffset, ZoneOffset zoneOffset2, ZoneOffset zoneOffset3) {
        this.a = nVar;
        this.b = (byte) i;
        this.c = cVar;
        this.d = lVar;
        this.e = z;
        this.f = dVar;
        this.g = zoneOffset;
        this.h = zoneOffset2;
        this.i = zoneOffset3;
    }

    static e b(DataInput dataInput) {
        int i = dataInput.readInt();
        n nVarJ = n.J(i >>> 28);
        int i2 = ((264241152 & i) >>> 22) - 32;
        int i3 = (3670016 & i) >>> 19;
        j$.time.c cVarP = i3 == 0 ? null : j$.time.c.p(i3);
        int i4 = (507904 & i) >>> 14;
        d dVar = d.values()[(i & 12288) >>> 12];
        int i5 = (i & 4080) >>> 4;
        int i6 = (i & 12) >>> 2;
        int i7 = i & 3;
        l lVarD0 = i4 == 31 ? l.d0(dataInput.readInt()) : l.a0(i4 % 24);
        ZoneOffset zoneOffsetB0 = ZoneOffset.b0(i5 == 255 ? dataInput.readInt() : (i5 - 128) * 900);
        ZoneOffset zoneOffsetB02 = i6 == 3 ? ZoneOffset.b0(dataInput.readInt()) : ZoneOffset.b0((i6 * 1800) + zoneOffsetB0.Y());
        ZoneOffset zoneOffsetB03 = i7 == 3 ? ZoneOffset.b0(dataInput.readInt()) : ZoneOffset.b0((i7 * 1800) + zoneOffsetB0.Y());
        boolean z = i4 == 24;
        Objects.requireNonNull(nVarJ, "month");
        Objects.requireNonNull(lVarD0, "time");
        Objects.requireNonNull(dVar, "timeDefnition");
        if (i2 < -28 || i2 > 31 || i2 == 0) {
            throw new IllegalArgumentException("Day of month indicator must be between -28 and 31 inclusive excluding zero");
        }
        if (z && !lVarD0.equals(l.g)) {
            throw new IllegalArgumentException("Time must be midnight when end of day flag is true");
        }
        if (lVarD0.R() == 0) {
            return new e(nVarJ, i2, cVarP, lVarD0, z, dVar, zoneOffsetB0, zoneOffsetB02, zoneOffsetB03);
        }
        throw new IllegalArgumentException("Time's nano-of-second must be zero");
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new a((byte) 3, this);
    }

    public final b a(int i) {
        j$.time.h hVarG0;
        o oVar;
        int iY;
        int iY2;
        byte b = this.b;
        if (b < 0) {
            n nVar = this.a;
            hVarG0 = j$.time.h.g0(i, nVar, nVar.r(s.d.E(i)) + 1 + this.b);
            j$.time.c cVar = this.c;
            if (cVar != null) {
                oVar = new o(cVar.o(), 1);
                hVarG0 = hVarG0.e(oVar);
            }
        } else {
            hVarG0 = j$.time.h.g0(i, this.a, b);
            j$.time.c cVar2 = this.c;
            if (cVar2 != null) {
                oVar = new o(cVar2.o(), 0);
                hVarG0 = hVarG0.e(oVar);
            }
        }
        if (this.e) {
            hVarG0 = hVarG0.k0(1L);
        }
        LocalDateTime localDateTimeC0 = LocalDateTime.c0(hVarG0, this.d);
        d dVar = this.f;
        ZoneOffset zoneOffset = this.g;
        ZoneOffset zoneOffset2 = this.h;
        dVar.getClass();
        int i2 = c.a[dVar.ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                iY = zoneOffset2.Y();
                iY2 = zoneOffset.Y();
            }
            return new b(localDateTimeC0, this.h, this.i);
        }
        iY = zoneOffset2.Y();
        iY2 = ZoneOffset.UTC.Y();
        localDateTimeC0 = localDateTimeC0.g0(iY - iY2);
        return new b(localDateTimeC0, this.h, this.i);
    }

    final void c(DataOutput dataOutput) {
        int iL0 = this.e ? 86400 : this.d.l0();
        int iY = this.g.Y();
        int iY2 = this.h.Y() - iY;
        int iY3 = this.i.Y() - iY;
        int iL = iL0 % 3600 == 0 ? this.e ? 24 : this.d.L() : 31;
        int i = iY % 900 == 0 ? (iY / 900) + 128 : 255;
        int i2 = (iY2 == 0 || iY2 == 1800 || iY2 == 3600) ? iY2 / 1800 : 3;
        int i3 = (iY3 == 0 || iY3 == 1800 || iY3 == 3600) ? iY3 / 1800 : 3;
        j$.time.c cVar = this.c;
        dataOutput.writeInt((this.a.o() << 28) + ((this.b + 32) << 22) + ((cVar == null ? 0 : cVar.o()) << 19) + (iL << 14) + (this.f.ordinal() << 12) + (i << 4) + (i2 << 2) + i3);
        if (iL == 31) {
            dataOutput.writeInt(iL0);
        }
        if (i == 255) {
            dataOutput.writeInt(iY);
        }
        if (i2 == 3) {
            dataOutput.writeInt(this.h.Y());
        }
        if (i3 == 3) {
            dataOutput.writeInt(this.i.Y());
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.a == eVar.a && this.b == eVar.b && this.c == eVar.c && this.f == eVar.f && this.d.equals(eVar.d) && this.e == eVar.e && this.g.equals(eVar.g) && this.h.equals(eVar.h) && this.i.equals(eVar.i);
    }

    public final int hashCode() {
        int iL0 = ((this.d.l0() + (this.e ? 1 : 0)) << 15) + (this.a.ordinal() << 11) + ((this.b + 32) << 5);
        j$.time.c cVar = this.c;
        return ((this.g.hashCode() ^ (this.f.ordinal() + (iL0 + ((cVar == null ? 7 : cVar.ordinal()) << 2)))) ^ this.h.hashCode()) ^ this.i.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TransitionRule[");
        sb.append(this.h.L(this.i) > 0 ? "Gap " : "Overlap ");
        sb.append(this.h);
        sb.append(" to ");
        sb.append(this.i);
        sb.append(", ");
        j$.time.c cVar = this.c;
        if (cVar != null) {
            byte b = this.b;
            if (b == -1) {
                sb.append(cVar.name());
                sb.append(" on or before last day of ");
                sb.append(this.a.name());
            } else if (b < 0) {
                sb.append(cVar.name());
                sb.append(" on or before last day minus ");
                sb.append((-this.b) - 1);
                sb.append(" of ");
                sb.append(this.a.name());
            } else {
                sb.append(cVar.name());
                sb.append(" on or after ");
                sb.append(this.a.name());
                sb.append(' ');
                sb.append((int) this.b);
            }
        } else {
            sb.append(this.a.name());
            sb.append(' ');
            sb.append((int) this.b);
        }
        sb.append(" at ");
        sb.append(this.e ? "24:00" : this.d.toString());
        sb.append(" ");
        sb.append(this.f);
        sb.append(", standard offset ");
        sb.append(this.g);
        sb.append(']');
        return sb.toString();
    }
}
