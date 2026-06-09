package j$.time.temporal;

import j$.time.ZoneId;
import j$.time.ZoneOffset;

/* JADX INFO: loaded from: classes2.dex */
final class r implements t {
    public final /* synthetic */ int a;

    public /* synthetic */ r(int i) {
        this.a = i;
    }

    @Override // j$.time.temporal.t
    public final Object a(TemporalAccessor temporalAccessor) {
        switch (this.a) {
            case 0:
                return b(temporalAccessor);
            case 1:
                return (j$.time.chrono.l) temporalAccessor.b(s.b);
            case 2:
                return (u) temporalAccessor.b(s.c);
            case 3:
                a aVar = a.OFFSET_SECONDS;
                if (temporalAccessor.g(aVar)) {
                    return ZoneOffset.b0(temporalAccessor.k(aVar));
                }
                return null;
            case 4:
                return b(temporalAccessor);
            case 5:
                a aVar2 = a.EPOCH_DAY;
                if (temporalAccessor.g(aVar2)) {
                    return j$.time.h.h0(temporalAccessor.h(aVar2));
                }
                return null;
            default:
                a aVar3 = a.NANO_OF_DAY;
                if (temporalAccessor.g(aVar3)) {
                    return j$.time.l.c0(temporalAccessor.h(aVar3));
                }
                return null;
        }
    }

    public final ZoneId b(TemporalAccessor temporalAccessor) {
        t tVar = s.a;
        switch (this.a) {
            case 0:
                return (ZoneId) temporalAccessor.b(tVar);
            default:
                ZoneId zoneId = (ZoneId) temporalAccessor.b(tVar);
                return zoneId != null ? zoneId : (ZoneId) temporalAccessor.b(s.d);
        }
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                return "ZoneId";
            case 1:
                return "Chronology";
            case 2:
                return "Precision";
            case 3:
                return "ZoneOffset";
            case 4:
                return "Zone";
            case 5:
                return "LocalDate";
            default:
                return "LocalTime";
        }
    }
}
