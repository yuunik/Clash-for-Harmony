package androidx.compose.ui.text.platform;

import android.graphics.Paint;
import android.text.TextPaint;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.AndroidPaint;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.drawscope.Fill;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.text.style.TextDecoration;
import kotlin.UnsignedKt;

/* JADX INFO: loaded from: classes.dex */
public final class AndroidTextPaint extends TextPaint {
    public final AndroidPaint composePaint;
    public DrawStyle drawStyle;
    public Shadow shadow;
    public TextDecoration textDecoration;

    public AndroidTextPaint(float f) {
        super(1);
        ((TextPaint) this).density = f;
        this.composePaint = new AndroidPaint(this);
        this.textDecoration = TextDecoration.None;
        this.shadow = Shadow.None;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0024, code lost:
    
        if ((r10 != androidx.compose.ui.geometry.Size.Unspecified) != false) goto L16;
     */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0018  */
    /* JADX INFO: renamed from: setBrush-12SF9DM, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m439setBrush12SF9DM(androidx.compose.ui.graphics.Brush r9, long r10, float r12) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof androidx.compose.ui.graphics.SolidColor
            r1 = 1
            r2 = 0
            androidx.compose.ui.graphics.AndroidPaint r3 = r8.composePaint
            if (r0 == 0) goto L18
            r0 = r9
            androidx.compose.ui.graphics.SolidColor r0 = (androidx.compose.ui.graphics.SolidColor) r0
            long r4 = r0.value
            long r6 = androidx.compose.ui.graphics.Color.Unspecified
            int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r0 == 0) goto L15
            r0 = r1
            goto L16
        L15:
            r0 = r2
        L16:
            if (r0 != 0) goto L26
        L18:
            boolean r0 = r9 instanceof androidx.compose.ui.graphics.BrushKt$ShaderBrush$1
            if (r0 == 0) goto L42
            long r4 = androidx.compose.ui.geometry.Size.Unspecified
            int r0 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r0 == 0) goto L23
            goto L24
        L23:
            r1 = r2
        L24:
            if (r1 == 0) goto L42
        L26:
            boolean r0 = java.lang.Float.isNaN(r12)
            if (r0 == 0) goto L37
            android.graphics.Paint r12 = r3.internalPaint
            int r12 = r12.getAlpha()
            float r12 = (float) r12
            r0 = 1132396544(0x437f0000, float:255.0)
            float r12 = r12 / r0
            goto L3e
        L37:
            r0 = 0
            r1 = 1065353216(0x3f800000, float:1.0)
            float r12 = okio.Utf8.coerceIn(r12, r0, r1)
        L3e:
            r9.mo248applyToPq9zytI(r12, r10, r3)
            goto L48
        L42:
            if (r9 != 0) goto L48
            r9 = 0
            r3.setShader(r9)
        L48:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.text.platform.AndroidTextPaint.m439setBrush12SF9DM(androidx.compose.ui.graphics.Brush, long, float):void");
    }

    public final void setDrawStyle(DrawStyle drawStyle) {
        if (drawStyle == null || UnsignedKt.areEqual(this.drawStyle, drawStyle)) {
            return;
        }
        this.drawStyle = drawStyle;
        boolean zAreEqual = UnsignedKt.areEqual(drawStyle, Fill.INSTANCE);
        AndroidPaint androidPaint = this.composePaint;
        if (zAreEqual) {
            androidPaint.m233setStylek9PVt8s(0);
            return;
        }
        if (drawStyle instanceof Stroke) {
            androidPaint.m233setStylek9PVt8s(1);
            Stroke stroke = (Stroke) drawStyle;
            androidPaint.setStrokeWidth(stroke.width);
            Paint paint = androidPaint.internalPaint;
            paint.setStrokeMiter(stroke.miter);
            androidPaint.m232setStrokeJoinWw9F2mQ(stroke.join);
            androidPaint.m231setStrokeCapBeK7IIE(stroke.cap);
            paint.setPathEffect(null);
        }
    }

    public final void setShadow(Shadow shadow) {
        if (shadow == null || UnsignedKt.areEqual(this.shadow, shadow)) {
            return;
        }
        this.shadow = shadow;
        if (UnsignedKt.areEqual(shadow, Shadow.None)) {
            clearShadowLayer();
            return;
        }
        Shadow shadow2 = this.shadow;
        float f = shadow2.blurRadius;
        if (f == 0.0f) {
            f = Float.MIN_VALUE;
        }
        setShadowLayer(f, Offset.m203getXimpl(shadow2.offset), Offset.m204getYimpl(this.shadow.offset), Matrix.m274toArgb8_81llA(this.shadow.color));
    }

    public final void setTextDecoration(TextDecoration textDecoration) {
        if (textDecoration == null || UnsignedKt.areEqual(this.textDecoration, textDecoration)) {
            return;
        }
        this.textDecoration = textDecoration;
        int i = textDecoration.mask;
        setUnderlineText((1 | i) == i);
        TextDecoration textDecoration2 = this.textDecoration;
        textDecoration2.getClass();
        int i2 = textDecoration2.mask;
        setStrikeThruText((2 | i2) == i2);
    }
}
