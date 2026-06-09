package androidx.compose.ui.graphics.drawscope;

import androidx.compose.ui.geometry.CornerRadius;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidImageBitmap;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.UnsignedKt;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public interface DrawScope extends Density {
    /* JADX INFO: renamed from: drawImage-AZ2fEMs$default, reason: not valid java name */
    static void m310drawImageAZ2fEMs$default(DrawScope drawScope, AndroidImageBitmap androidImageBitmap, long j, long j2, long j3, float f, ColorFilter colorFilter, int i, int i2) {
        long j4 = (i2 & 2) != 0 ? IntOffset.Zero : j;
        long jIntSize = (i2 & 4) != 0 ? UnsignedKt.IntSize(androidImageBitmap.getWidth(), androidImageBitmap.getHeight()) : j2;
        drawScope.mo294drawImageAZ2fEMs(androidImageBitmap, j4, jIntSize, (i2 & 8) != 0 ? IntOffset.Zero : 0L, (i2 & 16) != 0 ? jIntSize : j3, (i2 & 32) != 0 ? 1.0f : f, (i2 & 64) != 0 ? Fill.INSTANCE : null, (i2 & 128) != 0 ? null : colorFilter, (i2 & 256) != 0 ? 3 : 0, (i2 & 512) != 0 ? 1 : i);
    }

    /* JADX INFO: renamed from: drawPath-GBMwjPU$default, reason: not valid java name */
    static /* synthetic */ void m313drawPathGBMwjPU$default(DrawScope drawScope, Path path, Brush brush, float f, Stroke stroke, int i) {
        if ((i & 4) != 0) {
            f = 1.0f;
        }
        float f2 = f;
        DrawStyle drawStyle = stroke;
        if ((i & 8) != 0) {
            drawStyle = Fill.INSTANCE;
        }
        drawScope.mo298drawPathGBMwjPU(path, brush, f2, drawStyle, null, (i & 32) != 0 ? 3 : 0);
    }

    /* JADX INFO: renamed from: drawRect-AsUm42w$default, reason: not valid java name */
    static void m315drawRectAsUm42w$default(DrawScope drawScope, Brush brush, long j, long j2, float f, DrawStyle drawStyle, int i) {
        long j3 = (i & 2) != 0 ? Offset.Zero : j;
        drawScope.mo300drawRectAsUm42w(brush, j3, (i & 4) != 0 ? m319offsetSizePENXr5M(drawScope.mo321getSizeNHjbRc(), j3) : j2, (i & 8) != 0 ? 1.0f : f, (i & 16) != 0 ? Fill.INSTANCE : drawStyle, null, (i & 64) != 0 ? 3 : 0);
    }

    /* JADX INFO: renamed from: drawRect-n-J9OG0$default, reason: not valid java name */
    static void m316drawRectnJ9OG0$default(DrawScope drawScope, long j, long j2, long j3, int i) {
        long j4 = (i & 2) != 0 ? Offset.Zero : j2;
        drawScope.mo301drawRectnJ9OG0(j, j4, (i & 4) != 0 ? m319offsetSizePENXr5M(drawScope.mo321getSizeNHjbRc(), j4) : j3, (i & 8) != 0 ? 1.0f : 0.0f, (i & 16) != 0 ? Fill.INSTANCE : null, null, (i & 64) != 0 ? 3 : 0);
    }

    /* JADX INFO: renamed from: drawRoundRect-ZuiqVtQ$default, reason: not valid java name */
    static void m317drawRoundRectZuiqVtQ$default(DrawScope drawScope, Brush brush, long j, long j2, long j3, Stroke stroke, int i) {
        long j4 = (i & 2) != 0 ? Offset.Zero : j;
        drawScope.mo302drawRoundRectZuiqVtQ(brush, j4, (i & 4) != 0 ? m319offsetSizePENXr5M(drawScope.mo321getSizeNHjbRc(), j4) : j2, (i & 8) != 0 ? CornerRadius.Zero : j3, (i & 16) != 0 ? 1.0f : 0.0f, (i & 32) != 0 ? Fill.INSTANCE : stroke, null, (i & 128) != 0 ? 3 : 0);
    }

    /* JADX INFO: renamed from: drawRoundRect-u-Aw5IA$default, reason: not valid java name */
    static void m318drawRoundRectuAw5IA$default(DrawScope drawScope, long j, long j2, long j3, long j4, DrawStyle drawStyle, int i) {
        long j5 = (i & 2) != 0 ? Offset.Zero : j2;
        drawScope.mo303drawRoundRectuAw5IA(j, j5, (i & 4) != 0 ? m319offsetSizePENXr5M(drawScope.mo321getSizeNHjbRc(), j5) : j3, (i & 8) != 0 ? CornerRadius.Zero : j4, (i & 16) != 0 ? Fill.INSTANCE : drawStyle, (i & 32) != 0 ? 1.0f : 0.0f, null, (i & 128) != 0 ? 3 : 0);
    }

    /* JADX INFO: renamed from: offsetSize-PENXr5M, reason: not valid java name */
    private static long m319offsetSizePENXr5M(long j, long j2) {
        return _UtilKt.Size(Size.m214getWidthimpl(j) - Offset.m203getXimpl(j2), Size.m212getHeightimpl(j) - Offset.m204getYimpl(j2));
    }

    /* JADX INFO: renamed from: drawArc-yD3GUKo */
    void mo292drawArcyD3GUKo(long j, float f, float f2, long j2, long j3, float f3, DrawStyle drawStyle, ColorFilter colorFilter, int i);

    /* JADX INFO: renamed from: drawCircle-VaOC9Bg */
    void mo293drawCircleVaOC9Bg(long j, float f, long j2, float f2, DrawStyle drawStyle, ColorFilter colorFilter, int i);

    /* JADX INFO: renamed from: drawImage-AZ2fEMs */
    void mo294drawImageAZ2fEMs(AndroidImageBitmap androidImageBitmap, long j, long j2, long j3, long j4, float f, DrawStyle drawStyle, ColorFilter colorFilter, int i, int i2);

    /* JADX INFO: renamed from: drawImage-gbVJVH8 */
    void mo295drawImagegbVJVH8(AndroidImageBitmap androidImageBitmap, long j, float f, DrawStyle drawStyle, ColorFilter colorFilter, int i);

    /* JADX INFO: renamed from: drawLine-1RTmtNc */
    void mo296drawLine1RTmtNc(Brush brush, long j, long j2, float f, int i, float f2, ColorFilter colorFilter, int i2);

    /* JADX INFO: renamed from: drawLine-NGM6Ib0 */
    void mo297drawLineNGM6Ib0(long j, long j2, long j3, float f, int i, float f2, ColorFilter colorFilter, int i2);

    /* JADX INFO: renamed from: drawPath-GBMwjPU */
    void mo298drawPathGBMwjPU(Path path, Brush brush, float f, DrawStyle drawStyle, ColorFilter colorFilter, int i);

    /* JADX INFO: renamed from: drawPath-LG529CI */
    void mo299drawPathLG529CI(Path path, long j, float f, DrawStyle drawStyle, ColorFilter colorFilter, int i);

    /* JADX INFO: renamed from: drawRect-AsUm42w */
    void mo300drawRectAsUm42w(Brush brush, long j, long j2, float f, DrawStyle drawStyle, ColorFilter colorFilter, int i);

    /* JADX INFO: renamed from: drawRect-n-J9OG0 */
    void mo301drawRectnJ9OG0(long j, long j2, long j3, float f, DrawStyle drawStyle, ColorFilter colorFilter, int i);

    /* JADX INFO: renamed from: drawRoundRect-ZuiqVtQ */
    void mo302drawRoundRectZuiqVtQ(Brush brush, long j, long j2, long j3, float f, DrawStyle drawStyle, ColorFilter colorFilter, int i);

    /* JADX INFO: renamed from: drawRoundRect-u-Aw5IA */
    void mo303drawRoundRectuAw5IA(long j, long j2, long j3, long j4, DrawStyle drawStyle, float f, ColorFilter colorFilter, int i);

    /* JADX INFO: renamed from: getCenter-F1C5BW0, reason: not valid java name */
    default long mo320getCenterF1C5BW0() {
        return _UtilKt.m656getCenteruvyYCjk(getDrawContext().m304getSizeNHjbRc());
    }

    CanvasDrawScope$drawContext$1 getDrawContext();

    LayoutDirection getLayoutDirection();

    /* JADX INFO: renamed from: getSize-NH-jbRc, reason: not valid java name */
    default long mo321getSizeNHjbRc() {
        return getDrawContext().m304getSizeNHjbRc();
    }
}
