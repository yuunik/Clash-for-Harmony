package androidx.compose.material3;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.unit.Dp;

/* JADX INFO: loaded from: classes.dex */
public final class SelectableChipBorder {
    public final long borderColor;
    public final float borderWidth;
    public final long disabledBorderColor;
    public final long disabledSelectedBorderColor;
    public final long selectedBorderColor;
    public final float selectedBorderWidth;

    public SelectableChipBorder(long j, long j2, long j3, long j4, float f, float f2) {
        this.borderColor = j;
        this.selectedBorderColor = j2;
        this.disabledBorderColor = j3;
        this.disabledSelectedBorderColor = j4;
        this.borderWidth = f;
        this.selectedBorderWidth = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof SelectableChipBorder)) {
            return false;
        }
        SelectableChipBorder selectableChipBorder = (SelectableChipBorder) obj;
        return Color.m252equalsimpl0(this.borderColor, selectableChipBorder.borderColor) && Color.m252equalsimpl0(this.selectedBorderColor, selectableChipBorder.selectedBorderColor) && Color.m252equalsimpl0(this.disabledBorderColor, selectableChipBorder.disabledBorderColor) && Color.m252equalsimpl0(this.disabledSelectedBorderColor, selectableChipBorder.disabledSelectedBorderColor) && Dp.m455equalsimpl0(this.borderWidth, selectableChipBorder.borderWidth) && Dp.m455equalsimpl0(this.selectedBorderWidth, selectableChipBorder.selectedBorderWidth);
    }

    public final int hashCode() {
        int i = Color.$r8$clinit;
        return Float.hashCode(this.selectedBorderWidth) + _BOUNDARY$$ExternalSyntheticOutline0.m(this.borderWidth, _BOUNDARY$$ExternalSyntheticOutline0.m(this.disabledSelectedBorderColor, _BOUNDARY$$ExternalSyntheticOutline0.m(this.disabledBorderColor, _BOUNDARY$$ExternalSyntheticOutline0.m(this.selectedBorderColor, Long.hashCode(this.borderColor) * 31, 31), 31), 31), 31);
    }
}
