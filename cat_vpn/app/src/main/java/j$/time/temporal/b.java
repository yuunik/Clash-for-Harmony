package j$.time.temporal;

/* JADX INFO: loaded from: classes2.dex */
public enum b implements u {
    NANOS("Nanos"),
    MICROS("Micros"),
    MILLIS("Millis"),
    SECONDS("Seconds"),
    MINUTES("Minutes"),
    HOURS("Hours"),
    HALF_DAYS("HalfDays"),
    DAYS("Days"),
    WEEKS("Weeks"),
    MONTHS("Months"),
    YEARS("Years"),
    DECADES("Decades"),
    CENTURIES("Centuries"),
    MILLENNIA("Millennia"),
    ERAS("Eras"),
    FOREVER("Forever");

    private final String a;

    static {
        j$.time.e.r(1L);
        j$.time.e.r(1000L);
        j$.time.e.r(1000000L);
        j$.time.e.C(1L);
        j$.time.e.C(60L);
        j$.time.e.C(3600L);
        j$.time.e.C(43200L);
        j$.time.e.C(86400L);
        j$.time.e.C(604800L);
        j$.time.e.C(2629746L);
        j$.time.e.C(31556952L);
        j$.time.e.C(315569520L);
        j$.time.e.C(3155695200L);
        j$.time.e.C(31556952000L);
        j$.time.e.C(31556952000000000L);
        j$.time.e.J(Long.MAX_VALUE, 999999999L);
    }

    b(String str) {
        this.a = str;
    }

    @Override // j$.time.temporal.u
    public final boolean o() {
        return compareTo(DAYS) >= 0 && this != FOREVER;
    }

    @Override // j$.time.temporal.u
    public final m p(m mVar, long j) {
        return mVar.f(j, this);
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.a;
    }
}
