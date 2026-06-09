package j$.time.format;

import j$.time.DateTimeException;
import j$.time.ZoneId;
import j$.time.temporal.TemporalAccessor;
import java.io.IOException;
import java.text.ParsePosition;
import java.util.HashMap;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class DateTimeFormatter {
    public static final DateTimeFormatter h;
    public static final DateTimeFormatter i;
    public static final DateTimeFormatter j;
    public static final DateTimeFormatter k;
    private final C0059f a;
    private final Locale b;
    private final D c;
    private final F d;
    private final Set e;
    private final j$.time.chrono.l f;
    private final ZoneId g;

    static {
        x xVar = new x();
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR;
        G g = G.EXCEEDS_PAD;
        xVar.l(aVar, 4, 10, g);
        xVar.e('-');
        j$.time.temporal.a aVar2 = j$.time.temporal.a.MONTH_OF_YEAR;
        xVar.n(aVar2, 2);
        xVar.e('-');
        j$.time.temporal.a aVar3 = j$.time.temporal.a.DAY_OF_MONTH;
        xVar.n(aVar3, 2);
        F f = F.STRICT;
        j$.time.chrono.s sVar = j$.time.chrono.s.d;
        DateTimeFormatter dateTimeFormatterV = xVar.v(f, sVar);
        h = dateTimeFormatterV;
        x xVar2 = new x();
        xVar2.r();
        xVar2.a(dateTimeFormatterV);
        xVar2.i();
        xVar2.v(f, sVar);
        x xVar3 = new x();
        xVar3.r();
        xVar3.a(dateTimeFormatterV);
        xVar3.q();
        xVar3.i();
        xVar3.v(f, sVar);
        x xVar4 = new x();
        j$.time.temporal.a aVar4 = j$.time.temporal.a.HOUR_OF_DAY;
        xVar4.n(aVar4, 2);
        xVar4.e(':');
        j$.time.temporal.a aVar5 = j$.time.temporal.a.MINUTE_OF_HOUR;
        xVar4.n(aVar5, 2);
        xVar4.q();
        xVar4.e(':');
        j$.time.temporal.a aVar6 = j$.time.temporal.a.SECOND_OF_MINUTE;
        xVar4.n(aVar6, 2);
        xVar4.q();
        xVar4.b(j$.time.temporal.a.NANO_OF_SECOND, 0, 9, true);
        DateTimeFormatter dateTimeFormatterV2 = xVar4.v(f, null);
        x xVar5 = new x();
        xVar5.r();
        xVar5.a(dateTimeFormatterV2);
        xVar5.i();
        xVar5.v(f, null);
        x xVar6 = new x();
        xVar6.r();
        xVar6.a(dateTimeFormatterV2);
        xVar6.q();
        xVar6.i();
        xVar6.v(f, null);
        x xVar7 = new x();
        xVar7.r();
        xVar7.a(dateTimeFormatterV);
        xVar7.e('T');
        xVar7.a(dateTimeFormatterV2);
        DateTimeFormatter dateTimeFormatterV3 = xVar7.v(f, sVar);
        i = dateTimeFormatterV3;
        x xVar8 = new x();
        xVar8.r();
        xVar8.a(dateTimeFormatterV3);
        xVar8.t();
        xVar8.i();
        xVar8.u();
        DateTimeFormatter dateTimeFormatterV4 = xVar8.v(f, sVar);
        j = dateTimeFormatterV4;
        x xVar9 = new x();
        xVar9.a(dateTimeFormatterV4);
        xVar9.q();
        xVar9.e('[');
        xVar9.s();
        xVar9.o();
        xVar9.e(']');
        xVar9.v(f, sVar);
        x xVar10 = new x();
        xVar10.a(dateTimeFormatterV3);
        xVar10.q();
        xVar10.i();
        xVar10.q();
        xVar10.e('[');
        xVar10.s();
        xVar10.o();
        xVar10.e(']');
        xVar10.v(f, sVar);
        x xVar11 = new x();
        xVar11.r();
        xVar11.l(aVar, 4, 10, g);
        xVar11.e('-');
        xVar11.n(j$.time.temporal.a.DAY_OF_YEAR, 3);
        xVar11.q();
        xVar11.i();
        xVar11.v(f, sVar);
        x xVar12 = new x();
        xVar12.r();
        xVar12.l(j$.time.temporal.j.c, 4, 10, g);
        xVar12.f("-W");
        xVar12.n(j$.time.temporal.j.b, 2);
        xVar12.e('-');
        j$.time.temporal.a aVar7 = j$.time.temporal.a.DAY_OF_WEEK;
        xVar12.n(aVar7, 1);
        xVar12.q();
        xVar12.i();
        xVar12.v(f, sVar);
        x xVar13 = new x();
        xVar13.r();
        xVar13.c();
        k = xVar13.v(f, null);
        x xVar14 = new x();
        xVar14.r();
        xVar14.n(aVar, 4);
        xVar14.n(aVar2, 2);
        xVar14.n(aVar3, 2);
        xVar14.q();
        xVar14.t();
        xVar14.h("+HHMMss", "Z");
        xVar14.u();
        xVar14.v(f, sVar);
        HashMap map = new HashMap();
        map.put(1L, "Mon");
        map.put(2L, "Tue");
        map.put(3L, "Wed");
        map.put(4L, "Thu");
        map.put(5L, "Fri");
        map.put(6L, "Sat");
        map.put(7L, "Sun");
        HashMap map2 = new HashMap();
        map2.put(1L, "Jan");
        map2.put(2L, "Feb");
        map2.put(3L, "Mar");
        map2.put(4L, "Apr");
        map2.put(5L, "May");
        map2.put(6L, "Jun");
        map2.put(7L, "Jul");
        map2.put(8L, "Aug");
        map2.put(9L, "Sep");
        map2.put(10L, "Oct");
        map2.put(11L, "Nov");
        map2.put(12L, "Dec");
        x xVar15 = new x();
        xVar15.r();
        xVar15.t();
        xVar15.q();
        xVar15.k(aVar7, map);
        xVar15.f(", ");
        xVar15.p();
        xVar15.l(aVar3, 1, 2, G.NOT_NEGATIVE);
        xVar15.e(' ');
        xVar15.k(aVar2, map2);
        xVar15.e(' ');
        xVar15.n(aVar, 4);
        xVar15.e(' ');
        xVar15.n(aVar4, 2);
        xVar15.e(':');
        xVar15.n(aVar5, 2);
        xVar15.q();
        xVar15.e(':');
        xVar15.n(aVar6, 2);
        xVar15.p();
        xVar15.e(' ');
        xVar15.h("+HHMM", "GMT");
        xVar15.v(F.SMART, sVar);
    }

    DateTimeFormatter(C0059f c0059f, Locale locale, F f, j$.time.chrono.s sVar) {
        D d = D.a;
        this.a = c0059f;
        this.e = null;
        Objects.requireNonNull(locale, "locale");
        this.b = locale;
        this.c = d;
        Objects.requireNonNull(f, "resolverStyle");
        this.d = f;
        this.f = sVar;
        this.g = null;
    }

    private TemporalAccessor f(CharSequence charSequence) {
        String string;
        ParsePosition parsePosition = new ParsePosition(0);
        Objects.requireNonNull(charSequence, "text");
        y yVar = new y(this);
        int iP = this.a.p(yVar, charSequence, parsePosition.getIndex());
        if (iP < 0) {
            parsePosition.setErrorIndex(~iP);
            yVar = null;
        } else {
            parsePosition.setIndex(iP);
        }
        if (yVar != null && parsePosition.getErrorIndex() < 0 && parsePosition.getIndex() >= charSequence.length()) {
            return yVar.t(this.d, this.e);
        }
        if (charSequence.length() > 64) {
            string = charSequence.subSequence(0, 64).toString() + "...";
        } else {
            string = charSequence.toString();
        }
        if (parsePosition.getErrorIndex() >= 0) {
            String str = "Text '" + string + "' could not be parsed at index " + parsePosition.getErrorIndex();
            parsePosition.getErrorIndex();
            throw new DateTimeParseException(str, charSequence);
        }
        String str2 = "Text '" + string + "' could not be parsed, unparsed text found at index " + parsePosition.getIndex();
        parsePosition.getIndex();
        throw new DateTimeParseException(str2, charSequence);
    }

    public static DateTimeFormatter ofLocalizedDate(FormatStyle formatStyle) {
        Objects.requireNonNull(formatStyle, "dateStyle");
        x xVar = new x();
        xVar.g(formatStyle, null);
        return xVar.v(F.SMART, j$.time.chrono.s.d);
    }

    public static DateTimeFormatter ofLocalizedDateTime(FormatStyle formatStyle) {
        Objects.requireNonNull(formatStyle, "dateTimeStyle");
        x xVar = new x();
        xVar.g(formatStyle, formatStyle);
        return xVar.v(F.SMART, j$.time.chrono.s.d);
    }

    public static DateTimeFormatter ofLocalizedTime(FormatStyle formatStyle) {
        Objects.requireNonNull(formatStyle, "timeStyle");
        x xVar = new x();
        xVar.g(null, formatStyle);
        return xVar.v(F.SMART, j$.time.chrono.s.d);
    }

    public final j$.time.chrono.l a() {
        return this.f;
    }

    public final D b() {
        return this.c;
    }

    public final Locale c() {
        return this.b;
    }

    public final ZoneId d() {
        return this.g;
    }

    public final Object e(CharSequence charSequence, j$.time.i iVar) {
        String string;
        Objects.requireNonNull(charSequence, "text");
        try {
            return ((E) f(charSequence)).b(iVar);
        } catch (DateTimeParseException e) {
            throw e;
        } catch (RuntimeException e2) {
            if (charSequence.length() > 64) {
                string = charSequence.subSequence(0, 64).toString() + "...";
            } else {
                string = charSequence.toString();
            }
            throw new DateTimeParseException("Text '" + string + "' could not be parsed: " + e2.getMessage(), charSequence, e2);
        }
    }

    public String format(TemporalAccessor temporalAccessor) {
        StringBuilder sb = new StringBuilder(32);
        Objects.requireNonNull(temporalAccessor, "temporal");
        try {
            this.a.o(new A(temporalAccessor, this), sb);
            return sb.toString();
        } catch (IOException e) {
            throw new DateTimeException(e.getMessage(), e);
        }
    }

    final C0059f g() {
        return this.a.a();
    }

    public final String toString() {
        String string = this.a.toString();
        return string.startsWith("[") ? string : string.substring(1, string.length() - 1);
    }
}
