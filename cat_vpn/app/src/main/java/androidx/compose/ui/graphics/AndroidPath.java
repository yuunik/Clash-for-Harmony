package androidx.compose.ui.graphics;

import android.graphics.Path;
import android.graphics.RectF;
import androidx.compose.ui.geometry.CornerRadius;
import androidx.compose.ui.geometry.RoundRect;

/* JADX INFO: loaded from: classes.dex */
public final class AndroidPath implements Path {
    public final android.graphics.Path internalPath;
    public final RectF rectF = new RectF();
    public final float[] radii = new float[8];
    public final android.graphics.Matrix mMatrix = new android.graphics.Matrix();

    public AndroidPath(android.graphics.Path path) {
        this.internalPath = path;
    }

    public final void addRoundRect(RoundRect roundRect) {
        RectF rectF = this.rectF;
        rectF.set(roundRect.left, roundRect.top, roundRect.right, roundRect.bottom);
        long j = roundRect.topLeftCornerRadius;
        float fM198getXimpl = CornerRadius.m198getXimpl(j);
        float[] fArr = this.radii;
        fArr[0] = fM198getXimpl;
        fArr[1] = CornerRadius.m199getYimpl(j);
        long j2 = roundRect.topRightCornerRadius;
        fArr[2] = CornerRadius.m198getXimpl(j2);
        fArr[3] = CornerRadius.m199getYimpl(j2);
        long j3 = roundRect.bottomRightCornerRadius;
        fArr[4] = CornerRadius.m198getXimpl(j3);
        fArr[5] = CornerRadius.m199getYimpl(j3);
        long j4 = roundRect.bottomLeftCornerRadius;
        fArr[6] = CornerRadius.m198getXimpl(j4);
        fArr[7] = CornerRadius.m199getYimpl(j4);
        this.internalPath.addRoundRect(rectF, fArr, Path.Direction.CCW);
    }

    /* JADX INFO: renamed from: op-N5in7k0, reason: not valid java name */
    public final boolean m234opN5in7k0(AndroidPath androidPath, AndroidPath androidPath2, int i) {
        Path.Op op;
        if (i == 0) {
            op = Path.Op.DIFFERENCE;
        } else {
            if (i == 1) {
                op = Path.Op.INTERSECT;
            } else {
                if (i == 4) {
                    op = Path.Op.REVERSE_DIFFERENCE;
                } else {
                    op = i == 2 ? Path.Op.UNION : Path.Op.XOR;
                }
            }
        }
        return this.internalPath.op(androidPath.internalPath, androidPath2.internalPath, op);
    }

    public final void reset() {
        this.internalPath.reset();
    }
}
