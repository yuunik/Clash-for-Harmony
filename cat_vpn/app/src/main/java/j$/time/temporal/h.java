package j$.time.temporal;

import j$.time.DateTimeException;
import j$.time.format.F;
import java.util.HashMap;
import java.util.Map;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
abstract class h implements q {
    public static final h DAY_OF_QUARTER;
    public static final h QUARTER_OF_YEAR;
    public static final h WEEK_BASED_YEAR;
    public static final h WEEK_OF_WEEK_BASED_YEAR;
    private static final int[] a;
    private static final /* synthetic */ h[] b;

    static {
        h hVar = new h() { // from class: j$.time.temporal.d
            @Override // j$.time.temporal.q
            public final w C() {
                return w.l(90L, 92L);
            }

            @Override // j$.time.temporal.q
            public final w L(TemporalAccessor temporalAccessor) {
                if (!Y(temporalAccessor)) {
                    throw new v("Unsupported field: DayOfQuarter");
                }
                long jH = temporalAccessor.h(h.QUARTER_OF_YEAR);
                if (jH == 1) {
                    return j$.time.chrono.s.d.E(temporalAccessor.h(a.YEAR)) ? w.j(1L, 91L) : w.j(1L, 90L);
                }
                return jH == 2 ? w.j(1L, 91L) : (jH == 3 || jH == 4) ? w.j(1L, 92L) : C();
            }

            @Override // j$.time.temporal.q
            public final TemporalAccessor R(Map map, TemporalAccessor temporalAccessor, F f) {
                long jSubtractExact;
                j$.time.h hVarL0;
                a aVar = a.YEAR;
                HashMap map2 = (HashMap) map;
                Long l = (Long) map2.get(aVar);
                q qVar = h.QUARTER_OF_YEAR;
                Long l2 = (Long) map2.get(qVar);
                if (l == null || l2 == null) {
                    return null;
                }
                int iA0 = aVar.a0(l.longValue());
                long jLongValue = ((Long) map2.get(h.DAY_OF_QUARTER)).longValue();
                if (!j.a(temporalAccessor)) {
                    throw new DateTimeException("Resolve requires IsoChronology");
                }
                if (f == F.LENIENT) {
                    hVarL0 = j$.time.h.f0(iA0, 1, 1).l0(Math.multiplyExact(Math.subtractExact(l2.longValue(), 1L), 3));
                    jSubtractExact = Math.subtractExact(jLongValue, 1L);
                } else {
                    j$.time.h hVarF0 = j$.time.h.f0(iA0, ((qVar.C().a(l2.longValue(), qVar) - 1) * 3) + 1, 1);
                    if (jLongValue < 1 || jLongValue > 90) {
                        (f == F.STRICT ? L(hVarF0) : C()).b(jLongValue, this);
                    }
                    jSubtractExact = jLongValue - 1;
                    hVarL0 = hVarF0;
                }
                map2.remove(this);
                map2.remove(aVar);
                map2.remove(qVar);
                return hVarL0.k0(jSubtractExact);
            }

            @Override // j$.time.temporal.q
            public final boolean Y(TemporalAccessor temporalAccessor) {
                return temporalAccessor.g(a.DAY_OF_YEAR) && temporalAccessor.g(a.MONTH_OF_YEAR) && temporalAccessor.g(a.YEAR) && j.a(temporalAccessor);
            }

            @Override // j$.time.temporal.q
            public final m p(m mVar, long j) {
                long jR = r(mVar);
                C().b(j, this);
                a aVar = a.DAY_OF_YEAR;
                return mVar.c((j - jR) + mVar.h(aVar), aVar);
            }

            @Override // j$.time.temporal.q
            public final long r(TemporalAccessor temporalAccessor) {
                if (!Y(temporalAccessor)) {
                    throw new v("Unsupported field: DayOfQuarter");
                }
                return temporalAccessor.k(a.DAY_OF_YEAR) - h.a[((temporalAccessor.k(a.MONTH_OF_YEAR) - 1) / 3) + (j$.time.chrono.s.d.E(temporalAccessor.h(a.YEAR)) ? 4 : 0)];
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "DayOfQuarter";
            }
        };
        DAY_OF_QUARTER = hVar;
        h hVar2 = new h() { // from class: j$.time.temporal.e
            @Override // j$.time.temporal.q
            public final w C() {
                return w.j(1L, 4L);
            }

            @Override // j$.time.temporal.q
            public final w L(TemporalAccessor temporalAccessor) {
                if (Y(temporalAccessor)) {
                    return C();
                }
                throw new v("Unsupported field: QuarterOfYear");
            }

            @Override // j$.time.temporal.q
            public final boolean Y(TemporalAccessor temporalAccessor) {
                return temporalAccessor.g(a.MONTH_OF_YEAR) && j.a(temporalAccessor);
            }

            @Override // j$.time.temporal.q
            public final m p(m mVar, long j) {
                long jR = r(mVar);
                C().b(j, this);
                a aVar = a.MONTH_OF_YEAR;
                return mVar.c(((j - jR) * 3) + mVar.h(aVar), aVar);
            }

            @Override // j$.time.temporal.q
            public final long r(TemporalAccessor temporalAccessor) {
                if (Y(temporalAccessor)) {
                    return (temporalAccessor.h(a.MONTH_OF_YEAR) + 2) / 3;
                }
                throw new v("Unsupported field: QuarterOfYear");
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "QuarterOfYear";
            }
        };
        QUARTER_OF_YEAR = hVar2;
        h hVar3 = new h() { // from class: j$.time.temporal.f
            @Override // j$.time.temporal.q
            public final w C() {
                return w.l(52L, 53L);
            }

            @Override // j$.time.temporal.q
            public final w L(TemporalAccessor temporalAccessor) {
                if (Y(temporalAccessor)) {
                    return h.e0(j$.time.h.C(temporalAccessor));
                }
                throw new v("Unsupported field: WeekOfWeekBasedYear");
            }

            @Override // j$.time.temporal.q
            public final TemporalAccessor R(Map map, TemporalAccessor temporalAccessor, F f) {
                j$.time.h hVarC;
                long j;
                j$.time.h hVarM0;
                long j2;
                q qVar = h.WEEK_BASED_YEAR;
                HashMap map2 = (HashMap) map;
                Long l = (Long) map2.get(qVar);
                a aVar = a.DAY_OF_WEEK;
                Long l2 = (Long) map2.get(aVar);
                if (l == null || l2 == null) {
                    return null;
                }
                int iA = qVar.C().a(l.longValue(), qVar);
                long jLongValue = ((Long) map2.get(h.WEEK_OF_WEEK_BASED_YEAR)).longValue();
                if (!j.a(temporalAccessor)) {
                    throw new DateTimeException("Resolve requires IsoChronology");
                }
                j$.time.h hVarF0 = j$.time.h.f0(iA, 1, 4);
                if (f == F.LENIENT) {
                    long jLongValue2 = l2.longValue();
                    if (jLongValue2 > 7) {
                        j2 = jLongValue2 - 1;
                        hVarM0 = hVarF0.m0(j2 / 7);
                    } else {
                        j = 1;
                        if (jLongValue2 < 1) {
                            hVarM0 = hVarF0.m0(Math.subtractExact(jLongValue2, 7L) / 7);
                            j2 = jLongValue2 + 6;
                        }
                        hVarC = hVarF0.m0(Math.subtractExact(jLongValue, j)).c(jLongValue2, aVar);
                    }
                    hVarF0 = hVarM0;
                    j = 1;
                    jLongValue2 = (j2 % 7) + 1;
                    hVarC = hVarF0.m0(Math.subtractExact(jLongValue, j)).c(jLongValue2, aVar);
                } else {
                    int iA0 = aVar.a0(l2.longValue());
                    if (jLongValue < 1 || jLongValue > 52) {
                        (f == F.STRICT ? h.e0(hVarF0) : C()).b(jLongValue, this);
                    }
                    hVarC = hVarF0.m0(jLongValue - 1).c(iA0, aVar);
                }
                map2.remove(this);
                map2.remove(qVar);
                map2.remove(aVar);
                return hVarC;
            }

            @Override // j$.time.temporal.q
            public final boolean Y(TemporalAccessor temporalAccessor) {
                return temporalAccessor.g(a.EPOCH_DAY) && j.a(temporalAccessor);
            }

            @Override // j$.time.temporal.q
            public final m p(m mVar, long j) {
                C().b(j, this);
                return mVar.f(Math.subtractExact(j, r(mVar)), b.WEEKS);
            }

            @Override // j$.time.temporal.q
            public final long r(TemporalAccessor temporalAccessor) {
                if (Y(temporalAccessor)) {
                    return h.b0(j$.time.h.C(temporalAccessor));
                }
                throw new v("Unsupported field: WeekOfWeekBasedYear");
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "WeekOfWeekBasedYear";
            }
        };
        WEEK_OF_WEEK_BASED_YEAR = hVar3;
        h hVar4 = new h() { // from class: j$.time.temporal.g
            @Override // j$.time.temporal.q
            public final w C() {
                return a.YEAR.C();
            }

            @Override // j$.time.temporal.q
            public final w L(TemporalAccessor temporalAccessor) {
                if (Y(temporalAccessor)) {
                    return C();
                }
                throw new v("Unsupported field: WeekBasedYear");
            }

            @Override // j$.time.temporal.q
            public final boolean Y(TemporalAccessor temporalAccessor) {
                return temporalAccessor.g(a.EPOCH_DAY) && j.a(temporalAccessor);
            }

            @Override // j$.time.temporal.q
            public final m p(m mVar, long j) {
                if (!Y(mVar)) {
                    throw new v("Unsupported field: WeekBasedYear");
                }
                int iA = C().a(j, h.WEEK_BASED_YEAR);
                j$.time.h hVarC = j$.time.h.C(mVar);
                int iK = hVarC.k(a.DAY_OF_WEEK);
                int iB0 = h.b0(hVarC);
                if (iB0 == 53 && h.g0(iA) == 52) {
                    iB0 = 52;
                }
                return mVar.l(j$.time.h.f0(iA, 1, 4).k0(((iB0 - 1) * 7) + (iK - r6.k(r0))));
            }

            @Override // j$.time.temporal.q
            public final long r(TemporalAccessor temporalAccessor) {
                if (Y(temporalAccessor)) {
                    return h.f0(j$.time.h.C(temporalAccessor));
                }
                throw new v("Unsupported field: WeekBasedYear");
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "WeekBasedYear";
            }
        };
        WEEK_BASED_YEAR = hVar4;
        b = new h[]{hVar, hVar2, hVar3, hVar4};
        a = new int[]{0, 90, 181, 273, 0, 91, 182, 274};
    }

