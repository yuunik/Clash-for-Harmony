package androidx.compose.ui.graphics.drawscope;

import android.graphics.Paint;
import androidx.compose.ui.geometry.CornerRadius;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidImageBitmap;
import androidx.compose.ui.graphics.AndroidPaint;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DensityImpl;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.startup.StartupException;
import kotlin.UnsignedKt;

/* JADX INFO: loaded from: classes.dex */
public final class CanvasDrawScope implements DrawScope {
    public AndroidPaint fillPaint;
    public AndroidPaint strokePaint;
    public final DrawParams drawParams = new DrawParams();
    public final CanvasDrawScope$drawContext$1 drawContext = new CanvasDrawScope$drawContext$1(this);

    public final class DrawParams {
        public Canvas canvas;
        public Density density;
        public LayoutDirection layoutDirection;
        public long size;

        public DrawParams() {
            DensityImpl densityImpl = UnsignedKt.DefaultDensity;
            LayoutDirection layoutDirection = LayoutDirection.Ltr;
            EmptyCanvas emptyCanvas = new EmptyCanvas();
            long j = Size.Zero;
            this.density = densityImpl;
            this.layoutDirection = layoutDirection;
            this.canvas = emptyCanvas;
            this.size = j;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DrawParams)) {
                return false;
            }
            DrawParams drawParams = (DrawParams) obj;
            return UnsignedKt.areEqual(this.density, drawParams.density) && this.layoutDirection == drawParams.layoutDirection && UnsignedKt.areEqual(this.canvas, drawParams.canvas) && Size.m211equalsimpl0(this.size, drawParams.size);
        }

        public final int hashCode() {
            int iHashCode = (this.canvas.hashCode() + ((this.layoutDirection.hashCode() + (this.density.hashCode() * 31)) * 31)) * 31;
            long j = this.size;
            int i = Size.$r8$clinit;
            return Long.hashCode(j) + iHashCode;
        }

        public final String toString() {
            return "DrawParams(density=" + this.density + ", layoutDirection=" + this.layoutDirection + ", canvas=" + this.canvas + ", size=" + ((Object) Size.m216toStringimpl(this.size)) + ')';
        }
    }

    /* JADX INFO: renamed from: configurePaint-2qPWKa0$default, reason: not valid java name */
    public static AndroidPaint m288configurePaint2qPWKa0$default(CanvasDrawScope canvasDrawScope, long j, DrawStyle drawStyle, float f, ColorFilter colorFilter, int i) {
        AndroidPaint androidPaintSelectPaint = canvasDrawScope.selectPaint(drawStyle);
        long jM290modulate5vOe2sY = m290modulate5vOe2sY(f, j);
        Paint paint = androidPaintSelectPaint.internalPaint;
        if (!Color.m252equalsimpl0(Matrix.Color(paint.getColor()), jM290modulate5vOe2sY)) {
            androidPaintSelectPaint.m229setColor8_81llA(jM290modulate5vOe2sY);
        }
        if (androidPaintSelectPaint.internalShader != null) {
            androidPaintSelectPaint.setShader(null);
        }
        if (!UnsignedKt.areEqual(androidPaintSelectPaint.internalColorFilter, colorFilter)) {
            androidPaintSelectPaint.setColorFilter(colorFilter);
        }
        if (!(androidPaintSelectPaint._blendMode == i)) {
            androidPaintSelectPaint.m228setBlendModes9anfk8(i);
        }
        if (!(paint.isFilterBitmap())) {
            androidPaintSelectPaint.m230setFilterQualityvDHp3xo(1);
        }
        return androidPaintSelectPaint;
    }

    /* JADX INFO: renamed from: configurePaint-swdJneE$default, reason: not valid java name */
    public static /* synthetic */ AndroidPaint m289configurePaintswdJneE$default(CanvasDrawScope canvasDrawScope, Brush brush, DrawStyle drawStyle, float f, ColorFilter colorFilter, int i) {
        return canvasDrawScope.m291configurePaintswdJneE(brush, drawStyle, f, colorFilter, i, 1);
    }

    /* JADX INFO: renamed from: modulate-5vOe2sY, reason: not valid java name */
    public static long m290modulate5vOe2sY(float f, long j) {
        return !((f > 1.0f ? 1 : (f == 1.0f ? 0 : -1)) == 0) ? Matrix.Color(Color.m257getRedimpl(j), Color.m256getGreenimpl(j), Color.m254getBlueimpl(j), Color.m253getAlphaimpl(j) * f, Color.m255getColorSpaceimpl(j)) : j;
    }

    /* JADX INFO: renamed from: configurePaint-swdJneE, reason: not valid java name */
    public final AndroidPaint m291configurePaintswdJneE(Brush brush, DrawStyle drawStyle, float f, ColorFilter colorFilter, int i, int i2) {
        AndroidPaint androidPaintSelectPaint = selectPaint(drawStyle);
        Paint paint = androidPaintSelectPaint.internalPaint;
        if (brush != null) {
            brush.mo248applyToPq9zytI(f, mo321getSizeNHjbRc(), androidPaintSelectPaint);
        } else {
            if (!(((float) paint.getAlpha()) / 255.0f == f)) {
                androidPaintSelectPaint.setAlpha(f);
            }
        }
        if (!UnsignedKt.areEqual(androidPaintSelectPaint.internalColorFilter, colorFilter)) {
            androidPaintSelectPaint.setColorFilter(colorFilter);
        }
        if (!(androidPaintSelectPaint._blendMode == i)) {
            androidPaintSelectPaint.m228setBlendModes9anfk8(i);
        }
        if (!(paint.isFilterBitmap() == i2)) {
            androidPaintSelectPaint.m230setFilterQualityvDHp3xo(i2);
        }
        return androidPaintSelectPaint;
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: drawArc-yD3GUKo, reason: not valid java name */
    public final void mo292drawArcyD3GUKo(long j, float f, float f2, long j2, long j3, float f3, DrawStyle drawStyle, ColorFilter colorFilter, int i) {
        this.drawParams.canvas.drawArc(Offset.m203getXimpl(j2), Offset.m204getYimpl(j2), Size.m214getWidthimpl(j3) + Offset.m203getXimpl(j2), Size.m212getHeightimpl(j3) + Offset.m204getYimpl(j2), f, f2, m288configurePaint2qPWKa0$default(this, j, drawStyle, f3, colorFilter, i));
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: drawCircle-VaOC9Bg, reason: not valid java name */
    public final void mo293drawCircleVaOC9Bg(long j, float f, long j2, float f2, DrawStyle drawStyle, ColorFilter colorFilter, int i) {
        this.drawParams.canvas.mo222drawCircle9KIMszo(f, j2, m288configurePaint2qPWKa0$default(this, j, drawStyle, f2, colorFilter, i));
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: drawImage-AZ2fEMs, reason: not valid java name */
    public final void mo294drawImageAZ2fEMs(AndroidImageBitmap androidImageBitmap, long j, long j2, long j3, long j4, float f, DrawStyle drawStyle, ColorFilter colorFilter, int i, int i2) {
        this.drawParams.canvas.mo224drawImageRectHPBpro0(androidImageBitmap, j, j2, j3, j4, m291configurePaintswdJneE(null, drawStyle, f, colorFilter, i, i2));
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: drawImage-gbVJVH8, reason: not valid java name */
    public final void mo295drawImagegbVJVH8(AndroidImageBitmap androidImageBitmap, long j, float f, DrawStyle drawStyle, ColorFilter colorFilter, int i) {
        this.drawParams.canvas.mo223drawImaged4ec7I(androidImageBitmap, j, m289configurePaintswdJneE$default(this, null, drawStyle, f, colorFilter, i));
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: drawLine-1RTmtNc, reason: not valid java name */
    public final void mo296drawLine1RTmtNc(Brush brush, long j, long j2, float f, int i, float f2, ColorFilter colorFilter, int i2) {
        Canvas canvas = this.drawParams.canvas;
        AndroidPaint androidPaintPaint = this.strokePaint;
        if (androidPaintPaint == null) {
            androidPaintPaint = Matrix.Paint();
            androidPaintPaint.m233setStylek9PVt8s(1);
            this.strokePaint = androidPaintPaint;
        }
        AndroidPaint androidPaint = androidPaintPaint;
        brush.mo248applyToPq9zytI(f2, mo321getSizeNHjbRc(), androidPaint);
        if (!UnsignedKt.areEqual(androidPaint.internalColorFilter, colorFilter)) {
            androidPaint.setColorFilter(colorFilter);
        }
        if (!(androidPaint._blendMode == i2)) {
            androidPaint.m228setBlendModes9anfk8(i2);
        }
        Paint paint = androidPaint.internalPaint;
        if (!(paint.getStrokeWidth() == f)) {
            androidPaint.setStrokeWidth(f);
        }
        if (!(paint.getStrokeMiter() == 4.0f)) {
            paint.setStrokeMiter(4.0f);
        }
        if (!(androidPaint.m226getStrokeCapKaPHkGw() == i)) {
            androidPaint.m231setStrokeCapBeK7IIE(i);
        }
        if (!(androidPaint.m227getStrokeJoinLxFBmk8() == 0)) {
            androidPaint.m232setStrokeJoinWw9F2mQ(0);
        }
        if (!UnsignedKt.areEqual(null, null)) {
            paint.setPathEffect(null);
        }
        if (!(paint.isFilterBitmap())) {
            androidPaint.m230setFilterQualityvDHp3xo(1);
        }
        canvas.mo225drawLineWko1d7g(j, j2, androidPaint);
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: drawLine-NGM6Ib0, reason: not valid java name */
    public final void mo297drawLineNGM6Ib0(long j, long j2, long j3, float f, int i, float f2, ColorFilter colorFilter, int i2) {
        Canvas canvas = this.drawParams.canvas;
        AndroidPaint androidPaintPaint = this.strokePaint;
        if (androidPaintPaint == null) {
            androidPaintPaint = Matrix.Paint();
            androidPaintPaint.m233setStylek9PVt8s(1);
            this.strokePaint = androidPaintPaint;
        }
        AndroidPaint androidPaint = androidPaintPaint;
        long jM290modulate5vOe2sY = m290modulate5vOe2sY(f2, j);
        Paint paint = androidPaint.internalPaint;
        if (!Color.m252equalsimpl0(Matrix.Color(paint.getColor()), jM290modulate5vOe2sY)) {
            androidPaint.m229setColor8_81llA(jM290modulate5vOe2sY);
        }
        if (androidPaint.internalShader != null) {
            androidPaint.setShader(null);
        }
        if (!UnsignedKt.areEqual(androidPaint.internalColorFilter, colorFilter)) {
            androidPaint.setColorFilter(colorFilter);
        }
        if (!(androidPaint._blendMode == i2)) {
            androidPaint.m228setBlendModes9anfk8(i2);
        }
        if (!(paint.getStrokeWidth() == f)) {
            androidPaint.setStrokeWidth(f);
        }
        if (!(paint.getStrokeMiter() == 4.0f)) {
            paint.setStrokeMiter(4.0f);
        }
        if (!(androidPaint.m226getStrokeCapKaPHkGw() == i)) {
            androidPaint.m231setStrokeCapBeK7IIE(i);
        }
        if (!(androidPaint.m227getStrokeJoinLxFBmk8() == 0)) {
            androidPaint.m232setStrokeJoinWw9F2mQ(0);
        }
        if (!UnsignedKt.areEqual(null, null)) {
            paint.setPathEffect(null);
        }
        if (!(paint.isFilterBitmap())) {
            androidPaint.m230setFilterQualityvDHp3xo(1);
        }
        canvas.mo225drawLineWko1d7g(j2, j3, androidPaint);
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: drawPath-GBMwjPU, reason: not valid java name */
    public final void mo298drawPathGBMwjPU(Path path, Brush brush, float f, DrawStyle drawStyle, ColorFilter colorFilter, int i) {
        this.drawParams.canvas.drawPath(path, m289configurePaintswdJneE$default(this, brush, drawStyle, f, colorFilter, i));
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: drawPath-LG529CI, reason: not valid java name */
    public final void mo299drawPathLG529CI(Path path, long j, float f, DrawStyle drawStyle, ColorFilter colorFilter, int i) {
        this.drawParams.canvas.drawPath(path, m288configurePaint2qPWKa0$default(this, j, drawStyle, f, colorFilter, i));
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: drawRect-AsUm42w, reason: not valid java name */
    public final void mo300drawRectAsUm42w(Brush brush, long j, long j2, float f, DrawStyle drawStyle, ColorFilter colorFilter, int i) {
        this.drawParams.canvas.drawRect(Offset.m203getXimpl(j), Offset.m204getYimpl(j), Size.m214getWidthimpl(j2) + Offset.m203getXimpl(j), Size.m212getHeightimpl(j2) + Offset.m204getYimpl(j), m289configurePaintswdJneE$default(this, brush, drawStyle, f, colorFilter, i));
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: drawRect-n-J9OG0, reason: not valid java name */
    public final void mo301drawRectnJ9OG0(long j, long j2, long j3, float f, DrawStyle drawStyle, ColorFilter colorFilter, int i) {
        this.drawParams.canvas.drawRect(Offset.m203getXimpl(j2), Offset.m204getYimpl(j2), Size.m214getWidthimpl(j3) + Offset.m203getXimpl(j2), Size.m212getHeightimpl(j3) + Offset.m204getYimpl(j2), m288configurePaint2qPWKa0$default(this, j, drawStyle, f, colorFilter, i));
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: drawRoundRect-ZuiqVtQ, reason: not valid java name */
    public final void mo302drawRoundRectZuiqVtQ(Brush brush, long j, long j2, long j3, float f, DrawStyle drawStyle, ColorFilter colorFilter, int i) {
        this.drawParams.canvas.drawRoundRect(Offset.m203getXimpl(j), Offset.m204getYimpl(j), Offset.m203getXimpl(j) + Size.m214getWidthimpl(j2), Offset.m204getYimpl(j) + Size.m212getHeightimpl(j2), CornerRadius.m198getXimpl(j3), CornerRadius.m199getYimpl(j3), m289configurePaintswdJneE$default(this, brush, drawStyle, f, colorFilter, i));
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: drawRoundRect-u-Aw5IA, reason: not valid java name */
    public final void mo303drawRoundRectuAw5IA(long j, long j2, long j3, long j4, DrawStyle drawStyle, float f, ColorFilter colorFilter, int i) {
        this.drawParams.canvas.drawRoundRect(Offset.m203getXimpl(j2), Offset.m204getYimpl(j2), Size.m214getWidthimpl(j3) + Offset.m203getXimpl(j2), Size.m212getHeightimpl(j3) + Offset.m204getYimpl(j2), CornerRadius.m198getXimpl(j4), CornerRadius.m199getYimpl(j4), m288configurePaint2qPWKa0$default(this, j, drawStyle, f, colorFilter, i));
    }

    @Override // androidx.compose.ui.unit.Density
    public final float getDensity() {
        return this.drawParams.density.getDensity();
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    public final CanvasDrawScope$drawContext$1 getDrawContext() {
        return this.drawContext;
    }

    @Override // androidx.compose.ui.unit.Density
    public final float getFontScale() {
        return this.drawParams.density.getFontScale();
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    public final LayoutDirection getLayoutDirection() {
        return this.drawParams.layoutDirection;
    }

    public final AndroidPaint selectPaint(DrawStyle drawStyle) {
        if (UnsignedKt.areEqual(drawStyle, Fill.INSTANCE)) {
            AndroidPaint androidPaint = this.fillPaint;
            if (androidPaint != null) {
                return androidPaint;
            }
            AndroidPaint androidPaintPaint = Matrix.Paint();
            androidPaintPaint.m233setStylek9PVt8s(0);
            this.fillPaint = androidPaintPaint;
            return androidPaintPaint;
        }
        if (!(drawStyle instanceof Stroke)) {
            throw new StartupException();
        }
        AndroidPaint androidPaintPaint2 = this.strokePaint;
        if (androidPaintPaint2 == null) {
            androidPaintPaint2 = Matrix.Paint();
            androidPaintPaint2.m233setStylek9PVt8s(1);
            this.strokePaint = androidPaintPaint2;
        }
        Paint paint = androidPaintPaint2.internalPaint;
        float strokeWidth = paint.getStrokeWidth();
        Stroke stroke = (Stroke) drawStyle;
        float f = stroke.width;
        if (!(strokeWidth == f)) {
            androidPaintPaint2.setStrokeWidth(f);
        }
        int iM226getStrokeCapKaPHkGw = androidPaintPaint2.m226getStrokeCapKaPHkGw();
        int i = stroke.cap;
        if (!(iM226getStrokeCapKaPHkGw == i)) {
            androidPaintPaint2.m231setStrokeCapBeK7IIE(i);
        }
        float strokeMiter = paint.getStrokeMiter();
        float f2 = stroke.miter;
        if (!(strokeMiter == f2)) {
            paint.setStrokeMiter(f2);
        }
        int iM227getStrokeJoinLxFBmk8 = androidPaintPaint2.m227getStrokeJoinLxFBmk8();
        int i2 = stroke.join;
        if (!(iM227getStrokeJoinLxFBmk8 == i2)) {
            androidPaintPaint2.m232setStrokeJoinWw9F2mQ(i2);
        }
        if (!UnsignedKt.areEqual(null, null)) {
            paint.setPathEffect(null);
        }
        return androidPaintPaint2;
    }
}
