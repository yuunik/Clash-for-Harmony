package androidx.compose.ui.graphics;

import androidx.compose.foundation.ClipScrollableContainerKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public final class RectangleShapeKt$RectangleShape$1 implements Shape {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ RectangleShapeKt$RectangleShape$1(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.compose.ui.graphics.Shape
    /* JADX INFO: renamed from: createOutline-Pq9zytI */
    public final Matrix mo78createOutlinePq9zytI(long j, LayoutDirection layoutDirection, Density density) {
        switch (this.$r8$classId) {
            case 0:
                return new Outline$Rectangle(Utf8.m627Recttz77jQw(Offset.Zero, j));
            case 1:
                float fMo30roundToPx0680j_4 = density.mo30roundToPx0680j_4(ClipScrollableContainerKt.MaxSupportedElevation);
                return new Outline$Rectangle(new Rect(0.0f, -fMo30roundToPx0680j_4, Size.m214getWidthimpl(j), Size.m212getHeightimpl(j) + fMo30roundToPx0680j_4));
            default:
                float fMo30roundToPx0680j_42 = density.mo30roundToPx0680j_4(ClipScrollableContainerKt.MaxSupportedElevation);
                return new Outline$Rectangle(new Rect(-fMo30roundToPx0680j_42, 0.0f, Size.m214getWidthimpl(j) + fMo30roundToPx0680j_42, Size.m212getHeightimpl(j)));
        }
    }

    public final String toString() {
        switch (this.$r8$classId) {
            case 0:
                return "RectangleShape";
            default:
                return super.toString();
        }
    }
}
