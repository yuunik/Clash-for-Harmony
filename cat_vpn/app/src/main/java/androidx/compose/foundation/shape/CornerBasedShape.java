package androidx.compose.foundation.shape;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RoundRect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.graphics.Outline$Rectangle;
import androidx.compose.ui.graphics.Outline$Rounded;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import okio.Utf8;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public abstract class CornerBasedShape implements Shape {
    public final CornerSize bottomEnd;
    public final CornerSize bottomStart;
    public final CornerSize topEnd;
    public final CornerSize topStart;

    public CornerBasedShape(CornerSize cornerSize, CornerSize cornerSize2, CornerSize cornerSize3, CornerSize cornerSize4) {
        this.topStart = cornerSize;
        this.topEnd = cornerSize2;
        this.bottomEnd = cornerSize3;
        this.bottomStart = cornerSize4;
    }

    public static RoundedCornerShape copy$default(CornerBasedShape cornerBasedShape, DpCornerSize dpCornerSize, DpCornerSize dpCornerSize2, DpCornerSize dpCornerSize3, int i) {
        CornerSize cornerSize = dpCornerSize;
        if ((i & 1) != 0) {
            cornerSize = cornerBasedShape.topStart;
        }
        CornerSize cornerSize2 = (i & 2) != 0 ? cornerBasedShape.topEnd : null;
        CornerSize cornerSize3 = dpCornerSize2;
        if ((i & 4) != 0) {
            cornerSize3 = cornerBasedShape.bottomEnd;
        }
        CornerSize cornerSize4 = dpCornerSize3;
        if ((i & 8) != 0) {
            cornerSize4 = cornerBasedShape.bottomStart;
        }
        ((RoundedCornerShape) cornerBasedShape).getClass();
        return new RoundedCornerShape(cornerSize, cornerSize2, cornerSize3, cornerSize4);
    }

    @Override // androidx.compose.ui.graphics.Shape
    /* JADX INFO: renamed from: createOutline-Pq9zytI, reason: not valid java name */
    public final Matrix mo78createOutlinePq9zytI(long j, LayoutDirection layoutDirection, Density density) {
        float fMo79toPxTmRCtEA = this.topStart.mo79toPxTmRCtEA(j, density);
        float fMo79toPxTmRCtEA2 = this.topEnd.mo79toPxTmRCtEA(j, density);
        float fMo79toPxTmRCtEA3 = this.bottomEnd.mo79toPxTmRCtEA(j, density);
        float fMo79toPxTmRCtEA4 = this.bottomStart.mo79toPxTmRCtEA(j, density);
        float fM213getMinDimensionimpl = Size.m213getMinDimensionimpl(j);
        float f = fMo79toPxTmRCtEA + fMo79toPxTmRCtEA4;
        if (f > fM213getMinDimensionimpl) {
            float f2 = fM213getMinDimensionimpl / f;
            fMo79toPxTmRCtEA *= f2;
            fMo79toPxTmRCtEA4 *= f2;
        }
        float f3 = fMo79toPxTmRCtEA2 + fMo79toPxTmRCtEA3;
        if (f3 > fM213getMinDimensionimpl) {
            float f4 = fM213getMinDimensionimpl / f3;
            fMo79toPxTmRCtEA2 *= f4;
            fMo79toPxTmRCtEA3 *= f4;
        }
        if (!(fMo79toPxTmRCtEA >= 0.0f && fMo79toPxTmRCtEA2 >= 0.0f && fMo79toPxTmRCtEA3 >= 0.0f && fMo79toPxTmRCtEA4 >= 0.0f)) {
            throw new IllegalArgumentException(("Corner size in Px can't be negative(topStart = " + fMo79toPxTmRCtEA + ", topEnd = " + fMo79toPxTmRCtEA2 + ", bottomEnd = " + fMo79toPxTmRCtEA3 + ", bottomStart = " + fMo79toPxTmRCtEA4 + ")!").toString());
        }
        if (((fMo79toPxTmRCtEA + fMo79toPxTmRCtEA2) + fMo79toPxTmRCtEA3) + fMo79toPxTmRCtEA4 == 0.0f) {
            return new Outline$Rectangle(Utf8.m627Recttz77jQw(Offset.Zero, j));
        }
        Rect rectM627Recttz77jQw = Utf8.m627Recttz77jQw(Offset.Zero, j);
        LayoutDirection layoutDirection2 = LayoutDirection.Ltr;
        float f5 = layoutDirection == layoutDirection2 ? fMo79toPxTmRCtEA : fMo79toPxTmRCtEA2;
        long jCornerRadius = _UtilKt.CornerRadius(f5, f5);
        if (layoutDirection == layoutDirection2) {
            fMo79toPxTmRCtEA = fMo79toPxTmRCtEA2;
        }
        long jCornerRadius2 = _UtilKt.CornerRadius(fMo79toPxTmRCtEA, fMo79toPxTmRCtEA);
        float f6 = layoutDirection == layoutDirection2 ? fMo79toPxTmRCtEA3 : fMo79toPxTmRCtEA4;
        long jCornerRadius3 = _UtilKt.CornerRadius(f6, f6);
        if (layoutDirection != layoutDirection2) {
            fMo79toPxTmRCtEA4 = fMo79toPxTmRCtEA3;
        }
        return new Outline$Rounded(new RoundRect(rectM627Recttz77jQw.left, rectM627Recttz77jQw.top, rectM627Recttz77jQw.right, rectM627Recttz77jQw.bottom, jCornerRadius, jCornerRadius2, jCornerRadius3, _UtilKt.CornerRadius(fMo79toPxTmRCtEA4, fMo79toPxTmRCtEA4)));
    }
}
