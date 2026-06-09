package j$.time.chrono;

import java.io.Serializable;

/* JADX INFO: renamed from: j$.time.chrono.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
abstract class AbstractC0047d implements InterfaceC0045b, j$.time.temporal.m, j$.time.temporal.n, Serializable {
    private static final long serialVersionUID = 6282433883239719096L;

    AbstractC0047d() {
    }

    static InterfaceC0045b p(l lVar, j$.time.temporal.m mVar) {
        InterfaceC0045b interfaceC0045b = (InterfaceC0045b) mVar;
        AbstractC0044a abstractC0044a = (AbstractC0044a) lVar;
        if (abstractC0044a.equals(interfaceC0045b.i())) {
            return interfaceC0045b;
        }
        throw new ClassCastException("Chronology mismatch, expected: " + abstractC0044a.getId() + ", actual: " + interfaceC0045b.i().getId());
    }

    @Override // j$.time.chrono.InterfaceC0045b
    public InterfaceC0045b B(j$.time.s sVar) {
        return p(i(), sVar.a(this));
    }

    abstract InterfaceC0045b C(long j);

    abstract InterfaceC0045b J(long j);

    @Override // j$.time.temporal.m, j$.time.chrono.InterfaceC0052i
    public InterfaceC0045b a(long j, j$.time.temporal.b bVar) {
        return super.a(j, bVar);
    }

    @Override // j$.time.temporal.m
    public InterfaceC0045b c(long j, j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            throw new j$.time.temporal.v(j$.time.b.a("Unsupported field: ", qVar));
        }
        return p(i(), qVar.p(this, j));
    }

    @Override // j$.time.chrono.InterfaceC0045b
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof InterfaceC0045b) && compareTo((InterfaceC0045b) obj) == 0;
    }

    @Override // j$.time.temporal.m
    public InterfaceC0045b f(long j, j$.time.temporal.u uVar) {
        boolean z = uVar instanceof j$.time.temporal.b;
        if (!z) {
            if (!z) {
                return p(i(), uVar.p(this, j));
            }
            throw new j$.time.temporal.v("Unsupported unit: " + uVar);
        }
        switch (AbstractC0046c.a[((j$.time.temporal.b) uVar).ordinal()]) {
            case 1:
                return r(j);
            case 2:
                return r(Math.multiplyExact(j, 7));
            case 3:
                return C(j);
            case 4:
                return J(j);
            case 5:
                return J(Math.multiplyExact(j, 10));
            case 6:
                return J(Math.multiplyExact(j, 100));
            case 7:
                return J(Math.multiplyExact(j, 1000));
            case 8:
                j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
                return c(Math.addExact(h(aVar), j), (j$.time.temporal.q) aVar);
            default:
                throw new j$.time.temporal.v("Unsupported unit: " + uVar);
        }
    }

    @Override // j$.time.chrono.InterfaceC0045b
    public int hashCode() {
        long jU = u();
        return ((int) (jU ^ (jU >>> 32))) ^ ((AbstractC0044a) i()).hashCode();
    }

    @Override // j$.time.temporal.m, j$.time.chrono.InterfaceC0052i
    public InterfaceC0045b l(j$.time.temporal.n nVar) {
        return p(i(), nVar.d(this));
    }

    abstract InterfaceC0045b r(long j);

    @Override // j$.time.chrono.InterfaceC0045b
    public String toString() {
        long jH = h(j$.time.temporal.a.YEAR_OF_ERA);
        long jH2 = h(j$.time.temporal.a.MONTH_OF_YEAR);
        long jH3 = h(j$.time.temporal.a.DAY_OF_MONTH);
        StringBuilder sb = new StringBuilder(30);
        sb.append(((AbstractC0044a) i()).getId());
        sb.append(" ");
        sb.append(t());
        sb.append(" ");
        sb.append(jH);
        sb.append(jH2 < 10 ? "-0" : "-");
        sb.append(jH2);
        sb.append(jH3 >= 10 ? "-" : "-0");
        sb.append(jH3);
        return sb.toString();
    }
}
