package androidx.compose.ui.unit;

import kotlin.ResultKt;

/* JADX INFO: loaded from: classes.dex */
public final class Velocity {
    public static final /* synthetic */ int $r8$clinit = 0;
    public static final long Zero = ResultKt.Velocity(0.0f, 0.0f);
    public final long packedValue;

    /* JADX INFO: renamed from: copy-OhffZ5M$default, reason: not valid java name */
    public static long m477copyOhffZ5M$default(long j, float f, float f2, int i) {
        if ((i & 1) != 0) {
            f = m478getXimpl(j);
        }
        if ((i & 2) != 0) {
            f2 = m479getYimpl(j);
        }
        return ResultKt.Velocity(f, f2);
    }

    /* JADX INFO: renamed from: getX-impl, reason: not valid java name */
    public static final float m478getXimpl(long j) {
        return Float.intBitsToFloat((int) (j >> 32));
    }

    /* JADX INFO: renamed from: getY-impl, reason: not valid java name */
    public static final float m479getYimpl(long j) {
        return Float.intBitsToFloat((int) (j & 4294967295L));
    }

    /* JADX INFO: renamed from: minus-AH228Gc, reason: not valid java name */
    public static final long m480minusAH228Gc(long j, long j2) {
        return ResultKt.Velocity(m478getXimpl(j) - m478getXimpl(j2), m479getYimpl(j) - m479getYimpl(j2));
    }

    /* JADX INFO: renamed from: plus-AH228Gc, reason: not valid java name */
    public static final long m481plusAH228Gc(long j, long j2) {
        return ResultKt.Velocity(m478getXimpl(j2) + m478getXimpl(j), m479getYimpl(j2) + m479getYimpl(j));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Velocity) {
            return this.packedValue == ((Velocity) obj).packedValue;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.packedValue);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("(");
        long j = this.packedValue;
        sb.append(m478getXimpl(j));
        sb.append(", ");
        sb.append(m479getYimpl(j));
        sb.append(") px/sec");
        return sb.toString();
    }
}
