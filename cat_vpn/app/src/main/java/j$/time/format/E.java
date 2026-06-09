package j$.time.format;

import j$.time.DateTimeException;
import j$.time.Instant;
import j$.time.ZoneId;
import j$.time.ZoneOffset;
import j$.time.chrono.AbstractC0044a;
import j$.time.chrono.InterfaceC0045b;
import j$.time.temporal.TemporalAccessor;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class E implements TemporalAccessor {
    ZoneId b;
    j$.time.chrono.l c;
    private F d;
    private InterfaceC0045b e;
    private j$.time.l f;
    final Map a = new HashMap();
    j$.time.s g = j$.time.s.d;

    E() {
    }

    private void C(j$.time.temporal.a aVar, j$.time.temporal.a aVar2, Long l) {
        Long l2 = (Long) ((HashMap) this.a).put(aVar2, l);
        if (l2 == null || l2.longValue() == l.longValue()) {
            return;
        }
        throw new DateTimeException("Conflict found: " + aVar2 + " " + l2 + " differs from " + aVar2 + " " + l + " while resolving  " + aVar);
    }

    private void p(TemporalAccessor temporalAccessor) {
        Iterator it = ((HashMap) this.a).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            j$.time.temporal.q qVar = (j$.time.temporal.q) entry.getKey();
            if (temporalAccessor.g(qVar)) {
                try {
                    long jH = temporalAccessor.h(qVar);
                    long jLongValue = ((Long) entry.getValue()).longValue();
                    if (jH != jLongValue) {
                        throw new DateTimeException("Conflict found: Field " + qVar + " " + jH + " differs from " + qVar + " " + jLongValue + " derived from " + temporalAccessor);
                    }
                    it.remove();
                } catch (RuntimeException unused) {
                    continue;
                }
            }
        }
    }

    private void r() {
        Map map = this.a;
        if (((HashMap) map).containsKey(j$.time.temporal.a.INSTANT_SECONDS)) {
            ZoneId zoneId = this.b;
            if (zoneId != null) {
                s(zoneId);
                return;
            }
            Long l = (Long) ((HashMap) map).get(j$.time.temporal.a.OFFSET_SECONDS);
            if (l != null) {
                s(ZoneOffset.b0(l.intValue()));
            }
        }
    }

    private void s(ZoneId zoneId) {
        Map map = this.a;
        j$.time.temporal.a aVar = j$.time.temporal.a.INSTANT_SECONDS;
        z(this.c.x(Instant.C(((Long) ((HashMap) map).remove(aVar)).longValue()), zoneId).n());
        C(aVar, j$.time.temporal.a.SECOND_OF_DAY, Long.valueOf(r5.m().l0()));
    }

    private void v(long j, long j2, long j3, long j4) {
        j$.time.l lVarB0;
        j$.time.s sVarC;
        if (this.d == F.LENIENT) {
            long jAddExact = Math.addExact(Math.addExact(Math.addExact(Math.multiplyExact(j, 3600000000000L), Math.multiplyExact(j2, 60000000000L)), Math.multiplyExact(j3, 1000000000L)), j4);
            int iFloorDiv = (int) Math.floorDiv(jAddExact, 86400000000000L);
            lVarB0 = j$.time.l.c0(Math.floorMod(jAddExact, 86400000000000L));
            sVarC = j$.time.s.c(iFloorDiv);
        } else {
            int iA0 = j$.time.temporal.a.MINUTE_OF_HOUR.a0(j2);
            int iA02 = j$.time.temporal.a.NANO_OF_SECOND.a0(j4);
            if (this.d == F.SMART && j == 24 && iA0 == 0 && j3 == 0 && iA02 == 0) {
                lVarB0 = j$.time.l.g;
                sVarC = j$.time.s.c(1);
            } else {
                lVarB0 = j$.time.l.b0(j$.time.temporal.a.HOUR_OF_DAY.a0(j), iA0, j$.time.temporal.a.SECOND_OF_MINUTE.a0(j3), iA02);
                sVarC = j$.time.s.d;
            }
        }
        x(lVarB0, sVarC);
    }

    private void w() {
        j$.time.temporal.a aVar;
        long jAddExact;
        Map map = this.a;
        j$.time.temporal.a aVar2 = j$.time.temporal.a.CLOCK_HOUR_OF_DAY;
        HashMap map2 = (HashMap) map;
        if (map2.containsKey(aVar2)) {
            long jLongValue = ((Long) map2.remove(aVar2)).longValue();
            F f = this.d;
            if (f == F.STRICT || (f == F.SMART && jLongValue != 0)) {
                aVar2.b0(jLongValue);
            }
            j$.time.temporal.a aVar3 = j$.time.temporal.a.HOUR_OF_DAY;
            if (jLongValue == 24) {
                jLongValue = 0;
            }
            C(aVar2, aVar3, Long.valueOf(jLongValue));
        }
        j$.time.temporal.a aVar4 = j$.time.temporal.a.CLOCK_HOUR_OF_AMPM;
        if (map2.containsKey(aVar4)) {
            long jLongValue2 = ((Long) map2.remove(aVar4)).longValue();
            F f2 = this.d;
            if (f2 == F.STRICT || (f2 == F.SMART && jLongValue2 != 0)) {
                aVar4.b0(jLongValue2);
            }
            C(aVar4, j$.time.temporal.a.HOUR_OF_AMPM, Long.valueOf(jLongValue2 != 12 ? jLongValue2 : 0L));
        }
        j$.time.temporal.a aVar5 = j$.time.temporal.a.AMPM_OF_DAY;
        if (map2.containsKey(aVar5)) {
            j$.time.temporal.a aVar6 = j$.time.temporal.a.HOUR_OF_AMPM;
            if (map2.containsKey(aVar6)) {
                long jLongValue3 = ((Long) map2.remove(aVar5)).longValue();
                long jLongValue4 = ((Long) map2.remove(aVar6)).longValue();
                if (this.d == F.LENIENT) {
                    aVar = j$.time.temporal.a.HOUR_OF_DAY;
                    jAddExact = Math.addExact(Math.multiplyExact(jLongValue3, 12), jLongValue4);
                } else {
                    aVar5.b0(jLongValue3);
                    aVar6.b0(jLongValue3);
                    aVar = j$.time.temporal.a.HOUR_OF_DAY;
                    jAddExact = (jLongValue3 * 12) + jLongValue4;
                }
                C(aVar5, aVar, Long.valueOf(jAddExact));
            }
        }
        j$.time.temporal.a aVar7 = j$.time.temporal.a.NANO_OF_DAY;
        if (map2.containsKey(aVar7)) {
            long jLongValue5 = ((Long) map2.remove(aVar7)).longValue();
            if (this.d != F.LENIENT) {
                aVar7.b0(jLongValue5);
            }
            C(aVar7, j$.time.temporal.a.HOUR_OF_DAY, Long.valueOf(jLongValue5 / 3600000000000L));
            C(aVar7, j$.time.temporal.a.MINUTE_OF_HOUR, Long.valueOf((jLongValue5 / 60000000000L) % 60));
            C(aVar7, j$.time.temporal.a.SECOND_OF_MINUTE, Long.valueOf((jLongValue5 / 1000000000) % 60));
            C(aVar7, j$.time.temporal.a.NANO_OF_SECOND, Long.valueOf(jLongValue5 % 1000000000));
        }
        j$.time.temporal.a aVar8 = j$.time.temporal.a.MICRO_OF_DAY;
        if (map2.containsKey(aVar8)) {
            long jLongValue6 = ((Long) map2.remove(aVar8)).longValue();
            if (this.d != F.LENIENT) {
                aVar8.b0(jLongValue6);
            }
            C(aVar8, j$.time.temporal.a.SECOND_OF_DAY, Long.valueOf(jLongValue6 / 1000000));
            C(aVar8, j$.time.temporal.a.MICRO_OF_SECOND, Long.valueOf(jLongValue6 % 1000000));
        }
        j$.time.temporal.a aVar9 = j$.time.temporal.a.MILLI_OF_DAY;
        if (map2.containsKey(aVar9)) {
            long jLongValue7 = ((Long) map2.remove(aVar9)).longValue();
            if (this.d != F.LENIENT) {
                aVar9.b0(jLongValue7);
            }
            C(aVar9, j$.time.temporal.a.SECOND_OF_DAY, Long.valueOf(jLongValue7 / 1000));
            C(aVar9, j$.time.temporal.a.MILLI_OF_SECOND, Long.valueOf(jLongValue7 % 1000));
        }
        j$.time.temporal.a aVar10 = j$.time.temporal.a.SECOND_OF_DAY;
        if (map2.containsKey(aVar10)) {
            long jLongValue8 = ((Long) map2.remove(aVar10)).longValue();
            if (this.d != F.LENIENT) {
                aVar10.b0(jLongValue8);
            }
            C(aVar10, j$.time.temporal.a.HOUR_OF_DAY, Long.valueOf(jLongValue8 / 3600));
            C(aVar10, j$.time.temporal.a.MINUTE_OF_HOUR, Long.valueOf((jLongValue8 / 60) % 60));
            C(aVar10, j$.time.temporal.a.SECOND_OF_MINUTE, Long.valueOf(jLongValue8 % 60));
        }
        j$.time.temporal.a aVar11 = j$.time.temporal.a.MINUTE_OF_DAY;
        if (map2.containsKey(aVar11)) {
            long jLongValue9 = ((Long) map2.remove(aVar11)).longValue();
            if (this.d != F.LENIENT) {
                aVar11.b0(jLongValue9);
            }
            C(aVar11, j$.time.temporal.a.HOUR_OF_DAY, Long.valueOf(jLongValue9 / 60));
            C(aVar11, j$.time.temporal.a.MINUTE_OF_HOUR, Long.valueOf(jLongValue9 % 60));
        }
        j$.time.temporal.a aVar12 = j$.time.temporal.a.NANO_OF_SECOND;
        if (map2.containsKey(aVar12)) {
            long jLongValue10 = ((Long) map2.get(aVar12)).longValue();
            F f3 = this.d;
            F f4 = F.LENIENT;
            if (f3 != f4) {
                aVar12.b0(jLongValue10);
            }
            j$.time.temporal.a aVar13 = j$.time.temporal.a.MICRO_OF_SECOND;
            if (map2.containsKey(aVar13)) {
                long jLongValue11 = ((Long) map2.remove(aVar13)).longValue();
                if (this.d != f4) {
                    aVar13.b0(jLongValue11);
                }
                jLongValue10 = (jLongValue10 % 1000) + (jLongValue11 * 1000);
                C(aVar13, aVar12, Long.valueOf(jLongValue10));
            }
            j$.time.temporal.a aVar14 = j$.time.temporal.a.MILLI_OF_SECOND;
            if (map2.containsKey(aVar14)) {
                long jLongValue12 = ((Long) map2.remove(aVar14)).longValue();
                if (this.d != f4) {
                    aVar14.b0(jLongValue12);
                }
                C(aVar14, aVar12, Long.valueOf((jLongValue10 % 1000000) + (jLongValue12 * 1000000)));
            }
        }
        j$.time.temporal.a aVar15 = j$.time.temporal.a.HOUR_OF_DAY;
        if (map2.containsKey(aVar15)) {
            j$.time.temporal.a aVar16 = j$.time.temporal.a.MINUTE_OF_HOUR;
            if (map2.containsKey(aVar16)) {
                j$.time.temporal.a aVar17 = j$.time.temporal.a.SECOND_OF_MINUTE;
                if (map2.containsKey(aVar17) && map2.containsKey(aVar12)) {
                    v(((Long) map2.remove(aVar15)).longValue(), ((Long) map2.remove(aVar16)).longValue(), ((Long) map2.remove(aVar17)).longValue(), ((Long) map2.remove(aVar12)).longValue());
                }
            }
        }
    }

    private void x(j$.time.l lVar, j$.time.s sVar) {
        j$.time.l lVar2 = this.f;
        if (lVar2 == null) {
            this.f = lVar;
        } else {
            if (!lVar2.equals(lVar)) {
                throw new DateTimeException("Conflict found: Fields resolved to different times: " + this.f + " " + lVar);
            }
            j$.time.s sVar2 = this.g;
            sVar2.getClass();
            j$.time.s sVar3 = j$.time.s.d;
            if (!(sVar2 == sVar3)) {
                if (!(sVar == sVar3) && !this.g.equals(sVar)) {
                    throw new DateTimeException("Conflict found: Fields resolved to different excess periods: " + this.g + " " + sVar);
                }
            }
        }
        this.g = sVar;
    }

    private void z(InterfaceC0045b interfaceC0045b) {
        InterfaceC0045b interfaceC0045b2 = this.e;
        if (interfaceC0045b2 != null) {
            if (interfaceC0045b == null || interfaceC0045b2.equals(interfaceC0045b)) {
                return;
            }
            throw new DateTimeException("Conflict found: Fields resolved to two different dates: " + this.e + " " + interfaceC0045b);
        }
        if (interfaceC0045b != null) {
            if (((AbstractC0044a) this.c).equals(interfaceC0045b.i())) {
                this.e = interfaceC0045b;
                return;
            }
            throw new DateTimeException("ChronoLocalDate must use the effective parsed chronology: " + this.c);
        }
    }

    @Override // j$.time.temporal.TemporalAccessor, j$.time.chrono.InterfaceC0052i
    public final Object b(j$.time.temporal.t tVar) {
        if (tVar == j$.time.temporal.s.g()) {
            return this.b;
        }
        if (tVar == j$.time.temporal.s.a()) {
            return this.c;
        }
        if (tVar == j$.time.temporal.s.b()) {
            InterfaceC0045b interfaceC0045b = this.e;
            if (interfaceC0045b != null) {
                return j$.time.h.C(interfaceC0045b);
            }
            return null;
        }
        if (tVar == j$.time.temporal.s.c()) {
            return this.f;
        }
        if (tVar != j$.time.temporal.s.d()) {
            if (tVar != j$.time.temporal.s.f() && tVar == j$.time.temporal.s.e()) {
                return null;
            }
            return tVar.a(this);
        }
        Long l = (Long) ((HashMap) this.a).get(j$.time.temporal.a.OFFSET_SECONDS);
        if (l != null) {
            return ZoneOffset.b0(l.intValue());
        }
        ZoneId zoneId = this.b;
        return zoneId instanceof ZoneOffset ? zoneId : tVar.a(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean g(j$.time.temporal.q qVar) {
        if (((HashMap) this.a).containsKey(qVar)) {
            return true;
        }
        InterfaceC0045b interfaceC0045b = this.e;
        if (interfaceC0045b != null && interfaceC0045b.g(qVar)) {
            return true;
        }
        j$.time.l lVar = this.f;
        if (lVar == null || !lVar.g(qVar)) {
            return (qVar == null || (qVar instanceof j$.time.temporal.a) || !qVar.Y(this)) ? false : true;
        }
        return true;
    }

    @Override // j$.time.temporal.TemporalAccessor, j$.time.chrono.InterfaceC0052i
    public final long h(j$.time.temporal.q qVar) {
        Objects.requireNonNull(qVar, "field");
        Long l = (Long) ((HashMap) this.a).get(qVar);
        if (l != null) {
            return l.longValue();
        }
        InterfaceC0045b interfaceC0045b = this.e;
        if (interfaceC0045b != null && interfaceC0045b.g(qVar)) {
            return this.e.h(qVar);
        }
        j$.time.l lVar = this.f;
        if (lVar != null && lVar.g(qVar)) {
            return this.f.h(qVar);
        }
        if (qVar instanceof j$.time.temporal.a) {
            throw new j$.time.temporal.v(j$.time.b.a("Unsupported field: ", qVar));
        }
        return qVar.r(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final void q(j$.time.format.F r25, java.util.Set r26) {
        /*
            Method dump skipped, instruction units count: 747
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j$.time.format.E.q(j$.time.format.F, java.util.Set):void");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(64);
        sb.append(this.a);
        sb.append(',');
        sb.append(this.c);
        if (this.b != null) {
            sb.append(',');
            sb.append(this.b);
        }
        if (this.e != null || this.f != null) {
            sb.append(" resolved to ");
            InterfaceC0045b interfaceC0045b = this.e;
            if (interfaceC0045b != null) {
                sb.append(interfaceC0045b);
                if (this.f != null) {
                    sb.append('T');
                    sb.append(this.f);
                }
            } else {
                sb.append(this.f);
            }
        }
        return sb.toString();
    }
}
