package j$.time.format;

import j$.time.chrono.InterfaceC0045b;
import java.util.Objects;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
final class r extends l {
    static final j$.time.h i = j$.time.h.f0(2000, 1, 1);
    private final int g;
    private final InterfaceC0045b h;

    private r(j$.time.temporal.q qVar, int i2, int i3, int i4, InterfaceC0045b interfaceC0045b, int i5) {
        super(qVar, i2, i3, G.NOT_NEGATIVE, i5);
        this.g = i4;
        this.h = interfaceC0045b;
    }

    r(j$.time.temporal.q qVar, j$.time.h hVar) {
        this(qVar, 2, 2, 0, hVar, 0);
    }

    /* synthetic */ r(j$.time.temporal.q qVar, j$.time.h hVar, int i2) {
        this(qVar, 2, 2, 0, hVar, i2);
    }

    @Override // j$.time.format.l
    final long b(A a, long j) {
        long jAbs = Math.abs(j);
        InterfaceC0045b interfaceC0045b = this.h;
        long jK = interfaceC0045b != null ? j$.time.chrono.l.G(a.d()).s(interfaceC0045b).k(this.a) : this.g;
        long[] jArr = l.f;
        if (j >= jK) {
            long j2 = jArr[this.b];
            if (j < jK + j2) {
                return jAbs % j2;
            }
        }
        return jAbs % jArr[this.c];
    }

    @Override // j$.time.format.l
    final boolean c(y yVar) {
        if (yVar.l()) {
            return super.c(yVar);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [j$.time.format.q] */
    @Override // j$.time.format.l
    final int d(final y yVar, final long j, final int i2, final int i3) {
        int iK;
        InterfaceC0045b interfaceC0045b = this.h;
        if (interfaceC0045b != null) {
            iK = yVar.h().s(interfaceC0045b).k(this.a);
            yVar.a(new Consumer() { // from class: j$.time.format.q
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    this.a.d(yVar, j, i2, i3);
                }
            });
        } else {
            iK = this.g;
        }
        int i4 = i3 - i2;
        int i5 = this.b;
        if (i4 == i5 && j >= 0) {
            long j2 = l.f[i5];
            long j3 = iK;
            long j4 = j3 - (j3 % j2);
            j = iK > 0 ? j4 + j : j4 - j;
            if (j < j3) {
                j += j2;
            }
        }
        return yVar.o(this.a, j, i2, i3);
    }

    @Override // j$.time.format.l
    final l e() {
        return this.e == -1 ? this : new r(this.a, this.b, this.c, this.g, this.h, -1);
    }

    @Override // j$.time.format.l
    final l f(int i2) {
        return new r(this.a, this.b, this.c, this.g, this.h, this.e + i2);
    }

    @Override // j$.time.format.l
    public final String toString() {
        Object objValueOf = Integer.valueOf(this.g);
        InterfaceC0045b interfaceC0045b = this.h;
        if (interfaceC0045b != null) {
            objValueOf = interfaceC0045b;
        } else {
            Objects.requireNonNull(objValueOf, "defaultObj");
        }
        return "ReducedValue(" + this.a + "," + this.b + "," + this.c + "," + objValueOf + ")";
    }
}
