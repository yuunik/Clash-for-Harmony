package androidx.compose.ui.platform;

import android.view.View;
import androidx.compose.ui.ActualKt;
import androidx.compose.ui.graphics.Matrix;

/* JADX INFO: loaded from: classes.dex */
public final class CalculateMatrixToWindowApi21 implements CalculateMatrixToWindow {
    public final int[] tmpLocation = new int[2];
    public final float[] tmpMatrix = Matrix.m263constructorimpl$default();

    @Override // androidx.compose.ui.platform.CalculateMatrixToWindow
    /* JADX INFO: renamed from: calculateMatrixToWindow-EL8BTi8 */
    public final void mo397calculateMatrixToWindowEL8BTi8(View view, float[] fArr) {
        Matrix.m271resetimpl(fArr);
        m399transformMatrixToWindowEL8BTi8(view, fArr);
    }

    /* JADX INFO: renamed from: preTranslate-3XD1CNM, reason: not valid java name */
    public final void m398preTranslate3XD1CNM(float[] fArr, float f, float f2) {
        float[] fArr2 = this.tmpMatrix;
        Matrix.m271resetimpl(fArr2);
        Matrix.m277translateimpl$default(fArr2, f, f2);
        ActualKt.m166access$preTransformJiSxe2E(fArr, fArr2);
    }

    /* JADX INFO: renamed from: transformMatrixToWindow-EL8BTi8, reason: not valid java name */
    public final void m399transformMatrixToWindowEL8BTi8(View view, float[] fArr) {
        Object parent = view.getParent();
        if (parent instanceof View) {
            m399transformMatrixToWindowEL8BTi8((View) parent, fArr);
            m398preTranslate3XD1CNM(fArr, -view.getScrollX(), -view.getScrollY());
            m398preTranslate3XD1CNM(fArr, view.getLeft(), view.getTop());
        } else {
            view.getLocationInWindow(this.tmpLocation);
            m398preTranslate3XD1CNM(fArr, -view.getScrollX(), -view.getScrollY());
            m398preTranslate3XD1CNM(fArr, r0[0], r0[1]);
        }
        android.graphics.Matrix matrix = view.getMatrix();
        if (matrix.isIdentity()) {
            return;
        }
        float[] fArr2 = this.tmpMatrix;
        Matrix.m272setFromtUYjHk(matrix, fArr2);
        ActualKt.m166access$preTransformJiSxe2E(fArr, fArr2);
    }
}
