package androidx.compose.ui.graphics;

import android.graphics.Shader;
import androidx.compose.ui.geometry.Size;
import kotlin.UnsignedKt;

/* JADX INFO: loaded from: classes.dex */
public final class BrushKt$ShaderBrush$1 extends Brush {
    public final /* synthetic */ Shader $shader;
    public long createdSize = Size.Unspecified;
    public Shader internalShader;

    public BrushKt$ShaderBrush$1(Shader shader) {
        this.$shader = shader;
    }

    @Override // androidx.compose.ui.graphics.Brush
    /* JADX INFO: renamed from: applyTo-Pq9zytI */
    public final void mo248applyToPq9zytI(float f, long j, AndroidPaint androidPaint) {
        Shader shader = this.internalShader;
        if (shader == null || !Size.m211equalsimpl0(this.createdSize, j)) {
            shader = this.$shader;
            this.internalShader = shader;
            this.createdSize = j;
        }
        long jColor = Matrix.Color(androidPaint.internalPaint.getColor());
        long j2 = Color.Black;
        if (!Color.m252equalsimpl0(jColor, j2)) {
            androidPaint.m229setColor8_81llA(j2);
        }
        if (!UnsignedKt.areEqual(androidPaint.internalShader, shader)) {
            androidPaint.setShader(shader);
        }
        if (((float) androidPaint.internalPaint.getAlpha()) / 255.0f == f) {
            return;
        }
        androidPaint.setAlpha(f);
    }
}
