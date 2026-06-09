package androidx.compose.material3;

import _COROUTINE.ArtificialStackFrames;
import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationState;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.foundation.interaction.DragInteraction$Start;
import androidx.compose.foundation.interaction.FocusInteraction$Focus;
import androidx.compose.foundation.interaction.HoverInteraction$Enter;
import androidx.compose.foundation.interaction.Interaction;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.interaction.PressInteraction$Press;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.unit.Dp;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
public final class SelectableChipElevation {
    public final float defaultElevation;
    public final float disabledElevation;
    public final float draggedElevation;
    public final float focusedElevation;
    public final float hoveredElevation;
    public final float pressedElevation;

    /* JADX INFO: renamed from: androidx.compose.material3.SelectableChipElevation$animateElevation$2, reason: invalid class name */
    public final class AnonymousClass2 extends SuspendLambda implements Function2 {
        public final /* synthetic */ Animatable $animatable;
        public final /* synthetic */ float $target;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Animatable animatable, float f, Continuation continuation) {
            super(2, continuation);
            this.$animatable = animatable;
            this.$target = f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$animatable, this.$target, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Dp dp = new Dp(this.$target);
                this.label = 1;
                if (this.$animatable.snapTo(dp, this) == coroutineSingletons) {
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
    }

    /* JADX INFO: renamed from: androidx.compose.material3.SelectableChipElevation$animateElevation$3, reason: invalid class name */
    public final class AnonymousClass3 extends SuspendLambda implements Function2 {
        public final /* synthetic */ Animatable $animatable;
        public final /* synthetic */ Interaction $interaction;
        public final /* synthetic */ float $target;
        public int label;
        public final /* synthetic */ SelectableChipElevation this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Animatable animatable, SelectableChipElevation selectableChipElevation, float f, Interaction interaction, Continuation continuation) {
            super(2, continuation);
            this.$animatable = animatable;
            this.this$0 = selectableChipElevation;
            this.$target = f;
            this.$interaction = interaction;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass3(this.$animatable, this.this$0, this.$target, this.$interaction, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Animatable animatable = this.$animatable;
                float f = ((Dp) animatable.targetValue$delegate.getValue()).value;
                SelectableChipElevation selectableChipElevation = this.this$0;
                Interaction pressInteraction$Press = Dp.m455equalsimpl0(f, selectableChipElevation.pressedElevation) ? new PressInteraction$Press(Offset.Zero) : Dp.m455equalsimpl0(f, selectableChipElevation.hoveredElevation) ? new HoverInteraction$Enter() : Dp.m455equalsimpl0(f, selectableChipElevation.focusedElevation) ? new FocusInteraction$Focus() : Dp.m455equalsimpl0(f, selectableChipElevation.draggedElevation) ? new DragInteraction$Start() : null;
                this.label = 1;
                if (ElevationKt.m135animateElevationrAjV9yQ(animatable, this.$target, pressInteraction$Press, this.$interaction, this) == coroutineSingletons) {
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
    }

    public SelectableChipElevation(float f, float f2, float f3, float f4, float f5, float f6) {
        this.defaultElevation = f;
        this.pressedElevation = f2;
        this.focusedElevation = f3;
        this.hoveredElevation = f4;
        this.draggedElevation = f5;
        this.disabledElevation = f6;
    }

    public final AnimationState animateElevation(boolean z, InteractionSource interactionSource, Composer composer, int i) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        Object objM0m = _BOUNDARY$$ExternalSyntheticOutline0.m0m(composerImpl, 664514136, -492369756);
        ArtificialStackFrames artificialStackFrames = Alignment.Companion.Empty;
        if (objM0m == artificialStackFrames) {
            objM0m = new SnapshotStateList();
            composerImpl.updateValue(objM0m);
        }
        composerImpl.end(false);
        SnapshotStateList snapshotStateList = (SnapshotStateList) objM0m;
        composerImpl.startReplaceableGroup(511388516);
        boolean zChanged = composerImpl.changed(interactionSource) | composerImpl.changed(snapshotStateList);
        Object objNextSlot = composerImpl.nextSlot();
        if (zChanged || objNextSlot == artificialStackFrames) {
            objNextSlot = new SelectableChipElevation$animateElevation$1$1(interactionSource, snapshotStateList, null);
            composerImpl.updateValue(objNextSlot);
        }
        composerImpl.end(false);
        UnsignedKt.LaunchedEffect(interactionSource, (Function2) objNextSlot, composerImpl);
        Interaction interaction = (Interaction) CollectionsKt___CollectionsKt.lastOrNull(snapshotStateList);
        float f = !z ? this.disabledElevation : interaction instanceof PressInteraction$Press ? this.pressedElevation : interaction instanceof HoverInteraction$Enter ? this.hoveredElevation : interaction instanceof FocusInteraction$Focus ? this.focusedElevation : interaction instanceof DragInteraction$Start ? this.draggedElevation : this.defaultElevation;
        composerImpl.startReplaceableGroup(-492369756);
        Object objNextSlot2 = composerImpl.nextSlot();
        if (objNextSlot2 == artificialStackFrames) {
            objNextSlot2 = new Animatable(new Dp(f), VectorConvertersKt.DpToVector);
            composerImpl.updateValue(objNextSlot2);
        }
        composerImpl.end(false);
        Animatable animatable = (Animatable) objNextSlot2;
        if (z) {
            composerImpl.startReplaceableGroup(-699481375);
            UnsignedKt.LaunchedEffect(new Dp(f), new AnonymousClass3(animatable, this, f, interaction, null), composerImpl);
        } else {
            composerImpl.startReplaceableGroup(-699481518);
            UnsignedKt.LaunchedEffect(new Dp(f), new AnonymousClass2(animatable, f, null), composerImpl);
        }
        composerImpl.end(false);
        AnimationState animationState = animatable.internalState;
        composerImpl.end(false);
        return animationState;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof SelectableChipElevation)) {
            return false;
        }
        SelectableChipElevation selectableChipElevation = (SelectableChipElevation) obj;
        return Dp.m455equalsimpl0(this.defaultElevation, selectableChipElevation.defaultElevation) && Dp.m455equalsimpl0(this.pressedElevation, selectableChipElevation.pressedElevation) && Dp.m455equalsimpl0(this.focusedElevation, selectableChipElevation.focusedElevation) && Dp.m455equalsimpl0(this.hoveredElevation, selectableChipElevation.hoveredElevation) && Dp.m455equalsimpl0(this.disabledElevation, selectableChipElevation.disabledElevation);
    }

    public final int hashCode() {
        return Float.hashCode(this.disabledElevation) + _BOUNDARY$$ExternalSyntheticOutline0.m(this.hoveredElevation, _BOUNDARY$$ExternalSyntheticOutline0.m(this.focusedElevation, _BOUNDARY$$ExternalSyntheticOutline0.m(this.pressedElevation, Float.hashCode(this.defaultElevation) * 31, 31), 31), 31);
    }
}
