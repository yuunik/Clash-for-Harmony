package androidx.compose.ui.unit;

import kotlin.ResultKt;

/* JADX INFO: loaded from: classes.dex */
public final class IntOffset {
    public static final /* synthetic */ int $r8$clinit = 0;
    public static final long Zero = ResultKt.IntOffset(0, 0);
    public final long packedValue;

    /* JADX INFO: renamed from: copy-iSbpLlY$default, reason: not valid java name */
    public static long m462copyiSbpLlY$default(int i, int i2, int i3, long j) {
        if ((i3 & 1) != 0) {
            i = (int) (j >> 32);
        }
        if ((i3 & 2) != 0) {
            i2 = m464getYimpl(j);
        }
        return ResultKt.IntOffset(i, i2);
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m463equalsimpl0(long j, long j2) {
        return j == j2;
    }

    /* JADX INFO: renamed from: getY-impl, reason: not valid java name */
    public static final int m464getYimpl(long j) {
        return (int) (j & 4294967295L);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m465toStringimpl(long j) {
        return "(" + ((int) (j >> 32)) + ", " + m464getYimpl(j) + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof IntOffset) {
            return this.packedValue == ((IntOffset) obj).packedValue;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.packedValue);
    }

    public final String toString() {
        return m465toStringimpl(this.packedValue);
    }
}
