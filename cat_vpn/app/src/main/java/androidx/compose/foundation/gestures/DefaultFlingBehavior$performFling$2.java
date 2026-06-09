package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.AnimationState;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.DecayAnimation;
import androidx.compose.animation.core.DecayAnimationSpecImpl;
import androidx.compose.animation.core.InfiniteTransition$run$1;
import androidx.compose.animation.core.TwoWayConverterImpl;
import androidx.compose.animation.core.VectorConvertersKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlinx.coroutines.CoroutineScope;
import okio.Okio;

/* JADX INFO: loaded from: classes.dex */
public final class DefaultFlingBehavior$performFling$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ float $initialVelocity;
    public final /* synthetic */ ScrollScope $this_performFling;
    public Ref$FloatRef L$0;
    public int label;
    public final /* synthetic */ DefaultFlingBehavior this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultFlingBehavior$performFling$2(float f, DefaultFlingBehavior defaultFlingBehavior, ScrollScope scrollScope, Continuation continuation) {
        super(2, continuation);
        this.$initialVelocity = f;
        this.this$0 = defaultFlingBehavior;
        this.$this_performFling = scrollScope;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DefaultFlingBehavior$performFling$2(this.$initialVelocity, this.this$0, this.$this_performFling, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DefaultFlingBehavior$performFling$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        float f;
        Ref$FloatRef ref$FloatRef;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            f = this.$initialVelocity;
            if (Math.abs(f) > 1.0f) {
                Ref$FloatRef ref$FloatRef2 = new Ref$FloatRef();
                ref$FloatRef2.element = f;
                Ref$FloatRef ref$FloatRef3 = new Ref$FloatRef();
                TwoWayConverterImpl twoWayConverterImpl = VectorConvertersKt.FloatToVector;
                AnimationState animationState = new AnimationState(twoWayConverterImpl, Float.valueOf(0.0f), new AnimationVector1D(f), Long.MIN_VALUE, Long.MIN_VALUE, false);
                DefaultFlingBehavior defaultFlingBehavior = this.this$0;
                DecayAnimationSpecImpl decayAnimationSpecImpl = defaultFlingBehavior.flingDecay;
                InfiniteTransition$run$1.AnonymousClass1 anonymousClass1 = new InfiniteTransition$run$1.AnonymousClass1(ref$FloatRef3, this.$this_performFling, ref$FloatRef2, defaultFlingBehavior);
                this.L$0 = ref$FloatRef2;
                this.label = 1;
                Object objAnimate = Okio.animate(animationState, new DecayAnimation(decayAnimationSpecImpl, twoWayConverterImpl, animationState.getValue(), animationState.velocityVector), Long.MIN_VALUE, anonymousClass1, this);
                if (objAnimate != obj2) {
                    objAnimate = Unit.INSTANCE;
                }
                if (objAnimate == obj2) {
                    return obj2;
                }
                ref$FloatRef = ref$FloatRef2;
            }
            return new Float(f);
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ref$FloatRef = this.L$0;
        ResultKt.throwOnFailure(obj);
        f = ref$FloatRef.element;
        return new Float(f);
    }
}
