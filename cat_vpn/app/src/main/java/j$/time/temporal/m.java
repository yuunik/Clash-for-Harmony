package j$.time.temporal;

/* JADX INFO: loaded from: classes2.dex */
public interface m extends TemporalAccessor {
    default m a(long j, b bVar) {
        return j == Long.MIN_VALUE ? f(Long.MAX_VALUE, bVar).f(1L, bVar) : f(-j, bVar);
    }

    m c(long j, q qVar);

    /* JADX INFO: renamed from: e */
    m l(j$.time.h hVar);

    m f(long j, u uVar);
}
