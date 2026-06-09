package j$.time.chrono;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class r implements m {
    public static final r AH;
    private static final /* synthetic */ r[] a;

    static {
        r rVar = new r();
        AH = rVar;
        a = new r[]{rVar};
    }

    private r() {
    }

    public static r valueOf(String str) {
        return (r) Enum.valueOf(r.class, str);
    }

    public static r[] values() {
        return (r[]) a.clone();
    }

    @Override // j$.time.chrono.m, j$.time.temporal.TemporalAccessor, j$.time.chrono.InterfaceC0052i
    public final j$.time.temporal.w j(j$.time.temporal.q qVar) {
        return qVar == j$.time.temporal.a.ERA ? j$.time.temporal.w.j(1L, 1L) : super.j(qVar);
    }

    @Override // j$.time.chrono.m
    public final int o() {
        return 1;
    }
}
