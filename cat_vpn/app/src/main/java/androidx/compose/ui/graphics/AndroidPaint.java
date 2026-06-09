package androidx.compose.ui.graphics;

import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class AndroidPaint {
    public int _blendMode = 3;
    public ColorFilter internalColorFilter;
    public final Paint internalPaint;
    public Shader internalShader;

    public AndroidPaint(Paint paint) {
        this.internalPaint = paint;
    }

    /* JADX INFO: renamed from: getStrokeCap-KaPHkGw, reason: not valid java name */
    public final int m226getStrokeCapKaPHkGw() {
        Paint.Cap strokeCap = this.internalPaint.getStrokeCap();
        int i = strokeCap == null ? -1 : AndroidPaint_androidKt$WhenMappings.$EnumSwitchMapping$1[strokeCap.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return 1;
            }
            if (i == 3) {
                return 2;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: getStrokeJoin-LxFBmk8, reason: not valid java name */
    public final int m227getStrokeJoinLxFBmk8() {
        Paint.Join strokeJoin = this.internalPaint.getStrokeJoin();
        int i = strokeJoin == null ? -1 : AndroidPaint_androidKt$WhenMappings.$EnumSwitchMapping$2[strokeJoin.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return 2;
            }
            if (i == 3) {
                return 1;
            }
        }
        return 0;
    }

    public final void setAlpha(float f) {
        this.internalPaint.setAlpha((int) Math.rint(f * 255.0f));
    }

    /* JADX INFO: renamed from: setBlendMode-s9anfk8, reason: not valid java name */
    public final void m228setBlendModes9anfk8(int i) {
        if (this._blendMode == i) {
            return;
        }
        this._blendMode = i;
        int i2 = Build.VERSION.SDK_INT;
        Paint paint = this.internalPaint;
        if (i2 >= 29) {
            WrapperVerificationHelperMethods.INSTANCE.m283setBlendModeGB0RdKg(paint, i);
        } else {
            paint.setXfermode(new PorterDuffXfermode(Matrix.m276toPorterDuffModes9anfk8(i)));
        }
    }

    /* JADX INFO: renamed from: setColor-8_81llA, reason: not valid java name */
    public final void m229setColor8_81llA(long j) {
        this.internalPaint.setColor(Matrix.m274toArgb8_81llA(j));
    }

    public final void setColorFilter(ColorFilter colorFilter) {
        this.internalColorFilter = colorFilter;
        this.internalPaint.setColorFilter(colorFilter != null ? colorFilter.nativeColorFilter : null);
    }

    /* JADX INFO: renamed from: setFilterQuality-vDHp3xo, reason: not valid java name */
    public final void m230setFilterQualityvDHp3xo(int i) {
        this.internalPaint.setFilterBitmap(!(i == 0));
    }

    public final void setShader(Shader shader) {
        this.internalShader = shader;
        this.internalPaint.setShader(shader);
    }

    /* JADX INFO: renamed from: setStrokeCap-BeK7IIE, reason: not valid java name */
    public final void m231setStrokeCapBeK7IIE(int i) {
        Paint.Cap cap;
        if (i == 2) {
            cap = Paint.Cap.SQUARE;
        } else {
            cap = i == 1 ? Paint.Cap.ROUND : Paint.Cap.BUTT;
        }
        this.internalPaint.setStrokeCap(cap);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x001d  */
    /* JADX INFO: renamed from: setStrokeJoin-Ww9F2mQ, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m232setStrokeJoinWw9F2mQ(int r4) {
        /*
            r3 = this;
            r0 = 0
            r1 = 1
            if (r4 != 0) goto L6
            r2 = r1
            goto L7
        L6:
            r2 = r0
        L7:
            if (r2 == 0) goto La
            goto L1d
        La:
            r2 = 2
            if (r4 != r2) goto Lf
            r2 = r1
            goto L10
        Lf:
            r2 = r0
        L10:
            if (r2 == 0) goto L15
            android.graphics.Paint$Join r4 = android.graphics.Paint.Join.BEVEL
            goto L1f
        L15:
            if (r4 != r1) goto L18
            r0 = r1
        L18:
            if (r0 == 0) goto L1d
            android.graphics.Paint$Join r4 = android.graphics.Paint.Join.ROUND
            goto L1f
        L1d:
            android.graphics.Paint$Join r4 = android.graphics.Paint.Join.MITER
        L1f:
            android.graphics.Paint r0 = r3.internalPaint
            r0.setStrokeJoin(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.graphics.AndroidPaint.m232setStrokeJoinWw9F2mQ(int):void");
    }

    public final void setStrokeWidth(float f) {
        this.internalPaint.setStrokeWidth(f);
    }

    /* JADX INFO: renamed from: setStyle-k9PVt8s, reason: not valid java name */
    public final void m233setStylek9PVt8s(int i) {
        this.internalPaint.setStyle(i == 1 ? Paint.Style.STROKE : Paint.Style.FILL);
    }
}
