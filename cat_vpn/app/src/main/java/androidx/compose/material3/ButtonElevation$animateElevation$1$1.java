package androidx.compose.material3;

import androidx.compose.foundation.interaction.Interaction;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: classes.dex */
public final class ButtonElevation$animateElevation$1$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ InteractionSource $interactionSource;
    public final /* synthetic */ SnapshotStateList $interactions;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ButtonElevation$animateElevation$1$1(InteractionSource interactionSource, SnapshotStateList snapshotStateList, Continuation continuation) {
        super(2, continuation);
        this.$interactionSource = interactionSource;
        this.$interactions = snapshotStateList;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ButtonElevation$animateElevation$1$1(this.$interactionSource, this.$interactions, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ButtonElevation$animateElevation$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow interactions = this.$interactionSource.getInteractions();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$interactions, 0);
            this.label = 1;
            if (interactions.collect(anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: androidx.compose.material3.ButtonElevation$animateElevation$1$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements FlowCollector {
        public final /* synthetic */ SnapshotStateList $interactions;
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ AnonymousClass1(SnapshotStateList snapshotStateList, int i) {
            this.$r8$classId = i;
            this.$interactions = snapshotStateList;
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x002a  */
        /* JADX WARN: Removed duplicated region for block: B:51:0x007a  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object emit(androidx.compose.foundation.interaction.Interaction r4) {
            /*
                r3 = this;
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                int r1 = r3.$r8$classId
                androidx.compose.runtime.snapshots.SnapshotStateList r2 = r3.$interactions
                switch(r1) {
                    case 0: goto La;
                    default: goto L9;
                }
            L9:
                goto L43
            La:
                boolean r1 = r4 instanceof androidx.compose.foundation.interaction.HoverInteraction$Enter
                if (r1 == 0) goto Lf
                goto L2a
            Lf:
                boolean r1 = r4 instanceof androidx.compose.foundation.interaction.HoverInteraction$Exit
                if (r1 == 0) goto L18
                androidx.compose.foundation.interaction.HoverInteraction$Exit r4 = (androidx.compose.foundation.interaction.HoverInteraction$Exit) r4
                androidx.compose.foundation.interaction.HoverInteraction$Enter r4 = r4.enter
                goto L3f
            L18:
                boolean r1 = r4 instanceof androidx.compose.foundation.interaction.FocusInteraction$Focus
                if (r1 == 0) goto L1d
                goto L2a
            L1d:
                boolean r1 = r4 instanceof androidx.compose.foundation.interaction.FocusInteraction$Unfocus
                if (r1 == 0) goto L26
                androidx.compose.foundation.interaction.FocusInteraction$Unfocus r4 = (androidx.compose.foundation.interaction.FocusInteraction$Unfocus) r4
                androidx.compose.foundation.interaction.FocusInteraction$Focus r4 = r4.focus
                goto L3f
            L26:
                boolean r1 = r4 instanceof androidx.compose.foundation.interaction.PressInteraction$Press
                if (r1 == 0) goto L2e
            L2a:
                r2.add(r4)
                goto L42
            L2e:
                boolean r1 = r4 instanceof androidx.compose.foundation.interaction.PressInteraction$Release
                if (r1 == 0) goto L37
                androidx.compose.foundation.interaction.PressInteraction$Release r4 = (androidx.compose.foundation.interaction.PressInteraction$Release) r4
                androidx.compose.foundation.interaction.PressInteraction$Press r4 = r4.press
                goto L3f
            L37:
                boolean r1 = r4 instanceof androidx.compose.foundation.interaction.PressInteraction$Cancel
                if (r1 == 0) goto L42
                androidx.compose.foundation.interaction.PressInteraction$Cancel r4 = (androidx.compose.foundation.interaction.PressInteraction$Cancel) r4
                androidx.compose.foundation.interaction.PressInteraction$Press r4 = r4.press
            L3f:
                r2.remove(r4)
            L42:
                return r0
            L43:
                boolean r1 = r4 instanceof androidx.compose.foundation.interaction.HoverInteraction$Enter
                if (r1 == 0) goto L48
                goto L7a
            L48:
                boolean r1 = r4 instanceof androidx.compose.foundation.interaction.HoverInteraction$Exit
                if (r1 == 0) goto L51
                androidx.compose.foundation.interaction.HoverInteraction$Exit r4 = (androidx.compose.foundation.interaction.HoverInteraction$Exit) r4
                androidx.compose.foundation.interaction.HoverInteraction$Enter r4 = r4.enter
                goto L8f
            L51:
                boolean r1 = r4 instanceof androidx.compose.foundation.interaction.FocusInteraction$Focus
                if (r1 == 0) goto L56
                goto L7a
            L56:
                boolean r1 = r4 instanceof androidx.compose.foundation.interaction.FocusInteraction$Unfocus
                if (r1 == 0) goto L5f
                androidx.compose.foundation.interaction.FocusInteraction$Unfocus r4 = (androidx.compose.foundation.interaction.FocusInteraction$Unfocus) r4
                androidx.compose.foundation.interaction.FocusInteraction$Focus r4 = r4.focus
                goto L8f
            L5f:
                boolean r1 = r4 instanceof androidx.compose.foundation.interaction.PressInteraction$Press
                if (r1 == 0) goto L64
                goto L7a
            L64:
                boolean r1 = r4 instanceof androidx.compose.foundation.interaction.PressInteraction$Release
                if (r1 == 0) goto L6d
                androidx.compose.foundation.interaction.PressInteraction$Release r4 = (androidx.compose.foundation.interaction.PressInteraction$Release) r4
                androidx.compose.foundation.interaction.PressInteraction$Press r4 = r4.press
                goto L8f
            L6d:
                boolean r1 = r4 instanceof androidx.compose.foundation.interaction.PressInteraction$Cancel
                if (r1 == 0) goto L76
                androidx.compose.foundation.interaction.PressInteraction$Cancel r4 = (androidx.compose.foundation.interaction.PressInteraction$Cancel) r4
                androidx.compose.foundation.interaction.PressInteraction$Press r4 = r4.press
                goto L8f
            L76:
                boolean r1 = r4 instanceof androidx.compose.foundation.interaction.DragInteraction$Start
                if (r1 == 0) goto L7e
            L7a:
                r2.add(r4)
                goto L92
            L7e:
                boolean r1 = r4 instanceof androidx.compose.foundation.interaction.DragInteraction$Stop
                if (r1 == 0) goto L87
                androidx.compose.foundation.interaction.DragInteraction$Stop r4 = (androidx.compose.foundation.interaction.DragInteraction$Stop) r4
                androidx.compose.foundation.interaction.DragInteraction$Start r4 = r4.start
                goto L8f
            L87:
                boolean r1 = r4 instanceof androidx.compose.foundation.interaction.DragInteraction$Cancel
                if (r1 == 0) goto L92
                androidx.compose.foundation.interaction.DragInteraction$Cancel r4 = (androidx.compose.foundation.interaction.DragInteraction$Cancel) r4
                androidx.compose.foundation.interaction.DragInteraction$Start r4 = r4.start
            L8f:
                r2.remove(r4)
            L92:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.ButtonElevation$animateElevation$1$1.AnonymousClass1.emit(androidx.compose.foundation.interaction.Interaction):java.lang.Object");
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
            int i = this.$r8$classId;
            Unit unit = Unit.INSTANCE;
            switch (i) {
                case 0:
                    emit((Interaction) obj);
                    break;
                default:
                    emit((Interaction) obj);
                    break;
            }
            return unit;
        }
    }
}
