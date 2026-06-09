package androidx.compose.animation;

import androidx.compose.animation.core.Transition;
import androidx.compose.runtime.DisposableEffectResult;
import kotlin.UnsignedKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class CrossfadeKt$Crossfade$4$1 extends Lambda implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Transition $this_Crossfade;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ CrossfadeKt$Crossfade$4$1(Transition transition, int i) {
        super(1);
        this.$r8$classId = i;
        this.$this_Crossfade = transition;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        final int i = 0;
        final int i2 = 1;
        final Transition transition = this.$this_Crossfade;
        int i3 = this.$r8$classId;
        switch (i3) {
            case 0:
                return Boolean.valueOf(!UnsignedKt.areEqual(obj, transition.getTargetState()));
            case 1:
                switch (i3) {
                    case 1:
                        return new DisposableEffectResult() { // from class: androidx.compose.animation.core.TransitionKt$updateTransition$1$1$invoke$$inlined$onDispose$1
                            @Override // androidx.compose.runtime.DisposableEffectResult
                            public final void dispose() {
                                int i4 = i;
                                Transition transition2 = transition;
                                switch (i4) {
                                    case 0:
                                        transition2.onTransitionEnd$animation_core_release();
                                        break;
                                    default:
                                        transition2.onTransitionEnd$animation_core_release();
                                        break;
                                }
                            }
                        };
                    default:
                        return new DisposableEffectResult() { // from class: androidx.compose.animation.core.TransitionKt$updateTransition$1$1$invoke$$inlined$onDispose$1
                            @Override // androidx.compose.runtime.DisposableEffectResult
                            public final void dispose() {
                                int i4 = i2;
                                Transition transition2 = transition;
                                switch (i4) {
                                    case 0:
                                        transition2.onTransitionEnd$animation_core_release();
                                        break;
                                    default:
                                        transition2.onTransitionEnd$animation_core_release();
                                        break;
                                }
                            }
                        };
                }
            default:
                switch (i3) {
                    case 1:
                        return new DisposableEffectResult() { // from class: androidx.compose.animation.core.TransitionKt$updateTransition$1$1$invoke$$inlined$onDispose$1
                            @Override // androidx.compose.runtime.DisposableEffectResult
                            public final void dispose() {
                                int i4 = i;
                                Transition transition2 = transition;
                                switch (i4) {
                                    case 0:
                                        transition2.onTransitionEnd$animation_core_release();
                                        break;
                                    default:
                                        transition2.onTransitionEnd$animation_core_release();
                                        break;
                                }
                            }
                        };
                    default:
                        return new DisposableEffectResult() { // from class: androidx.compose.animation.core.TransitionKt$updateTransition$1$1$invoke$$inlined$onDispose$1
                            @Override // androidx.compose.runtime.DisposableEffectResult
                            public final void dispose() {
                                int i4 = i2;
                                Transition transition2 = transition;
                                switch (i4) {
                                    case 0:
                                        transition2.onTransitionEnd$animation_core_release();
                                        break;
                                    default:
                                        transition2.onTransitionEnd$animation_core_release();
                                        break;
                                }
                            }
                        };
                }
        }
    }
}
