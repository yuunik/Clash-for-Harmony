package androidx.compose.ui.graphics.drawscope;

import androidx.compose.ui.graphics.Canvas;

/* JADX INFO: loaded from: classes.dex */
public final class CanvasDrawScope$drawContext$1 {
    public final /* synthetic */ CanvasDrawScope this$0;
    public final CanvasDrawScopeKt$asDrawTransform$1 transform = new CanvasDrawScopeKt$asDrawTransform$1(this);

    public CanvasDrawScope$drawContext$1(CanvasDrawScope canvasDrawScope) {
        this.this$0 = canvasDrawScope;
    }

    public final Canvas getCanvas() {
        return this.this$0.drawParams.canvas;
    }

    /* JADX INFO: renamed from: getSize-NH-jbRc, reason: not valid java name */
    public final long m304getSizeNHjbRc() {
        return this.this$0.drawParams.size;
    }

    /* JADX INFO: renamed from: setSize-uvyYCjk, reason: not valid java name */
    public final void m305setSizeuvyYCjk(long j) {
        this.this$0.drawParams.size = j;
    }
}
