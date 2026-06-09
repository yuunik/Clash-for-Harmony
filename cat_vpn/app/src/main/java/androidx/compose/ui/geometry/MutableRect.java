package androidx.compose.ui.geometry;

import kotlin.UnsignedKt;

/* JADX INFO: loaded from: classes.dex */
public final class MutableRect {
    public float left = 0.0f;
    public float top = 0.0f;
    public float right = 0.0f;
    public float bottom = 0.0f;

    public final void intersect(float f, float f2, float f3, float f4) {
        this.left = Math.max(f, this.left);
        this.top = Math.max(f2, this.top);
        this.right = Math.min(f3, this.right);
        this.bottom = Math.min(f4, this.bottom);
    }

    public final boolean isEmpty() {
        return this.left >= this.right || this.top >= this.bottom;
    }

    public final String toString() {
        return "MutableRect(" + UnsignedKt.toStringAsFixed(this.left) + ", " + UnsignedKt.toStringAsFixed(this.top) + ", " + UnsignedKt.toStringAsFixed(this.right) + ", " + UnsignedKt.toStringAsFixed(this.bottom) + ')';
    }
}
