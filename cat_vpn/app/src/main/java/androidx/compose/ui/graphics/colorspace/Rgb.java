package androidx.compose.ui.graphics.colorspace;

import androidx.compose.ui.graphics.Matrix;
import androidx.core.view.ViewCompat$$ExternalSyntheticLambda0;
import java.util.Arrays;
import kotlin.ResultKt;
import kotlin.UnsignedKt;
import okhttp3.internal.Util$$ExternalSyntheticLambda1;

/* JADX INFO: loaded from: classes.dex */
public final class Rgb extends ColorSpace {
    public static final ViewCompat$$ExternalSyntheticLambda0 DoubleIdentity = new ViewCompat$$ExternalSyntheticLambda0(3);
    public final Util$$ExternalSyntheticLambda1 eotfFunc;
    public final DoubleFunction eotfOrig;
    public final float[] inverseTransform;
    public final boolean isSrgb;
    public final float max;
    public final float min;
    public final Util$$ExternalSyntheticLambda1 oetfFunc;
    public final DoubleFunction oetfOrig;
    public final float[] primaries;
    public final TransferParameters transferParameters;
    public final float[] transform;
    public final WhitePoint whitePoint;

    /* JADX WARN: Illegal instructions before constructor call */
    public Rgb(String str, float[] fArr, WhitePoint whitePoint, final double d, float f, float f2, int i) {
        final int i2 = 1;
        boolean z = d == 1.0d;
        ViewCompat$$ExternalSyntheticLambda0 viewCompat$$ExternalSyntheticLambda0 = DoubleIdentity;
        this(str, fArr, whitePoint, null, z ? viewCompat$$ExternalSyntheticLambda0 : new DoubleFunction() { // from class: androidx.compose.ui.graphics.colorspace.Rgb$$ExternalSyntheticLambda1
            @Override // androidx.compose.ui.graphics.colorspace.DoubleFunction
            public final double invoke(double d2) {
                int i3 = i;
                double d3 = d;
                switch (i3) {
                    case 0:
                        if (d2 < 0.0d) {
                            d2 = 0.0d;
                        }
                        return Math.pow(d2, 1.0d / d3);
                    default:
                        if (d2 < 0.0d) {
                            d2 = 0.0d;
                        }
                        return Math.pow(d2, d3);
                }
            }
        }, (d == 1.0d ? 1 : 0) != 0 ? viewCompat$$ExternalSyntheticLambda0 : new DoubleFunction() { // from class: androidx.compose.ui.graphics.colorspace.Rgb$$ExternalSyntheticLambda1
            @Override // androidx.compose.ui.graphics.colorspace.DoubleFunction
            public final double invoke(double d2) {
                int i3 = i2;
                double d3 = d;
                switch (i3) {
                    case 0:
                        if (d2 < 0.0d) {
                            d2 = 0.0d;
                        }
                        return Math.pow(d2, 1.0d / d3);
                    default:
                        if (d2 < 0.0d) {
                            d2 = 0.0d;
                        }
                        return Math.pow(d2, d3);
                }
            }
        }, f, f2, new TransferParameters(d, 1.0d, 0.0d, 0.0d, 0.0d), i);
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Rgb.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        Rgb rgb = (Rgb) obj;
        if (Float.compare(rgb.min, this.min) != 0 || Float.compare(rgb.max, this.max) != 0 || !UnsignedKt.areEqual(this.whitePoint, rgb.whitePoint) || !Arrays.equals(this.primaries, rgb.primaries)) {
            return false;
        }
        TransferParameters transferParameters = rgb.transferParameters;
        TransferParameters transferParameters2 = this.transferParameters;
        if (transferParameters2 != null) {
            return UnsignedKt.areEqual(transferParameters2, transferParameters);
        }
        if (transferParameters == null) {
            return true;
        }
        if (UnsignedKt.areEqual(this.oetfOrig, rgb.oetfOrig)) {
            return UnsignedKt.areEqual(this.eotfOrig, rgb.eotfOrig);
        }
        return false;
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final float getMaxValue(int i) {
        return this.max;
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final float getMinValue(int i) {
        return this.min;
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final int hashCode() {
        int iHashCode = (Arrays.hashCode(this.primaries) + ((this.whitePoint.hashCode() + (super.hashCode() * 31)) * 31)) * 31;
        float f = this.min;
        int iFloatToIntBits = (iHashCode + (!((f > 0.0f ? 1 : (f == 0.0f ? 0 : -1)) == 0) ? Float.floatToIntBits(f) : 0)) * 31;
        float f2 = this.max;
        int iFloatToIntBits2 = (iFloatToIntBits + (!(f2 == 0.0f) ? Float.floatToIntBits(f2) : 0)) * 31;
        TransferParameters transferParameters = this.transferParameters;
        int iHashCode2 = iFloatToIntBits2 + (transferParameters != null ? transferParameters.hashCode() : 0);
        if (transferParameters == null) {
            return this.eotfOrig.hashCode() + ((this.oetfOrig.hashCode() + (iHashCode2 * 31)) * 31);
        }
        return iHashCode2;
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final boolean isSrgb() {
        return this.isSrgb;
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final long toXy$ui_graphics_release(float f, float f2, float f3) {
        double d = f;
        Util$$ExternalSyntheticLambda1 util$$ExternalSyntheticLambda1 = this.eotfFunc;
        float fInvoke = (float) util$$ExternalSyntheticLambda1.invoke(d);
        float fInvoke2 = (float) util$$ExternalSyntheticLambda1.invoke(f2);
        float fInvoke3 = (float) util$$ExternalSyntheticLambda1.invoke(f3);
        float[] fArr = this.transform;
        return (((long) Float.floatToIntBits(ResultKt.mul3x3Float3_0(fArr, fInvoke, fInvoke2, fInvoke3))) << 32) | (((long) Float.floatToIntBits(ResultKt.mul3x3Float3_1(fArr, fInvoke, fInvoke2, fInvoke3))) & 4294967295L);
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    public final float toZ$ui_graphics_release(float f, float f2, float f3) {
        double d = f;
        Util$$ExternalSyntheticLambda1 util$$ExternalSyntheticLambda1 = this.eotfFunc;
        return ResultKt.mul3x3Float3_2(this.transform, (float) util$$ExternalSyntheticLambda1.invoke(d), (float) util$$ExternalSyntheticLambda1.invoke(f2), (float) util$$ExternalSyntheticLambda1.invoke(f3));
    }

    @Override // androidx.compose.ui.graphics.colorspace.ColorSpace
    /* JADX INFO: renamed from: xyzaToColor-JlNiLsg$ui_graphics_release */
    public final long mo286xyzaToColorJlNiLsg$ui_graphics_release(float f, float f2, float f3, float f4, ColorSpace colorSpace) {
        float[] fArr = this.inverseTransform;
        float fMul3x3Float3_0 = ResultKt.mul3x3Float3_0(fArr, f, f2, f3);
        float fMul3x3Float3_1 = ResultKt.mul3x3Float3_1(fArr, f, f2, f3);
        float fMul3x3Float3_2 = ResultKt.mul3x3Float3_2(fArr, f, f2, f3);
        Util$$ExternalSyntheticLambda1 util$$ExternalSyntheticLambda1 = this.oetfFunc;
        return Matrix.Color((float) util$$ExternalSyntheticLambda1.invoke(fMul3x3Float3_0), (float) util$$ExternalSyntheticLambda1.invoke(fMul3x3Float3_1), (float) util$$ExternalSyntheticLambda1.invoke(fMul3x3Float3_2), f4, colorSpace);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public Rgb(java.lang.String r12, float[] r13, androidx.compose.ui.graphics.colorspace.WhitePoint r14, final androidx.compose.ui.graphics.colorspace.TransferParameters r15, int r16) {
        /*
            r11 = this;
            r9 = r15
            r4 = 0
            double r0 = r9.e
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 1
            r5 = 0
            if (r0 != 0) goto Le
            r6 = r1
            goto Lf
        Le:
            r6 = r5
        Lf:
            double r7 = r9.f
            if (r6 == 0) goto L22
            int r6 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r6 != 0) goto L19
            r6 = r1
            goto L1a
        L19:
            r6 = r5
        L1a:
            if (r6 == 0) goto L22
            androidx.compose.ui.graphics.colorspace.Rgb$$ExternalSyntheticLambda0 r6 = new androidx.compose.ui.graphics.colorspace.Rgb$$ExternalSyntheticLambda0
            r6.<init>()
            goto L27
        L22:
            androidx.compose.ui.graphics.colorspace.Rgb$$ExternalSyntheticLambda0 r6 = new androidx.compose.ui.graphics.colorspace.Rgb$$ExternalSyntheticLambda0
            r6.<init>()
        L27:
            if (r0 != 0) goto L2b
            r0 = r1
            goto L2c
        L2b:
            r0 = r5
        L2c:
            if (r0 == 0) goto L3d
            int r0 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r0 != 0) goto L33
            goto L34
        L33:
            r1 = r5
        L34:
            if (r1 == 0) goto L3d
            androidx.compose.ui.graphics.colorspace.Rgb$$ExternalSyntheticLambda0 r0 = new androidx.compose.ui.graphics.colorspace.Rgb$$ExternalSyntheticLambda0
            r1 = 2
            r0.<init>()
            goto L43
        L3d:
            androidx.compose.ui.graphics.colorspace.Rgb$$ExternalSyntheticLambda0 r0 = new androidx.compose.ui.graphics.colorspace.Rgb$$ExternalSyntheticLambda0
            r1 = 3
            r0.<init>()
        L43:
            r7 = r0
            r8 = 0
            r10 = 1065353216(0x3f800000, float:1.0)
            r0 = r11
            r1 = r12
            r2 = r13
            r3 = r14
            r5 = r6
            r6 = r7
            r7 = r8
            r8 = r10
            r9 = r15
            r10 = r16
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.graphics.colorspace.Rgb.<init>(java.lang.String, float[], androidx.compose.ui.graphics.colorspace.WhitePoint, androidx.compose.ui.graphics.colorspace.TransferParameters, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0209  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public Rgb(java.lang.String r32, float[] r33, androidx.compose.ui.graphics.colorspace.WhitePoint r34, float[] r35, androidx.compose.ui.graphics.colorspace.DoubleFunction r36, androidx.compose.ui.graphics.colorspace.DoubleFunction r37, float r38, float r39, androidx.compose.ui.graphics.colorspace.TransferParameters r40, int r41) {
        /*
            Method dump skipped, instruction units count: 668
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.graphics.colorspace.Rgb.<init>(java.lang.String, float[], androidx.compose.ui.graphics.colorspace.WhitePoint, float[], androidx.compose.ui.graphics.colorspace.DoubleFunction, androidx.compose.ui.graphics.colorspace.DoubleFunction, float, float, androidx.compose.ui.graphics.colorspace.TransferParameters, int):void");
    }
}
