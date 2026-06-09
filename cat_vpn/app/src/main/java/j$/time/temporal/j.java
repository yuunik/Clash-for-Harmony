package j$.time.temporal;

import j$.time.chrono.AbstractC0044a;

/* JADX INFO: loaded from: classes2.dex */
public abstract class j {
    public static final q a;
    public static final q b;
    public static final q c;
    public static final u d;

    static {
        h hVar = h.DAY_OF_QUARTER;
        a = h.QUARTER_OF_YEAR;
        b = h.WEEK_OF_WEEK_BASED_YEAR;
        c = h.WEEK_BASED_YEAR;
        d = i.WEEK_BASED_YEARS;
        i iVar = i.WEEK_BASED_YEARS;
    }

    static boolean a(TemporalAccessor temporalAccessor) {
        return ((AbstractC0044a) j$.time.chrono.l.G(temporalAccessor)).equals(j$.time.chrono.s.d);
    }
}
