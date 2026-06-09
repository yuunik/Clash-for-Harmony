package androidx.compose.material3;

import androidx.compose.animation.core.CubicBezierEasing;
import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.animation.core.KeyframesSpec;
import androidx.compose.foundation.MagnifierKt$magnifier$1;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.tokens.CircularProgressIndicatorTokens;
import androidx.compose.material3.tokens.LinearProgressIndicatorTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.State;
import androidx.compose.ui.ActualKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import okio.Okio;

/* JADX INFO: loaded from: classes.dex */
public abstract class ProgressIndicatorKt {
    public static final float LinearIndicatorWidth = 240;
    public static final float LinearIndicatorHeight = LinearProgressIndicatorTokens.TrackHeight;
    public static final float CircularIndicatorDiameter = CircularProgressIndicatorTokens.Size - (CircularProgressIndicatorTokens.ActiveIndicatorWidth * 2);
    public static final CubicBezierEasing FirstLineHeadEasing = new CubicBezierEasing(0.2f, 0.8f);
    public static final CubicBezierEasing FirstLineTailEasing = new CubicBezierEasing(0.4f, 1.0f);
    public static final CubicBezierEasing SecondLineHeadEasing = new CubicBezierEasing(0.0f, 0.65f);
    public static final CubicBezierEasing SecondLineTailEasing = new CubicBezierEasing(0.1f, 0.45f);
    public static final CubicBezierEasing CircularEasing = new CubicBezierEasing(0.4f, 0.2f);

