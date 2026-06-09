package androidx.compose.ui.geometry;

import kotlin.UnsignedKt;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class Size {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final long packedValue;
    public static final long Zero = _UtilKt.Size(0.0f, 0.0f);
    public static final long Unspecified = _UtilKt.Size(Float.NaN, Float.NaN);

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m211equalsimpl0(long j, long j2) {
        return j == j2;
    }

    /* JADX INFO: renamed from: getHeight-impl, reason: not valid java name */
    public static final float m212getHeightimpl(long j) {
        if (j != Unspecified) {
            return Float.intBitsToFloat((int) (j & 4294967295L));
        }
        throw new IllegalStateException("Size is unspecified".toString());
    }

    /* JADX INFO: renamed from: getMinDimension-impl, reason: not valid java name */
    public static final float m213getMinDimensionimpl(long j) {
        return Math.min(Math.abs(m214getWidthimpl(j)), Math.abs(m212getHeightimpl(j)));
    }

    /* JADX INFO: renamed from: getWidth-impl, reason: not valid java name */
    public static final float m214getWidthimpl(long j) {
        if (j != Unspecified) {
            return Float.intBitsToFloat((int) (j >> 32));
        }
        throw new IllegalStateException("Size is unspecified".toString());
    }

    /* JADX INFO: renamed from: isEmpty-impl, reason: not valid java name */
    public static final boolean m215isEmptyimpl(long j) {
        return m214getWidthimpl(j) <= 0.0f || m212getHeightimpl(j) <= 0.0f;
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m216toStringimpl(long j) {
        if (!(j != Unspecified)) {
            return "Size.Unspecified";
        }
        return "Size(" + UnsignedKt.toStringAsFixed(m214getWidthimpl(j)) + ", " + UnsignedKt.toStringAsFixed(m212getHeightimpl(j)) + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Size) {
            return this.packedValue == ((Size) obj).packedValue;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.packedValue);
    }

    public final String toString() {
        return m216toStringimpl(this.packedValue);
    }
}
