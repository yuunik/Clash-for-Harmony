package androidx.compose.foundation.layout;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: loaded from: classes.dex */
public final class Arrangement$Center$1 implements Arrangement.Horizontal, Arrangement.Vertical {
    public final /* synthetic */ int $r8$classId;
    public final float spacing;

    public Arrangement$Center$1(int i) {
        this.$r8$classId = i;
        if (i == 1) {
            int i2 = Dp.$r8$clinit;
            this.spacing = 0;
        } else if (i == 2) {
            int i3 = Dp.$r8$clinit;
            this.spacing = 0;
        } else if (i != 3) {
            int i4 = Dp.$r8$clinit;
            this.spacing = 0;
        } else {
            int i5 = Dp.$r8$clinit;
            this.spacing = 0;
        }
    }

    @Override // androidx.compose.foundation.layout.Arrangement.Horizontal
    public final void arrange(int i, Density density, LayoutDirection layoutDirection, int[] iArr, int[] iArr2) {
        LayoutDirection layoutDirection2 = LayoutDirection.Ltr;
        switch (this.$r8$classId) {
            case 0:
                Arrangement$End$1 arrangement$End$1 = Arrangement.Start;
                Arrangement.placeCenter$foundation_layout_release(i, iArr, iArr2, layoutDirection != layoutDirection2);
                break;
            case 1:
                Arrangement$End$1 arrangement$End$12 = Arrangement.Start;
                Arrangement.placeSpaceAround$foundation_layout_release(i, iArr, iArr2, layoutDirection != layoutDirection2);
                break;
            case 2:
                Arrangement$End$1 arrangement$End$13 = Arrangement.Start;
                Arrangement.placeSpaceBetween$foundation_layout_release(i, iArr, iArr2, layoutDirection != layoutDirection2);
                break;
            default:
                Arrangement$End$1 arrangement$End$14 = Arrangement.Start;
                Arrangement.placeSpaceEvenly$foundation_layout_release(i, iArr, iArr2, layoutDirection != layoutDirection2);
                break;
        }
    }

    @Override // androidx.compose.foundation.layout.Arrangement.Horizontal, androidx.compose.foundation.layout.Arrangement.Vertical
    /* JADX INFO: renamed from: getSpacing-D9Ej5fM, reason: not valid java name */
    public final float mo46getSpacingD9Ej5fM() {
        return this.spacing;
    }

    public final String toString() {
        switch (this.$r8$classId) {
            case 0:
                return "Arrangement#Center";
            case 1:
                return "Arrangement#SpaceAround";
            case 2:
                return "Arrangement#SpaceBetween";
            default:
                return "Arrangement#SpaceEvenly";
        }
    }

    @Override // androidx.compose.foundation.layout.Arrangement.Vertical
    public final void arrange(Density density, int i, int[] iArr, int[] iArr2) {
        switch (this.$r8$classId) {
            case 0:
                Arrangement$End$1 arrangement$End$1 = Arrangement.Start;
                Arrangement.placeCenter$foundation_layout_release(i, iArr, iArr2, false);
                break;
            case 1:
                Arrangement$End$1 arrangement$End$12 = Arrangement.Start;
                Arrangement.placeSpaceAround$foundation_layout_release(i, iArr, iArr2, false);
                break;
            case 2:
                Arrangement$End$1 arrangement$End$13 = Arrangement.Start;
                Arrangement.placeSpaceBetween$foundation_layout_release(i, iArr, iArr2, false);
                break;
            default:
                Arrangement$End$1 arrangement$End$14 = Arrangement.Start;
                Arrangement.placeSpaceEvenly$foundation_layout_release(i, iArr, iArr2, false);
                break;
        }
    }
}
