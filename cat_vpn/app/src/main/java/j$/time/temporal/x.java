package j$.time.temporal;

import j$.time.chrono.InterfaceC0045b;

/* JADX INFO: loaded from: classes2.dex */
final class x implements q {
    private static final w f = w.j(1, 7);
    private static final w g = w.k(0, 4, 6);
    private static final w h = w.k(0, 52, 54);
    private static final w i = w.l(52, 53);
    private final String a;
    private final y b;
    private final u c;
    private final u d;
    private final w e;

    private x(String str, y yVar, u uVar, u uVar2, w wVar) {
        this.a = str;
        this.b = yVar;
        this.c = uVar;
        this.d = uVar2;
        this.e = wVar;
    }

    private static int a(int i2, int i3) {
        return ((i3 - 1) + (i2 + 7)) / 7;
    }

    private int b(TemporalAccessor temporalAccessor) {
        return Math.floorMod(temporalAccessor.k(a.DAY_OF_WEEK) - this.b.e().o(), 7) + 1;
    }

    private int c(TemporalAccessor temporalAccessor) {
        int iB = b(temporalAccessor);
        int iK = temporalAccessor.k(a.YEAR);
        a aVar = a.DAY_OF_YEAR;
        int iK2 = temporalAccessor.k(aVar);
        int iN = n(iK2, iB);
        int iA = a(iN, iK2);
        if (iA == 0) {
            return iK - 1;
        }
        return iA >= a(iN, this.b.f() + ((int) temporalAccessor.j(aVar).d())) ? iK + 1 : iK;
    }

    private long d(TemporalAccessor temporalAccessor) {
        int iB = b(temporalAccessor);
        int iK = temporalAccessor.k(a.DAY_OF_MONTH);
        return a(n(iK, iB), iK);
    }

    private int e(TemporalAccessor temporalAccessor) {
        int iB = b(temporalAccessor);
        a aVar = a.DAY_OF_YEAR;
        int iK = temporalAccessor.k(aVar);
        int iN = n(iK, iB);
        int iA = a(iN, iK);
        if (iA == 0) {
            return e(j$.time.chrono.l.G(temporalAccessor).s(temporalAccessor).a(iK, b.DAYS));
        }
        if (iA <= 50) {
            return iA;
        }
        int iA2 = a(iN, this.b.f() + ((int) temporalAccessor.j(aVar).d()));
        return iA >= iA2 ? (iA - iA2) + 1 : iA;
    }

    private long f(TemporalAccessor temporalAccessor) {
        int iB = b(temporalAccessor);
        int iK = temporalAccessor.k(a.DAY_OF_YEAR);
        return a(n(iK, iB), iK);
    }

    static x g(y yVar) {
        return new x("DayOfWeek", yVar, b.DAYS, b.WEEKS, f);
    }

    private InterfaceC0045b h(j$.time.chrono.l lVar, int i2, int i3, int i4) {
        InterfaceC0045b interfaceC0045bH = lVar.H(i2, 1, 1);
        int iN = n(1, b(interfaceC0045bH));
        int i5 = i4 - 1;
        return interfaceC0045bH.f(((Math.min(i3, a(iN, this.b.f() + interfaceC0045bH.M()) - 1) - 1) * 7) + i5 + (-iN), (u) b.DAYS);
    }

    static x i(y yVar) {
        return new x("WeekBasedYear", yVar, j.d, b.FOREVER, a.YEAR.C());
    }

    static x j(y yVar) {
        return new x("WeekOfMonth", yVar, b.WEEKS, b.MONTHS, g);
    }

    static x k(y yVar) {
        return new x("WeekOfWeekBasedYear", yVar, b.WEEKS, j.d, i);
    }

    private w l(TemporalAccessor temporalAccessor, a aVar) {
        int iN = n(temporalAccessor.k(aVar), b(temporalAccessor));
        w wVarJ = temporalAccessor.j(aVar);
        return w.j(a(iN, (int) wVarJ.e()), a(iN, (int) wVarJ.d()));
    }

