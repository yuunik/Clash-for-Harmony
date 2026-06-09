package androidx.compose.animation.core;

import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.animation.core.Transition;
import androidx.compose.runtime.DisposableEffectResult;
import com.github.kr328.clash.app.vm.ViewModelsKt$createViewModel$1$invoke$$inlined$onDispose$1;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class SuspendAnimationKt$animate$3 extends Lambda implements Function1 {
    public final /* synthetic */ Object $block;
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object $typeConverter;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SuspendAnimationKt$animate$3(Object obj, int i, Object obj2) {
        super(1);
        this.$r8$classId = i;
        this.$block = obj;
        this.$typeConverter = obj2;
    }

    public final DisposableEffectResult invoke() {
        int i = this.$r8$classId;
        Object obj = this.$typeConverter;
        Object obj2 = this.$block;
        switch (i) {
            case 1:
                InfiniteTransition infiniteTransition = (InfiniteTransition) obj2;
                InfiniteTransition.TransitionAnimationState transitionAnimationState = (InfiniteTransition.TransitionAnimationState) obj;
                infiniteTransition._animations.add(transitionAnimationState);
                infiniteTransition.refreshChildNeeded$delegate.setValue(Boolean.TRUE);
                return new ViewModelsKt$createViewModel$1$invoke$$inlined$onDispose$1(infiniteTransition, 1, transitionAnimationState);
            case 2:
                Transition transition = (Transition) obj2;
                Transition transition2 = (Transition) obj;
                transition._transitions.add(transition2);
                return new ViewModelsKt$createViewModel$1$invoke$$inlined$onDispose$1(transition, 2, transition2);
            case 3:
                return new ViewModelsKt$createViewModel$1$invoke$$inlined$onDispose$1((Transition) obj2, 3, (Transition.DeferredAnimation) obj);
            default:
                Transition transition3 = (Transition) obj2;
                Transition.TransitionAnimationState transitionAnimationState2 = (Transition.TransitionAnimationState) obj;
                transition3._animations.add(transitionAnimationState2);
                return new ViewModelsKt$createViewModel$1$invoke$$inlined$onDispose$1(transition3, 4, transitionAnimationState2);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                AnimationScope animationScope = (AnimationScope) obj;
                ((Function2) this.$block).invoke(animationScope.getValue(), ((TwoWayConverterImpl) this.$typeConverter).convertFromVector.invoke(animationScope.velocityVector));
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            default:
                break;
        }
        return invoke();
    }
}
