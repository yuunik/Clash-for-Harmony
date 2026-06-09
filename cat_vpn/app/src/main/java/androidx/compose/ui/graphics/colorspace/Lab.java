package androidx.compose.ui.graphics.colorspace;

import androidx.compose.ui.graphics.Matrix;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public final class Lab extends ColorSpace {
    public Lab() {
        super("Generic L*a*b*", ColorModel.Lab, 15);
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final float getMaxValue(int i) {
        return i == 0 ? 100.0f : 128.0f;
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final float getMinValue(int i) {
        return i == 0 ? 0.0f : -128.0f;
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final long toXy$ui_graphics_release(float f, float f2, float f3) {
        float fCoerceIn = (Utf8.coerceIn(f, 0.0f, 100.0f) + 16.0f) / 116.0f;
        float fCoerceIn2 = (Utf8.coerceIn(f, -128.0f, 128.0f) * 0.002f) + fCoerceIn;
        float f4 = fCoerceIn2 > 0.20689656f ? fCoerceIn2 * fCoerceIn2 * fCoerceIn2 : (fCoerceIn2 - 0.13793103f) * 0.12841855f;
        float f5 = fCoerceIn > 0.20689656f ? fCoerceIn * fCoerceIn * fCoerceIn : (fCoerceIn - 0.13793103f) * 0.12841855f;
        float[] fArr = Utf8.D50Xyz;
        return (((long) Float.floatToIntBits(f4 * fArr[0])) << 32) | (((long) Float.floatToIntBits(f5 * fArr[1])) & 4294967295L);
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final float toZ$ui_graphics_release(float f, float f2, float f3) {
        float fCoerceIn = ((Utf8.coerceIn(f, 0.0f, 100.0f) + 16.0f) / 116.0f) - (Utf8.coerceIn(f3, -128.0f, 128.0f) * 0.005f);
        return (fCoerceIn > 0.20689656f ? fCoerceIn * fCoerceIn * fCoerceIn : 0.12841855f * (fCoerceIn - 0.13793103f)) * Utf8.D50Xyz[2];
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    /* JADX INFO: renamed from: xyzaToColor-JlNiLsg$ui_graphics_release */
    public final long mo286xyzaToColorJlNiLsg$ui_graphics_release(float f, float f2, float f3, float f4, ColorSpace colorSpace) {
        float[] fArr = Utf8.D50Xyz;
        float f5 = f / fArr[0];
        float f6 = f2 / fArr[1];
        float f7 = f3 / fArr[2];
        float fPow = f5 > 0.008856452f ? (float) Math.pow(f5, 0.33333334f) : (f5 * 7.787037f) + 0.13793103f;
        float fPow2 = f6 > 0.008856452f ? (float) Math.pow(f6, 0.33333334f) : (f6 * 7.787037f) + 0.13793103f;
        return Matrix.Color(Utf8.coerceIn((116.0f * fPow2) - 16.0f, 0.0f, 100.0f), Utf8.coerceIn((fPow - fPow2) * 500.0f, -128.0f, 128.0f), Utf8.coerceIn((fPow2 - (f7 > 0.008856452f ? (float) Math.pow(f7, 0.33333334f) : (f7 * 7.787037f) + 0.13793103f)) * 200.0f, -128.0f, 128.0f), f4, colorSpace);
    }
}