    h(String str, int i) {
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static int b0(j$.time.h r5) {
        /*
            j$.time.c r0 = r5.L()
            int r0 = r0.ordinal()
            int r1 = r5.R()
            r2 = 1
            int r1 = r1 - r2
            int r0 = 3 - r0
            int r0 = r0 + r1
            int r3 = r0 / 7
            int r3 = r3 * 7
            int r0 = r0 - r3
            r3 = -3
            int r0 = r0 + r3
            if (r0 >= r3) goto L1c
            int r0 = r0 + 7
        L1c:
            if (r1 >= r0) goto L3f
            r0 = 180(0xb4, float:2.52E-43)
            j$.time.h r5 = r5.r0(r0)
            r0 = -1
            j$.time.h r5 = r5.n0(r0)
            int r5 = f0(r5)
            int r5 = g0(r5)
            long r0 = (long) r5
            r2 = 1
            j$.time.temporal.w r5 = j$.time.temporal.w.j(r2, r0)
            long r0 = r5.d()
            int r5 = (int) r0
            goto L5b
        L3f:
            int r1 = r1 - r0
            int r1 = r1 / 7
            int r1 = r1 + r2
            r4 = 53
            if (r1 != r4) goto L59
            if (r0 == r3) goto L55
            r3 = -2
            if (r0 != r3) goto L53
            boolean r5 = r5.P()
            if (r5 == 0) goto L53
            goto L55
        L53:
            r5 = 0
            goto L56
        L55:
            r5 = r2
        L56:
            if (r5 != 0) goto L59
            goto L5a
        L59:
            r2 = r1
        L5a:
            r5 = r2
        L5b:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: j$.time.temporal.h.b0(j$.time.h):int");
    }

    static w e0(j$.time.h hVar) {
        return w.j(1L, g0(f0(hVar)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int f0(j$.time.h hVar) {
        int iA0 = hVar.a0();
        int iR = hVar.R();
        if (iR <= 3) {
            return iR - hVar.L().ordinal() < -2 ? iA0 - 1 : iA0;
        }
        if (iR >= 363) {
            return ((iR - 363) - (hVar.P() ? 1 : 0)) - hVar.L().ordinal() >= 0 ? iA0 + 1 : iA0;
        }
        return iA0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int g0(int i) {
        j$.time.h hVarF0 = j$.time.h.f0(i, 1, 1);
        if (hVarF0.L() != j$.time.c.THURSDAY) {
            return (hVarF0.L() == j$.time.c.WEDNESDAY && hVarF0.P()) ? 53 : 52;
        }
        return 53;
    }

    public static h valueOf(String str) {
        return (h) Enum.valueOf(h.class, str);
    }

    public static h[] values() {
        return (h[]) b.clone();
    }

    @Override // j$.time.temporal.q
    public final boolean J() {
        return false;
    }

    @Override // j$.time.temporal.q
    public final boolean o() {
        return true;
    }
}
