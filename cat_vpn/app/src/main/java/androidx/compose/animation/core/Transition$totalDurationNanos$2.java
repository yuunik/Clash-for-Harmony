package androidx.compose.animation.core;

import androidx.compose.animation.EnterExitState;
import androidx.compose.animation.core.Transition;
import java.util.ListIterator;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class Transition$totalDurationNanos$2 extends Lambda implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Transition this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Transition$totalDurationNanos$2(Transition transition, int i) {
        super(0);
        this.$r8$classId = i;
        this.this$0 = transition;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Transition transition = this.this$0;
        switch (i) {
            case 0:
                ListIterator listIterator = transition._animations.listIterator();
                long jMax = 0;
                while (true) {
                    ListBuilder.Itr itr = (ListBuilder.Itr) listIterator;
                    if (itr.hasNext()) {
                        jMax = Math.max(jMax, ((Transition.TransitionAnimationState) itr.next()).getAnimation().durationNanos);
                    } else {
                        ListIterator listIterator2 = transition._transitions.listIterator();
                        while (true) {
                            ListBuilder.Itr itr2 = (ListBuilder.Itr) listIterator2;
                            if (!itr2.hasNext()) {
                                return Long.valueOf(jMax);
                            }
                            jMax = Math.max(jMax, ((Number) ((Transition) itr2.next()).totalDurationNanos$delegate.getValue()).longValue());
                        }
                    }
                }
                break;
            default:
                Object currentState = transition.getCurrentState();
                EnterExitState enterExitState = EnterExitState.Visible;
                return Boolean.valueOf(currentState == enterExitState || transition.getTargetState() == enterExitState);
        }
    }
}
