package androidx.compose.animation.core;

import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public final class FloatTweenSpec implements FloatAnimationSpec {
    public final int delay;
    public final int duration;
    public final Easing easing;

    public FloatTweenSpec(int i, int i2, Easing easing) {
        this.duration = i;
        this.delay = i2;
        this.easing = easing;
    }

    @Override // androidx.compose.animation.core.FloatAnimationSpec
    public final long getDurationNanos(float f, float f2, float f3) {
        return ((long) (this.delay + this.duration)) * 1000000;
    }

    @Override // androidx.compose.animation.core.FloatAnimationSpec
    public final float getValueFromNanos(long j, float f, float f2, float f3) {
        long j2 = (j / 1000000) - ((long) this.delay);
        int i = this.duration;
        float fTransform = this.easing.transform(Utf8.coerceIn(i == 0 ? 1.0f : Utf8.coerceIn(j2, 0L, i) / i, 0.0f, 1.0f));
        TwoWayConverterImpl twoWayConverterImpl = VectorConvertersKt.FloatToVector;
        return (f2 * fTransform) + ((1 - fTransform) * f);
    }

    @Override // androidx.compose.animation.core.FloatAnimationSpec
    public final float getVelocityFromNanos(long j, float f, float f2, float f3) {
        long jCoerceIn = Utf8.coerceIn((j / 1000000) - ((long) this.delay), 0L, this.duration);
        if (jCoerceIn < 0) {
            return 0.0f;
        }
        if (jCoerceIn == 0) {
            return f3;
        }
        return (getValueFromNanos(jCoerceIn * 1000000, f, f2, f3) - getValueFromNanos((jCoerceIn - 1) * 1000000, f, f2, f3)) * 1000.0f;
    }
}
