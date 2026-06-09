package androidx.compose.animation.core;

import androidx.compose.animation.AndroidFlingSpline;
import androidx.compose.animation.FlingCalculator;
import androidx.compose.animation.SplineBasedFloatDecayAnimationSpec;
import kotlin.UnsignedKt;

/* JADX INFO: loaded from: classes.dex */
public final class VectorizedFloatDecaySpec {
    public final FloatDecayAnimationSpec floatDecaySpec;
    public AnimationVector targetVector;
    public AnimationVector valueVector;
    public AnimationVector velocityVector;

    public VectorizedFloatDecaySpec(FloatDecayAnimationSpec floatDecayAnimationSpec) {
        this.floatDecaySpec = floatDecayAnimationSpec;
    }

    public final AnimationVector getVelocityFromNanos(long j, AnimationVector animationVector, AnimationVector animationVector2) {
        if (this.velocityVector == null) {
            this.velocityVector = animationVector.newVector$animation_core_release();
        }
        AnimationVector animationVector3 = this.velocityVector;
        if (animationVector3 == null) {
            UnsignedKt.throwUninitializedPropertyAccessException("velocityVector");
            throw null;
        }
        int size$animation_core_release = animationVector3.getSize$animation_core_release();
        for (int i = 0; i < size$animation_core_release; i++) {
            AnimationVector animationVector4 = this.velocityVector;
            if (animationVector4 == null) {
                UnsignedKt.throwUninitializedPropertyAccessException("velocityVector");
                throw null;
            }
            animationVector.get$animation_core_release(i);
            float f = animationVector2.get$animation_core_release(i);
            SplineBasedFloatDecayAnimationSpec splineBasedFloatDecayAnimationSpec = (SplineBasedFloatDecayAnimationSpec) this.floatDecaySpec;
            splineBasedFloatDecayAnimationSpec.getClass();
            long j2 = j / 1000000;
            FlingCalculator.FlingInfo flingInfo = splineBasedFloatDecayAnimationSpec.flingCalculator.flingInfo(f);
            long j3 = flingInfo.duration;
            animationVector4.set$animation_core_release((((Math.signum(flingInfo.initialVelocity) * AndroidFlingSpline.flingPosition(j3 > 0 ? j2 / j3 : 1.0f).velocityCoefficient) * flingInfo.distance) / j3) * 1000.0f, i);
        }
        AnimationVector animationVector5 = this.velocityVector;
        if (animationVector5 != null) {
            return animationVector5;
        }
        UnsignedKt.throwUninitializedPropertyAccessException("velocityVector");
        throw null;
    }
}
