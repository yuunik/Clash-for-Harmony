package j$.time.format;

import j$.time.LocalDateTime;
import j$.time.ZoneOffset;
import j$.time.temporal.TemporalAccessor;
import java.util.Locale;

/* JADX INFO: renamed from: j$.time.format.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C0062i implements InterfaceC0060g {
    C0062i() {
    }

    @Override // j$.time.format.InterfaceC0060g
    public final boolean o(A a, StringBuilder sb) {
        Long lE = a.e(j$.time.temporal.a.INSTANT_SECONDS);
        TemporalAccessor temporalAccessorD = a.d();
        j$.time.temporal.a aVar = j$.time.temporal.a.NANO_OF_SECOND;
        Long lValueOf = temporalAccessorD.g(aVar) ? Long.valueOf(a.d().h(aVar)) : null;
        int i = 0;
        if (lE == null) {
            return false;
        }
        long jLongValue = lE.longValue();
        int iA0 = aVar.a0(lValueOf != null ? lValueOf.longValue() : 0L);
        if (jLongValue >= -62167219200L) {
            long j = (jLongValue - 315569520000L) + 62167219200L;
            long jFloorDiv = Math.floorDiv(j, 315569520000L) + 1;
            LocalDateTime localDateTimeD0 = LocalDateTime.d0(Math.floorMod(j, 315569520000L) - 62167219200L, 0, ZoneOffset.UTC);
            if (jFloorDiv > 0) {
                sb.append('+');
                sb.append(jFloorDiv);
            }
            sb.append(localDateTimeD0);
            if (localDateTimeD0.J() == 0) {
                sb.append(":00");
            }
        } else {
            long j2 = jLongValue + 62167219200L;
            long j3 = j2 / 315569520000L;
            long j4 = j2 % 315569520000L;
            LocalDateTime localDateTimeD02 = LocalDateTime.d0(j4 - 62167219200L, 0, ZoneOffset.UTC);
            int length = sb.length();
            sb.append(localDateTimeD02);
            if (localDateTimeD02.J() == 0) {
                sb.append(":00");
            }
            if (j3 < 0) {
                if (localDateTimeD02.L() == -10000) {
                    sb.replace(length, length + 2, Long.toString(j3 - 1));
                } else if (j4 == 0) {
                    sb.insert(length, j3);
                } else {
                    sb.insert(length + 1, Math.abs(j3));
                }
            }
        }
        if (iA0 > 0) {
            sb.append('.');
            int i2 = 100000000;
            while (true) {
                if (iA0 <= 0 && i % 3 == 0 && i >= -2) {
                    break;
                }
                int i3 = iA0 / i2;
                sb.append((char) (i3 + 48));
                iA0 -= i3 * i2;
                i2 /= 10;
                i++;
            }
        }
        sb.append('Z');
        return true;
    }

    @Override // j$.time.format.InterfaceC0060g
    public final int p(y yVar, CharSequence charSequence, int i) {
        int i2;
        int i3;
        x xVar = new x();
        xVar.a(DateTimeFormatter.h);
        xVar.e('T');
        j$.time.temporal.a aVar = j$.time.temporal.a.HOUR_OF_DAY;
        xVar.n(aVar, 2);
        xVar.e(':');
        j$.time.temporal.a aVar2 = j$.time.temporal.a.MINUTE_OF_HOUR;
        xVar.n(aVar2, 2);
        xVar.e(':');
        j$.time.temporal.a aVar3 = j$.time.temporal.a.SECOND_OF_MINUTE;
        xVar.n(aVar3, 2);
        j$.time.temporal.a aVar4 = j$.time.temporal.a.NANO_OF_SECOND;
        int i4 = 0;
        xVar.b(aVar4, 0, 9, true);
        xVar.e('Z');
        C0059f c0059fG = xVar.w(Locale.getDefault()).g();
        y yVarD = yVar.d();
        int iP = c0059fG.p(yVarD, charSequence, i);
        if (iP < 0) {
            return iP;
        }
        long jLongValue = yVarD.j(j$.time.temporal.a.YEAR).longValue();
        int iIntValue = yVarD.j(j$.time.temporal.a.MONTH_OF_YEAR).intValue();
        int iIntValue2 = yVarD.j(j$.time.temporal.a.DAY_OF_MONTH).intValue();
        int iIntValue3 = yVarD.j(aVar).intValue();
        int iIntValue4 = yVarD.j(aVar2).intValue();
        Long lJ = yVarD.j(aVar3);
        Long lJ2 = yVarD.j(aVar4);
        int iIntValue5 = lJ != null ? lJ.intValue() : 0;
        int iIntValue6 = lJ2 != null ? lJ2.intValue() : 0;
        if (iIntValue3 == 24 && iIntValue4 == 0 && iIntValue5 == 0 && iIntValue6 == 0) {
            i2 = 0;
            i3 = iIntValue5;
            i4 = 1;
        } else if (iIntValue3 == 23 && iIntValue4 == 59 && iIntValue5 == 60) {
            yVar.p();
            i2 = iIntValue3;
            i3 = 59;
        } else {
            i2 = iIntValue3;
            i3 = iIntValue5;
        }
        try {
            return yVar.o(aVar4, iIntValue6, i, yVar.o(j$.time.temporal.a.INSTANT_SECONDS, Math.multiplyExact(jLongValue / 10000, 315569520000L) + LocalDateTime.b0(((int) jLongValue) % 10000, iIntValue, iIntValue2, i2, iIntValue4, i3).f0(i4).Z(ZoneOffset.UTC), i, iP));
        } catch (RuntimeException unused) {
            return ~i;
        }
    }

    public final String toString() {
        return "Instant()";
    }
}
