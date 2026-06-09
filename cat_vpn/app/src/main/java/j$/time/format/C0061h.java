package j$.time.format;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

/* JADX INFO: renamed from: j$.time.format.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C0061h extends l {
    private final boolean g;

    C0061h(j$.time.temporal.a aVar, int i, int i2, boolean z) {
        this(aVar, i, i2, z, 0);
        Objects.requireNonNull(aVar, "field");
        if (!aVar.C().g()) {
            throw new IllegalArgumentException("Field must have a fixed set of values: " + aVar);
        }
        if (i < 0 || i > 9) {
            throw new IllegalArgumentException("Minimum width must be from 0 to 9 inclusive but was " + i);
        }
        if (i2 < 1 || i2 > 9) {
            throw new IllegalArgumentException("Maximum width must be from 1 to 9 inclusive but was " + i2);
        }
        if (i2 >= i) {
            return;
        }
        throw new IllegalArgumentException("Maximum width must exceed or equal the minimum width but " + i2 + " < " + i);
    }

    C0061h(j$.time.temporal.q qVar, int i, int i2, boolean z, int i3) {
        super(qVar, i, i2, G.NOT_NEGATIVE, i3);
        this.g = z;
    }

    @Override // j$.time.format.l
    final boolean c(y yVar) {
        return yVar.l() && this.b == this.c && !this.g;
    }

    @Override // j$.time.format.l
    final l e() {
        return this.e == -1 ? this : new C0061h(this.a, this.b, this.c, this.g, -1);
    }

    @Override // j$.time.format.l
    final l f(int i) {
        return new C0061h(this.a, this.b, this.c, this.g, this.e + i);
    }

    @Override // j$.time.format.l, j$.time.format.InterfaceC0060g
    public final boolean o(A a, StringBuilder sb) {
        j$.time.temporal.q qVar = this.a;
        Long lE = a.e(qVar);
        if (lE == null) {
            return false;
        }
        D dB = a.b();
        long jLongValue = lE.longValue();
        j$.time.temporal.w wVarC = qVar.C();
        wVarC.b(jLongValue, qVar);
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(wVarC.e());
        BigDecimal bigDecimalDivide = BigDecimal.valueOf(jLongValue).subtract(bigDecimalValueOf).divide(BigDecimal.valueOf(wVarC.d()).subtract(bigDecimalValueOf).add(BigDecimal.ONE), 9, RoundingMode.FLOOR);
        BigDecimal bigDecimalStripTrailingZeros = bigDecimalDivide.compareTo(BigDecimal.ZERO) == 0 ? BigDecimal.ZERO : bigDecimalDivide.stripTrailingZeros();
        int iScale = bigDecimalStripTrailingZeros.scale();
        boolean z = this.g;
        int i = this.b;
        if (iScale != 0) {
            String strSubstring = bigDecimalStripTrailingZeros.setScale(Math.min(Math.max(bigDecimalStripTrailingZeros.scale(), i), this.c), RoundingMode.FLOOR).toPlainString().substring(2);
            dB.getClass();
            if (z) {
                sb.append('.');
            }
            sb.append(strSubstring);
            return true;
        }
        if (i <= 0) {
            return true;
        }
        if (z) {
            dB.getClass();
            sb.append('.');
        }
        for (int i2 = 0; i2 < i; i2++) {
            dB.getClass();
            sb.append('0');
        }
        return true;
    }

    @Override // j$.time.format.l, j$.time.format.InterfaceC0060g
    public final int p(y yVar, CharSequence charSequence, int i) {
        int i2;
        int i3 = (yVar.l() || c(yVar)) ? this.b : 0;
        int i4 = (yVar.l() || c(yVar)) ? this.c : 9;
        int length = charSequence.length();
        if (i == length) {
            return i3 > 0 ? ~i : i;
        }
        if (this.g) {
            char cCharAt = charSequence.charAt(i);
            yVar.g().getClass();
            if (cCharAt != '.') {
                return i3 > 0 ? ~i : i;
            }
            i++;
        }
        int i5 = i;
        int i6 = i3 + i5;
        if (i6 > length) {
            return ~i5;
        }
        int iMin = Math.min(i4 + i5, length);
        int i7 = 0;
        int i8 = i5;
        while (true) {
            if (i8 >= iMin) {
                i2 = i8;
                break;
            }
            int i9 = i8 + 1;
            int iA = yVar.g().a(charSequence.charAt(i8));
            if (iA >= 0) {
                i7 = (i7 * 10) + iA;
                i8 = i9;
            } else {
                if (i9 < i6) {
                    return ~i5;
                }
                i2 = i9 - 1;
            }
        }
        BigDecimal bigDecimalMovePointLeft = new BigDecimal(i7).movePointLeft(i2 - i5);
        j$.time.temporal.w wVarC = this.a.C();
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(wVarC.e());
        return yVar.o(this.a, bigDecimalMovePointLeft.multiply(BigDecimal.valueOf(wVarC.d()).subtract(bigDecimalValueOf).add(BigDecimal.ONE)).setScale(0, RoundingMode.FLOOR).add(bigDecimalValueOf).longValueExact(), i5, i2);
    }

    @Override // j$.time.format.l
    public final String toString() {
        return "Fraction(" + this.a + "," + this.b + "," + this.c + (this.g ? ",DecimalPoint" : "") + ")";
    }
}
