package j$.time.format;

import java.util.Calendar;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class u extends l {
    private char g;
    private int h;

    u(char c, int i, int i2, int i3) {
        this(c, i, i2, i3, 0);
    }

    u(char c, int i, int i2, int i3, int i4) {
        super(null, i2, i3, G.NOT_NEGATIVE, i4);
        this.g = c;
        this.h = i;
    }

    private l g(Locale locale) {
        j$.time.temporal.q qVarI;
        j$.time.temporal.u uVar = j$.time.temporal.y.h;
        Objects.requireNonNull(locale, "locale");
        j$.time.temporal.y yVarG = j$.time.temporal.y.g(j$.time.c.SUNDAY.r(r7.getFirstDayOfWeek() - 1), Calendar.getInstance(new Locale(locale.getLanguage(), locale.getCountry())).getMinimalDaysInFirstWeek());
        char c = this.g;
        if (c == 'W') {
            qVarI = yVarG.i();
        } else {
            if (c == 'Y') {
                j$.time.temporal.q qVarH = yVarG.h();
                int i = this.h;
                if (i == 2) {
                    return new r(qVarH, r.i, this.e);
                }
                return new l(qVarH, i, 19, i < 4 ? G.NORMAL : G.EXCEEDS_PAD, this.e);
            }
            if (c == 'c' || c == 'e') {
                qVarI = yVarG.d();
            } else {
                if (c != 'w') {
                    throw new IllegalStateException("unreachable");
                }
                qVarI = yVarG.j();
            }
        }
        return new l(qVarI, this.b, this.c, G.NOT_NEGATIVE, this.e);
    }

    @Override // j$.time.format.l
    final l e() {
        return this.e == -1 ? this : new u(this.g, this.h, this.b, this.c, -1);
    }

    @Override // j$.time.format.l
    final l f(int i) {
        return new u(this.g, this.h, this.b, this.c, this.e + i);
    }

    @Override // j$.time.format.l, j$.time.format.InterfaceC0060g
    public final boolean o(A a, StringBuilder sb) {
        return g(a.c()).o(a, sb);
    }

    @Override // j$.time.format.l, j$.time.format.InterfaceC0060g
    public final int p(y yVar, CharSequence charSequence, int i) {
        return g(yVar.i()).p(yVar, charSequence, i);
    }

    @Override // j$.time.format.l
    public final String toString() {
        StringBuilder sb = new StringBuilder(30);
        sb.append("Localized(");
        char c = this.g;
        if (c == 'Y') {
            int i = this.h;
            if (i == 1) {
                sb.append("WeekBasedYear");
            } else if (i == 2) {
                sb.append("ReducedValue(WeekBasedYear,2,2,2000-01-01)");
            } else {
                sb.append("WeekBasedYear,");
                sb.append(this.h);
                sb.append(",19,");
                sb.append(this.h < 4 ? G.NORMAL : G.EXCEEDS_PAD);
            }
        } else {
            if (c == 'W') {
                sb.append("WeekOfMonth");
            } else if (c == 'c' || c == 'e') {
                sb.append("DayOfWeek");
            } else if (c == 'w') {
                sb.append("WeekOfWeekBasedYear");
            }
            sb.append(",");
            sb.append(this.h);
        }
        sb.append(")");
        return sb.toString();
    }
}
