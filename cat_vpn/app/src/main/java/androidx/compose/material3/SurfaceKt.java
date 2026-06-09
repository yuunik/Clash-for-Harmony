package androidx.compose.material3;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import androidx.compose.foundation.BorderKt$border$2;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.DynamicProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.GraphicsLayerScopeKt;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.text.SaversKt$ColorSaver$2;
import androidx.compose.ui.unit.Dp;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import okio.Okio;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public abstract class SurfaceKt {
    public static final DynamicProvidableCompositionLocal LocalAbsoluteTonalElevation = _UtilKt.compositionLocalOf$default(ShapesKt$LocalShapes$1.INSTANCE$14);

    /* JADX WARN: Type inference failed for: r1v10, types: [androidx.compose.material3.SurfaceKt$Surface$1, kotlin.jvm.internal.Lambda] */
    /* JADX INFO: renamed from: Surface-T9BRK9s, reason: not valid java name */
    public static final void m150SurfaceT9BRK9s(Modifier modifier, Shape shape, long j, long j2, float f, float f2, final ComposableLambdaImpl composableLambdaImpl, Composer composer, final int i, int i2) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startReplaceableGroup(-513881741);
        final Modifier modifier2 = (i2 & 1) != 0 ? Modifier.Companion.$$INSTANCE : modifier;
        final Shape shape2 = (i2 & 2) != 0 ? Matrix.RectangleShape : shape;
        final long jM128getSurface0d7_KjU = (i2 & 4) != 0 ? ((ColorScheme) composerImpl.consume(ColorSchemeKt.LocalColorScheme)).m128getSurface0d7_KjU() : j;
        long jM133contentColorForek8zF_U = (i2 & 8) != 0 ? ColorSchemeKt.m133contentColorForek8zF_U(jM128getSurface0d7_KjU, composerImpl) : j2;
        float f3 = (i2 & 16) != 0 ? 0 : f;
        final float f4 = (i2 & 32) != 0 ? 0 : f2;
        final BorderStroke borderStroke = null;
        DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal = LocalAbsoluteTonalElevation;
        final float f5 = f3 + ((Dp) composerImpl.consume(dynamicProvidableCompositionLocal)).value;
        _UtilKt.CompositionLocalProvider(new ProvidedValue[]{_BOUNDARY$$ExternalSyntheticOutline0.m(jM133contentColorForek8zF_U, ContentColorKt.LocalContentColor), dynamicProvidableCompositionLocal.provides(new Dp(f5))}, Okio.composableLambda(composerImpl, -70914509, new Function2() { // from class: androidx.compose.material3.SurfaceKt$Surface$1

            /* JADX INFO: renamed from: androidx.compose.material3.SurfaceKt$Surface$1$2, reason: invalid class name */
            public final class AnonymousClass2 extends SuspendLambda implements Function2 {
                public AnonymousClass2(Continuation continuation) {
                    super(2, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass2(continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2((Continuation) obj2);
                    Unit unit = Unit.INSTANCE;
                    anonymousClass2.invokeSuspend(unit);
                    return unit;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
            @Override // kotlin.jvm.functions.Function2
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invoke(java.lang.Object r12, java.lang.Object r13) {
                /*
                    Method dump skipped, instruction units count: 228
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SurfaceKt$Surface$1.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
            }
        }), composerImpl, 56);
        composerImpl.end(false);
    }

    /* JADX INFO: renamed from: access$surface-8ww4TTg, reason: not valid java name */
    public static final Modifier m151access$surface8ww4TTg(Modifier modifier, final Shape shape, long j, BorderStroke borderStroke, final float f) {
        final boolean z = false;
        final long j2 = GraphicsLayerScopeKt.DefaultShadowColor;
        int iCompare = Float.compare(f, 0);
        Modifier modifierComposed = Modifier.Companion.$$INSTANCE;
        if (iCompare > 0) {
            modifier = InspectableValueKt.inspectableWrapper(modifier, Matrix.graphicsLayer(modifierComposed, new Function1() { // from class: androidx.compose.ui.draw.ShadowKt$shadow$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    ReusableGraphicsLayerScope reusableGraphicsLayerScope = (ReusableGraphicsLayerScope) obj;
                    reusableGraphicsLayerScope.shadowElevation = reusableGraphicsLayerScope.getDensity() * f;
                    reusableGraphicsLayerScope.shape = shape;
                    reusableGraphicsLayerScope.clip = z;
                    reusableGraphicsLayerScope.ambientShadowColor = j2;
                    reusableGraphicsLayerScope.spotShadowColor = j2;
                    return Unit.INSTANCE;
                }
            }));
        }
        if (borderStroke != null) {
            modifierComposed = _UtilKt.composed(modifierComposed, SaversKt$ColorSaver$2.INSTANCE$3, new BorderKt$border$2(borderStroke.width, shape, borderStroke.brush));
        }
        return ClipKt.clip(Okio.m608backgroundbw27NRU(modifier.then(modifierComposed), j, shape), shape);
    }

    /* JADX INFO: renamed from: access$surfaceColorAtElevation-CLU3JFs, reason: not valid java name */
    public static final long m152access$surfaceColorAtElevationCLU3JFs(long j, float f, Composer composer) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startReplaceableGroup(-2079918090);
        StaticProvidableCompositionLocal staticProvidableCompositionLocal = ColorSchemeKt.LocalColorScheme;
        if (Color.m252equalsimpl0(j, ((ColorScheme) composerImpl.consume(staticProvidableCompositionLocal)).m128getSurface0d7_KjU())) {
            ColorScheme colorScheme = (ColorScheme) composerImpl.consume(staticProvidableCompositionLocal);
            if (Dp.m455equalsimpl0(f, 0)) {
                j = colorScheme.m128getSurface0d7_KjU();
            } else {
                float fLog = ((((float) Math.log(f + 1)) * 4.5f) + 2.0f) / 100.0f;
                long jM129getSurfaceTint0d7_KjU = colorScheme.m129getSurfaceTint0d7_KjU();
                j = Matrix.m262compositeOverOWjLjI(Matrix.Color(Color.m257getRedimpl(jM129getSurfaceTint0d7_KjU), Color.m256getGreenimpl(jM129getSurfaceTint0d7_KjU), Color.m254getBlueimpl(jM129getSurfaceTint0d7_KjU), fLog, Color.m255getColorSpaceimpl(jM129getSurfaceTint0d7_KjU)), colorScheme.m128getSurface0d7_KjU());
            }
        }
        composerImpl.end(false);
        return j;
    }
}
