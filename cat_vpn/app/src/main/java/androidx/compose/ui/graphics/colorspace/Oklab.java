package androidx.compose.ui.graphics.colorspace;

import androidx.compose.ui.graphics.Matrix;
import kotlin.ResultKt;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public final class Oklab extends ColorSpace {
    public static final float[] InverseM1;
    public static final float[] InverseM2;
    public static final float[] M1;
    public static final float[] M2;

    static {
        float[] fArrMul3x3 = ResultKt.mul3x3(new float[]{0.818933f, 0.032984544f, 0.0482003f, 0.36186674f, 0.9293119f, 0.26436627f, -0.12885971f, 0.03614564f, 0.6338517f}, ResultKt.chromaticAdaptation(Adaptation.Bradford.transform, new float[]{0.964212f, 1.0f, 0.8251883f}, new float[]{0.95042855f, 1.0f, 1.0889004f}));
        M1 = fArrMul3x3;
        float[] fArr = {0.21045426f, 1.9779985f, 0.025904037f, 0.7936178f, -2.4285922f, 0.78277177f, -0.004072047f, 0.4505937f, -0.80867577f};
        M2 = fArr;
        InverseM1 = ResultKt.inverse3x3(fArrMul3x3);
        InverseM2 = ResultKt.inverse3x3(fArr);
    }

    public Oklab() {
        super("Oklab", ColorModel.Lab, 17);
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final float getMaxValue(int i) {
        return i == 0 ? 1.0f : 0.5f;
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final float getMinValue(int i) {
        return i == 0 ? 0.0f : -0.5f;
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final long toXy$ui_graphics_release(float f, float f2, float f3) {
        float fCoerceIn = Utf8.coerceIn(f, 0.0f, 1.0f);
        float fCoerceIn2 = Utf8.coerceIn(f2, -0.5f, 0.5f);
        float fCoerceIn3 = Utf8.coerceIn(f3, -0.5f, 0.5f);
        float[] fArr = InverseM2;
        float fMul3x3Float3_0 = ResultKt.mul3x3Float3_0(fArr, fCoerceIn, fCoerceIn2, fCoerceIn3);
        float fMul3x3Float3_1 = ResultKt.mul3x3Float3_1(fArr, fCoerceIn, fCoerceIn2, fCoerceIn3);
        float fMul3x3Float3_2 = ResultKt.mul3x3Float3_2(fArr, fCoerceIn, fCoerceIn2, fCoerceIn3);
        float f4 = fMul3x3Float3_0 * fMul3x3Float3_0 * fMul3x3Float3_0;
        float f5 = fMul3x3Float3_1 * fMul3x3Float3_1 * fMul3x3Float3_1;
        float f6 = fMul3x3Float3_2 * fMul3x3Float3_2 * fMul3x3Float3_2;
        float[] fArr2 = InverseM1;
        float fMul3x3Float3_02 = ResultKt.mul3x3Float3_0(fArr2, f4, f5, f6);
        float fMul3x3Float3_12 = ResultKt.mul3x3Float3_1(fArr2, f4, f5, f6);
        return (((long) Float.floatToIntBits(fMul3x3Float3_02)) << 32) | (((long) Float.floatToIntBits(fMul3x3Float3_12)) & 4294967295L);
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final float toZ$ui_graphics_release(float f, float f2, float f3) {
        float fCoerceIn = Utf8.coerceIn(f, 0.0f, 1.0f);
        float fCoerceIn2 = Utf8.coerceIn(f2, -0.5f, 0.5f);
        float fCoerceIn3 = Utf8.coerceIn(f3, -0.5f, 0.5f);
        float[] fArr = InverseM2;
        float fMul3x3Float3_0 = ResultKt.mul3x3Float3_0(fArr, fCoerceIn, fCoerceIn2, fCoerceIn3);
        float fMul3x3Float3_1 = ResultKt.mul3x3Float3_1(fArr, fCoerceIn, fCoerceIn2, fCoerceIn3);
        float fMul3x3Float3_2 = ResultKt.mul3x3Float3_2(fArr, fCoerceIn, fCoerceIn2, fCoerceIn3);
        float f4 = fMul3x3Float3_2 * fMul3x3Float3_2 * fMul3x3Float3_2;
        return ResultKt.mul3x3Float3_2(InverseM1, fMul3x3Float3_0 * fMul3x3Float3_0 * fMul3x3Float3_0, fMul3x3Float3_1 * fMul3x3Float3_1 * fMul3x3Float3_1, f4);
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    /* JADX INFO: renamed from: xyzaToColor-JlNiLsg$ui_graphics_release */
    public final long mo286xyzaToColorJlNiLsg$ui_graphics_release(float f, float f2, float f3, float f4, ColorSpace colorSpace) {
        float[] fArr = M1;
        float fMul3x3Float3_0 = ResultKt.mul3x3Float3_0(fArr, f, f2, f3);
        float fMul3x3Float3_1 = ResultKt.mul3x3Float3_1(fArr, f, f2, f3);
        float fMul3x3Float3_2 = ResultKt.mul3x3Float3_2(fArr, f, f2, f3);
        double d = 0.33333334f;
        float fSignum = Math.signum(fMul3x3Float3_0) * ((float) Math.pow(Math.abs(fMul3x3Float3_0), d));
        float fSignum2 = Math.signum(fMul3x3Float3_1) * ((float) Math.pow(Math.abs(fMul3x3Float3_1), d));
        float fSignum3 = Math.signum(fMul3x3Float3_2) * ((float) Math.pow(Math.abs(fMul3x3Float3_2), d));
        float[] fArr2 = M2;
        return Matrix.Color(ResultKt.mul3x3Float3_0(fArr2, fSignum, fSignum2, fSignum3), ResultKt.mul3x3Float3_1(fArr2, fSignum, fSignum2, fSignum3), ResultKt.mul3x3Float3_2(fArr2, fSignum, fSignum2, fSignum3), f4, colorSpace);
    }
}
