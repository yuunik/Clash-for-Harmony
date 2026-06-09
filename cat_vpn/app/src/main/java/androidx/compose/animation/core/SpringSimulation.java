package androidx.compose.animation.core;

/* JADX INFO: loaded from: classes.dex */
public final class SpringSimulation {
    public double dampedFreq;
    public double gammaMinus;
    public double gammaPlus;
    public boolean initialized;
    public float finalPosition = 1.0f;
    public double naturalFreq = Math.sqrt(50.0d);
    public float dampingRatio = 1.0f;

    /* JADX INFO: renamed from: updateValues-IJZedt4$animation_core_release, reason: not valid java name */
    public final long m7updateValuesIJZedt4$animation_core_release(float f, float f2, long j) {
        double dCos;
        double dExp;
        if (!this.initialized) {
            if (this.finalPosition == Float.MAX_VALUE) {
                throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
            }
            float f3 = this.dampingRatio;
            double d = f3;
            double d2 = d * d;
            if (f3 > 1.0f) {
                double d3 = this.naturalFreq;
                double d4 = d2 - ((double) 1);
                this.gammaPlus = (Math.sqrt(d4) * d3) + (((double) (-f3)) * d3);
                double d5 = -this.dampingRatio;
                double d6 = this.naturalFreq;
                this.gammaMinus = (d5 * d6) - (Math.sqrt(d4) * d6);
            } else if (f3 >= 0.0f && f3 < 1.0f) {
                this.dampedFreq = Math.sqrt(((double) 1) - d2) * this.naturalFreq;
            }
            this.initialized = true;
        }
        float f4 = f - this.finalPosition;
        double d7 = j / 1000.0d;
        float f5 = this.dampingRatio;
        if (f5 > 1.0f) {
            double d8 = f4;
            double d9 = this.gammaMinus;
            double d10 = f2;
            double d11 = this.gammaPlus;
            double d12 = d8 - (((d9 * d8) - d10) / (d9 - d11));
            double d13 = ((d8 * d9) - d10) / (d9 - d11);
            dExp = (Math.exp(this.gammaPlus * d7) * d13) + (Math.exp(d9 * d7) * d12);
            double d14 = this.gammaMinus;
            double dExp2 = Math.exp(d14 * d7) * d12 * d14;
            double d15 = this.gammaPlus;
            dCos = (Math.exp(d15 * d7) * d13 * d15) + dExp2;
        } else {
            if (f5 == 1.0f) {
                double d16 = this.naturalFreq;
                double d17 = f4;
                double d18 = (d16 * d17) + ((double) f2);
                double d19 = (d18 * d7) + d17;
                double dExp3 = Math.exp((-d16) * d7) * d19;
                double dExp4 = Math.exp((-this.naturalFreq) * d7) * d19;
                double d20 = this.naturalFreq;
                dCos = (Math.exp((-d20) * d7) * d18) + (dExp4 * (-d20));
                dExp = dExp3;
            } else {
                double d21 = ((double) 1) / this.dampedFreq;
                double d22 = this.naturalFreq;
                double d23 = f4;
                double d24 = ((((double) f5) * d22 * d23) + ((double) f2)) * d21;
                double dExp5 = Math.exp(((double) (-f5)) * d22 * d7) * ((Math.sin(this.dampedFreq * d7) * d24) + (Math.cos(this.dampedFreq * d7) * d23));
                double d25 = this.naturalFreq;
                float f6 = this.dampingRatio;
                double d26 = (-d25) * dExp5 * ((double) f6);
                double dExp6 = Math.exp(((double) (-f6)) * d25 * d7);
                double d27 = this.dampedFreq;
                double dSin = Math.sin(d27 * d7) * (-d27) * d23;
                double d28 = this.dampedFreq;
                dCos = (((Math.cos(d28 * d7) * d24 * d28) + dSin) * dExp6) + d26;
                dExp = dExp5;
            }
        }
        return (((long) Float.floatToIntBits((float) dCos)) & 4294967295L) | (((long) Float.floatToIntBits((float) (dExp + ((double) this.finalPosition)))) << 32);
    }
}
