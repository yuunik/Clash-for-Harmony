package androidx.compose.animation.core;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.DerivedSnapshotState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.State;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import java.util.ListIterator;
import kotlin.UnsignedKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.functions.Function1;
import okio.Okio;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class Transition {
    public final String label;
    public long lastSeekedTimeNanos;
    public final MutableTransitionState transitionState;
    public final ParcelableSnapshotMutableState targetState$delegate = _UtilKt.mutableStateOf$default(getCurrentState());
    public final ParcelableSnapshotMutableState segment$delegate = _UtilKt.mutableStateOf$default(new SegmentImpl(getCurrentState(), getCurrentState()));
    public final ParcelableSnapshotMutableState playTimeNanos$delegate = _UtilKt.mutableStateOf$default(0L);
    public final ParcelableSnapshotMutableState startTimeNanos$delegate = _UtilKt.mutableStateOf$default(Long.MIN_VALUE);
    public final ParcelableSnapshotMutableState updateChildrenNeeded$delegate = _UtilKt.mutableStateOf$default(Boolean.TRUE);
    public final SnapshotStateList _animations = new SnapshotStateList();
    public final SnapshotStateList _transitions = new SnapshotStateList();
    public final ParcelableSnapshotMutableState isSeeking$delegate = _UtilKt.mutableStateOf$default(Boolean.FALSE);
    public final DerivedSnapshotState totalDurationNanos$delegate = _UtilKt.derivedStateOf(new Transition$totalDurationNanos$2(this, 0));

    public final class DeferredAnimation {
        public final ParcelableSnapshotMutableState data$delegate = _UtilKt.mutableStateOf$default(null);
        public final TwoWayConverterImpl typeConverter;

        public final class DeferredAnimationData implements State {
            public final TransitionAnimationState animation;
            public Function1 targetValueByState;
            public Function1 transitionSpec;

            public DeferredAnimationData(TransitionAnimationState transitionAnimationState, Function1 function1, Function1 function12) {
                this.animation = transitionAnimationState;
                this.transitionSpec = function1;
                this.targetValueByState = function12;
            }

            @Override // androidx.compose.runtime.State
            public final Object getValue() {
                updateAnimationStates(Transition.this.getSegment());
                return this.animation.getValue();
            }

            public final void updateAnimationStates(SegmentImpl segmentImpl) {
                Object objInvoke = this.targetValueByState.invoke(segmentImpl.targetState);
                boolean zIsSeeking = Transition.this.isSeeking();
                TransitionAnimationState transitionAnimationState = this.animation;
                if (zIsSeeking) {
                    transitionAnimationState.updateInitialAndTargetValue$animation_core_release(this.targetValueByState.invoke(segmentImpl.initialState), objInvoke, (FiniteAnimationSpec) this.transitionSpec.invoke(segmentImpl));
                } else {
                    transitionAnimationState.updateTargetValue$animation_core_release(objInvoke, (FiniteAnimationSpec) this.transitionSpec.invoke(segmentImpl));
                }
            }
        }

        public DeferredAnimation(TwoWayConverterImpl twoWayConverterImpl, String str) {
            this.typeConverter = twoWayConverterImpl;
        }

        public final DeferredAnimationData animate(Function1 function1, Function1 function12) {
            ParcelableSnapshotMutableState parcelableSnapshotMutableState = this.data$delegate;
            DeferredAnimationData deferredAnimationData = (DeferredAnimationData) parcelableSnapshotMutableState.getValue();
            Transition transition = Transition.this;
            if (deferredAnimationData == null) {
                Object objInvoke = function12.invoke(transition.getCurrentState());
                Object objInvoke2 = function12.invoke(transition.getCurrentState());
                TwoWayConverterImpl twoWayConverterImpl = this.typeConverter;
                TransitionAnimationState transitionAnimationState = transition.new TransitionAnimationState(objInvoke, ((AnimationVector) twoWayConverterImpl.convertToVector.invoke(objInvoke2)).newVector$animation_core_release(), twoWayConverterImpl);
                deferredAnimationData = new DeferredAnimationData(transitionAnimationState, function1, function12);
                parcelableSnapshotMutableState.setValue(deferredAnimationData);
                transition._animations.add(transitionAnimationState);
            }
            deferredAnimationData.targetValueByState = function12;
            deferredAnimationData.transitionSpec = function1;
            deferredAnimationData.updateAnimationStates(transition.getSegment());
            return deferredAnimationData;
        }
    }

    public final class SegmentImpl {
        public final Object initialState;
        public final Object targetState;

        public SegmentImpl(Object obj, Object obj2) {
            this.initialState = obj;
            this.targetState = obj2;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof SegmentImpl) {
                SegmentImpl segmentImpl = (SegmentImpl) obj;
                if (UnsignedKt.areEqual(this.initialState, segmentImpl.initialState)) {
                    if (UnsignedKt.areEqual(this.targetState, segmentImpl.targetState)) {
                        return true;
                    }
                }
            }
            return false;
        }

        public final int hashCode() {
            Object obj = this.initialState;
            int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
            Object obj2 = this.targetState;
            return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
        }

        public final boolean isTransitioningTo(Enum r2, Enum r3) {
            return UnsignedKt.areEqual(r2, this.initialState) && UnsignedKt.areEqual(r3, this.targetState);
        }
    }

    public final class TransitionAnimationState implements State {
        public final ParcelableSnapshotMutableState animation$delegate;
        public final ParcelableSnapshotMutableState animationSpec$delegate;
        public final SpringSpec interruptionSpec;
        public final ParcelableSnapshotMutableState isFinished$delegate;
        public final ParcelableSnapshotMutableState needsReset$delegate;
        public final ParcelableSnapshotMutableState offsetTimeNanos$delegate;
        public final ParcelableSnapshotMutableState targetValue$delegate;
        public final TwoWayConverterImpl typeConverter;
        public final ParcelableSnapshotMutableState value$delegate;
        public AnimationVector velocityVector;

        public TransitionAnimationState(Object obj, AnimationVector animationVector, TwoWayConverterImpl twoWayConverterImpl) {
            this.typeConverter = twoWayConverterImpl;
            ParcelableSnapshotMutableState parcelableSnapshotMutableStateMutableStateOf$default = _UtilKt.mutableStateOf$default(obj);
            this.targetValue$delegate = parcelableSnapshotMutableStateMutableStateOf$default;
            Object objInvoke = null;
            this.animationSpec$delegate = _UtilKt.mutableStateOf$default(Okio.spring$default(0.0f, null, 7));
            this.animation$delegate = _UtilKt.mutableStateOf$default(new TargetBasedAnimation(getAnimationSpec(), twoWayConverterImpl, obj, parcelableSnapshotMutableStateMutableStateOf$default.getValue(), animationVector));
            this.isFinished$delegate = _UtilKt.mutableStateOf$default(Boolean.TRUE);
            this.offsetTimeNanos$delegate = _UtilKt.mutableStateOf$default(0L);
            this.needsReset$delegate = _UtilKt.mutableStateOf$default(Boolean.FALSE);
            this.value$delegate = _UtilKt.mutableStateOf$default(obj);
            this.velocityVector = animationVector;
            Float f = (Float) VisibilityThresholdsKt.visibilityThresholdMap.get(twoWayConverterImpl);
            if (f != null) {
                float fFloatValue = f.floatValue();
                AnimationVector animationVector2 = (AnimationVector) twoWayConverterImpl.convertToVector.invoke(obj);
                int size$animation_core_release = animationVector2.getSize$animation_core_release();
                for (int i = 0; i < size$animation_core_release; i++) {
                    animationVector2.set$animation_core_release(fFloatValue, i);
                }
                objInvoke = this.typeConverter.convertFromVector.invoke(animationVector2);
            }
            this.interruptionSpec = Okio.spring$default(0.0f, objInvoke, 3);
        }

        public static void updateAnimation$default(TransitionAnimationState transitionAnimationState, Object obj, boolean z, int i) {
            if ((i & 1) != 0) {
                obj = transitionAnimationState.getValue();
            }
            Object obj2 = obj;
            if ((i & 2) != 0) {
                z = false;
            }
            transitionAnimationState.animation$delegate.setValue(new TargetBasedAnimation((!z || (transitionAnimationState.getAnimationSpec() instanceof SpringSpec)) ? transitionAnimationState.getAnimationSpec() : transitionAnimationState.interruptionSpec, transitionAnimationState.typeConverter, obj2, transitionAnimationState.targetValue$delegate.getValue(), transitionAnimationState.velocityVector));
            Transition transition = Transition.this;
            transition.updateChildrenNeeded$delegate.setValue(Boolean.TRUE);
            if (!transition.isSeeking()) {
                return;
            }
            ListIterator listIterator = transition._animations.listIterator();
            long jMax = 0;
            while (true) {
                ListBuilder.Itr itr = (ListBuilder.Itr) listIterator;
                if (!itr.hasNext()) {
                    transition.updateChildrenNeeded$delegate.setValue(Boolean.FALSE);
                    return;
                }
                TransitionAnimationState transitionAnimationState2 = (TransitionAnimationState) itr.next();
                jMax = Math.max(jMax, transitionAnimationState2.getAnimation().durationNanos);
                long j = transition.lastSeekedTimeNanos;
                transitionAnimationState2.value$delegate.setValue(transitionAnimationState2.getAnimation().getValueFromNanos(j));
                transitionAnimationState2.velocityVector = transitionAnimationState2.getAnimation().getVelocityVectorFromNanos(j);
            }
        }

        public final TargetBasedAnimation getAnimation() {
            return (TargetBasedAnimation) this.animation$delegate.getValue();
        }

        public final FiniteAnimationSpec getAnimationSpec() {
            return (FiniteAnimationSpec) this.animationSpec$delegate.getValue();
        }

        @Override // androidx.compose.runtime.State
        public final Object getValue() {
            return this.value$delegate.getValue();
        }

        public final void updateInitialAndTargetValue$animation_core_release(Object obj, Object obj2, FiniteAnimationSpec finiteAnimationSpec) {
            this.targetValue$delegate.setValue(obj2);
            this.animationSpec$delegate.setValue(finiteAnimationSpec);
            if (UnsignedKt.areEqual(getAnimation().initialValue, obj) && UnsignedKt.areEqual(getAnimation().targetValue, obj2)) {
                return;
            }
            updateAnimation$default(this, obj, false, 2);
        }

        public final void updateTargetValue$animation_core_release(Object obj, FiniteAnimationSpec finiteAnimationSpec) {
            ParcelableSnapshotMutableState parcelableSnapshotMutableState = this.targetValue$delegate;
            boolean zAreEqual = UnsignedKt.areEqual(parcelableSnapshotMutableState.getValue(), obj);
            ParcelableSnapshotMutableState parcelableSnapshotMutableState2 = this.needsReset$delegate;
            if (!zAreEqual || ((Boolean) parcelableSnapshotMutableState2.getValue()).booleanValue()) {
                parcelableSnapshotMutableState.setValue(obj);
                this.animationSpec$delegate.setValue(finiteAnimationSpec);
                ParcelableSnapshotMutableState parcelableSnapshotMutableState3 = this.isFinished$delegate;
                updateAnimation$default(this, null, !((Boolean) parcelableSnapshotMutableState3.getValue()).booleanValue(), 1);
                Boolean bool = Boolean.FALSE;
                parcelableSnapshotMutableState3.setValue(bool);
                this.offsetTimeNanos$delegate.setValue(Long.valueOf(((Number) Transition.this.playTimeNanos$delegate.getValue()).longValue()));
                parcelableSnapshotMutableState2.setValue(bool);
            }
        }
    }

    public Transition(MutableTransitionState mutableTransitionState, String str) {
        this.transitionState = mutableTransitionState;
        this.label = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void animateTo$animation_core_release(java.lang.Object r7, androidx.compose.runtime.Composer r8, int r9) {
        /*
            r6 = this;
            androidx.compose.runtime.ComposerImpl r8 = (androidx.compose.runtime.ComposerImpl) r8
            r0 = -1493585151(0xffffffffa6f9b301, float:-1.7326365E-15)
            r8.startRestartGroup(r0)
            r0 = r9 & 14
            if (r0 != 0) goto L17
            boolean r0 = r8.changed(r7)
            if (r0 == 0) goto L14
            r0 = 4
            goto L15
        L14:
            r0 = 2
        L15:
            r0 = r0 | r9
            goto L18
        L17:
            r0 = r9
        L18:
            r1 = r9 & 112(0x70, float:1.57E-43)
            if (r1 != 0) goto L28
            boolean r1 = r8.changed(r6)
            if (r1 == 0) goto L25
            r1 = 32
            goto L27
        L25:
            r1 = 16
        L27:
            r0 = r0 | r1
        L28:
            r1 = r0 & 91
            r2 = 18
            r3 = 0
            if (r1 != r2) goto L3a
            boolean r1 = r8.getSkipping()
            if (r1 != 0) goto L36
            goto L3a
        L36:
            r8.skipToGroupEnd()
            goto L9c
        L3a:
            boolean r1 = r6.isSeeking()
            if (r1 != 0) goto L9c
            r1 = r0 & 14
            r0 = r0 & 112(0x70, float:1.57E-43)
            r0 = r0 | r1
            r6.updateTarget$animation_core_release(r7, r8, r0)
            java.lang.Object r0 = r6.getCurrentState()
            boolean r0 = kotlin.UnsignedKt.areEqual(r7, r0)
            if (r0 == 0) goto L77
            androidx.compose.runtime.ParcelableSnapshotMutableState r0 = r6.startTimeNanos$delegate
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            long r0 = r0.longValue()
            r4 = -9223372036854775808
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 == 0) goto L66
            r0 = 1
            goto L67
        L66:
            r0 = r3
        L67:
            if (r0 != 0) goto L77
            androidx.compose.runtime.ParcelableSnapshotMutableState r0 = r6.updateChildrenNeeded$delegate
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L9c
        L77:
            r0 = 1157296644(0x44faf204, float:2007.563)
            r8.startReplaceableGroup(r0)
            boolean r0 = r8.changed(r6)
            java.lang.Object r1 = r8.nextSlot()
            if (r0 != 0) goto L8b
            _COROUTINE.ArtificialStackFrames r0 = androidx.compose.ui.Alignment.Companion.Empty
            if (r1 != r0) goto L94
        L8b:
            androidx.compose.animation.core.Transition$animateTo$1$1 r1 = new androidx.compose.animation.core.Transition$animateTo$1$1
            r0 = 0
            r1.<init>(r6, r0)
            r8.updateValue(r1)
        L94:
            r8.end(r3)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            kotlin.UnsignedKt.LaunchedEffect(r6, r1, r8)
        L9c:
            androidx.compose.runtime.RecomposeScopeImpl r8 = r8.endRestartGroup()
            if (r8 != 0) goto La3
            goto Laa
        La3:
            androidx.compose.animation.core.Transition$animateTo$2 r0 = new androidx.compose.animation.core.Transition$animateTo$2
            r0.<init>(r6, r7, r9, r3)
            r8.block = r0
        Laa:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.core.Transition.animateTo$animation_core_release(java.lang.Object, androidx.compose.runtime.Composer, int):void");
    }

    public final Object getCurrentState() {
        return this.transitionState.currentState$delegate.getValue();
    }

    public final SegmentImpl getSegment() {
        return (SegmentImpl) this.segment$delegate.getValue();
    }

    public final Object getTargetState() {
        return this.targetState$delegate.getValue();
    }

    public final boolean isSeeking() {
        return ((Boolean) this.isSeeking$delegate.getValue()).booleanValue();
    }

    public final void onFrame$animation_core_release(float f, long j) {
        long j2;
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = this.startTimeNanos$delegate;
        if (((Number) parcelableSnapshotMutableState.getValue()).longValue() == Long.MIN_VALUE) {
            parcelableSnapshotMutableState.setValue(Long.valueOf(j));
            this.transitionState.isRunning$delegate.setValue(Boolean.TRUE);
        }
        this.updateChildrenNeeded$delegate.setValue(Boolean.FALSE);
        Long lValueOf = Long.valueOf(j - ((Number) parcelableSnapshotMutableState.getValue()).longValue());
        ParcelableSnapshotMutableState parcelableSnapshotMutableState2 = this.playTimeNanos$delegate;
        parcelableSnapshotMutableState2.setValue(lValueOf);
        ListIterator listIterator = this._animations.listIterator();
        boolean z = true;
        while (true) {
            ListBuilder.Itr itr = (ListBuilder.Itr) listIterator;
            if (!itr.hasNext()) {
                ListIterator listIterator2 = this._transitions.listIterator();
                while (true) {
                    ListBuilder.Itr itr2 = (ListBuilder.Itr) listIterator2;
                    if (!itr2.hasNext()) {
                        break;
                    }
                    Transition transition = (Transition) itr2.next();
                    if (!UnsignedKt.areEqual(transition.getTargetState(), transition.getCurrentState())) {
                        transition.onFrame$animation_core_release(f, ((Number) parcelableSnapshotMutableState2.getValue()).longValue());
                    }
                    if (!UnsignedKt.areEqual(transition.getTargetState(), transition.getCurrentState())) {
                        z = false;
                    }
                }
                if (z) {
                    onTransitionEnd$animation_core_release();
                    return;
                }
                return;
            }
            TransitionAnimationState transitionAnimationState = (TransitionAnimationState) itr.next();
            boolean zBooleanValue = ((Boolean) transitionAnimationState.isFinished$delegate.getValue()).booleanValue();
            ParcelableSnapshotMutableState parcelableSnapshotMutableState3 = transitionAnimationState.isFinished$delegate;
            if (!zBooleanValue) {
                long jLongValue = ((Number) parcelableSnapshotMutableState2.getValue()).longValue();
                ParcelableSnapshotMutableState parcelableSnapshotMutableState4 = transitionAnimationState.offsetTimeNanos$delegate;
                if (f > 0.0f) {
                    float fLongValue = (jLongValue - ((Number) parcelableSnapshotMutableState4.getValue()).longValue()) / f;
                    if (!(!Float.isNaN(fLongValue))) {
                        throw new IllegalStateException(("Duration scale adjusted time is NaN. Duration scale: " + f + ",playTimeNanos: " + jLongValue + ", offsetTimeNanos: " + ((Number) parcelableSnapshotMutableState4.getValue()).longValue()).toString());
                    }
                    j2 = (long) fLongValue;
                } else {
                    j2 = transitionAnimationState.getAnimation().durationNanos;
                }
                transitionAnimationState.value$delegate.setValue(transitionAnimationState.getAnimation().getValueFromNanos(j2));
                transitionAnimationState.velocityVector = transitionAnimationState.getAnimation().getVelocityVectorFromNanos(j2);
                if (transitionAnimationState.getAnimation().isFinishedFromNanos(j2)) {
                    parcelableSnapshotMutableState3.setValue(Boolean.TRUE);
                    parcelableSnapshotMutableState4.setValue(0L);
                }
            }
            if (!((Boolean) parcelableSnapshotMutableState3.getValue()).booleanValue()) {
                z = false;
            }
        }
    }

    public final void onTransitionEnd$animation_core_release() {
        this.startTimeNanos$delegate.setValue(Long.MIN_VALUE);
        Object targetState = getTargetState();
        MutableTransitionState mutableTransitionState = this.transitionState;
        mutableTransitionState.currentState$delegate.setValue(targetState);
        this.playTimeNanos$delegate.setValue(0L);
        mutableTransitionState.isRunning$delegate.setValue(Boolean.FALSE);
    }

    public final void seek(Object obj, Object obj2, long j) {
        this.startTimeNanos$delegate.setValue(Long.MIN_VALUE);
        MutableTransitionState mutableTransitionState = this.transitionState;
        mutableTransitionState.isRunning$delegate.setValue(Boolean.FALSE);
        if (!isSeeking() || !UnsignedKt.areEqual(getCurrentState(), obj) || !UnsignedKt.areEqual(getTargetState(), obj2)) {
            mutableTransitionState.currentState$delegate.setValue(obj);
            this.targetState$delegate.setValue(obj2);
            this.isSeeking$delegate.setValue(Boolean.TRUE);
            this.segment$delegate.setValue(new SegmentImpl(obj, obj2));
        }
        ListIterator listIterator = this._transitions.listIterator();
        while (true) {
            ListBuilder.Itr itr = (ListBuilder.Itr) listIterator;
            if (!itr.hasNext()) {
                break;
            }
            Transition transition = (Transition) itr.next();
            if (transition.isSeeking()) {
                transition.seek(transition.getCurrentState(), transition.getTargetState(), j);
            }
        }
        ListIterator listIterator2 = this._animations.listIterator();
        while (true) {
            ListBuilder.Itr itr2 = (ListBuilder.Itr) listIterator2;
            if (!itr2.hasNext()) {
                this.lastSeekedTimeNanos = j;
                return;
            }
            TransitionAnimationState transitionAnimationState = (TransitionAnimationState) itr2.next();
            transitionAnimationState.value$delegate.setValue(transitionAnimationState.getAnimation().getValueFromNanos(j));
            transitionAnimationState.velocityVector = transitionAnimationState.getAnimation().getVelocityVectorFromNanos(j);
        }
    }

    public final void updateTarget$animation_core_release(Object obj, Composer composer, int i) {
        int i2;
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(-583974681);
        if ((i & 14) == 0) {
            i2 = (composerImpl.changed(obj) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= composerImpl.changed(this) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else if (!isSeeking() && !UnsignedKt.areEqual(getTargetState(), obj)) {
            this.segment$delegate.setValue(new SegmentImpl(getTargetState(), obj));
            this.transitionState.currentState$delegate.setValue(getTargetState());
            this.targetState$delegate.setValue(obj);
            if (!(((Number) this.startTimeNanos$delegate.getValue()).longValue() != Long.MIN_VALUE)) {
                this.updateChildrenNeeded$delegate.setValue(Boolean.TRUE);
            }
            ListIterator listIterator = this._animations.listIterator();
            while (true) {
                ListBuilder.Itr itr = (ListBuilder.Itr) listIterator;
                if (!itr.hasNext()) {
                    break;
                } else {
                    ((TransitionAnimationState) itr.next()).needsReset$delegate.setValue(Boolean.TRUE);
                }
            }
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new Transition$animateTo$2(this, obj, i, 1);
    }
}
