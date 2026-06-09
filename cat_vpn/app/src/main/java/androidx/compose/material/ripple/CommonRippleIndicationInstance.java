package androidx.compose.material.ripple;

import androidx.compose.animation.core.Animatable;
import androidx.compose.foundation.interaction.PressInteraction$Press;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RememberObserver;
import androidx.compose.runtime.State;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import androidx.compose.runtime.snapshots.StateMapMutableIterator;
import androidx.compose.runtime.snapshots.StateMapMutableKeysIterator;
import androidx.compose.ui.ActualKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.Fill;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import java.util.Iterator;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Utf8;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class CommonRippleIndicationInstance extends RippleIndicationInstance implements RememberObserver {
    public final boolean bounded;
    public final State color;
    public final float radius;
    public final State rippleAlpha;
    public final SnapshotStateMap ripples;

    /* JADX INFO: renamed from: androidx.compose.material.ripple.CommonRippleIndicationInstance$addRipple$2, reason: invalid class name */
    public final class AnonymousClass2 extends SuspendLambda implements Function2 {
        public final /* synthetic */ PressInteraction$Press $interaction;
        public final /* synthetic */ RippleAnimation $rippleAnimation;
        public int label;
        public final /* synthetic */ CommonRippleIndicationInstance this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(RippleAnimation rippleAnimation, CommonRippleIndicationInstance commonRippleIndicationInstance, PressInteraction$Press pressInteraction$Press, Continuation continuation) {
            super(2, continuation);
            this.$rippleAnimation = rippleAnimation;
            this.this$0 = commonRippleIndicationInstance;
            this.$interaction = pressInteraction$Press;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$rippleAnimation, this.this$0, this.$interaction, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            PressInteraction$Press pressInteraction$Press = this.$interaction;
            CommonRippleIndicationInstance commonRippleIndicationInstance = this.this$0;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    RippleAnimation rippleAnimation = this.$rippleAnimation;
                    this.label = 1;
                    if (rippleAnimation.animate(this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                commonRippleIndicationInstance.ripples.remove(pressInteraction$Press);
                return Unit.INSTANCE;
            } catch (Throwable th) {
                commonRippleIndicationInstance.ripples.remove(pressInteraction$Press);
                throw th;
            }
        }
    }

    public CommonRippleIndicationInstance(boolean z, float f, MutableState mutableState, MutableState mutableState2) {
        super(mutableState2, z);
        this.bounded = z;
        this.radius = f;
        this.color = mutableState;
        this.rippleAlpha = mutableState2;
        this.ripples = new SnapshotStateMap();
    }

    @Override // androidx.compose.material.ripple.RippleIndicationInstance
    public final void addRipple(PressInteraction$Press pressInteraction$Press, CoroutineScope coroutineScope) {
        SnapshotStateMap snapshotStateMap = this.ripples;
        Iterator it = snapshotStateMap.entries.iterator();
        while (it.hasNext()) {
            RippleAnimation rippleAnimation = (RippleAnimation) ((Map.Entry) it.next()).getValue();
            rippleAnimation.finishRequested$delegate.setValue(Boolean.TRUE);
            rippleAnimation.finishSignalDeferred.makeCompleting$kotlinx_coroutines_core(Unit.INSTANCE);
        }
        boolean z = this.bounded;
        RippleAnimation rippleAnimation2 = new RippleAnimation(z ? new Offset(pressInteraction$Press.pressPosition) : null, this.radius, z);
        snapshotStateMap.put(pressInteraction$Press, rippleAnimation2);
        Sui.launch$default(coroutineScope, null, 0, new AnonymousClass2(rippleAnimation2, this, pressInteraction$Press, null), 3);
    }

    @Override // androidx.compose.foundation.IndicationInstance
    public final void drawIndication(ContentDrawScope contentDrawScope) {
        long j = ((Color) this.color.getValue()).value;
        ((LayoutNodeDrawScope) contentDrawScope).drawContent();
        m102drawStateLayerH2RKhps(this.radius, j, contentDrawScope);
        Object it = this.ripples.entries.iterator();
        while (((StateMapMutableIterator) it).hasNext()) {
            RippleAnimation rippleAnimation = (RippleAnimation) ((Map.Entry) ((StateMapMutableKeysIterator) it).next()).getValue();
            float f = ((RippleAlpha) this.rippleAlpha.getValue()).pressedAlpha;
            if (!(f == 0.0f)) {
                long jColor = Matrix.Color(Color.m257getRedimpl(j), Color.m256getGreenimpl(j), Color.m254getBlueimpl(j), f, Color.m255getColorSpaceimpl(j));
                if (rippleAnimation.startRadius == null) {
                    long jMo321getSizeNHjbRc = ((LayoutNodeDrawScope) contentDrawScope).mo321getSizeNHjbRc();
                    float f2 = RippleAnimationKt.BoundedRippleExtraRadius;
                    rippleAnimation.startRadius = Float.valueOf(Math.max(Size.m214getWidthimpl(jMo321getSizeNHjbRc), Size.m212getHeightimpl(jMo321getSizeNHjbRc)) * 0.3f);
                }
                Float f3 = rippleAnimation.targetRadius;
                boolean z = rippleAnimation.bounded;
                if (f3 == null) {
                    float f4 = rippleAnimation.radius;
                    rippleAnimation.targetRadius = Float.valueOf(Float.isNaN(f4) ? RippleAnimationKt.m98getRippleEndRadiuscSwnlzA(contentDrawScope, z, ((LayoutNodeDrawScope) contentDrawScope).mo321getSizeNHjbRc()) : ((LayoutNodeDrawScope) contentDrawScope).mo36toPx0680j_4(f4));
                }
                if (rippleAnimation.origin == null) {
                    rippleAnimation.origin = new Offset(((LayoutNodeDrawScope) contentDrawScope).mo320getCenterF1C5BW0());
                }
                if (rippleAnimation.targetCenter == null) {
                    LayoutNodeDrawScope layoutNodeDrawScope = (LayoutNodeDrawScope) contentDrawScope;
                    rippleAnimation.targetCenter = new Offset(ActualKt.Offset(Size.m214getWidthimpl(layoutNodeDrawScope.mo321getSizeNHjbRc()) / 2.0f, Size.m212getHeightimpl(layoutNodeDrawScope.mo321getSizeNHjbRc()) / 2.0f));
                }
                float fFloatValue = (!((Boolean) rippleAnimation.finishRequested$delegate.getValue()).booleanValue() || ((Boolean) rippleAnimation.finishedFadingIn$delegate.getValue()).booleanValue()) ? ((Number) rippleAnimation.animatedAlpha.getValue()).floatValue() : 1.0f;
                float fLerp = Utf8.lerp(rippleAnimation.startRadius.floatValue(), rippleAnimation.targetRadius.floatValue(), ((Number) rippleAnimation.animatedRadiusPercent.getValue()).floatValue());
                float fM203getXimpl = Offset.m203getXimpl(rippleAnimation.origin.packedValue);
                float fM203getXimpl2 = Offset.m203getXimpl(rippleAnimation.targetCenter.packedValue);
                Animatable animatable = rippleAnimation.animatedCenterPercent;
                long jOffset = ActualKt.Offset(Utf8.lerp(fM203getXimpl, fM203getXimpl2, ((Number) animatable.getValue()).floatValue()), Utf8.lerp(Offset.m204getYimpl(rippleAnimation.origin.packedValue), Offset.m204getYimpl(rippleAnimation.targetCenter.packedValue), ((Number) animatable.getValue()).floatValue()));
                long jColor2 = Matrix.Color(Color.m257getRedimpl(jColor), Color.m256getGreenimpl(jColor), Color.m254getBlueimpl(jColor), Color.m253getAlphaimpl(jColor) * fFloatValue, Color.m255getColorSpaceimpl(jColor));
                if (z) {
                    LayoutNodeDrawScope layoutNodeDrawScope2 = (LayoutNodeDrawScope) contentDrawScope;
                    float fM214getWidthimpl = Size.m214getWidthimpl(layoutNodeDrawScope2.mo321getSizeNHjbRc());
                    float fM212getHeightimpl = Size.m212getHeightimpl(layoutNodeDrawScope2.mo321getSizeNHjbRc());
                    CanvasDrawScope$drawContext$1 canvasDrawScope$drawContext$1 = layoutNodeDrawScope2.canvasDrawScope.drawContext;
                    long jM304getSizeNHjbRc = canvasDrawScope$drawContext$1.m304getSizeNHjbRc();
                    canvasDrawScope$drawContext$1.getCanvas().save();
                    canvasDrawScope$drawContext$1.transform.m306clipRectN_I0leg(0.0f, 0.0f, fM214getWidthimpl, fM212getHeightimpl, 1);
                    contentDrawScope.mo293drawCircleVaOC9Bg(jColor2, (120 & 2) != 0 ? Size.m213getMinDimensionimpl(contentDrawScope.mo321getSizeNHjbRc()) / 2.0f : fLerp, (120 & 4) != 0 ? contentDrawScope.mo320getCenterF1C5BW0() : jOffset, (120 & 8) != 0 ? 1.0f : 0.0f, (120 & 16) != 0 ? Fill.INSTANCE : null, null, (120 & 64) != 0 ? 3 : 0);
                    canvasDrawScope$drawContext$1.getCanvas().restore();
                    canvasDrawScope$drawContext$1.m305setSizeuvyYCjk(jM304getSizeNHjbRc);
                } else {
                    contentDrawScope.mo293drawCircleVaOC9Bg(jColor2, (120 & 2) != 0 ? Size.m213getMinDimensionimpl(contentDrawScope.mo321getSizeNHjbRc()) / 2.0f : fLerp, (120 & 4) != 0 ? contentDrawScope.mo320getCenterF1C5BW0() : jOffset, (120 & 8) != 0 ? 1.0f : 0.0f, (120 & 16) != 0 ? Fill.INSTANCE : null, null, (120 & 64) != 0 ? 3 : 0);
                }
            }
        }
    }

    @Override // androidx.compose.runtime.RememberObserver
    public final void onAbandoned() {
        this.ripples.clear();
    }

    @Override // androidx.compose.runtime.RememberObserver
    public final void onForgotten() {
        this.ripples.clear();
    }

    @Override // androidx.compose.runtime.RememberObserver
    public final void onRemembered() {
    }

    @Override // androidx.compose.material.ripple.RippleIndicationInstance
    public final void removeRipple(PressInteraction$Press pressInteraction$Press) {
        RippleAnimation rippleAnimation = (RippleAnimation) this.ripples.get(pressInteraction$Press);
        if (rippleAnimation != null) {
            rippleAnimation.finishRequested$delegate.setValue(Boolean.TRUE);
            rippleAnimation.finishSignalDeferred.makeCompleting$kotlinx_coroutines_core(Unit.INSTANCE);
        }
    }
}
