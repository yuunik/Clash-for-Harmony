package androidx.compose.animation.core;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.UnsignedKt;
import kotlin.collections.MapsKt___MapsJvmKt;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public final class VectorizedKeyframesSpec implements VectorizedDurationBasedAnimationSpec {
    public final int durationMillis;
    public final Map keyframes;
    public AnimationVector valueVector;
    public AnimationVector velocityVector;

    public VectorizedKeyframesSpec(LinkedHashMap linkedHashMap, int i) {
        this.keyframes = linkedHashMap;
        this.durationMillis = i;
    }

    @Override // androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec
    public final int getDelayMillis() {
        return 0;
    }

    @Override // androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec
    public final int getDurationMillis() {
        return this.durationMillis;
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public final AnimationVector getValueFromNanos(long j, AnimationVector animationVector, AnimationVector animationVector2, AnimationVector animationVector3) {
        int iCoerceIn = (int) Utf8.coerceIn((j / 1000000) - ((long) 0), 0L, getDurationMillis());
        Integer numValueOf = Integer.valueOf(iCoerceIn);
        Map map = this.keyframes;
        if (map.containsKey(numValueOf)) {
            return (AnimationVector) ((Pair) MapsKt___MapsJvmKt.getValue(Integer.valueOf(iCoerceIn), map)).first;
        }
        int i = this.durationMillis;
        if (iCoerceIn >= i) {
            return animationVector2;
        }
        if (iCoerceIn <= 0) {
            return animationVector;
        }
        Easing easing = EasingKt.LinearEasing;
        AnimationVector animationVector4 = animationVector;
        int i2 = 0;
        for (Map.Entry entry : map.entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            Pair pair = (Pair) entry.getValue();
            if (iCoerceIn > iIntValue && iIntValue >= i2) {
                animationVector4 = (AnimationVector) pair.first;
                easing = (Easing) pair.second;
                i2 = iIntValue;
            } else if (iCoerceIn < iIntValue && iIntValue <= i) {
                animationVector2 = (AnimationVector) pair.first;
                i = iIntValue;
            }
        }
        float fTransform = easing.transform((iCoerceIn - i2) / (i - i2));
        if (this.valueVector == null) {
            this.valueVector = animationVector.newVector$animation_core_release();
            this.velocityVector = animationVector.newVector$animation_core_release();
        }
        int size$animation_core_release = animationVector4.getSize$animation_core_release();
        for (int i3 = 0; i3 < size$animation_core_release; i3++) {
            AnimationVector animationVector5 = this.valueVector;
            if (animationVector5 == null) {
                UnsignedKt.throwUninitializedPropertyAccessException("valueVector");
                throw null;
            }
            float f = animationVector4.get$animation_core_release(i3);
            float f2 = animationVector2.get$animation_core_release(i3);
            TwoWayConverterImpl twoWayConverterImpl = VectorConvertersKt.FloatToVector;
            animationVector5.set$animation_core_release((f2 * fTransform) + ((1 - fTransform) * f), i3);
        }
        AnimationVector animationVector6 = this.valueVector;
        if (animationVector6 != null) {
            return animationVector6;
        }
        UnsignedKt.throwUninitializedPropertyAccessException("valueVector");
        throw null;
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public final AnimationVector getVelocityFromNanos(long j, AnimationVector animationVector, AnimationVector animationVector2, AnimationVector animationVector3) {
        long jCoerceIn = Utf8.coerceIn((j / 1000000) - ((long) 0), 0L, getDurationMillis());
        if (jCoerceIn <= 0) {
            return animationVector3;
        }
        AnimationVector valueFromNanos = getValueFromNanos((jCoerceIn - 1) * 1000000, animationVector, animationVector2, animationVector3);
        AnimationVector valueFromNanos2 = getValueFromNanos(jCoerceIn * 1000000, animationVector, animationVector2, animationVector3);
        if (this.valueVector == null) {
            this.valueVector = animationVector.newVector$animation_core_release();
            this.velocityVector = animationVector.newVector$animation_core_release();
        }
        int size$animation_core_release = valueFromNanos.getSize$animation_core_release();
        for (int i = 0; i < size$animation_core_release; i++) {
            AnimationVector animationVector4 = this.velocityVector;
            if (animationVector4 == null) {
                UnsignedKt.throwUninitializedPropertyAccessException("velocityVector");
                throw null;
            }
            animationVector4.set$animation_core_release((valueFromNanos.get$animation_core_release(i) - valueFromNanos2.get$animation_core_release(i)) * 1000.0f, i);
        }
        AnimationVector animationVector5 = this.velocityVector;
        if (animationVector5 != null) {
            return animationVector5;
        }
        UnsignedKt.throwUninitializedPropertyAccessException("velocityVector");
        throw null;
    }
}
