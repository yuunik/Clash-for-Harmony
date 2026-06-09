package j$.time.temporal;

/* JADX INFO: loaded from: classes2.dex */
enum i implements u {
    WEEK_BASED_YEARS("WeekBasedYears"),
    QUARTER_YEARS("QuarterYears");

    private final String a;

    static {
        j$.time.e.C(31556952L);
        j$.time.e.C(7889238L);
    }

    i(String str) {
        this.a = str;
    }

    @Override // j$.time.temporal.u
    public final boolean o() {
        return true;
    }

    @Override // j$.time.temporal.u
    public final m p(m mVar, long j) {
        int i = c.a[ordinal()];
        if (i == 1) {
            return mVar.c(Math.addExact(mVar.k(r0), j), j.c);
        }
        if (i == 2) {
            return mVar.f(j / 4, b.YEARS).f((j % 4) * 3, b.MONTHS);
        }
        throw new IllegalStateException("Unreachable");
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.a;
    }
}
