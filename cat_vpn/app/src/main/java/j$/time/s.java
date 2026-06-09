package j$.time;

import j$.time.chrono.InterfaceC0045b;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public final class s implements Serializable {
    public static final s d = new s(0, 0, 0);
    private static final long serialVersionUID = -3587258372562876L;
    private final int a;
    private final int b;
    private final int c;

    static {
        Pattern.compile("([-+]?)P(?:([-+]?[0-9]+)Y)?(?:([-+]?[0-9]+)M)?(?:([-+]?[0-9]+)W)?(?:([-+]?[0-9]+)D)?", 2);
        d.b(new Object[]{j$.time.temporal.b.YEARS, j$.time.temporal.b.MONTHS, j$.time.temporal.b.DAYS});
    }

    private s(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public static s c(int i) {
        return (0 | i) == 0 ? d : new s(0, 0, i);
    }

    static s d(DataInput dataInput) throws IOException {
        int i = dataInput.readInt();
        int i2 = dataInput.readInt();
        int i3 = dataInput.readInt();
        return ((i | i2) | i3) == 0 ? d : new s(i, i2, i3);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new t((byte) 14, this);
    }

    public final j$.time.temporal.m a(InterfaceC0045b interfaceC0045b) {
        long jE;
        j$.time.temporal.b bVar;
        InterfaceC0045b interfaceC0045bF;
        Objects.requireNonNull(interfaceC0045b, "temporal");
        j$.time.chrono.l lVar = (j$.time.chrono.l) interfaceC0045b.b(j$.time.temporal.s.a());
        if (lVar != null && !j$.time.chrono.s.d.equals(lVar)) {
            throw new DateTimeException("Chronology mismatch, expected: ISO, actual: " + lVar.getId());
        }
        if (this.b == 0) {
            int i = this.a;
            interfaceC0045bF = interfaceC0045b;
            if (i != 0) {
                jE = i;
                bVar = j$.time.temporal.b.YEARS;
                interfaceC0045bF = interfaceC0045b.f(jE, (j$.time.temporal.u) bVar);
            }
        } else {
            jE = e();
            interfaceC0045bF = interfaceC0045b;
            if (jE != 0) {
                bVar = j$.time.temporal.b.MONTHS;
                interfaceC0045bF = interfaceC0045b.f(jE, (j$.time.temporal.u) bVar);
            }
        }
        int i2 = this.c;
        return i2 != 0 ? interfaceC0045bF.f(i2, (j$.time.temporal.u) j$.time.temporal.b.DAYS) : interfaceC0045bF;
    }

    public final int b() {
        return this.c;
    }

    public final long e() {
        return (((long) this.a) * 12) + ((long) this.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return this.a == sVar.a && this.b == sVar.b && this.c == sVar.c;
    }

    final void f(DataOutput dataOutput) throws IOException {
        dataOutput.writeInt(this.a);
        dataOutput.writeInt(this.b);
        dataOutput.writeInt(this.c);
    }

    public final int hashCode() {
        return Integer.rotateLeft(this.c, 16) + Integer.rotateLeft(this.b, 8) + this.a;
    }

    public final String toString() {
        if (this == d) {
            return "P0D";
        }
        StringBuilder sb = new StringBuilder("P");
        int i = this.a;
        if (i != 0) {
            sb.append(i);
            sb.append('Y');
        }
        int i2 = this.b;
        if (i2 != 0) {
            sb.append(i2);
            sb.append('M');
        }
        int i3 = this.c;
        if (i3 != 0) {
            sb.append(i3);
            sb.append('D');
        }
        return sb.toString();
    }
}
