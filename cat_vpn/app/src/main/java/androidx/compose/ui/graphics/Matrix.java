package androidx.compose.ui.graphics;

import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.os.Build;
import android.util.DisplayMetrics;
import androidx.compose.ui.ActualKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.MutableRect;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.colorspace.ColorModel;
import androidx.compose.ui.graphics.colorspace.ColorSpace;
import androidx.compose.ui.graphics.colorspace.ColorSpaces;
import androidx.compose.ui.graphics.colorspace.Oklab;
import androidx.compose.ui.graphics.colorspace.Rgb;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.jvm.functions.Function1;
import okhttp3.internal.Util$$ExternalSyntheticLambda1;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public abstract class Matrix {
    public static final RectangleShapeKt$RectangleShape$1 RectangleShape = new RectangleShapeKt$RectangleShape$1(0);
    public static Method inorderBarrierMethod;
    public static boolean orderMethodsFetched;
    public static Method reorderBarrierMethod;

    /* JADX WARN: Removed duplicated region for block: B:32:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final long Color(float r10, float r11, float r12, float r13, androidx.compose.ui.graphics.colorspace.ColorSpace r14) {
        /*
            Method dump skipped, instruction units count: 291
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.graphics.Matrix.Color(float, float, float, float, androidx.compose.ui.graphics.colorspace.ColorSpace):long");
    }

    /* JADX INFO: renamed from: ImageBitmap-x__-hDU$default, reason: not valid java name */
    public static AndroidImageBitmap m261ImageBitmapx__hDU$default(int i, int i2, int i3, int i4) {
        Bitmap bitmapCreateBitmap;
        if ((i4 & 4) != 0) {
            i3 = 0;
        }
        boolean z = (i4 & 8) != 0;
        Rgb rgb = (i4 & 16) != 0 ? ColorSpaces.Srgb : null;
        Bitmap.Config configM275toBitmapConfig1JJdX4A = m275toBitmapConfig1JJdX4A(i3);
        if (Build.VERSION.SDK_INT >= 26) {
            bitmapCreateBitmap = Bitmap.createBitmap((DisplayMetrics) null, i, i2, m275toBitmapConfig1JJdX4A(i3), z, Api26Bitmap.toFrameworkColorSpace$ui_graphics_release(rgb));
        } else {
            bitmapCreateBitmap = Bitmap.createBitmap((DisplayMetrics) null, i, i2, configM275toBitmapConfig1JJdX4A);
            bitmapCreateBitmap.setHasAlpha(z);
        }
        return new AndroidImageBitmap(bitmapCreateBitmap);
    }

    public static final AndroidPaint Paint() {
        return new AndroidPaint(new Paint(7));
    }

    public static final AndroidPath Path() {
        return new AndroidPath(new android.graphics.Path());
    }

    /* JADX INFO: renamed from: compositeOver--OWjLjI, reason: not valid java name */
    public static final long m262compositeOverOWjLjI(long j, long j2) {
        long jM250convertvNxB06k = Color.m250convertvNxB06k(j, Color.m255getColorSpaceimpl(j2));
        float fM253getAlphaimpl = Color.m253getAlphaimpl(j2);
        float fM253getAlphaimpl2 = Color.m253getAlphaimpl(jM250convertvNxB06k);
        float f = 1.0f - fM253getAlphaimpl2;
        float f2 = (fM253getAlphaimpl * f) + fM253getAlphaimpl2;
        return Color((f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1)) == 0 ? 0.0f : (((Color.m257getRedimpl(j2) * fM253getAlphaimpl) * f) + (Color.m257getRedimpl(jM250convertvNxB06k) * fM253getAlphaimpl2)) / f2, (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1)) == 0 ? 0.0f : (((Color.m256getGreenimpl(j2) * fM253getAlphaimpl) * f) + (Color.m256getGreenimpl(jM250convertvNxB06k) * fM253getAlphaimpl2)) / f2, f2 == 0.0f ? 0.0f : (((Color.m254getBlueimpl(j2) * fM253getAlphaimpl) * f) + (Color.m254getBlueimpl(jM250convertvNxB06k) * fM253getAlphaimpl2)) / f2, f2, Color.m255getColorSpaceimpl(j2));
    }

    /* JADX INFO: renamed from: constructor-impl$default, reason: not valid java name */
    public static float[] m263constructorimpl$default() {
        return new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
    }

    public static void enableZ(android.graphics.Canvas canvas, boolean z) {
        Method method;
        Method declaredMethod;
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            CanvasZHelper.INSTANCE.enableZ(canvas, z);
            return;
        }
        if (!orderMethodsFetched) {
            try {
                if (i == 28) {
                    Method declaredMethod2 = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, new Class[0].getClass());
                    reorderBarrierMethod = (Method) declaredMethod2.invoke(android.graphics.Canvas.class, "insertReorderBarrier", new Class[0]);
                    declaredMethod = (Method) declaredMethod2.invoke(android.graphics.Canvas.class, "insertInorderBarrier", new Class[0]);
                } else {
                    reorderBarrierMethod = android.graphics.Canvas.class.getDeclaredMethod("insertReorderBarrier", new Class[0]);
                    declaredMethod = android.graphics.Canvas.class.getDeclaredMethod("insertInorderBarrier", new Class[0]);
                }
                inorderBarrierMethod = declaredMethod;
                Method method2 = reorderBarrierMethod;
                if (method2 != null) {
                    method2.setAccessible(true);
                }
                Method method3 = inorderBarrierMethod;
                if (method3 != null) {
                    method3.setAccessible(true);
                }
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            }
            orderMethodsFetched = true;
        }
        if (z) {
            try {
                Method method4 = reorderBarrierMethod;
                if (method4 != null) {
                    method4.invoke(canvas, new Object[0]);
                }
            } catch (IllegalAccessException | InvocationTargetException unused2) {
                return;
            }
        }
        if (z || (method = inorderBarrierMethod) == null) {
            return;
        }
        method.invoke(canvas, new Object[0]);
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m264equalsimpl0(int i, int i2) {
        return i == i2;
    }

    public static final Modifier graphicsLayer(Modifier modifier, Function1 function1) {
        return modifier.then(new BlockGraphicsLayerElement(function1));
    }

    /* JADX INFO: renamed from: graphicsLayer-Ap8cVGQ, reason: not valid java name */
    public static final Modifier m265graphicsLayerAp8cVGQ(Modifier modifier, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, long j, Shape shape, boolean z, long j2, long j3, int i) {
        return modifier.then(new GraphicsLayerModifierNodeElement(f, f2, f3, f4, f5, f6, f7, f8, f9, f10, j, shape, z, j2, j3, i));
    }

    /* JADX INFO: renamed from: lerp-jxsXWHM, reason: not valid java name */
    public static final long m267lerpjxsXWHM(float f, long j, long j2) {
        Oklab oklab = ColorSpaces.Oklab;
        long jM250convertvNxB06k = Color.m250convertvNxB06k(j, oklab);
        long jM250convertvNxB06k2 = Color.m250convertvNxB06k(j2, oklab);
        float fM253getAlphaimpl = Color.m253getAlphaimpl(jM250convertvNxB06k);
        float fM257getRedimpl = Color.m257getRedimpl(jM250convertvNxB06k);
        float fM256getGreenimpl = Color.m256getGreenimpl(jM250convertvNxB06k);
        float fM254getBlueimpl = Color.m254getBlueimpl(jM250convertvNxB06k);
        float fM253getAlphaimpl2 = Color.m253getAlphaimpl(jM250convertvNxB06k2);
        float fM257getRedimpl2 = Color.m257getRedimpl(jM250convertvNxB06k2);
        float fM256getGreenimpl2 = Color.m256getGreenimpl(jM250convertvNxB06k2);
        float fM254getBlueimpl2 = Color.m254getBlueimpl(jM250convertvNxB06k2);
        return Color.m250convertvNxB06k(Color(Utf8.lerp(fM257getRedimpl, fM257getRedimpl2, f), Utf8.lerp(fM256getGreenimpl, fM256getGreenimpl2, f), Utf8.lerp(fM254getBlueimpl, fM254getBlueimpl2, f), Utf8.lerp(fM253getAlphaimpl, fM253getAlphaimpl2, f), oklab), Color.m255getColorSpaceimpl(j2));
    }

    /* JADX INFO: renamed from: luminance-8_81llA, reason: not valid java name */
    public static final float m268luminance8_81llA(long j) {
        ColorSpace colorSpaceM255getColorSpaceimpl = Color.m255getColorSpaceimpl(j);
        if (!ColorModel.m284equalsimpl0(colorSpaceM255getColorSpaceimpl.model, ColorModel.Rgb)) {
            throw new IllegalArgumentException(("The specified color must be encoded in an RGB color space. The supplied color space is " + ((Object) ColorModel.m285toStringimpl(colorSpaceM255getColorSpaceimpl.model))).toString());
        }
        double dM257getRedimpl = Color.m257getRedimpl(j);
        Util$$ExternalSyntheticLambda1 util$$ExternalSyntheticLambda1 = ((Rgb) colorSpaceM255getColorSpaceimpl).eotfFunc;
        double dInvoke = util$$ExternalSyntheticLambda1.invoke(dM257getRedimpl);
        float fInvoke = (float) ((util$$ExternalSyntheticLambda1.invoke(Color.m254getBlueimpl(j)) * 0.0722d) + (util$$ExternalSyntheticLambda1.invoke(Color.m256getGreenimpl(j)) * 0.7152d) + (dInvoke * 0.2126d));
        float f = 0.0f;
        if (fInvoke > 0.0f) {
            f = 1.0f;
            if (fInvoke < 1.0f) {
                return fInvoke;
            }
        }
        return f;
    }

    /* JADX INFO: renamed from: map-MK-Hz9U, reason: not valid java name */
    public static final long m269mapMKHz9U(float[] fArr, long j) {
        float fM203getXimpl = Offset.m203getXimpl(j);
        float fM204getYimpl = Offset.m204getYimpl(j);
        float f = 1 / (((fArr[7] * fM204getYimpl) + (fArr[3] * fM203getXimpl)) + fArr[15]);
        if (!((Float.isInfinite(f) || Float.isNaN(f)) ? false : true)) {
            f = 0.0f;
        }
        return ActualKt.Offset(((fArr[4] * fM204getYimpl) + (fArr[0] * fM203getXimpl) + fArr[12]) * f, ((fArr[5] * fM204getYimpl) + (fArr[1] * fM203getXimpl) + fArr[13]) * f);
    }

    /* JADX INFO: renamed from: map-impl, reason: not valid java name */
    public static final void m270mapimpl(float[] fArr, MutableRect mutableRect) {
        long jM269mapMKHz9U = m269mapMKHz9U(fArr, ActualKt.Offset(mutableRect.left, mutableRect.top));
        long jM269mapMKHz9U2 = m269mapMKHz9U(fArr, ActualKt.Offset(mutableRect.left, mutableRect.bottom));
        long jM269mapMKHz9U3 = m269mapMKHz9U(fArr, ActualKt.Offset(mutableRect.right, mutableRect.top));
        long jM269mapMKHz9U4 = m269mapMKHz9U(fArr, ActualKt.Offset(mutableRect.right, mutableRect.bottom));
        mutableRect.left = Math.min(Math.min(Offset.m203getXimpl(jM269mapMKHz9U), Offset.m203getXimpl(jM269mapMKHz9U2)), Math.min(Offset.m203getXimpl(jM269mapMKHz9U3), Offset.m203getXimpl(jM269mapMKHz9U4)));
        mutableRect.top = Math.min(Math.min(Offset.m204getYimpl(jM269mapMKHz9U), Offset.m204getYimpl(jM269mapMKHz9U2)), Math.min(Offset.m204getYimpl(jM269mapMKHz9U3), Offset.m204getYimpl(jM269mapMKHz9U4)));
        mutableRect.right = Math.max(Math.max(Offset.m203getXimpl(jM269mapMKHz9U), Offset.m203getXimpl(jM269mapMKHz9U2)), Math.max(Offset.m203getXimpl(jM269mapMKHz9U3), Offset.m203getXimpl(jM269mapMKHz9U4)));
        mutableRect.bottom = Math.max(Math.max(Offset.m204getYimpl(jM269mapMKHz9U), Offset.m204getYimpl(jM269mapMKHz9U2)), Math.max(Offset.m204getYimpl(jM269mapMKHz9U3), Offset.m204getYimpl(jM269mapMKHz9U4)));
    }

    /* JADX INFO: renamed from: reset-impl, reason: not valid java name */
    public static final void m271resetimpl(float[] fArr) {
        int i = 0;
        while (i < 4) {
            int i2 = 0;
            while (i2 < 4) {
                fArr[(i2 * 4) + i] = i == i2 ? 1.0f : 0.0f;
                i2++;
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: setFrom-tU-YjHk, reason: not valid java name */
    public static final void m272setFromtUYjHk(android.graphics.Matrix matrix, float[] fArr) {
        matrix.getValues(fArr);
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        float f4 = fArr[3];
        float f5 = fArr[4];
        float f6 = fArr[5];
        float f7 = fArr[6];
        float f8 = fArr[7];
        float f9 = fArr[8];
        fArr[0] = f;
        fArr[1] = f4;
        fArr[2] = 0.0f;
        fArr[3] = f7;
        fArr[4] = f2;
        fArr[5] = f5;
        fArr[6] = 0.0f;
        fArr[7] = f8;
        fArr[8] = 0.0f;
        fArr[9] = 0.0f;
        fArr[10] = 1.0f;
        fArr[11] = 0.0f;
        fArr[12] = f3;
        fArr[13] = f6;
        fArr[14] = 0.0f;
        fArr[15] = f9;
    }

    /* JADX INFO: renamed from: toAndroidBlendMode-s9anfk8, reason: not valid java name */
    public static final android.graphics.BlendMode m273toAndroidBlendModes9anfk8(int i) {
        if (i == 0) {
            return android.graphics.BlendMode.CLEAR;
        }
        if (i == 1) {
            return android.graphics.BlendMode.SRC;
        }
        if (i == 2) {
            return android.graphics.BlendMode.DST;
        }
        if (i == 3) {
            return android.graphics.BlendMode.SRC_OVER;
        }
        if (i == 4) {
            return android.graphics.BlendMode.DST_OVER;
        }
        if (i == 5) {
            return android.graphics.BlendMode.SRC_IN;
        }
        if (i == 6) {
            return android.graphics.BlendMode.DST_IN;
        }
        if (i == 7) {
            return android.graphics.BlendMode.SRC_OUT;
        }
        if (i == 8) {
            return android.graphics.BlendMode.DST_OUT;
        }
        if (i == 9) {
            return android.graphics.BlendMode.SRC_ATOP;
        }
        if (i == 10) {
            return android.graphics.BlendMode.DST_ATOP;
        }
        if (i == 11) {
            return android.graphics.BlendMode.XOR;
        }
        if (i == 12) {
            return android.graphics.BlendMode.PLUS;
        }
        if (i == 13) {
            return android.graphics.BlendMode.MODULATE;
        }
        if (i == 14) {
            return android.graphics.BlendMode.SCREEN;
        }
        if (i == 15) {
            return android.graphics.BlendMode.OVERLAY;
        }
        if (i == 16) {
            return android.graphics.BlendMode.DARKEN;
        }
        if (i == 17) {
            return android.graphics.BlendMode.LIGHTEN;
        }
        if (i == 18) {
            return android.graphics.BlendMode.COLOR_DODGE;
        }
        if (i == 19) {
            return android.graphics.BlendMode.COLOR_BURN;
        }
        if (i == 20) {
            return android.graphics.BlendMode.HARD_LIGHT;
        }
        if (i == 21) {
            return android.graphics.BlendMode.SOFT_LIGHT;
        }
        if (i == 22) {
            return android.graphics.BlendMode.DIFFERENCE;
        }
        if (i == 23) {
            return android.graphics.BlendMode.EXCLUSION;
        }
        if (i == 24) {
            return android.graphics.BlendMode.MULTIPLY;
        }
        if (i == 25) {
            return android.graphics.BlendMode.HUE;
        }
        if (i == 26) {
            return android.graphics.BlendMode.SATURATION;
        }
        if (i == 27) {
            return android.graphics.BlendMode.COLOR;
        }
        return i == 28 ? android.graphics.BlendMode.LUMINOSITY : android.graphics.BlendMode.SRC_OVER;
    }

    /* JADX INFO: renamed from: toArgb-8_81llA, reason: not valid java name */
    public static final int m274toArgb8_81llA(long j) {
        float[] fArr = ColorSpaces.SrgbPrimaries;
        return (int) (Color.m250convertvNxB06k(j, ColorSpaces.Srgb) >>> 32);
    }

    /* JADX INFO: renamed from: toBitmapConfig-1JJdX4A, reason: not valid java name */
    public static final Bitmap.Config m275toBitmapConfig1JJdX4A(int i) {
        if (!(i == 0)) {
            if (i == 1) {
                return Bitmap.Config.ALPHA_8;
            }
            if (i == 2) {
                return Bitmap.Config.RGB_565;
            }
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 26) {
                if (i == 3) {
                    return Bitmap.Config.RGBA_F16;
                }
            }
            if (i2 >= 26) {
                if (i == 4) {
                    return Bitmap.Config.HARDWARE;
                }
            }
        }
        return Bitmap.Config.ARGB_8888;
    }

    /* JADX INFO: renamed from: toPorterDuffMode-s9anfk8, reason: not valid java name */
    public static final PorterDuff.Mode m276toPorterDuffModes9anfk8(int i) {
        if (i == 0) {
            return PorterDuff.Mode.CLEAR;
        }
        if (i == 1) {
            return PorterDuff.Mode.SRC;
        }
        if (i == 2) {
            return PorterDuff.Mode.DST;
        }
        if (!(i == 3)) {
            if (i == 4) {
                return PorterDuff.Mode.DST_OVER;
            }
            if (i == 5) {
                return PorterDuff.Mode.SRC_IN;
            }
            if (i == 6) {
                return PorterDuff.Mode.DST_IN;
            }
            if (i == 7) {
                return PorterDuff.Mode.SRC_OUT;
            }
            if (i == 8) {
                return PorterDuff.Mode.DST_OUT;
            }
            if (i == 9) {
                return PorterDuff.Mode.SRC_ATOP;
            }
            if (i == 10) {
                return PorterDuff.Mode.DST_ATOP;
            }
            if (i == 11) {
                return PorterDuff.Mode.XOR;
            }
            if (i == 12) {
                return PorterDuff.Mode.ADD;
            }
            if (i == 14) {
                return PorterDuff.Mode.SCREEN;
            }
            if (i == 15) {
                return PorterDuff.Mode.OVERLAY;
            }
            if (i == 16) {
                return PorterDuff.Mode.DARKEN;
            }
            if (i == 17) {
                return PorterDuff.Mode.LIGHTEN;
            }
            if (i == 13) {
                return PorterDuff.Mode.MULTIPLY;
            }
        }
        return PorterDuff.Mode.SRC_OVER;
    }

    /* JADX INFO: renamed from: translate-impl$default, reason: not valid java name */
    public static void m277translateimpl$default(float[] fArr, float f, float f2) {
        float f3 = (fArr[8] * 0.0f) + (fArr[4] * f2) + (fArr[0] * f) + fArr[12];
        float f4 = (fArr[9] * 0.0f) + (fArr[5] * f2) + (fArr[1] * f) + fArr[13];
        float f5 = (fArr[10] * 0.0f) + (fArr[6] * f2) + (fArr[2] * f) + fArr[14];
        float f6 = (fArr[11] * 0.0f) + (fArr[7] * f2) + (fArr[3] * f) + fArr[15];
        fArr[12] = f3;
        fArr[13] = f4;
        fArr[14] = f5;
        fArr[15] = f6;
    }

    public static final long Color(int i) {
        long j = ((long) i) << 32;
        int i2 = Color.$r8$clinit;
        return j;
    }

    public static final long Color(long j) {
        long j2 = (j & 4294967295L) << 32;
        int i = Color.$r8$clinit;
        return j2;
    }
}
