package androidx.compose.ui.graphics.colorspace;

import androidx.compose.ui.graphics.Matrix;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public final class Xyz extends ColorSpace {
    public Xyz() {
        super("Generic XYZ", ColorModel.Xyz, 14);
    }

    public static float clamp(float f) {
        return Utf8.coerceIn(f, -2.0f, 2.0f);
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final float getMaxValue(int i) {
        return 2.0f;
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final float getMinValue(int i) {
        return -2.0f;
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final long toXy$ui_graphics_release(float f, float f2, float f3) {
        float fClamp = clamp(f);
        return (((long) Float.floatToIntBits(clamp(f2))) & 4294967295L) | (Float.floatToIntBits(fClamp) << 32);
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final float toZ$ui_graphics_release(float f, float f2, float f3) {
        return clamp(f3);
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    /* JADX INFO: renamed from: xyzaToColor-JlNiLsg$ui_graphics_release */
    public final long mo286xyzaToColorJlNiLsg$ui_graphics_release(float f, float f2, float f3, float f4, ColorSpace colorSpace) {
        return Matrix.Color(clamp(f), clamp(f2), clamp(f3), f4, colorSpace);
    }
}
