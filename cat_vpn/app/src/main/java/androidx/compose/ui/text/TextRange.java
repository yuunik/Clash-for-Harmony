package androidx.compose.ui.text;

import kotlin.UnsignedKt;

/* JADX INFO: loaded from: classes.dex */
public final class TextRange {
    public static final /* synthetic */ int $r8$clinit = 0;
    public static final long Zero = UnsignedKt.TextRange(0, 0);
    public final long packedValue;

    public /* synthetic */ TextRange(long j) {
        this.packedValue = j;
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m425equalsimpl0(long j, long j2) {
        return j == j2;
    }

    /* JADX INFO: renamed from: getCollapsed-impl, reason: not valid java name */
    public static final boolean m426getCollapsedimpl(long j) {
        return ((int) (j >> 32)) == m427getEndimpl(j);
    }

    /* JADX INFO: renamed from: getEnd-impl, reason: not valid java name */
    public static final int m427getEndimpl(long j) {
        return (int) (j & 4294967295L);
    }

    /* JADX INFO: renamed from: getLength-impl, reason: not valid java name */
    public static final int m428getLengthimpl(long j) {
        return m429getMaximpl(j) - m430getMinimpl(j);
    }

    /* JADX INFO: renamed from: getMax-impl, reason: not valid java name */
    public static final int m429getMaximpl(long j) {
        int i = (int) (j >> 32);
        return i > m427getEndimpl(j) ? i : m427getEndimpl(j);
    }

    /* JADX INFO: renamed from: getMin-impl, reason: not valid java name */
    public static final int m430getMinimpl(long j) {
        int i = (int) (j >> 32);
        return i > m427getEndimpl(j) ? m427getEndimpl(j) : i;
    }

    /* JADX INFO: renamed from: getReversed-impl, reason: not valid java name */
    public static final boolean m431getReversedimpl(long j) {
        return ((int) (j >> 32)) > m427getEndimpl(j);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m432toStringimpl(long j) {
        return "TextRange(" + ((int) (j >> 32)) + ", " + m427getEndimpl(j) + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof TextRange) {
            return this.packedValue == ((TextRange) obj).packedValue;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.packedValue);
    }

    public final String toString() {
        return m432toStringimpl(this.packedValue);
    }
}
