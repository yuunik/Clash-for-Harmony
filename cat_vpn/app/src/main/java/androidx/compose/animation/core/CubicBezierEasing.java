package androidx.compose.animation.core;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;

/* JADX INFO: loaded from: classes.dex */
public final class CubicBezierEasing implements Easing {
    public final float a;
    public final float c;

    public CubicBezierEasing(float f, float f2) {
        this.a = f;
        this.c = f2;
        if ((Float.isNaN(f) || Float.isNaN(0.0f) || Float.isNaN(f2) || Float.isNaN(1.0f)) ? false : true) {
            return;
        }
        throw new IllegalArgumentException(("Parameters to CubicBezierEasing cannot be NaN. Actual parameters are: " + f + ", 0.0, " + f2 + ", 1.0.").toString());
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof CubicBezierEasing)) {
            return false;
        }
        CubicBezierEasing cubicBezierEasing = (CubicBezierEasing) obj;
        if (this.a == cubicBezierEasing.a) {
            return (this.c > cubicBezierEasing.c ? 1 : (this.c == cubicBezierEasing.c ? 0 : -1)) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(1.0f) + _BOUNDARY$$ExternalSyntheticOutline0.m(this.c, _BOUNDARY$$ExternalSyntheticOutline0.m(0.0f, Float.hashCode(this.a) * 31, 31), 31);
    }

    @Override // androidx.compose.animation.core.Easing
    public final float transform(float f) {
        if (f <= 0.0f || f >= 1.0f) {
            return f;
        }
        float f2 = 0.0f;
        float f3 = 1.0f;
        while (true) {
            float f4 = (f2 + f3) / 2;
            float f5 = 3;
            float f6 = 1 - f4;
            float f7 = f4 * f4 * f4;
            float f8 = (this.c * f5 * f6 * f4 * f4) + (this.a * f5 * f6 * f6 * f4) + f7;
            if (Math.abs(f - f8) < 0.001f) {
                return (f5 * 1.0f * f6 * f4 * f4) + (0.0f * f5 * f6 * f6 * f4) + f7;
            }
            if (f8 < f) {
                f2 = f4;
            } else {
                f3 = f4;
            }
        }
    }
}
