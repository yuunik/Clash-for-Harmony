package j$.time.chrono;

import j$.time.DateTimeException;
import j$.time.Instant;
import j$.time.LocalDateTime;
import j$.time.ZoneId;
import j$.time.temporal.TemporalAccessor;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public interface l extends Comparable {
    static l G(TemporalAccessor temporalAccessor) {
        Objects.requireNonNull(temporalAccessor, "temporal");
        l lVar = (l) temporalAccessor.b(j$.time.temporal.s.a());
        s sVar = s.d;
        if (lVar != null) {
            return lVar;
        }
        Objects.requireNonNull(sVar, "defaultObj");
        return sVar;
    }

    List D();

    boolean E(long j);

    InterfaceC0045b H(int i, int i2, int i3);

    InterfaceC0045b O();

    m Q(int i);

    InterfaceC0045b T(Map map, j$.time.format.F f);

    String V();

    j$.time.temporal.w W(j$.time.temporal.a aVar);

    String getId();

    InterfaceC0045b q(long j);

    InterfaceC0045b s(TemporalAccessor temporalAccessor);

    int v(m mVar, int i);

    default ChronoLocalDateTime w(LocalDateTime localDateTime) {
        try {
            return s(localDateTime).N(j$.time.l.C(localDateTime));
        } catch (DateTimeException e) {
            throw new DateTimeException("Unable to obtain ChronoLocalDateTime from TemporalAccessor: " + LocalDateTime.class, e);
        }
    }

    InterfaceC0052i x(Instant instant, ZoneId zoneId);

    InterfaceC0045b z(int i, int i2);
}
