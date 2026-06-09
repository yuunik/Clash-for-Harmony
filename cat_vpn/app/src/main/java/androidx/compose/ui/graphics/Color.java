package androidx.compose.ui.graphics;

import androidx.compose.ui.graphics.colorspace.ColorSpace;
import androidx.compose.ui.graphics.colorspace.ColorSpaces;
import kotlin.UnsignedKt;

/* JADX INFO: loaded from: classes.dex */
public final class Color {
    public static final /* synthetic */ int $r8$clinit = 0;
    public static final long Black = Matrix.Color(4278190080L);
    public static final long Blue;
    public static final long Red;
    public static final long Transparent;
    public static final long Unspecified;
    public final long value;

    static {
        Matrix.Color(4282664004L);
        Matrix.Color(4287137928L);
        Matrix.Color(4291611852L);
        Matrix.Color(4294967295L);
        Red = Matrix.Color(4294901760L);
        Matrix.Color(4278255360L);
        Blue = Matrix.Color(4278190335L);
        Matrix.Color(4294967040L);
        Matrix.Color(4278255615L);
        Matrix.Color(4294902015L);
        Transparent = Matrix.Color(0);
        Unspecified = Matrix.Color(0.0f, 0.0f, 0.0f, 0.0f, ColorSpaces.Unspecified);
    }

    public /* synthetic */ Color(long j) {
        this.value = j;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0024  */
    /* JADX INFO: renamed from: convert-vNxB06k, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final long m250convertvNxB06k(long r7, androidx.compose.ui.graphics.colorspace.ColorSpace r9) {
        /*
            androidx.compose.ui.graphics.colorspace.ColorSpace r0 = m255getColorSpaceimpl(r7)
            boolean r1 = kotlin.UnsignedKt.areEqual(r9, r0)
            if (r1 == 0) goto Lb
            return r7
        Lb:
            androidx.compose.ui.graphics.colorspace.Rgb r1 = androidx.compose.ui.graphics.colorspace.ColorSpaces.Srgb
            if (r0 != r1) goto L1b
            if (r9 != r1) goto L14
            androidx.compose.ui.graphics.colorspace.Connector$Companion$identity$1 r9 = androidx.compose.ui.graphics.colorspace.Connector.SrgbIdentity
            goto L51
        L14:
            androidx.compose.ui.graphics.colorspace.Oklab r1 = androidx.compose.ui.graphics.colorspace.ColorSpaces.Oklab
            if (r9 != r1) goto L24
            androidx.compose.ui.graphics.colorspace.Connector r9 = androidx.compose.ui.graphics.colorspace.Connector.SrgbToOklabPerceptual
            goto L51
        L1b:
            androidx.compose.ui.graphics.colorspace.Oklab r2 = androidx.compose.ui.graphics.colorspace.ColorSpaces.Oklab
            if (r0 != r2) goto L24
            if (r9 != r1) goto L24
            androidx.compose.ui.graphics.colorspace.Connector r9 = androidx.compose.ui.graphics.colorspace.Connector.OklabToSrgbPerceptual
            goto L51
        L24:
            if (r0 != r9) goto L2e
            androidx.compose.ui.graphics.colorspace.Connector$Companion$identity$1 r9 = androidx.compose.ui.graphics.colorspace.Connector.SrgbIdentity
            androidx.compose.ui.graphics.colorspace.Connector$Companion$identity$1 r9 = new androidx.compose.ui.graphics.colorspace.Connector$Companion$identity$1
            r9.<init>(r0)
            goto L51
        L2e:
            long r1 = androidx.compose.ui.graphics.colorspace.ColorModel.Rgb
            long r3 = r0.model
            boolean r3 = androidx.compose.ui.graphics.colorspace.ColorModel.m284equalsimpl0(r3, r1)
            r4 = 0
            if (r3 == 0) goto L4b
            long r5 = r9.model
            boolean r1 = androidx.compose.ui.graphics.colorspace.ColorModel.m284equalsimpl0(r5, r1)
            if (r1 == 0) goto L4b
            androidx.compose.ui.graphics.colorspace.Connector$RgbConnector r1 = new androidx.compose.ui.graphics.colorspace.Connector$RgbConnector
            androidx.compose.ui.graphics.colorspace.Rgb r0 = (androidx.compose.ui.graphics.colorspace.Rgb) r0
            androidx.compose.ui.graphics.colorspace.Rgb r9 = (androidx.compose.ui.graphics.colorspace.Rgb) r9
            r1.<init>(r0, r9, r4)
            goto L50
        L4b:
            androidx.compose.ui.graphics.colorspace.Connector r1 = new androidx.compose.ui.graphics.colorspace.Connector
            r1.<init>(r0, r9, r4)
        L50:
            r9 = r1
        L51:
            float r0 = m257getRedimpl(r7)
            float r1 = m256getGreenimpl(r7)
            float r2 = m254getBlueimpl(r7)
            float r7 = m253getAlphaimpl(r7)
            long r7 = r9.mo287transformToColorwmQWz5c$ui_graphics_release(r0, r1, r2, r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.graphics.Color.m250convertvNxB06k(long, androidx.compose.ui.graphics.colorspace.ColorSpace):long");
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m252equalsimpl0(long j, long j2) {
        return j == j2;
    }

    /* JADX INFO: renamed from: getAlpha-impl, reason: not valid java name */
    public static final float m253getAlphaimpl(long j) {
        float fUlongToDouble;
        float f;
        if ((63 & j) == 0) {
            fUlongToDouble = (float) UnsignedKt.ulongToDouble((j >>> 56) & 255);
            f = 255.0f;
        } else {
            fUlongToDouble = (float) UnsignedKt.ulongToDouble((j >>> 6) & 1023);
            f = 1023.0f;
        }
        return fUlongToDouble / f;
    }

    /* JADX INFO: renamed from: getBlue-impl, reason: not valid java name */
    public static final float m254getBlueimpl(long j) {
        return (63 & j) == 0 ? ((float) UnsignedKt.ulongToDouble((j >>> 32) & 255)) / 255.0f : Float16.m260toFloatimpl((short) ((j >>> 16) & 65535));
    }

    /* JADX INFO: renamed from: getColorSpace-impl, reason: not valid java name */
    public static final ColorSpace m255getColorSpaceimpl(long j) {
        float[] fArr = ColorSpaces.SrgbPrimaries;
        return ColorSpaces.ColorSpacesArray[(int) (j & 63)];
    }

    /* JADX INFO: renamed from: getGreen-impl, reason: not valid java name */
    public static final float m256getGreenimpl(long j) {
        return (63 & j) == 0 ? ((float) UnsignedKt.ulongToDouble((j >>> 40) & 255)) / 255.0f : Float16.m260toFloatimpl((short) ((j >>> 32) & 65535));
    }

    /* JADX INFO: renamed from: getRed-impl, reason: not valid java name */
    public static final float m257getRedimpl(long j) {
        return (63 & j) == 0 ? ((float) UnsignedKt.ulongToDouble((j >>> 48) & 255)) / 255.0f : Float16.m260toFloatimpl((short) (r4 & 65535));
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m258toStringimpl(long j) {
        return "Color(" + m257getRedimpl(j) + ", " + m256getGreenimpl(j) + ", " + m254getBlueimpl(j) + ", " + m253getAlphaimpl(j) + ", " + m255getColorSpaceimpl(j).name + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Color) {
            return this.value == ((Color) obj).value;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.value);
    }

    public final String toString() {
        return m258toStringimpl(this.value);
    }
}
