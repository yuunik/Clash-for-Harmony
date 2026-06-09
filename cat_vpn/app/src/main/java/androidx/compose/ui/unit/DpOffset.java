package androidx.compose.ui.unit;

import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class DpOffset {
    public static final /* synthetic */ int $r8$clinit = 0;
    public static final long Unspecified;
    public final long packedValue;

    static {
        float f = 0;
        _UtilKt.m645DpOffsetYgX7TsA(f, f);
        Unspecified = _UtilKt.m645DpOffsetYgX7TsA(Float.NaN, Float.NaN);
    }

    public /* synthetic */ DpOffset(long j) {
        this.packedValue = j;
    }

    /* JADX INFO: renamed from: getX-D9Ej5fM, reason: not valid java name */
    public static final float m457getXD9Ej5fM(long j) {
        if (!(j != Unspecified)) {
            throw new IllegalStateException("DpOffset is unspecified".toString());
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        int i = Dp.$r8$clinit;
        return fIntBitsToFloat;
    }

    /* JADX INFO: renamed from: getY-D9Ej5fM, reason: not valid java name */
    public static final float m458getYD9Ej5fM(long j) {
        if (!(j != Unspecified)) {
            throw new IllegalStateException("DpOffset is unspecified".toString());
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j & 4294967295L));
        int i = Dp.$r8$clinit;
        return fIntBitsToFloat;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof DpOffset) {
            return this.packedValue == ((DpOffset) obj).packedValue;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.packedValue);
    }

    public final String toString() {
        long j = Unspecified;
        long j2 = this.packedValue;
        if (!(j2 != j)) {
            return "DpOffset.Unspecified";
        }
        return "(" + ((Object) Dp.m456toStringimpl(m457getXD9Ej5fM(j2))) + ", " + ((Object) Dp.m456toStringimpl(m458getYD9Ej5fM(j2))) + ')';
    }
}
