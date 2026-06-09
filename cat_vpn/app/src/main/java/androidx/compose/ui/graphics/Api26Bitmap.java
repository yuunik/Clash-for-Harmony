package androidx.compose.ui.graphics;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import androidx.compose.ui.graphics.colorspace.ColorSpace;
import androidx.compose.ui.graphics.colorspace.ColorSpaces;
import kotlin.UnsignedKt;

/* JADX INFO: loaded from: classes.dex */
public abstract class Api26Bitmap {
    public static final ColorSpace composeColorSpace$ui_graphics_release(Bitmap bitmap) {
        ColorSpace colorSpaceComposeColorSpace$ui_graphics_release;
        android.graphics.ColorSpace colorSpace = bitmap.getColorSpace();
        if (colorSpace != null && (colorSpaceComposeColorSpace$ui_graphics_release = composeColorSpace$ui_graphics_release(colorSpace)) != null) {
            return colorSpaceComposeColorSpace$ui_graphics_release;
        }
        float[] fArr = ColorSpaces.SrgbPrimaries;
        return ColorSpaces.Srgb;
    }

    public static final android.graphics.ColorSpace toFrameworkColorSpace$ui_graphics_release(ColorSpace colorSpace) {
        return android.graphics.ColorSpace.get(UnsignedKt.areEqual(colorSpace, ColorSpaces.Srgb) ? ColorSpace.Named.SRGB : UnsignedKt.areEqual(colorSpace, ColorSpaces.Aces) ? ColorSpace.Named.ACES : UnsignedKt.areEqual(colorSpace, ColorSpaces.Acescg) ? ColorSpace.Named.ACESCG : UnsignedKt.areEqual(colorSpace, ColorSpaces.AdobeRgb) ? ColorSpace.Named.ADOBE_RGB : UnsignedKt.areEqual(colorSpace, ColorSpaces.Bt2020) ? ColorSpace.Named.BT2020 : UnsignedKt.areEqual(colorSpace, ColorSpaces.Bt709) ? ColorSpace.Named.BT709 : UnsignedKt.areEqual(colorSpace, ColorSpaces.CieLab) ? ColorSpace.Named.CIE_LAB : UnsignedKt.areEqual(colorSpace, ColorSpaces.CieXyz) ? ColorSpace.Named.CIE_XYZ : UnsignedKt.areEqual(colorSpace, ColorSpaces.DciP3) ? ColorSpace.Named.DCI_P3 : UnsignedKt.areEqual(colorSpace, ColorSpaces.DisplayP3) ? ColorSpace.Named.DISPLAY_P3 : UnsignedKt.areEqual(colorSpace, ColorSpaces.ExtendedSrgb) ? ColorSpace.Named.EXTENDED_SRGB : UnsignedKt.areEqual(colorSpace, ColorSpaces.LinearExtendedSrgb) ? ColorSpace.Named.LINEAR_EXTENDED_SRGB : UnsignedKt.areEqual(colorSpace, ColorSpaces.LinearSrgb) ? ColorSpace.Named.LINEAR_SRGB : UnsignedKt.areEqual(colorSpace, ColorSpaces.Ntsc1953) ? ColorSpace.Named.NTSC_1953 : UnsignedKt.areEqual(colorSpace, ColorSpaces.ProPhotoRgb) ? ColorSpace.Named.PRO_PHOTO_RGB : UnsignedKt.areEqual(colorSpace, ColorSpaces.SmpteC) ? ColorSpace.Named.SMPTE_C : ColorSpace.Named.SRGB);
    }

    public static final androidx.compose.ui.graphics.colorspace.ColorSpace composeColorSpace$ui_graphics_release(android.graphics.ColorSpace colorSpace) {
        if (!UnsignedKt.areEqual(colorSpace, android.graphics.ColorSpace.get(ColorSpace.Named.SRGB))) {
            if (UnsignedKt.areEqual(colorSpace, android.graphics.ColorSpace.get(ColorSpace.Named.ACES))) {
                return ColorSpaces.Aces;
            }
            if (UnsignedKt.areEqual(colorSpace, android.graphics.ColorSpace.get(ColorSpace.Named.ACESCG))) {
                return ColorSpaces.Acescg;
            }
            if (UnsignedKt.areEqual(colorSpace, android.graphics.ColorSpace.get(ColorSpace.Named.ADOBE_RGB))) {
                return ColorSpaces.AdobeRgb;
            }
            if (UnsignedKt.areEqual(colorSpace, android.graphics.ColorSpace.get(ColorSpace.Named.BT2020))) {
                return ColorSpaces.Bt2020;
            }
            if (UnsignedKt.areEqual(colorSpace, android.graphics.ColorSpace.get(ColorSpace.Named.BT709))) {
                return ColorSpaces.Bt709;
            }
            if (UnsignedKt.areEqual(colorSpace, android.graphics.ColorSpace.get(ColorSpace.Named.CIE_LAB))) {
                return ColorSpaces.CieLab;
            }
            if (UnsignedKt.areEqual(colorSpace, android.graphics.ColorSpace.get(ColorSpace.Named.CIE_XYZ))) {
                return ColorSpaces.CieXyz;
            }
            if (UnsignedKt.areEqual(colorSpace, android.graphics.ColorSpace.get(ColorSpace.Named.DCI_P3))) {
                return ColorSpaces.DciP3;
            }
            if (UnsignedKt.areEqual(colorSpace, android.graphics.ColorSpace.get(ColorSpace.Named.DISPLAY_P3))) {
                return ColorSpaces.DisplayP3;
            }
            if (UnsignedKt.areEqual(colorSpace, android.graphics.ColorSpace.get(ColorSpace.Named.EXTENDED_SRGB))) {
                return ColorSpaces.ExtendedSrgb;
            }
            if (UnsignedKt.areEqual(colorSpace, android.graphics.ColorSpace.get(ColorSpace.Named.LINEAR_EXTENDED_SRGB))) {
                return ColorSpaces.LinearExtendedSrgb;
            }
            if (UnsignedKt.areEqual(colorSpace, android.graphics.ColorSpace.get(ColorSpace.Named.LINEAR_SRGB))) {
                return ColorSpaces.LinearSrgb;
            }
            if (UnsignedKt.areEqual(colorSpace, android.graphics.ColorSpace.get(ColorSpace.Named.NTSC_1953))) {
                return ColorSpaces.Ntsc1953;
            }
            if (UnsignedKt.areEqual(colorSpace, android.graphics.ColorSpace.get(ColorSpace.Named.PRO_PHOTO_RGB))) {
                return ColorSpaces.ProPhotoRgb;
            }
            if (UnsignedKt.areEqual(colorSpace, android.graphics.ColorSpace.get(ColorSpace.Named.SMPTE_C))) {
                return ColorSpaces.SmpteC;
            }
        }
        return ColorSpaces.Srgb;
    }
}