    private w m(TemporalAccessor temporalAccessor) {
        a aVar = a.DAY_OF_YEAR;
        if (!temporalAccessor.g(aVar)) {
            return h;
        }
        int iB = b(temporalAccessor);
        int iK = temporalAccessor.k(aVar);
        int iN = n(iK, iB);
        int iA = a(iN, iK);
        if (iA == 0) {
            return m(j$.time.chrono.l.G(temporalAccessor).s(temporalAccessor).a(iK + 7, b.DAYS));
        }
        return iA >= a(iN, this.b.f() + ((int) temporalAccessor.j(aVar).d())) ? m(j$.time.chrono.l.G(temporalAccessor).s(temporalAccessor).f((r0 - iK) + 1 + 7, (u) b.DAYS)) : w.j(1L, r1 - 1);
    }

    private int n(int i2, int i3) {
        int iFloorMod = Math.floorMod(i2 - i3, 7);
        return iFloorMod + 1 > this.b.f() ? 7 - iFloorMod : -iFloorMod;
    }

    @Override // j$.time.temporal.q
    public final w C() {
        return this.e;
    }

    @Override // j$.time.temporal.q
    public final boolean J() {
        return false;
    }

    @Override // j$.time.temporal.q
    public final w L(TemporalAccessor temporalAccessor) {
        b bVar = b.WEEKS;
        u uVar = this.d;
        if (uVar == bVar) {
            return this.e;
        }
        if (uVar == b.MONTHS) {
            return l(temporalAccessor, a.DAY_OF_MONTH);
        }
        if (uVar == b.YEARS) {
            return l(temporalAccessor, a.DAY_OF_YEAR);
        }
        if (uVar == y.h) {
            return m(temporalAccessor);
        }
        if (uVar == b.FOREVER) {
            return a.YEAR.C();
        }
        throw new IllegalStateException("unreachable, rangeUnit: " + uVar + ", this: " + this);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x011d  */
    @Override // j$.time.temporal.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final j$.time.temporal.TemporalAccessor R(java.util.Map r18, j$.time.temporal.TemporalAccessor r19, j$.time.format.F r20) {
        /*
            Method dump skipped, instruction units count: 561
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j$.time.temporal.x.R(java.util.Map, j$.time.temporal.TemporalAccessor, j$.time.format.F):j$.time.temporal.TemporalAccessor");
    }

    @Override // j$.time.temporal.q
    public final boolean Y(TemporalAccessor temporalAccessor) {
        a aVar;
        if (!temporalAccessor.g(a.DAY_OF_WEEK)) {
            return false;
        }
        b bVar = b.WEEKS;
        u uVar = this.d;
        if (uVar == bVar) {
            return true;
        }
        if (uVar == b.MONTHS) {
            aVar = a.DAY_OF_MONTH;
        } else if (uVar == b.YEARS || uVar == y.h) {
            aVar = a.DAY_OF_YEAR;
        } else {
            if (uVar != b.FOREVER) {
                return false;
            }
            aVar = a.YEAR;
        }
        return temporalAccessor.g(aVar);
    }

    @Override // j$.time.temporal.q
    public final boolean o() {
        return true;
    }

    @Override // j$.time.temporal.q
    public final m p(m mVar, long j) {
        if (this.e.a(j, this) == mVar.k(this)) {
            return mVar;
        }
        if (this.d != b.FOREVER) {
            return mVar.f(r0 - r1, this.c);
        }
        y yVar = this.b;
        return h(j$.time.chrono.l.G(mVar), (int) j, mVar.k(yVar.e), mVar.k(yVar.c));
    }

    @Override // j$.time.temporal.q
    public final long r(TemporalAccessor temporalAccessor) {
        int iC;
        b bVar = b.WEEKS;
        u uVar = this.d;
        if (uVar == bVar) {
            iC = b(temporalAccessor);
        } else {
            if (uVar == b.MONTHS) {
                return d(temporalAccessor);
            }
            if (uVar == b.YEARS) {
                return f(temporalAccessor);
            }
            if (uVar == y.h) {
                iC = e(temporalAccessor);
            } else {
                if (uVar != b.FOREVER) {
                    throw new IllegalStateException("unreachable, rangeUnit: " + uVar + ", this: " + this);
                }
                iC = c(temporalAccessor);
            }
        }
        return iC;
    }

    public final String toString() {
        return this.a + "[" + this.b.toString() + "]";
    }
}
