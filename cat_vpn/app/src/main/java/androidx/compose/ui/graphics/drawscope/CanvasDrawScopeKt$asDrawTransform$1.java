package androidx.compose.ui.graphics.drawscope;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Canvas;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class CanvasDrawScopeKt$asDrawTransform$1 {
    public final /* synthetic */ CanvasDrawScope$drawContext$1 $this_asDrawTransform;

    public CanvasDrawScopeKt$asDrawTransform$1(CanvasDrawScope$drawContext$1 canvasDrawScope$drawContext$1) {
        this.$this_asDrawTransform = canvasDrawScope$drawContext$1;
    }

    /* JADX INFO: renamed from: clipRect-N_I0leg, reason: not valid java name */
    public final void m306clipRectN_I0leg(float f, float f2, float f3, float f4, int i) {
        this.$this_asDrawTransform.getCanvas().mo220clipRectN_I0leg(f, f2, f3, f4, i);
    }

    public final void inset(float f, float f2, float f3, float f4) {
        CanvasDrawScope$drawContext$1 canvasDrawScope$drawContext$1 = this.$this_asDrawTransform;
        Canvas canvas = canvasDrawScope$drawContext$1.getCanvas();
        long jSize = _UtilKt.Size(Size.m214getWidthimpl(canvasDrawScope$drawContext$1.m304getSizeNHjbRc()) - (f3 + f), Size.m212getHeightimpl(canvasDrawScope$drawContext$1.m304getSizeNHjbRc()) - (f4 + f2));
        if (!(Size.m214getWidthimpl(jSize) >= 0.0f && Size.m212getHeightimpl(jSize) >= 0.0f)) {
            throw new IllegalArgumentException("Width and height must be greater than or equal to zero".toString());
        }
        canvasDrawScope$drawContext$1.m305setSizeuvyYCjk(jSize);
        canvas.translate(f, f2);
    }

    /* JADX INFO: renamed from: scale-0AR0LA0, reason: not valid java name */
    public final void m307scale0AR0LA0(long j) {
        Canvas canvas = this.$this_asDrawTransform.getCanvas();
        canvas.translate(Offset.m203getXimpl(j), Offset.m204getYimpl(j));
        canvas.scale();
        canvas.translate(-Offset.m203getXimpl(j), -Offset.m204getYimpl(j));
    }
}
