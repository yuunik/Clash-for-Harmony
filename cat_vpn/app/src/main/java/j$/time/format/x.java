package j$.time.format;

import j$.time.ZoneId;
import j$.time.ZoneOffset;
import j$.time.temporal.TemporalAccessor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class x {
    private static final C0054a h = new j$.time.temporal.t() { // from class: j$.time.format.a
        @Override // j$.time.temporal.t
        public final Object a(TemporalAccessor temporalAccessor) {
            int i2 = x.j;
            ZoneId zoneId = (ZoneId) temporalAccessor.b(j$.time.temporal.s.g());
            if (zoneId == null || (zoneId instanceof ZoneOffset)) {
                return null;
            }
            return zoneId;
        }
    };
    private static final Map i;
    public static final /* synthetic */ int j = 0;
    private x a;
    private final x b;
    private final List c;
    private final boolean d;
    private int e;
    private char f;
    private int g;

    /* JADX WARN: Type inference failed for: r0v0, types: [j$.time.format.a] */
    static {
        HashMap map = new HashMap();
        i = map;
        map.put('G', j$.time.temporal.a.ERA);
        map.put('y', j$.time.temporal.a.YEAR_OF_ERA);
        map.put('u', j$.time.temporal.a.YEAR);
        j$.time.temporal.q qVar = j$.time.temporal.j.a;
        map.put('Q', qVar);
        map.put('q', qVar);
        j$.time.temporal.a aVar = j$.time.temporal.a.MONTH_OF_YEAR;
        map.put('M', aVar);
        map.put('L', aVar);
        map.put('D', j$.time.temporal.a.DAY_OF_YEAR);
        map.put('d', j$.time.temporal.a.DAY_OF_MONTH);
        map.put('F', j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_MONTH);
        j$.time.temporal.a aVar2 = j$.time.temporal.a.DAY_OF_WEEK;
        map.put('E', aVar2);
        map.put('c', aVar2);
        map.put('e', aVar2);
        map.put('a', j$.time.temporal.a.AMPM_OF_DAY);
        map.put('H', j$.time.temporal.a.HOUR_OF_DAY);
        map.put('k', j$.time.temporal.a.CLOCK_HOUR_OF_DAY);
        map.put('K', j$.time.temporal.a.HOUR_OF_AMPM);
        map.put('h', j$.time.temporal.a.CLOCK_HOUR_OF_AMPM);
        map.put('m', j$.time.temporal.a.MINUTE_OF_HOUR);
        map.put('s', j$.time.temporal.a.SECOND_OF_MINUTE);
        j$.time.temporal.a aVar3 = j$.time.temporal.a.NANO_OF_SECOND;
        map.put('S', aVar3);
        map.put('A', j$.time.temporal.a.MILLI_OF_DAY);
        map.put('n', aVar3);
        map.put('N', j$.time.temporal.a.NANO_OF_DAY);
        map.put('g', j$.time.temporal.l.a);
    }

    public x() {
        this.a = this;
        this.c = new ArrayList();
        this.g = -1;
        this.b = null;
        this.d = false;
    }

    private x(x xVar) {
        this.a = this;
        this.c = new ArrayList();
        this.g = -1;
        this.b = xVar;
        this.d = true;
    }

    private int d(InterfaceC0060g interfaceC0060g) {
        Objects.requireNonNull(interfaceC0060g, "pp");
        x xVar = this.a;
        int i2 = xVar.e;
        if (i2 > 0) {
            n nVar = new n(interfaceC0060g, i2, xVar.f);
            xVar.e = 0;
            xVar.f = (char) 0;
            interfaceC0060g = nVar;
        }
        ((ArrayList) xVar.c).add(interfaceC0060g);
        this.a.g = -1;
        return ((ArrayList) r5.c).size() - 1;
    }

    private void m(l lVar) {
        l lVarE;
        x xVar = this.a;
        int i2 = xVar.g;
        if (i2 < 0) {
            xVar.g = d(lVar);
            return;
        }
        l lVar2 = (l) ((ArrayList) xVar.c).get(i2);
        int i3 = lVar.b;
        int i4 = lVar.c;
        if (i3 == i4 && lVar.d == G.NOT_NEGATIVE) {
            lVarE = lVar2.f(i4);
            d(lVar.e());
            this.a.g = i2;
        } else {
            lVarE = lVar2.e();
            this.a.g = d(lVar);
        }
        ((ArrayList) this.a.c).set(i2, lVarE);
    }

    private DateTimeFormatter x(Locale locale, F f, j$.time.chrono.s sVar) {
        Objects.requireNonNull(locale, "locale");
        while (this.a.b != null) {
            p();
        }
        C0059f c0059f = new C0059f(this.c, false);
        D d = D.a;
        return new DateTimeFormatter(c0059f, locale, f, sVar);
    }

    public final void a(DateTimeFormatter dateTimeFormatter) {
        Objects.requireNonNull(dateTimeFormatter, "formatter");
        d(dateTimeFormatter.g());
    }

    public final void b(j$.time.temporal.a aVar, int i2, int i3, boolean z) {
        if (i2 != i3 || z) {
            d(new C0061h(aVar, i2, i3, z));
        } else {
            m(new C0061h(aVar, i2, i3, z));
        }
    }

    public final void c() {
        d(new C0062i());
    }

    public final void e(char c) {
        d(new C0058e(c));
    }

    public final void f(String str) {
        Objects.requireNonNull(str, "literal");
        if (str.isEmpty()) {
            return;
        }
        d(str.length() == 1 ? new C0058e(str.charAt(0)) : new j(str, 1));
    }

    public final void g(FormatStyle formatStyle, FormatStyle formatStyle2) {
        if (formatStyle == null && formatStyle2 == null) {
            throw new IllegalArgumentException("Either the date or time style must be non-null");
        }
        d(new k(formatStyle, formatStyle2));
    }

    public final void h(String str, String str2) {
        d(new m(str, str2));
    }

    public final void i() {
        d(m.e);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0176 A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0407 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void j(java.lang.String r17) {
        /*
            Method dump skipped, instruction units count: 1152
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j$.time.format.x.j(java.lang.String):void");
    }

    public final void k(j$.time.temporal.a aVar, Map map) {
        Objects.requireNonNull(aVar, "field");
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        H h2 = H.FULL;
        d(new t(aVar, h2, new C0055b(new B(Collections.singletonMap(h2, linkedHashMap)))));
    }

    public final x l(j$.time.temporal.q qVar, int i2, int i3, G g) {
        if (i2 == i3 && g == G.NOT_NEGATIVE) {
            n(qVar, i3);
            return this;
        }
        Objects.requireNonNull(qVar, "field");
        Objects.requireNonNull(g, "signStyle");
        if (i2 < 1 || i2 > 19) {
            throw new IllegalArgumentException("The minimum width must be from 1 to 19 inclusive but was " + i2);
        }
        if (i3 < 1 || i3 > 19) {
            throw new IllegalArgumentException("The maximum width must be from 1 to 19 inclusive but was " + i3);
        }
        if (i3 >= i2) {
            m(new l(qVar, i2, i3, g));
            return this;
        }
        throw new IllegalArgumentException("The maximum width must exceed or equal the minimum width but " + i3 + " < " + i2);
    }

    public final void n(j$.time.temporal.q qVar, int i2) {
        Objects.requireNonNull(qVar, "field");
        if (i2 >= 1 && i2 <= 19) {
            m(new l(qVar, i2, i2, G.NOT_NEGATIVE));
        } else {
            throw new IllegalArgumentException("The width must be from 1 to 19 inclusive but was " + i2);
        }
    }

    public final void o() {
        d(new v(h, "ZoneRegionId()"));
    }

    public final void p() {
        x xVar = this.a;
        if (xVar.b == null) {
            throw new IllegalStateException("Cannot call optionalEnd() as there was no previous call to optionalStart()");
        }
        if (((ArrayList) xVar.c).size() <= 0) {
            this.a = this.a.b;
            return;
        }
        x xVar2 = this.a;
        C0059f c0059f = new C0059f(xVar2.c, xVar2.d);
        this.a = this.a.b;
        d(c0059f);
    }

    public final void q() {
        x xVar = this.a;
        xVar.g = -1;
        this.a = new x(xVar);
    }

    public final void r() {
        d(s.INSENSITIVE);
    }

    public final void s() {
        d(s.SENSITIVE);
    }

    public final void t() {
        d(s.LENIENT);
    }

    public final void u() {
        d(s.STRICT);
    }

    final DateTimeFormatter v(F f, j$.time.chrono.s sVar) {
        return x(Locale.getDefault(), f, sVar);
    }

    public final DateTimeFormatter w(Locale locale) {
        return x(locale, F.SMART, null);
    }
}
