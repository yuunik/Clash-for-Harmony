package androidx.compose.foundation.layout;

import androidx.compose.ui.ActualKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.UnsignedKt;

/* JADX INFO: loaded from: classes.dex */
public final class LimitInsets implements WindowInsets {
    public final WindowInsets insets;
    public final int sides;

    public LimitInsets(AndroidWindowInsets androidWindowInsets, int i) {
        this.insets = androidWindowInsets;
        this.sides = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LimitInsets)) {
            return false;
        }
        LimitInsets limitInsets = (LimitInsets) obj;
        if (UnsignedKt.areEqual(this.insets, limitInsets.insets)) {
            int i = limitInsets.sides;
            int i2 = ActualKt.Start;
            if (this.sides == i) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.compose.foundation.layout.WindowInsets
    public final int getBottom(Density density) {
        if ((this.sides & 32) != 0) {
            return this.insets.getBottom(density);
        }
        return 0;
    }

    @Override // androidx.compose.foundation.layout.WindowInsets
    public final int getLeft(Density density, LayoutDirection layoutDirection) {
        if (((layoutDirection == LayoutDirection.Ltr ? 8 : 2) & this.sides) != 0) {
            return this.insets.getLeft(density, layoutDirection);
        }
        return 0;
    }

    @Override // androidx.compose.foundation.layout.WindowInsets
    public final int getRight(Density density, LayoutDirection layoutDirection) {
        if (((layoutDirection == LayoutDirection.Ltr ? 4 : 1) & this.sides) != 0) {
            return this.insets.getRight(density, layoutDirection);
        }
        return 0;
    }

    @Override // androidx.compose.foundation.layout.WindowInsets
    public final int getTop(Density density) {
        if ((this.sides & 16) != 0) {
            return this.insets.getTop(density);
        }
        return 0;
    }

    public final int hashCode() {
        int iHashCode = this.insets.hashCode() * 31;
        int i = ActualKt.Start;
        return Integer.hashCode(this.sides) + iHashCode;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("(");
        sb.append(this.insets);
        sb.append(" only ");
        int i = ActualKt.Start;
        StringBuilder sb2 = new StringBuilder("WindowInsetsSides(");
        StringBuilder sb3 = new StringBuilder();
        int i2 = ActualKt.Start;
        int i3 = this.sides;
        if ((i3 & i2) == i2) {
            ActualKt.valueToString_impl$lambda$0$appendPlus(sb3, "Start");
        }
        int i4 = ActualKt.Left;
        if ((i3 & i4) == i4) {
            ActualKt.valueToString_impl$lambda$0$appendPlus(sb3, "Left");
        }
        if ((i3 & 16) == 16) {
            ActualKt.valueToString_impl$lambda$0$appendPlus(sb3, "Top");
        }
        int i5 = ActualKt.End;
        if ((i3 & i5) == i5) {
            ActualKt.valueToString_impl$lambda$0$appendPlus(sb3, "End");
        }
        int i6 = ActualKt.Right;
        if ((i3 & i6) == i6) {
            ActualKt.valueToString_impl$lambda$0$appendPlus(sb3, "Right");
        }
        if ((i3 & 32) == 32) {
            ActualKt.valueToString_impl$lambda$0$appendPlus(sb3, "Bottom");
        }
        sb2.append(sb3.toString());
        sb2.append(')');
        sb.append((Object) sb2.toString());
        sb.append(')');
        return sb.toString();
    }
}
