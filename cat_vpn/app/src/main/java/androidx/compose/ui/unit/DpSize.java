package androidx.compose.ui.unit;

import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class DpSize {
    public static final /* synthetic */ int $r8$clinit = 0;
    public static final long Unspecified = _UtilKt.m646DpSizeYgX7TsA(Float.NaN, Float.NaN);
    public static final long Zero;
    public final long packedValue;

    static {
        float f = 0;
        Zero = _UtilKt.m646DpSizeYgX7TsA(f, f);
    }

    public /* synthetic */ DpSize(long j) {
        this.packedValue = j;
    }

    /* JADX INFO: renamed from: getHeight-D9Ej5fM, reason: not valid java name */
    public static final float m459getHeightD9Ej5fM(long j) {
        if (!(j != Unspecified)) {
            throw new IllegalStateException("DpSize is unspecified".toString());
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j & 4294967295L));
        int i = Dp.$r8$clinit;
        return fIntBitsToFloat;
    }

    /* JADX INFO: renamed from: getWidth-D9Ej5fM, reason: not valid java name */
    public static final float m460getWidthD9Ej5fM(long j) {
        if (!(j != Unspecified)) {
            throw new IllegalStateException("DpSize is unspecified".toString());
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        int i = Dp.$r8$clinit;
        return fIntBitsToFloat;
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m461toStringimpl(long j) {
        if (!(j != Unspecified)) {
            return "DpSize.Unspecified";
        }
        return ((Object) Dp.m456toStringimpl(m460getWidthD9Ej5fM(j))) + " x " + ((Object) Dp.m456toStringimpl(m459getHeightD9Ej5fM(j)));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof DpSize) {
            return this.packedValue == ((DpSize) obj).packedValue;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.packedValue);
    }

    public final String toString() {
        return m461toStringimpl(this.packedValue);
    }
}
