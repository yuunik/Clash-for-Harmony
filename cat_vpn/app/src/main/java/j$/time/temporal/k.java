package j$.time.temporal;

import j$.time.DateTimeException;
import j$.time.format.F;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
enum k implements q {
    JULIAN_DAY("JulianDay", 2440588),
    MODIFIED_JULIAN_DAY("ModifiedJulianDay", 40587),
    RATA_DIE("RataDie", 719163);

    private static final long serialVersionUID = -7501623920830201812L;
    private final transient String a;
    private final transient w b;
    private final transient long c;

    static {
        b bVar = b.NANOS;
    }

    k(String str, long j) {
        this.a = str;
        this.b = w.j((-365243219162L) + j, 365241780471L + j);
        this.c = j;
    }

    @Override // j$.time.temporal.q
    public final w C() {
        return this.b;
    }

    @Override // j$.time.temporal.q
    public final boolean J() {
        return false;
    }

    @Override // j$.time.temporal.q
    public final w L(TemporalAccessor temporalAccessor) {
        if (Y(temporalAccessor)) {
            return this.b;
        }
        throw new DateTimeException("Unsupported field: " + this);
    }

    @Override // j$.time.temporal.q
    public final TemporalAccessor R(Map map, TemporalAccessor temporalAccessor, F f) {
        long jLongValue = ((Long) ((HashMap) map).remove(this)).longValue();
        j$.time.chrono.l lVarG = j$.time.chrono.l.G(temporalAccessor);
        F f2 = F.LENIENT;
        long j = this.c;
        if (f == f2) {
            return lVarG.q(Math.subtractExact(jLongValue, j));
        }
        this.b.b(jLongValue, this);
        return lVarG.q(jLongValue - j);
    }

    @Override // j$.time.temporal.q
    public final boolean Y(TemporalAccessor temporalAccessor) {
        return temporalAccessor.g(a.EPOCH_DAY);
    }

    @Override // j$.time.temporal.q
    public final boolean o() {
        return true;
    }

    @Override // j$.time.temporal.q
    public final m p(m mVar, long j) {
        if (this.b.i(j)) {
            return mVar.c(Math.subtractExact(j, this.c), a.EPOCH_DAY);
        }
        throw new DateTimeException("Invalid value: " + this.a + " " + j);
    }

    @Override // j$.time.temporal.q
    public final long r(TemporalAccessor temporalAccessor) {
        return temporalAccessor.h(a.EPOCH_DAY) + this.c;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.a;
    }
}
