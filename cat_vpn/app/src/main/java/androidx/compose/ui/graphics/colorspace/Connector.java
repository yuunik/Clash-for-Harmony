package androidx.compose.ui.graphics.colorspace;

import androidx.compose.ui.Alignment;
import androidx.compose.ui.graphics.Matrix;
import java.util.Arrays;
import kotlin.ResultKt;
import okhttp3.internal.Util$$ExternalSyntheticLambda1;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public class Connector {
    public static final Connector OklabToSrgbPerceptual;
    public static final Connector$Companion$identity$1 SrgbIdentity;
    public static final Connector SrgbToOklabPerceptual;
    public final ColorSpace destination;
    public final float[] transform;
    public final ColorSpace transformDestination;
    public final ColorSpace transformSource;

    public final class RgbConnector extends Connector {
        public final Rgb mDestination;
        public final Rgb mSource;
        public final float[] mTransform;

        public RgbConnector(Rgb rgb, Rgb rgb2, int i) {
            float[] fArrMul3x3;
            super(rgb2, rgb, rgb2, null);
            this.mSource = rgb;
            this.mDestination = rgb2;
            WhitePoint whitePoint = rgb2.whitePoint;
            WhitePoint whitePoint2 = rgb.whitePoint;
            boolean zCompare = ResultKt.compare(whitePoint2, whitePoint);
            float[] fArrMul3x32 = rgb.transform;
            float[] fArr = rgb2.inverseTransform;
            if (zCompare) {
                fArrMul3x3 = ResultKt.mul3x3(fArr, fArrMul3x32);
            } else {
                float[] xyz$ui_graphics_release = whitePoint2.toXyz$ui_graphics_release();
                WhitePoint whitePoint3 = rgb2.whitePoint;
                float[] xyz$ui_graphics_release2 = whitePoint3.toXyz$ui_graphics_release();
                WhitePoint whitePoint4 = Utf8.D50;
                boolean zCompare2 = ResultKt.compare(whitePoint2, whitePoint4);
                float[] fArr2 = Utf8.D50Xyz;
                float[] fArr3 = Adaptation.Bradford.transform;
                fArrMul3x32 = zCompare2 ? fArrMul3x32 : ResultKt.mul3x3(ResultKt.chromaticAdaptation(fArr3, xyz$ui_graphics_release, Arrays.copyOf(fArr2, 3)), fArrMul3x32);
                fArrMul3x3 = ResultKt.mul3x3(ResultKt.compare(whitePoint3, whitePoint4) ? fArr : ResultKt.inverse3x3(ResultKt.mul3x3(ResultKt.chromaticAdaptation(fArr3, xyz$ui_graphics_release2, Arrays.copyOf(fArr2, 3)), rgb2.transform)), i == 3 ? ResultKt.mul3x3Diag(new float[]{xyz$ui_graphics_release[0] / xyz$ui_graphics_release2[0], xyz$ui_graphics_release[1] / xyz$ui_graphics_release2[1], xyz$ui_graphics_release[2] / xyz$ui_graphics_release2[2]}, fArrMul3x32) : fArrMul3x32);
            }
            this.mTransform = fArrMul3x3;
        }

        @Override // androidx.compose.ui.graphics.colorspace.Connector
        /* JADX INFO: renamed from: transformToColor-wmQWz5c$ui_graphics_release */
        public final long mo287transformToColorwmQWz5c$ui_graphics_release(float f, float f2, float f3, float f4) {
            Rgb rgb = this.mSource;
            float fInvoke = (float) rgb.eotfFunc.invoke(f);
            double d = f2;
            Util$$ExternalSyntheticLambda1 util$$ExternalSyntheticLambda1 = rgb.eotfFunc;
            float fInvoke2 = (float) util$$ExternalSyntheticLambda1.invoke(d);
            float fInvoke3 = (float) util$$ExternalSyntheticLambda1.invoke(f3);
            float[] fArr = this.mTransform;
            float fMul3x3Float3_0 = ResultKt.mul3x3Float3_0(fArr, fInvoke, fInvoke2, fInvoke3);
            float fMul3x3Float3_1 = ResultKt.mul3x3Float3_1(fArr, fInvoke, fInvoke2, fInvoke3);
            float fMul3x3Float3_2 = ResultKt.mul3x3Float3_2(fArr, fInvoke, fInvoke2, fInvoke3);
            Rgb rgb2 = this.mDestination;
            float fInvoke4 = (float) rgb2.oetfFunc.invoke(fMul3x3Float3_0);
            double d2 = fMul3x3Float3_1;
            Util$$ExternalSyntheticLambda1 util$$ExternalSyntheticLambda12 = rgb2.oetfFunc;
            return Matrix.Color(fInvoke4, (float) util$$ExternalSyntheticLambda12.invoke(d2), (float) util$$ExternalSyntheticLambda12.invoke(fMul3x3Float3_2), f4, rgb2);
        }
    }

    static {
        new Alignment.Companion();
        Rgb rgb = ColorSpaces.Srgb;
        SrgbIdentity = new Connector$Companion$identity$1(rgb);
        Oklab oklab = ColorSpaces.Oklab;
        SrgbToOklabPerceptual = new Connector(rgb, oklab, 0);
        OklabToSrgbPerceptual = new Connector(oklab, rgb, 0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public Connector(androidx.compose.ui.graphics.colorspace.ColorSpace r10, androidx.compose.ui.graphics.colorspace.ColorSpace r11, int r12) {
        /*
            r9 = this;
            long r0 = r10.model
            long r2 = androidx.compose.ui.graphics.colorspace.ColorModel.Rgb
            boolean r0 = androidx.compose.ui.graphics.colorspace.ColorModel.m284equalsimpl0(r0, r2)
            if (r0 == 0) goto Lf
            androidx.compose.ui.graphics.colorspace.ColorSpace r0 = kotlin.ResultKt.adapt$default(r10)
            goto L10
        Lf:
            r0 = r10
        L10:
            long r4 = r11.model
            boolean r1 = androidx.compose.ui.graphics.colorspace.ColorModel.m284equalsimpl0(r4, r2)
            if (r1 == 0) goto L1d
            androidx.compose.ui.graphics.colorspace.ColorSpace r1 = kotlin.ResultKt.adapt$default(r11)
            goto L1e
        L1d:
            r1 = r11
        L1e:
            r4 = 1
            r5 = 0
            r6 = 3
            if (r12 != r6) goto L25
            r12 = r4
            goto L26
        L25:
            r12 = r5
        L26:
            if (r12 != 0) goto L29
            goto L3f
        L29:
            long r7 = r10.model
            boolean r12 = androidx.compose.ui.graphics.colorspace.ColorModel.m284equalsimpl0(r7, r2)
            long r7 = r11.model
            boolean r2 = androidx.compose.ui.graphics.colorspace.ColorModel.m284equalsimpl0(r7, r2)
            if (r12 == 0) goto L3a
            if (r2 == 0) goto L3a
            goto L3f
        L3a:
            if (r12 != 0) goto L41
            if (r2 == 0) goto L3f
            goto L41
        L3f:
            r10 = 0
            goto L71
        L41:
            if (r12 == 0) goto L44
            goto L45
        L44:
            r10 = r11
        L45:
            androidx.compose.ui.graphics.colorspace.Rgb r10 = (androidx.compose.ui.graphics.colorspace.Rgb) r10
            float[] r3 = okio.Utf8.D50Xyz
            androidx.compose.ui.graphics.colorspace.WhitePoint r10 = r10.whitePoint
            if (r12 == 0) goto L52
            float[] r12 = r10.toXyz$ui_graphics_release()
            goto L53
        L52:
            r12 = r3
        L53:
            if (r2 == 0) goto L59
            float[] r3 = r10.toXyz$ui_graphics_release()
        L59:
            float[] r10 = new float[r6]
            r2 = r12[r5]
            r6 = r3[r5]
            float r2 = r2 / r6
            r10[r5] = r2
            r2 = r12[r4]
            r5 = r3[r4]
            float r2 = r2 / r5
            r10[r4] = r2
            r2 = 2
            r12 = r12[r2]
            r3 = r3[r2]
            float r12 = r12 / r3
            r10[r2] = r12
        L71:
            r9.<init>(r11, r0, r1, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.graphics.colorspace.Connector.<init>(androidx.compose.ui.graphics.colorspace.ColorSpace, androidx.compose.ui.graphics.colorspace.ColorSpace, int):void");
    }

    /* JADX INFO: renamed from: transformToColor-wmQWz5c$ui_graphics_release, reason: not valid java name */
    public long mo287transformToColorwmQWz5c$ui_graphics_release(float f, float f2, float f3, float f4) {
        ColorSpace colorSpace = this.transformSource;
        long xy$ui_graphics_release = colorSpace.toXy$ui_graphics_release(f, f2, f3);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (xy$ui_graphics_release >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (xy$ui_graphics_release & 4294967295L));
        float z$ui_graphics_release = colorSpace.toZ$ui_graphics_release(f, f2, f3);
        float[] fArr = this.transform;
        if (fArr != null) {
            fIntBitsToFloat *= fArr[0];
            fIntBitsToFloat2 *= fArr[1];
            z$ui_graphics_release *= fArr[2];
        }
        float f5 = fIntBitsToFloat2;
        float f6 = fIntBitsToFloat;
        return this.transformDestination.mo286xyzaToColorJlNiLsg$ui_graphics_release(f6, f5, z$ui_graphics_release, f4, this.destination);
    }

    public Connector(ColorSpace colorSpace, ColorSpace colorSpace2, ColorSpace colorSpace3, float[] fArr) {
        this.destination = colorSpace;
        this.transformSource = colorSpace2;
        this.transformDestination = colorSpace3;
        this.transform = fArr;
    }
}
