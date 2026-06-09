package androidx.compose.foundation;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.Latch$await$2$2;
import androidx.compose.ui.ActualKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.CacheDrawScope;
import androidx.compose.ui.draw.DrawModifierKt$drawWithCache$2;
import androidx.compose.ui.geometry.CornerRadius;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.RoundRect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.graphics.Outline$Rectangle;
import androidx.compose.ui.graphics.Outline$Rounded;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.drawscope.Fill;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.node.Ref;
import androidx.compose.ui.text.SaversKt$ColorSaver$2;
import androidx.compose.ui.unit.Dp;
import androidx.startup.StartupException;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class BorderKt$border$2 extends Lambda implements Function3 {
    public final /* synthetic */ Brush $brush;
    public final /* synthetic */ Shape $shape;
    public final /* synthetic */ float $width;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BorderKt$border$2(float f, Shape shape, Brush brush) {
        super(3);
        this.$width = f;
        this.$shape = shape;
        this.$brush = brush;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Modifier modifier = (Modifier) obj;
        ((Number) obj3).intValue();
        ComposerImpl composerImpl = (ComposerImpl) ((Composer) obj2);
        Object objM0m = _BOUNDARY$$ExternalSyntheticOutline0.m0m(composerImpl, -1498088849, -492369756);
        if (objM0m == Alignment.Companion.Empty) {
            objM0m = new Ref();
            composerImpl.updateValue(objM0m);
        }
        composerImpl.end(false);
        final Ref ref = (Ref) objM0m;
        final float f = this.$width;
        final Shape shape = this.$shape;
        final Brush brush = this.$brush;
        Modifier modifierThen = modifier.then(_UtilKt.composed(Modifier.Companion.$$INSTANCE, SaversKt$ColorSaver$2.INSTANCE$3, new DrawModifierKt$drawWithCache$2(0, new Function1() { // from class: androidx.compose.foundation.BorderKt$border$2.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj4) {
                Brush brush2;
                Function1 latch$await$2$2;
                CacheDrawScope cacheDrawScope = (CacheDrawScope) obj4;
                float density = cacheDrawScope.getDensity();
                float f2 = f;
                if (!(density * f2 >= 0.0f && Size.m213getMinDimensionimpl(cacheDrawScope.m180getSizeNHjbRc()) > 0.0f)) {
                    return cacheDrawScope.onDrawWithContent(MagnifierKt$magnifier$1.INSTANCE$4);
                }
                float f3 = 2;
                final float fMin = Math.min(Dp.m455equalsimpl0(f2, 0.0f) ? 1.0f : (float) Math.ceil(cacheDrawScope.getDensity() * f2), (float) Math.ceil(Size.m213getMinDimensionimpl(cacheDrawScope.m180getSizeNHjbRc()) / f3));
                final float f4 = fMin / f3;
                final long jOffset = ActualKt.Offset(f4, f4);
                final long jSize = _UtilKt.Size(Size.m214getWidthimpl(cacheDrawScope.m180getSizeNHjbRc()) - fMin, Size.m212getHeightimpl(cacheDrawScope.m180getSizeNHjbRc()) - fMin);
                boolean z = f3 * fMin > Size.m213getMinDimensionimpl(cacheDrawScope.m180getSizeNHjbRc());
                Matrix matrixMo78createOutlinePq9zytI = ((Shape) shape).mo78createOutlinePq9zytI(cacheDrawScope.m180getSizeNHjbRc(), cacheDrawScope.cacheParams.getLayoutDirection(), cacheDrawScope);
                boolean z2 = matrixMo78createOutlinePq9zytI instanceof Outline$Rounded;
                Object obj5 = brush;
                if (!z2) {
                    if (!(matrixMo78createOutlinePq9zytI instanceof Outline$Rectangle)) {
                        throw new StartupException();
                    }
                    final Brush brush3 = (Brush) obj5;
                    if (z) {
                        jOffset = Offset.Zero;
                    }
                    final long j = jOffset;
                    if (z) {
                        jSize = cacheDrawScope.m180getSizeNHjbRc();
                    }
                    final long j2 = jSize;
                    final DrawStyle stroke = z ? Fill.INSTANCE : new Stroke(fMin, 0.0f, 0, 0, 30);
                    return cacheDrawScope.onDrawWithContent(new Function1() { // from class: androidx.compose.foundation.BorderKt$drawRectBorder$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj6) {
                            ContentDrawScope contentDrawScope = (ContentDrawScope) obj6;
                            ((LayoutNodeDrawScope) contentDrawScope).drawContent();
                            DrawScope.m315drawRectAsUm42w$default(contentDrawScope, brush3, j, j2, 0.0f, stroke, 104);
                            return Unit.INSTANCE;
                        }
                    });
                }
                Ref ref2 = (Ref) ref;
                final Brush brush4 = (Brush) obj5;
                Outline$Rounded outline$Rounded = (Outline$Rounded) matrixMo78createOutlinePq9zytI;
                boolean zIsSimple = UnsignedKt.isSimple(outline$Rounded.roundRect);
                RoundRect roundRect = outline$Rounded.roundRect;
                if (zIsSimple) {
                    final long j3 = roundRect.topLeftCornerRadius;
                    final Stroke stroke2 = new Stroke(fMin, 0.0f, 0, 0, 30);
                    final boolean z3 = z;
                    latch$await$2$2 = new Function1() { // from class: androidx.compose.foundation.BorderKt$drawRoundRectBorder$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj6) {
                            Stroke stroke3;
                            int i;
                            long j4;
                            long j5;
                            long j6;
                            Brush brush5 = brush4;
                            ContentDrawScope contentDrawScope = (ContentDrawScope) obj6;
                            LayoutNodeDrawScope layoutNodeDrawScope = (LayoutNodeDrawScope) contentDrawScope;
                            layoutNodeDrawScope.drawContent();
                            boolean z4 = z3;
                            long j7 = j3;
                            if (z4) {
                                j6 = 0;
                                stroke3 = null;
                                i = 246;
                                j5 = j7;
                                j4 = 0;
                            } else {
                                float fM198getXimpl = CornerRadius.m198getXimpl(j7);
                                float f5 = f4;
                                if (fM198getXimpl < f5) {
                                    float f6 = fMin;
                                    float fM214getWidthimpl = Size.m214getWidthimpl(layoutNodeDrawScope.mo321getSizeNHjbRc());
                                    float f7 = fMin;
                                    float f8 = fM214getWidthimpl - f7;
                                    float fM212getHeightimpl = Size.m212getHeightimpl(layoutNodeDrawScope.mo321getSizeNHjbRc()) - f7;
                                    Brush brush6 = brush4;
                                    long j8 = j3;
                                    CanvasDrawScope$drawContext$1 canvasDrawScope$drawContext$1 = layoutNodeDrawScope.canvasDrawScope.drawContext;
                                    long jM304getSizeNHjbRc = canvasDrawScope$drawContext$1.m304getSizeNHjbRc();
                                    canvasDrawScope$drawContext$1.getCanvas().save();
                                    canvasDrawScope$drawContext$1.transform.m306clipRectN_I0leg(f6, f6, f8, fM212getHeightimpl, 0);
                                    DrawScope.m317drawRoundRectZuiqVtQ$default(layoutNodeDrawScope, brush6, 0L, 0L, j8, null, 246);
                                    canvasDrawScope$drawContext$1.getCanvas().restore();
                                    canvasDrawScope$drawContext$1.m305setSizeuvyYCjk(jM304getSizeNHjbRc);
                                    return Unit.INSTANCE;
                                }
                                long jM174shrinkKibmq7A = ActualKt.m174shrinkKibmq7A(f5, j7);
                                long j9 = jOffset;
                                long j10 = jSize;
                                stroke3 = stroke2;
                                i = 208;
                                j4 = j10;
                                j5 = jM174shrinkKibmq7A;
                                j6 = j9;
                            }
                            DrawScope.m317drawRoundRectZuiqVtQ$default(contentDrawScope, brush5, j6, j4, j5, stroke3, i);
                            return Unit.INSTANCE;
                        }
                    };
                } else {
                    BorderCache borderCache = (BorderCache) ref2.value;
                    if (borderCache == null) {
                        borderCache = new BorderCache();
                        ref2.value = borderCache;
                    }
                    Path Path = borderCache.borderPath;
                    if (Path == null) {
                        Path = Matrix.Path();
                        borderCache.borderPath = Path;
                    }
                    AndroidPath androidPath = (AndroidPath) Path;
                    androidPath.reset();
                    androidPath.addRoundRect(roundRect);
                    if (z) {
                        brush2 = brush4;
                    } else {
                        AndroidPath androidPathPath = Matrix.Path();
                        float f5 = (roundRect.right - roundRect.left) - fMin;
                        float f6 = (roundRect.bottom - roundRect.top) - fMin;
                        long jM174shrinkKibmq7A = ActualKt.m174shrinkKibmq7A(fMin, roundRect.topLeftCornerRadius);
                        long jM174shrinkKibmq7A2 = ActualKt.m174shrinkKibmq7A(fMin, roundRect.topRightCornerRadius);
                        long jM174shrinkKibmq7A3 = ActualKt.m174shrinkKibmq7A(fMin, roundRect.bottomLeftCornerRadius);
                        long jM174shrinkKibmq7A4 = ActualKt.m174shrinkKibmq7A(fMin, roundRect.bottomRightCornerRadius);
                        brush2 = brush4;
                        androidPathPath.addRoundRect(new RoundRect(fMin, fMin, f5, f6, jM174shrinkKibmq7A, jM174shrinkKibmq7A2, jM174shrinkKibmq7A4, jM174shrinkKibmq7A3));
                        androidPath.m234opN5in7k0(androidPath, androidPathPath, 0);
                    }
                    latch$await$2$2 = new Latch$await$2$2(androidPath, 3, brush2);
                }
                return cacheDrawScope.onDrawWithContent(latch$await$2$2);
            }
        })));
        composerImpl.end(false);
        return modifierThen;
    }
}
