package androidx.compose.ui.unit;

/* JADX INFO: loaded from: classes.dex */
public final class IntSize {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final long packedValue;

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m467equalsimpl0(long j, long j2) {
        return j == j2;
    }

    /* JADX INFO: renamed from: getHeight-impl, reason: not valid java name */
    public static final int m468getHeightimpl(long j) {
        return (int) (j & 4294967295L);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m469toStringimpl(long j) {
        return ((int) (j >> 32)) + " x " + m468getHeightimpl(j);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof IntSize) {
            return this.packedValue == ((IntSize) obj).packedValue;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.packedValue);
    }

    public final String toString() {
        return m469toStringimpl(this.packedValue);
    }
}
