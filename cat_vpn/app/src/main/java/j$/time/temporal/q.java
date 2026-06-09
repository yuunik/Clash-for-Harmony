package j$.time.temporal;

import j$.time.format.F;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public interface q {
    w C();

    boolean J();

    w L(TemporalAccessor temporalAccessor);

    default TemporalAccessor R(Map map, TemporalAccessor temporalAccessor, F f) {
        return null;
    }

    boolean Y(TemporalAccessor temporalAccessor);

    boolean o();

    m p(m mVar, long j);

    long r(TemporalAccessor temporalAccessor);
}
