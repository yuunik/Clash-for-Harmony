package androidx.compose.animation.core;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.State;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.window.PopupLayout;
import kotlin.UnsignedKt;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class InfiniteTransition {
    public final MutableVector _animations = new MutableVector(new TransitionAnimationState[16]);
    public final ParcelableSnapshotMutableState refreshChildNeeded$delegate = _UtilKt.mutableStateOf$default(Boolean.FALSE);
    public long startTimeNanos = Long.MIN_VALUE;
    public final ParcelableSnapshotMutableState isRunning$delegate = _UtilKt.mutableStateOf$default(Boolean.TRUE);

    public final class TransitionAnimationState implements State {
        public TargetBasedAnimation animation;
        public Object initialValue;
        public boolean isFinished;
        public long playTimeNanosOffset;
        public boolean startOnTheNextFrame;
        public Object targetValue;
        public final TwoWayConverterImpl typeConverter;
        public final ParcelableSnapshotMutableState value$delegate;

        public TransitionAnimationState(Object obj, Object obj2, TwoWayConverterImpl twoWayConverterImpl, AnimationSpec animationSpec) {
            this.initialValue = obj;
            this.targetValue = obj2;
            this.typeConverter = twoWayConverterImpl;
            this.value$delegate = _UtilKt.mutableStateOf$default(obj);
            this.animation = new TargetBasedAnimation(animationSpec, twoWayConverterImpl, this.initialValue, this.targetValue);
        }

        @Override // androidx.compose.runtime.State
        public final Object getValue() {
            return this.value$delegate.getValue();
        }
    }

    public final void run$animation_core_release(Composer composer, int i) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(-318043801);
        composerImpl.startReplaceableGroup(-492369756);
        Object objNextSlot = composerImpl.nextSlot();
        if (objNextSlot == Alignment.Companion.Empty) {
            objNextSlot = _UtilKt.mutableStateOf$default(null);
            composerImpl.updateValue(objNextSlot);
        }
        composerImpl.end(false);
        MutableState mutableState = (MutableState) objNextSlot;
        if (((Boolean) this.isRunning$delegate.getValue()).booleanValue() || ((Boolean) this.refreshChildNeeded$delegate.getValue()).booleanValue()) {
            UnsignedKt.LaunchedEffect(this, new InfiniteTransition$run$1(mutableState, this, null), composerImpl);
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new PopupLayout.AnonymousClass4(i, 1, this);
    }
}
