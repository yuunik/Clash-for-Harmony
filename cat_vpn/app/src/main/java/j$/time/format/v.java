package j$.time.format;

import j$.time.DateTimeException;
import j$.time.ZoneId;
import j$.time.ZoneOffset;
import java.text.ParsePosition;
import java.util.AbstractMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
class v implements InterfaceC0060g {
    private static volatile Map.Entry c;
    private static volatile Map.Entry d;
    private final j$.time.temporal.t a;
    private final String b;

    v(j$.time.temporal.t tVar, String str) {
        this.a = tVar;
        this.b = str;
    }

    private static int b(y yVar, CharSequence charSequence, int i, int i2, m mVar) {
        String upperCase = charSequence.subSequence(i, i2).toString().toUpperCase();
        if (i2 >= charSequence.length() || charSequence.charAt(i2) == '0' || yVar.b(charSequence.charAt(i2), 'Z')) {
            yVar.n(ZoneId.of(upperCase));
            return i2;
        }
        y yVarD = yVar.d();
        int iP = mVar.p(yVarD, charSequence, i2);
        try {
            if (iP >= 0) {
                yVar.n(ZoneId.r(upperCase, ZoneOffset.b0((int) yVarD.j(j$.time.temporal.a.OFFSET_SECONDS).longValue())));
                return iP;
            }
            if (mVar == m.e) {
                return ~i;
            }
            yVar.n(ZoneId.of(upperCase));
            return i2;
        } catch (DateTimeException unused) {
            return ~i;
        }
    }

    protected p a(y yVar) {
        Set setA = j$.time.zone.i.a();
        int size = setA.size();
        Map.Entry simpleImmutableEntry = yVar.k() ? c : d;
        if (simpleImmutableEntry == null || ((Integer) simpleImmutableEntry.getKey()).intValue() != size) {
            synchronized (this) {
                simpleImmutableEntry = yVar.k() ? c : d;
                if (simpleImmutableEntry == null || ((Integer) simpleImmutableEntry.getKey()).intValue() != size) {
                    simpleImmutableEntry = new AbstractMap.SimpleImmutableEntry(Integer.valueOf(size), p.g(setA, yVar));
                    if (yVar.k()) {
                        c = simpleImmutableEntry;
                    } else {
                        d = simpleImmutableEntry;
                    }
                }
            }
        }
        return (p) simpleImmutableEntry.getValue();
    }

    @Override // j$.time.format.InterfaceC0060g
    public boolean o(A a, StringBuilder sb) {
        ZoneId zoneId = (ZoneId) a.f(this.a);
        if (zoneId == null) {
            return false;
        }
        sb.append(zoneId.getId());
        return true;
    }

    @Override // j$.time.format.InterfaceC0060g
    public final int p(y yVar, CharSequence charSequence, int i) {
        int i2;
        int length = charSequence.length();
        if (i > length) {
            throw new IndexOutOfBoundsException();
        }
        if (i == length) {
            return ~i;
        }
        char cCharAt = charSequence.charAt(i);
        if (cCharAt == '+' || cCharAt == '-') {
            return b(yVar, charSequence, i, i, m.e);
        }
        int i3 = i + 2;
        if (length >= i3) {
            char cCharAt2 = charSequence.charAt(i + 1);
            if (yVar.b(cCharAt, 'U') && yVar.b(cCharAt2, 'T')) {
                int i4 = i + 3;
                return (length < i4 || !yVar.b(charSequence.charAt(i3), 'C')) ? b(yVar, charSequence, i, i3, m.f) : b(yVar, charSequence, i, i4, m.f);
            }
            if (yVar.b(cCharAt, 'G') && length >= (i2 = i + 3) && yVar.b(cCharAt2, 'M') && yVar.b(charSequence.charAt(i3), 'T')) {
                int i5 = i + 4;
                if (length < i5 || !yVar.b(charSequence.charAt(i2), '0')) {
                    return b(yVar, charSequence, i, i2, m.f);
                }
                yVar.n(ZoneId.of("GMT0"));
                return i5;
            }
        }
        p pVarA = a(yVar);
        ParsePosition parsePosition = new ParsePosition(i);
        String strD = pVarA.d(charSequence, parsePosition);
        if (strD != null) {
            yVar.n(ZoneId.of(strD));
            return parsePosition.getIndex();
        }
        if (!yVar.b(cCharAt, 'Z')) {
            return ~i;
        }
        yVar.n(ZoneOffset.UTC);
        return i + 1;
    }

    public final String toString() {
        return this.b;
    }
}
