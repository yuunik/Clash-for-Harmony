package androidx.compose.material3;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.Color;

/* JADX INFO: loaded from: classes.dex */
public final class NavigationRailItemColors {
    public final long selectedIconColor;
    public final long selectedIndicatorColor;
    public final long selectedTextColor;
    public final long unselectedIconColor;
    public final long unselectedTextColor;

    public NavigationRailItemColors(long j, long j2, long j3, long j4, long j5) {
        this.selectedIconColor = j;
        this.selectedTextColor = j2;
        this.selectedIndicatorColor = j3;
        this.unselectedIconColor = j4;
        this.unselectedTextColor = j5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof NavigationRailItemColors)) {
            return false;
        }
        NavigationRailItemColors navigationRailItemColors = (NavigationRailItemColors) obj;
        return Color.m252equalsimpl0(this.selectedIconColor, navigationRailItemColors.selectedIconColor) && Color.m252equalsimpl0(this.unselectedIconColor, navigationRailItemColors.unselectedIconColor) && Color.m252equalsimpl0(this.selectedTextColor, navigationRailItemColors.selectedTextColor) && Color.m252equalsimpl0(this.unselectedTextColor, navigationRailItemColors.unselectedTextColor) && Color.m252equalsimpl0(this.selectedIndicatorColor, navigationRailItemColors.selectedIndicatorColor);
    }

    public final int hashCode() {
        int i = Color.$r8$clinit;
        return Long.hashCode(this.selectedIndicatorColor) + _BOUNDARY$$ExternalSyntheticOutline0.m(this.unselectedTextColor, _BOUNDARY$$ExternalSyntheticOutline0.m(this.selectedTextColor, _BOUNDARY$$ExternalSyntheticOutline0.m(this.unselectedIconColor, Long.hashCode(this.selectedIconColor) * 31, 31), 31), 31);
    }
}
