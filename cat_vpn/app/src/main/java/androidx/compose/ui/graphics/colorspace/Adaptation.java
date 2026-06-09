package androidx.compose.ui.graphics.colorspace;

/* JADX INFO: loaded from: classes.dex */
public abstract class Adaptation {
    public static final Adaptation$Companion$Bradford$1 Bradford;
    public final float[] transform;

    /* JADX WARN: Type inference failed for: r1v0, types: [androidx.compose.ui.graphics.colorspace.Adaptation$Companion$Bradford$1] */
    static {
        final float[] fArr = {0.8951f, -0.7502f, 0.0389f, 0.2664f, 1.7135f, -0.0685f, -0.1614f, 0.0367f, 1.0296f};
        Bradford = new Adaptation(fArr) { // from class: androidx.compose.ui.graphics.colorspace.Adaptation$Companion$Bradford$1
            public final String toString() {
                return "Bradford";
            }
        };
    }

    public Adaptation(float[] fArr) {
        this.transform = fArr;
    }
}
