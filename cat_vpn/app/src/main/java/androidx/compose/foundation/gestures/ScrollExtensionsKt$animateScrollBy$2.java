package androidx.compose.foundation.gestures;

import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationState;
import androidx.compose.animation.core.AnimationVector;
import androidx.compose.animation.core.SuspendAnimationKt$animate$3;
import androidx.compose.animation.core.TargetBasedAnimation;
import androidx.compose.animation.core.TwoWayConverterImpl;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.ui.graphics.vector.VectorPainter$composeVector$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$FloatRef;
import okio.Okio;

/* JADX INFO: loaded from: classes.dex */
public final class ScrollExtensionsKt$animateScrollBy$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ AnimationSpec $animationSpec;
    public final /* synthetic */ Ref$FloatRef $previousValue;
    public final /* synthetic */ float $value;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScrollExtensionsKt$animateScrollBy$2(float f, AnimationSpec animationSpec, Ref$FloatRef ref$FloatRef, Continuation continuation) {
        super(2, continuation);
        this.$value = f;
        this.$animationSpec = animationSpec;
        this.$previousValue = ref$FloatRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ScrollExtensionsKt$animateScrollBy$2 scrollExtensionsKt$animateScrollBy$2 = new ScrollExtensionsKt$animateScrollBy$2(this.$value, this.$animationSpec, this.$previousValue, continuation);
        scrollExtensionsKt$animateScrollBy$2.L$0 = obj;
        return scrollExtensionsKt$animateScrollBy$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScrollExtensionsKt$animateScrollBy$2) create((ScrollScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        Unit unit = Unit.INSTANCE;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ScrollScope scrollScope = (ScrollScope) this.L$0;
            AnimationSpec animationSpec = this.$animationSpec;
            VectorPainter$composeVector$1 vectorPainter$composeVector$1 = new VectorPainter$composeVector$1(this.$previousValue, 2, scrollScope);
            this.label = 1;
            TwoWayConverterImpl twoWayConverterImpl = VectorConvertersKt.FloatToVector;
            Float f = new Float(0.0f);
            Float f2 = new Float(this.$value);
            Float f3 = new Float(0.0f);
            EnterExitTransitionKt.AnonymousClass1 anonymousClass1 = EnterExitTransitionKt.AnonymousClass1.INSTANCE$19;
            AnimationVector animationVectorNewVector$animation_core_release = (AnimationVector) anonymousClass1.invoke(f3);
            if (animationVectorNewVector$animation_core_release == null) {
                animationVectorNewVector$animation_core_release = ((AnimationVector) anonymousClass1.invoke(f)).newVector$animation_core_release();
            }
            Object objAnimate = Okio.animate(new AnimationState(twoWayConverterImpl, f, animationVectorNewVector$animation_core_release, 56), new TargetBasedAnimation(animationSpec, twoWayConverterImpl, f, f2, animationVectorNewVector$animation_core_release), Long.MIN_VALUE, new SuspendAnimationKt$animate$3(vectorPainter$composeVector$1, 0, twoWayConverterImpl), this);
            if (objAnimate != coroutineSingletons) {
                objAnimate = unit;
            }
            if (objAnimate != coroutineSingletons) {
                objAnimate = unit;
            }
            if (objAnimate == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return unit;
    }
}
