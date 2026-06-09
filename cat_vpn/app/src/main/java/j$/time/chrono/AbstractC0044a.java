package j$.time.chrono;

import j$.time.DateTimeException;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.ServiceLoader;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: j$.time.chrono.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0044a implements l {
    private static final ConcurrentHashMap a = new ConcurrentHashMap();
    private static final ConcurrentHashMap b = new ConcurrentHashMap();
    public static final /* synthetic */ int c = 0;

    static {
        new Locale("ja", "JP", "JP");
    }

    protected AbstractC0044a() {
    }

    static l C(AbstractC0044a abstractC0044a, String str) {
        String strV;
        l lVar = (l) a.putIfAbsent(str, abstractC0044a);
        if (lVar == null && (strV = abstractC0044a.V()) != null) {
            b.putIfAbsent(strV, abstractC0044a);
        }
        return lVar;
    }

    static InterfaceC0045b J(InterfaceC0045b interfaceC0045b, long j, long j2, long j3) {
        long j4;
        InterfaceC0045b interfaceC0045bF = interfaceC0045b.f(j, (j$.time.temporal.u) j$.time.temporal.b.MONTHS);
        j$.time.temporal.b bVar = j$.time.temporal.b.WEEKS;
        InterfaceC0045b interfaceC0045bF2 = interfaceC0045bF.f(j2, (j$.time.temporal.u) bVar);
        if (j3 <= 7) {
            if (j3 < 1) {
                interfaceC0045bF2 = interfaceC0045bF2.f(Math.subtractExact(j3, 7L) / 7, (j$.time.temporal.u) bVar);
                j4 = j3 + 6;
            }
            return interfaceC0045bF2.l(new j$.time.temporal.o(j$.time.c.p((int) j3).o(), 0));
        }
        j4 = j3 - 1;
        interfaceC0045bF2 = interfaceC0045bF2.f(j4 / 7, (j$.time.temporal.u) bVar);
        j3 = (j4 % 7) + 1;
        return interfaceC0045bF2.l(new j$.time.temporal.o(j$.time.c.p((int) j3).o(), 0));
    }

    static void o(Map map, j$.time.temporal.a aVar, long j) {
        HashMap map2 = (HashMap) map;
        Long l = (Long) map2.get(aVar);
        if (l == null || l.longValue() == j) {
            map2.put(aVar, Long.valueOf(j));
            return;
        }
        throw new DateTimeException("Conflict found: " + aVar + " " + l + " differs from " + aVar + " " + j);
    }

    static l r(String str) {
        boolean z;
        Objects.requireNonNull(str, "id");
        do {
            ConcurrentHashMap concurrentHashMap = a;
            l lVar = (l) concurrentHashMap.get(str);
            if (lVar == null) {
                lVar = (l) b.get(str);
            }
            if (lVar != null) {
                return lVar;
            }
            if (concurrentHashMap.get("ISO") == null) {
                o oVar = o.o;
                C(oVar, oVar.getId());
                v vVar = v.d;
                C(vVar, vVar.getId());
                A a2 = A.d;
                C(a2, a2.getId());
                G g = G.d;
                C(g, g.getId());
                for (AbstractC0044a abstractC0044a : ServiceLoader.load(AbstractC0044a.class, null)) {
                    if (!abstractC0044a.getId().equals("ISO")) {
                        C(abstractC0044a, abstractC0044a.getId());
                    }
                }
                s sVar = s.d;
                C(sVar, sVar.getId());
                z = true;
            } else {
                z = false;
            }
        } while (z);
        for (l lVar2 : ServiceLoader.load(l.class)) {
            if (str.equals(lVar2.getId()) || str.equals(lVar2.V())) {
                return lVar2;
            }
        }
        throw new DateTimeException("Unknown chronology: ".concat(str));
    }

    void L(Map map, j$.time.format.F f) {
        j$.time.temporal.a aVar = j$.time.temporal.a.PROLEPTIC_MONTH;
        HashMap map2 = (HashMap) map;
        Long l = (Long) map2.remove(aVar);
        if (l != null) {
            if (f != j$.time.format.F.LENIENT) {
                aVar.b0(l.longValue());
            }
            InterfaceC0045b interfaceC0045bC = O().c(1L, (j$.time.temporal.q) j$.time.temporal.a.DAY_OF_MONTH).c(l.longValue(), (j$.time.temporal.q) aVar);
            o(map2, j$.time.temporal.a.MONTH_OF_YEAR, interfaceC0045bC.k(r0));
            o(map2, j$.time.temporal.a.YEAR, interfaceC0045bC.k(r0));
        }
    }

    InterfaceC0045b R(Map map, j$.time.format.F f) {
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR;
        HashMap map2 = (HashMap) map;
        int iA = W(aVar).a(((Long) map2.remove(aVar)).longValue(), aVar);
        if (f == j$.time.format.F.LENIENT) {
            long jSubtractExact = Math.subtractExact(((Long) map2.remove(j$.time.temporal.a.MONTH_OF_YEAR)).longValue(), 1L);
            return H(iA, 1, 1).f(jSubtractExact, (j$.time.temporal.u) j$.time.temporal.b.MONTHS).f(Math.subtractExact(((Long) map2.remove(j$.time.temporal.a.DAY_OF_MONTH)).longValue(), 1L), (j$.time.temporal.u) j$.time.temporal.b.DAYS);
        }
        j$.time.temporal.a aVar2 = j$.time.temporal.a.MONTH_OF_YEAR;
        int iA2 = W(aVar2).a(((Long) map2.remove(aVar2)).longValue(), aVar2);
        j$.time.temporal.a aVar3 = j$.time.temporal.a.DAY_OF_MONTH;
        int iA3 = W(aVar3).a(((Long) map2.remove(aVar3)).longValue(), aVar3);
        if (f != j$.time.format.F.SMART) {
            return H(iA, iA2, iA3);
        }
        try {
            return H(iA, iA2, iA3);
        } catch (DateTimeException unused) {
            return H(iA, iA2, 1).l(new j$.time.temporal.p());
        }
    }

    @Override // j$.time.chrono.l
    public InterfaceC0045b T(Map map, j$.time.format.F f) {
        j$.time.temporal.a aVar = j$.time.temporal.a.EPOCH_DAY;
        HashMap map2 = (HashMap) map;
        if (map2.containsKey(aVar)) {
            return q(((Long) map2.remove(aVar)).longValue());
        }
        L(map2, f);
        InterfaceC0045b interfaceC0045bY = Y(map2, f);
        if (interfaceC0045bY != null) {
            return interfaceC0045bY;
        }
        j$.time.temporal.a aVar2 = j$.time.temporal.a.YEAR;
        if (!map2.containsKey(aVar2)) {
            return null;
        }
        j$.time.temporal.a aVar3 = j$.time.temporal.a.MONTH_OF_YEAR;
        int i = 0;
        if (map2.containsKey(aVar3)) {
            if (map2.containsKey(j$.time.temporal.a.DAY_OF_MONTH)) {
                return R(map2, f);
            }
            j$.time.temporal.a aVar4 = j$.time.temporal.a.ALIGNED_WEEK_OF_MONTH;
            if (map2.containsKey(aVar4)) {
                j$.time.temporal.a aVar5 = j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_MONTH;
                if (map2.containsKey(aVar5)) {
                    int iA = W(aVar2).a(((Long) map2.remove(aVar2)).longValue(), aVar2);
                    if (f == j$.time.format.F.LENIENT) {
                        long jSubtractExact = Math.subtractExact(((Long) map2.remove(aVar3)).longValue(), 1L);
                        return H(iA, 1, 1).f(jSubtractExact, j$.time.temporal.b.MONTHS).f(Math.subtractExact(((Long) map2.remove(aVar4)).longValue(), 1L), j$.time.temporal.b.WEEKS).f(Math.subtractExact(((Long) map2.remove(aVar5)).longValue(), 1L), j$.time.temporal.b.DAYS);
                    }
                    int iA2 = W(aVar3).a(((Long) map2.remove(aVar3)).longValue(), aVar3);
                    int iA3 = W(aVar4).a(((Long) map2.remove(aVar4)).longValue(), aVar4);
                    InterfaceC0045b interfaceC0045bF = H(iA, iA2, 1).f((W(aVar5).a(((Long) map2.remove(aVar5)).longValue(), aVar5) - 1) + ((iA3 - 1) * 7), j$.time.temporal.b.DAYS);
                    if (f != j$.time.format.F.STRICT || interfaceC0045bF.k(aVar3) == iA2) {
                        return interfaceC0045bF;
                    }
                    throw new DateTimeException("Strict mode rejected resolved date as it is in a different month");
                }
                j$.time.temporal.a aVar6 = j$.time.temporal.a.DAY_OF_WEEK;
                if (map2.containsKey(aVar6)) {
                    int iA4 = W(aVar2).a(((Long) map2.remove(aVar2)).longValue(), aVar2);
                    if (f == j$.time.format.F.LENIENT) {
                        return J(H(iA4, 1, 1), Math.subtractExact(((Long) map2.remove(aVar3)).longValue(), 1L), Math.subtractExact(((Long) map2.remove(aVar4)).longValue(), 1L), Math.subtractExact(((Long) map2.remove(aVar6)).longValue(), 1L));
                    }
                    int iA5 = W(aVar3).a(((Long) map2.remove(aVar3)).longValue(), aVar3);
                    InterfaceC0045b interfaceC0045bL = H(iA4, iA5, 1).f((W(aVar4).a(((Long) map2.remove(aVar4)).longValue(), aVar4) - 1) * 7, j$.time.temporal.b.DAYS).l(new j$.time.temporal.o(j$.time.c.p(W(aVar6).a(((Long) map2.remove(aVar6)).longValue(), aVar6)).o(), i));
                    if (f != j$.time.format.F.STRICT || interfaceC0045bL.k(aVar3) == iA5) {
                        return interfaceC0045bL;
                    }
                    throw new DateTimeException("Strict mode rejected resolved date as it is in a different month");
                }
            }
        }
        j$.time.temporal.a aVar7 = j$.time.temporal.a.DAY_OF_YEAR;
        if (map2.containsKey(aVar7)) {
            int iA6 = W(aVar2).a(((Long) map2.remove(aVar2)).longValue(), aVar2);
            if (f != j$.time.format.F.LENIENT) {
                return z(iA6, W(aVar7).a(((Long) map2.remove(aVar7)).longValue(), aVar7));
            }
            return z(iA6, 1).f(Math.subtractExact(((Long) map2.remove(aVar7)).longValue(), 1L), j$.time.temporal.b.DAYS);
        }
        j$.time.temporal.a aVar8 = j$.time.temporal.a.ALIGNED_WEEK_OF_YEAR;
        if (!map2.containsKey(aVar8)) {
            return null;
        }
        j$.time.temporal.a aVar9 = j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_YEAR;
        if (map2.containsKey(aVar9)) {
            int iA7 = W(aVar2).a(((Long) map2.remove(aVar2)).longValue(), aVar2);
            if (f == j$.time.format.F.LENIENT) {
                return z(iA7, 1).f(Math.subtractExact(((Long) map2.remove(aVar8)).longValue(), 1L), j$.time.temporal.b.WEEKS).f(Math.subtractExact(((Long) map2.remove(aVar9)).longValue(), 1L), j$.time.temporal.b.DAYS);
            }
            int iA8 = W(aVar8).a(((Long) map2.remove(aVar8)).longValue(), aVar8);
            InterfaceC0045b interfaceC0045bF2 = z(iA7, 1).f((W(aVar9).a(((Long) map2.remove(aVar9)).longValue(), aVar9) - 1) + ((iA8 - 1) * 7), j$.time.temporal.b.DAYS);
            if (f != j$.time.format.F.STRICT || interfaceC0045bF2.k(aVar2) == iA7) {
                return interfaceC0045bF2;
            }
            throw new DateTimeException("Strict mode rejected resolved date as it is in a different year");
        }
        j$.time.temporal.a aVar10 = j$.time.temporal.a.DAY_OF_WEEK;
        if (!map2.containsKey(aVar10)) {
            return null;
        }
        int iA9 = W(aVar2).a(((Long) map2.remove(aVar2)).longValue(), aVar2);
        if (f == j$.time.format.F.LENIENT) {
            return J(z(iA9, 1), 0L, Math.subtractExact(((Long) map2.remove(aVar8)).longValue(), 1L), Math.subtractExact(((Long) map2.remove(aVar10)).longValue(), 1L));
        }
        InterfaceC0045b interfaceC0045bL2 = z(iA9, 1).f((W(aVar8).a(((Long) map2.remove(aVar8)).longValue(), aVar8) - 1) * 7, j$.time.temporal.b.DAYS).l(new j$.time.temporal.o(j$.time.c.p(W(aVar10).a(((Long) map2.remove(aVar10)).longValue(), aVar10)).o(), i));
        if (f != j$.time.format.F.STRICT || interfaceC0045bL2.k(aVar2) == iA9) {
            return interfaceC0045bL2;
        }
        throw new DateTimeException("Strict mode rejected resolved date as it is in a different year");
    }

    InterfaceC0045b Y(Map map, j$.time.format.F f) {
        m mVarT;
        long jV;
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR_OF_ERA;
        HashMap map2 = (HashMap) map;
        Long l = (Long) map2.remove(aVar);
        if (l == null) {
            j$.time.temporal.a aVar2 = j$.time.temporal.a.ERA;
            if (!map2.containsKey(aVar2)) {
                return null;
            }
            W(aVar2).b(((Long) map2.get(aVar2)).longValue(), aVar2);
            return null;
        }
        Long l2 = (Long) map2.remove(j$.time.temporal.a.ERA);
        int iA = f != j$.time.format.F.LENIENT ? W(aVar).a(l.longValue(), aVar) : Math.toIntExact(l.longValue());
        if (l2 != null) {
            o(map2, j$.time.temporal.a.YEAR, v(Q(W(r2).a(l2.longValue(), r2)), iA));
            return null;
        }
        j$.time.temporal.a aVar3 = j$.time.temporal.a.YEAR;
        if (map2.containsKey(aVar3)) {
            mVarT = z(W(aVar3).a(((Long) map2.get(aVar3)).longValue(), aVar3), 1).t();
        } else {
            if (f == j$.time.format.F.STRICT) {
                map2.put(aVar, l);
                return null;
            }
            List listD = D();
            if (listD.isEmpty()) {
                jV = iA;
                o(map2, aVar3, jV);
                return null;
            }
            mVarT = (m) listD.get(listD.size() - 1);
        }
        jV = v(mVarT, iA);
        o(map2, aVar3, jV);
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AbstractC0044a) && compareTo((AbstractC0044a) obj) == 0;
    }

    public final int hashCode() {
        return getClass().hashCode() ^ getId().hashCode();
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public final int compareTo(l lVar) {
        return getId().compareTo(lVar.getId());
    }

    public final String toString() {
        return getId();
    }
}
