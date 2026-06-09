package androidx.compose.animation.core;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import okio.Utf8;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class Animatable {
    public final AnimationState internalState;
    public final ParcelableSnapshotMutableState isRunning$delegate;
    public Object lowerBound;
    public AnimationVector lowerBoundVector;
    public final MutatorMutex mutatorMutex;
    public final AnimationVector negativeInfinityBounds;
    public final AnimationVector positiveInfinityBounds;
    public final ParcelableSnapshotMutableState targetValue$delegate;
    public final TwoWayConverterImpl typeConverter;
    public Object upperBound;
    public AnimationVector upperBoundVector;
    public final Object visibilityThreshold;

    /* JADX INFO: renamed from: androidx.compose.animation.core.Animatable$snapTo$2, reason: invalid class name */
    public final class AnonymousClass2 extends SuspendLambda implements Function1 {
        public final /* synthetic */ Object $targetValue;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Object obj, Continuation continuation) {
            super(1, continuation);
            this.$targetValue = obj;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            AnonymousClass2 anonymousClass2 = Animatable.this.new AnonymousClass2(this.$targetValue, (Continuation) obj);
            Unit unit = Unit.INSTANCE;
            anonymousClass2.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ResultKt.throwOnFailure(obj);
            Animatable animatable = Animatable.this;
            AnimationState animationState = animatable.internalState;
            animationState.velocityVector.reset$animation_core_release();
            animationState.lastFrameTimeNanos = Long.MIN_VALUE;
            animatable.isRunning$delegate.setValue(Boolean.FALSE);
            Object objClampToBounds = animatable.clampToBounds(this.$targetValue);
            animatable.internalState.value$delegate.setValue(objClampToBounds);
            animatable.targetValue$delegate.setValue(objClampToBounds);
            return Unit.INSTANCE;
        }
    }

    public /* synthetic */ Animatable(Object obj, TwoWayConverterImpl twoWayConverterImpl) {
        this(obj, twoWayConverterImpl, null, 0);
    }

    public static Object animateTo$default(Animatable animatable, Object obj, AnimationSpec animationSpec, Continuation continuation) {
        Object objInvoke = animatable.typeConverter.convertFromVector.invoke(animatable.internalState.velocityVector);
        Object value = animatable.getValue();
        TwoWayConverterImpl twoWayConverterImpl = animatable.typeConverter;
        Animatable$runAnimation$2 animatable$runAnimation$2 = new Animatable$runAnimation$2(animatable, objInvoke, new TargetBasedAnimation(animationSpec, twoWayConverterImpl, value, obj, (AnimationVector) twoWayConverterImpl.convertToVector.invoke(objInvoke)), animatable.internalState.lastFrameTimeNanos, null, null);
        MutatorMutex mutatorMutex = animatable.mutatorMutex;
        mutatorMutex.getClass();
        return UnsignedKt.coroutineScope(new MutatorMutex$mutate$2(1, mutatorMutex, animatable$runAnimation$2, null), continuation);
    }

    public final Object clampToBounds(Object obj) {
        if (UnsignedKt.areEqual(this.lowerBoundVector, this.negativeInfinityBounds) && UnsignedKt.areEqual(this.upperBoundVector, this.positiveInfinityBounds)) {
            return obj;
        }
        TwoWayConverterImpl twoWayConverterImpl = this.typeConverter;
        AnimationVector animationVector = (AnimationVector) twoWayConverterImpl.convertToVector.invoke(obj);
        int size$animation_core_release = animationVector.getSize$animation_core_release();
        boolean z = false;
        for (int i = 0; i < size$animation_core_release; i++) {
            if (animationVector.get$animation_core_release(i) < this.lowerBoundVector.get$animation_core_release(i) || animationVector.get$animation_core_release(i) > this.upperBoundVector.get$animation_core_release(i)) {
                animationVector.set$animation_core_release(Utf8.coerceIn(animationVector.get$animation_core_release(i), this.lowerBoundVector.get$animation_core_release(i), this.upperBoundVector.get$animation_core_release(i)), i);
                z = true;
            }
        }
        return z ? twoWayConverterImpl.convertFromVector.invoke(animationVector) : obj;
    }

    public final Object getValue() {
        return this.internalState.getValue();
    }

    public final Object snapTo(Object obj, Continuation continuation) {
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(obj, null);
        MutatorMutex mutatorMutex = this.mutatorMutex;
        mutatorMutex.getClass();
        Object objCoroutineScope = UnsignedKt.coroutineScope(new MutatorMutex$mutate$2(1, mutatorMutex, anonymousClass2, null), continuation);
        return objCoroutineScope == CoroutineSingletons.COROUTINE_SUSPENDED ? objCoroutineScope : Unit.INSTANCE;
    }

    public Animatable(Object obj, TwoWayConverterImpl twoWayConverterImpl, Object obj2, int i) {
        this.typeConverter = twoWayConverterImpl;
        this.visibilityThreshold = obj2;
        this.internalState = new AnimationState(twoWayConverterImpl, obj, null, 60);
        this.isRunning$delegate = _UtilKt.mutableStateOf$default(Boolean.FALSE);
        this.targetValue$delegate = _UtilKt.mutableStateOf$default(obj);
        this.mutatorMutex = new MutatorMutex();
        new SpringSpec(obj2);
        AnimationVector animationVector = (AnimationVector) twoWayConverterImpl.convertToVector.invoke(obj);
        int size$animation_core_release = animationVector.getSize$animation_core_release();
        for (int i2 = 0; i2 < size$animation_core_release; i2++) {
            animationVector.set$animation_core_release(Float.NEGATIVE_INFINITY, i2);
        }
        this.negativeInfinityBounds = animationVector;
        AnimationVector animationVector2 = (AnimationVector) this.typeConverter.convertToVector.invoke(obj);
        int size$animation_core_release2 = animationVector2.getSize$animation_core_release();
        for (int i3 = 0; i3 < size$animation_core_release2; i3++) {
            animationVector2.set$animation_core_release(Float.POSITIVE_INFINITY, i3);
        }
        this.positiveInfinityBounds = animationVector2;
        this.lowerBoundVector = animationVector;
        this.upperBoundVector = animationVector2;
    }

    public /* synthetic */ Animatable(Object obj, TwoWayConverterImpl twoWayConverterImpl, Object obj2, int i, int i2) {
        this(obj, twoWayConverterImpl, (i & 4) != 0 ? null : obj2, 0);
    }
}
