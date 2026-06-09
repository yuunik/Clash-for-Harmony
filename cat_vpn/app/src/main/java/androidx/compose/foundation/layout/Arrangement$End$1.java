package androidx.compose.foundation.layout;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: loaded from: classes.dex */
public final class Arrangement$End$1 implements Arrangement.Horizontal {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ Arrangement$End$1(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.compose.foundation.layout.Arrangement.Horizontal
    public final void arrange(int i, Density density, LayoutDirection layoutDirection, int[] iArr, int[] iArr2) {
        LayoutDirection layoutDirection2 = LayoutDirection.Ltr;
        switch (this.$r8$classId) {
            case 0:
                if (layoutDirection != layoutDirection2) {
                    Arrangement$End$1 arrangement$End$1 = Arrangement.Start;
                    Arrangement.placeLeftOrTop$foundation_layout_release(iArr, iArr2, true);
                } else {
                    Arrangement$End$1 arrangement$End$12 = Arrangement.Start;
                    Arrangement.placeRightOrBottom$foundation_layout_release(i, iArr, iArr2, false);
                }
                break;
            default:
                if (layoutDirection != layoutDirection2) {
                    Arrangement$End$1 arrangement$End$13 = Arrangement.Start;
                    Arrangement.placeRightOrBottom$foundation_layout_release(i, iArr, iArr2, true);
                } else {
                    Arrangement$End$1 arrangement$End$14 = Arrangement.Start;
                    Arrangement.placeLeftOrTop$foundation_layout_release(iArr, iArr2, false);
                }
                break;
        }
    }

    public final String toString() {
        switch (this.$r8$classId) {
            case 0:
                return "Arrangement#End";
            default:
                return "Arrangement#Start";
        }
    }
}
