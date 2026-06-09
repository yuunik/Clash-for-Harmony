package j$.time;

import j$.time.temporal.TemporalAccessor;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i implements j$.time.temporal.t {
    public final /* synthetic */ int a;

    @Override // j$.time.temporal.t
    public final Object a(TemporalAccessor temporalAccessor) {
        switch (this.a) {
            case 0:
                return LocalDateTime.r(temporalAccessor);
            default:
                return OffsetDateTime.p(temporalAccessor);
        }
    }
}
