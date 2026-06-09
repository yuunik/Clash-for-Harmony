package j$.time.chrono;

import j$.time.DateTimeException;
import java.io.DataOutput;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class y implements m, Serializable {
    public static final y d;
    private static final y[] e;
    private static final long serialVersionUID = 1466499369062886794L;
    private final transient int a;
    private final transient j$.time.h b;
    private final transient String c;

    static {
        y yVar = new y(-1, j$.time.h.f0(1868, 1, 1), "Meiji");
        d = yVar;
        e = new y[]{yVar, new y(0, j$.time.h.f0(1912, 7, 30), "Taisho"), new y(1, j$.time.h.f0(1926, 12, 25), "Showa"), new y(2, j$.time.h.f0(1989, 1, 8), "Heisei"), new y(3, j$.time.h.f0(2019, 5, 1), "Reiwa")};
    }

    private y(int i, j$.time.h hVar, String str) {
        this.a = i;
        this.b = hVar;
        this.c = str;
    }

    static y p(j$.time.h hVar) {
        y yVar;
        if (hVar.b0(x.d)) {
            throw new DateTimeException("JapaneseDate before Meiji 6 are not supported");
        }
        int length = e.length;
        do {
            length--;
            if (length < 0) {
                return null;
            }
            yVar = e[length];
        } while (hVar.compareTo(yVar.b) < 0);
        return yVar;
    }

    static y q() {
        return e[r0.length - 1];
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public static y v(int i) {
        int i2 = (i + 2) - 1;
        if (i2 >= 0) {
            y[] yVarArr = e;
            if (i2 < yVarArr.length) {
                return yVarArr[i2];
            }
        }
        throw new DateTimeException("Invalid era: " + i);
    }

    static long w() {
        long jF = j$.time.temporal.a.DAY_OF_YEAR.C().f();
        for (y yVar : e) {
            jF = Math.min(jF, (yVar.b.M() - yVar.b.R()) + 1);
            if (yVar.s() != null) {
                jF = Math.min(jF, yVar.s().b.R() - 1);
            }
        }
        return jF;
    }

    private Object writeReplace() {
        return new E((byte) 5, this);
    }

    static long x() {
        int iA0 = (999999999 - q().b.a0()) + 1;
        int iA02 = e[0].b.a0();
        int i = 1;
        while (true) {
            y[] yVarArr = e;
            if (i >= yVarArr.length) {
                return iA0;
            }
            y yVar = yVarArr[i];
            iA0 = Math.min(iA0, (yVar.b.a0() - iA02) + 1);
            iA02 = yVar.b.a0();
            i++;
        }
    }

    public static y[] z() {
        y[] yVarArr = e;
        return (y[]) Arrays.copyOf(yVarArr, yVarArr.length);
    }

    final void C(DataOutput dataOutput) throws IOException {
        dataOutput.writeByte(this.a);
    }

    @Override // j$.time.chrono.m, j$.time.temporal.TemporalAccessor, j$.time.chrono.InterfaceC0052i
    public final j$.time.temporal.w j(j$.time.temporal.q qVar) {
        j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
        return qVar == aVar ? v.d.W(aVar) : super.j(qVar);
    }

    @Override // j$.time.chrono.m
    public final int o() {
        return this.a;
    }

    final j$.time.h r() {
        return this.b;
    }

    final y s() {
        if (this == q()) {
            return null;
        }
        return v(this.a + 1);
    }

    public final String toString() {
        return this.c;
    }
}
