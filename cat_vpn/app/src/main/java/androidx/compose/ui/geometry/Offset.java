package androidx.compose.ui.geometry;

import androidx.compose.ui.ActualKt;
import kotlin.UnsignedKt;

/* JADX INFO: loaded from: classes.dex */
public final class Offset {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final long packedValue;
    public static final long Zero = ActualKt.Offset(0.0f, 0.0f);
    public static final long Infinite = ActualKt.Offset(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);
    public static final long Unspecified = ActualKt.Offset(Float.NaN, Float.NaN);

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m201equalsimpl0(long j, long j2) {
        return j == j2;
    }

    /* JADX INFO: renamed from: getDistance-impl, reason: not valid java name */
    public static final float m202getDistanceimpl(long j) {
        return (float) Math.sqrt((m204getYimpl(j) * m204getYimpl(j)) + (m203getXimpl(j) * m203getXimpl(j)));
    }

    /* JADX INFO: renamed from: getX-impl, reason: not valid java name */
    public static final float m203getXimpl(long j) {
        if (j != Unspecified) {
            return Float.intBitsToFloat((int) (j >> 32));
        }
        throw new IllegalStateException("Offset is unspecified".toString());
    }

    /* JADX INFO: renamed from: getY-impl, reason: not valid java name */
    public static final float m204getYimpl(long j) {
        if (j != Unspecified) {
            return Float.intBitsToFloat((int) (j & 4294967295L));
        }
        throw new IllegalStateException("Offset is unspecified".toString());
    }

    /* JADX INFO: renamed from: minus-MK-Hz9U, reason: not valid java name */
    public static final long m205minusMKHz9U(long j, long j2) {
        return ActualKt.Offset(m203getXimpl(j) - m203getXimpl(j2), m204getYimpl(j) - m204getYimpl(j2));
    }

    /* JADX INFO: renamed from: plus-MK-Hz9U, reason: not valid java name */
    public static final long m206plusMKHz9U(long j, long j2) {
        return ActualKt.Offset(m203getXimpl(j2) + m203getXimpl(j), m204getYimpl(j2) + m204getYimpl(j));
    }

    /* JADX INFO: renamed from: times-tuRUvjQ, reason: not valid java name */
    public static final long m207timestuRUvjQ(float f, long j) {
        return ActualKt.Offset(m203getXimpl(j) * f, m204getYimpl(j) * f);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m208toStringimpl(long j) {
        if (!ActualKt.m171isSpecifiedk4lQ0M(j)) {
            return "Offset.Unspecified";
        }
        return "Offset(" + UnsignedKt.toStringAsFixed(m203getXimpl(j)) + ", " + UnsignedKt.toStringAsFixed(m204getYimpl(j)) + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Offset) {
            return this.packedValue == ((Offset) obj).packedValue;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.packedValue);
    }

    public final String toString() {
        return m208toStringimpl(this.packedValue);
    }
}