    /* JADX WARN: Removed duplicated region for block: B:42:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: CircularProgressIndicator-aM-cp0Q, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void m141CircularProgressIndicatoraMcp0Q(androidx.compose.ui.Modifier r24, long r25, float r27, androidx.compose.runtime.Composer r28, final int r29, final int r30) {
        /*
            Method dump skipped, instruction units count: 421
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.ProgressIndicatorKt.m141CircularProgressIndicatoraMcp0Q(androidx.compose.ui.Modifier, long, float, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX INFO: renamed from: LinearProgressIndicator-RIQooxk, reason: not valid java name */
    public static final void m142LinearProgressIndicatorRIQooxk(Modifier modifier, long j, long j2, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        long j3;
        long j4;
        final Modifier modifier3;
        long color;
        final long j5;
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(585576195);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 14) == 0) {
            modifier2 = modifier;
            i3 = (composerImpl.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 112) == 0) {
            if ((i2 & 2) == 0) {
                j3 = j;
                int i5 = composerImpl.changed(j3) ? 32 : 16;
                i3 |= i5;
            } else {
                j3 = j;
            }
            i3 |= i5;
        } else {
            j3 = j;
        }
        if ((i & 896) == 0) {
            if ((i2 & 4) == 0) {
                j4 = j2;
                int i6 = composerImpl.changed(j4) ? 256 : 128;
                i3 |= i6;
            } else {
                j4 = j2;
            }
            i3 |= i6;
        } else {
            j4 = j2;
        }
        if ((i3 & 731) == 146 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
            modifier3 = modifier2;
            j5 = j3;
        } else {
            composerImpl.startDefaults();
            if ((i & 1) == 0 || composerImpl.getDefaultsInvalid()) {
                modifier3 = i4 != 0 ? Modifier.Companion.$$INSTANCE : modifier2;
                if ((i2 & 2) != 0) {
                    float f = ProgressIndicatorDefaults.CircularStrokeWidth;
                    composerImpl.startReplaceableGroup(-914312983);
                    int i7 = LinearProgressIndicatorTokens.TrackColor;
                    color = ColorSchemeKt.toColor(20, composerImpl);
                    composerImpl.end(false);
                } else {
                    color = j3;
                }
                if ((i2 & 4) != 0) {
                    float f2 = ProgressIndicatorDefaults.CircularStrokeWidth;
                    composerImpl.startReplaceableGroup(1677541593);
                    long color2 = ColorSchemeKt.toColor(LinearProgressIndicatorTokens.TrackColor, composerImpl);
                    composerImpl.end(false);
                    j4 = color2;
                }
            } else {
                composerImpl.skipToGroupEnd();
                modifier3 = modifier2;
                color = j3;
            }
            composerImpl.endDefaults();
            composerImpl.startReplaceableGroup(-840193660);
            InfiniteTransition infiniteTransitionRememberInfiniteTransition = Okio.rememberInfiniteTransition("InfiniteTransition", composerImpl, 0);
            composerImpl.end(false);
            KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig = new KeyframesSpec.KeyframesSpecConfig();
            keyframesSpecConfig.durationMillis = 1800;
            keyframesSpecConfig.at(0, Float.valueOf(0.0f)).easing = FirstLineHeadEasing;
            keyframesSpecConfig.at(750, Float.valueOf(1.0f));
            final InfiniteTransition.TransitionAnimationState transitionAnimationStateAnimateFloat = Okio.animateFloat(infiniteTransitionRememberInfiniteTransition, 1.0f, Okio.m617infiniteRepeatable9IiC70o$default(new KeyframesSpec(keyframesSpecConfig), 0, 6), composerImpl);
            KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig2 = new KeyframesSpec.KeyframesSpecConfig();
            keyframesSpecConfig2.durationMillis = 1800;
            keyframesSpecConfig2.at(333, Float.valueOf(0.0f)).easing = FirstLineTailEasing;
            keyframesSpecConfig2.at(1183, Float.valueOf(1.0f));
            final InfiniteTransition.TransitionAnimationState transitionAnimationStateAnimateFloat2 = Okio.animateFloat(infiniteTransitionRememberInfiniteTransition, 1.0f, Okio.m617infiniteRepeatable9IiC70o$default(new KeyframesSpec(keyframesSpecConfig2), 0, 6), composerImpl);
            KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig3 = new KeyframesSpec.KeyframesSpecConfig();
            keyframesSpecConfig3.durationMillis = 1800;
            keyframesSpecConfig3.at(1000, Float.valueOf(0.0f)).easing = SecondLineHeadEasing;
            keyframesSpecConfig3.at(1567, Float.valueOf(1.0f));
            final InfiniteTransition.TransitionAnimationState transitionAnimationStateAnimateFloat3 = Okio.animateFloat(infiniteTransitionRememberInfiniteTransition, 1.0f, Okio.m617infiniteRepeatable9IiC70o$default(new KeyframesSpec(keyframesSpecConfig3), 0, 6), composerImpl);
            KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig4 = new KeyframesSpec.KeyframesSpecConfig();
            keyframesSpecConfig4.durationMillis = 1800;
            keyframesSpecConfig4.at(1267, Float.valueOf(0.0f)).easing = SecondLineTailEasing;
            keyframesSpecConfig4.at(1800, Float.valueOf(1.0f));
            final InfiniteTransition.TransitionAnimationState transitionAnimationStateAnimateFloat4 = Okio.animateFloat(infiniteTransitionRememberInfiniteTransition, 1.0f, Okio.m617infiniteRepeatable9IiC70o$default(new KeyframesSpec(keyframesSpecConfig4), 0, 6), composerImpl);
            Modifier modifierM59sizeVpY3zN4 = SizeKt.m59sizeVpY3zN4(ResultKt.semantics(modifier3, true, MagnifierKt$magnifier$1.INSTANCE$6), LinearIndicatorWidth, LinearIndicatorHeight);
            Object[] objArr = {new Color(j4), transitionAnimationStateAnimateFloat, transitionAnimationStateAnimateFloat2, new Color(color), transitionAnimationStateAnimateFloat3, transitionAnimationStateAnimateFloat4};
            composerImpl.startReplaceableGroup(-568225417);
            boolean zChanged = false;
            for (int i8 = 0; i8 < 6; i8++) {
                zChanged |= composerImpl.changed(objArr[i8]);
            }
            Object objNextSlot = composerImpl.nextSlot();
            if (zChanged || objNextSlot == Alignment.Companion.Empty) {
                final long j6 = j4;
                final long j7 = color;
                objNextSlot = new Function1() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$3$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        DrawScope drawScope = (DrawScope) obj;
                        float fM212getHeightimpl = Size.m212getHeightimpl(drawScope.mo321getSizeNHjbRc());
                        ProgressIndicatorKt.m144drawLinearIndicator42QJj7c(drawScope, 0.0f, 1.0f, j6, fM212getHeightimpl);
                        State state = transitionAnimationStateAnimateFloat;
                        float fFloatValue = ((Number) state.getValue()).floatValue();
                        State state2 = transitionAnimationStateAnimateFloat2;
                        if (fFloatValue - ((Number) state2.getValue()).floatValue() > 0.0f) {
                            ProgressIndicatorKt.m144drawLinearIndicator42QJj7c(drawScope, ((Number) state.getValue()).floatValue(), ((Number) state2.getValue()).floatValue(), j7, fM212getHeightimpl);
                        }
                        State state3 = transitionAnimationStateAnimateFloat3;
                        float fFloatValue2 = ((Number) state3.getValue()).floatValue();
                        State state4 = transitionAnimationStateAnimateFloat4;
                        if (fFloatValue2 - ((Number) state4.getValue()).floatValue() > 0.0f) {
                            ProgressIndicatorKt.m144drawLinearIndicator42QJj7c(drawScope, ((Number) state3.getValue()).floatValue(), ((Number) state4.getValue()).floatValue(), j7, fM212getHeightimpl);
                        }
                        return Unit.INSTANCE;
                    }
                };
                composerImpl.updateValue(objNextSlot);
            }
            composerImpl.end(false);
            ResultKt.Canvas(modifierM59sizeVpY3zN4, (Function1) objNextSlot, composerImpl, 0);
            j5 = color;
        }
        final long j8 = j4;
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((Number) obj2).intValue();
                ProgressIndicatorKt.m142LinearProgressIndicatorRIQooxk(modifier3, j5, j8, (Composer) obj, i | 1, i2);
                return Unit.INSTANCE;
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:80:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: LinearProgressIndicator-eaDK9VM, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void m143LinearProgressIndicatoreaDK9VM(final float r14, androidx.compose.ui.Modifier r15, long r16, long r18, androidx.compose.runtime.Composer r20, final int r21, final int r22) {
        /*
            Method dump skipped, instruction units count: 329
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.ProgressIndicatorKt.m143LinearProgressIndicatoreaDK9VM(float, androidx.compose.ui.Modifier, long, long, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX INFO: renamed from: drawLinearIndicator-42QJj7c, reason: not valid java name */
    public static final void m144drawLinearIndicator42QJj7c(DrawScope drawScope, float f, float f2, long j, float f3) {
        float fM214getWidthimpl = Size.m214getWidthimpl(drawScope.mo321getSizeNHjbRc());
        float fM212getHeightimpl = Size.m212getHeightimpl(drawScope.mo321getSizeNHjbRc()) / 2;
        boolean z = drawScope.getLayoutDirection() == LayoutDirection.Ltr;
        drawScope.mo297drawLineNGM6Ib0(j, ActualKt.Offset((z ? f : 1.0f - f2) * fM214getWidthimpl, fM212getHeightimpl), ActualKt.Offset((z ? f2 : 1.0f - f) * fM214getWidthimpl, fM212getHeightimpl), f3, 0, 1.0f, null, 3);
    }
}
