package androidx.compose.ui.graphics;

/* JADX INFO: loaded from: classes.dex */
public final class SolidColor extends Brush {
    public final long value;

    public SolidColor(long j) {
        this.value = j;
    }

    @Override // androidx.compose.ui.graphics.Brush
    /* JADX INFO: renamed from: applyTo-Pq9zytI */
    public final void mo248applyToPq9zytI(float f, long j, AndroidPaint androidPaint) {
        androidPaint.setAlpha(1.0f);
        boolean z = f == 1.0f;
        long jColor = this.value;
        if (!z) {
            jColor = Matrix.Color(Color.m257getRedimpl(jColor), Color.m256getGreenimpl(jColor), Color.m254getBlueimpl(jColor), Color.m253getAlphaimpl(jColor) * f, Color.m255getColorSpaceimpl(jColor));
        }
        androidPaint.m229setColor8_81llA(jColor);
        if (androidPaint.internalShader != null) {
            androidPaint.setShader(null);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SolidColor) {
            return Color.m252equalsimpl0(this.value, ((SolidColor) obj).value);
        }
        return false;
    }

    public final int hashCode() {
        int i = Color.$r8$clinit;
        return Long.hashCode(this.value);
    }

    public final String toString() {
        return "SolidColor(value=" + ((Object) Color.m258toStringimpl(this.value)) + ')';
    }
}
