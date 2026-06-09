package androidx.compose.material3;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.Color;

/* JADX INFO: loaded from: classes.dex */
public final class SelectableChipColors {
    public final long containerColor;
    public final long disabledContainerColor;
    public final long disabledLabelColor;
    public final long disabledLeadingIconColor;
    public final long disabledSelectedContainerColor;
    public final long disabledTrailingIconColor;
    public final long labelColor;
    public final long leadingIconColor;
    public final long selectedContainerColor;
    public final long selectedLabelColor;
    public final long selectedLeadingIconColor;
    public final long selectedTrailingIconColor;
    public final long trailingIconColor;

    public SelectableChipColors(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13) {
        this.containerColor = j;
        this.labelColor = j2;
        this.leadingIconColor = j3;
        this.trailingIconColor = j4;
        this.disabledContainerColor = j5;
        this.disabledLabelColor = j6;
        this.disabledLeadingIconColor = j7;
        this.disabledTrailingIconColor = j8;
        this.selectedContainerColor = j9;
        this.disabledSelectedContainerColor = j10;
        this.selectedLabelColor = j11;
        this.selectedLeadingIconColor = j12;
        this.selectedTrailingIconColor = j13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof SelectableChipColors)) {
            return false;
        }
        SelectableChipColors selectableChipColors = (SelectableChipColors) obj;
        return Color.m252equalsimpl0(this.containerColor, selectableChipColors.containerColor) && Color.m252equalsimpl0(this.labelColor, selectableChipColors.labelColor) && Color.m252equalsimpl0(this.leadingIconColor, selectableChipColors.leadingIconColor) && Color.m252equalsimpl0(this.trailingIconColor, selectableChipColors.trailingIconColor) && Color.m252equalsimpl0(this.disabledContainerColor, selectableChipColors.disabledContainerColor) && Color.m252equalsimpl0(this.disabledLabelColor, selectableChipColors.disabledLabelColor) && Color.m252equalsimpl0(this.disabledLeadingIconColor, selectableChipColors.disabledLeadingIconColor) && Color.m252equalsimpl0(this.disabledTrailingIconColor, selectableChipColors.disabledTrailingIconColor) && Color.m252equalsimpl0(this.selectedContainerColor, selectableChipColors.selectedContainerColor) && Color.m252equalsimpl0(this.disabledSelectedContainerColor, selectableChipColors.disabledSelectedContainerColor) && Color.m252equalsimpl0(this.selectedLabelColor, selectableChipColors.selectedLabelColor) && Color.m252equalsimpl0(this.selectedLeadingIconColor, selectableChipColors.selectedLeadingIconColor) && Color.m252equalsimpl0(this.selectedTrailingIconColor, selectableChipColors.selectedTrailingIconColor);
    }

    public final int hashCode() {
        int i = Color.$r8$clinit;
        return Long.hashCode(this.selectedTrailingIconColor) + _BOUNDARY$$ExternalSyntheticOutline0.m(this.selectedLeadingIconColor, _BOUNDARY$$ExternalSyntheticOutline0.m(this.selectedLabelColor, _BOUNDARY$$ExternalSyntheticOutline0.m(this.disabledSelectedContainerColor, _BOUNDARY$$ExternalSyntheticOutline0.m(this.selectedContainerColor, _BOUNDARY$$ExternalSyntheticOutline0.m(this.disabledTrailingIconColor, _BOUNDARY$$ExternalSyntheticOutline0.m(this.disabledLeadingIconColor, _BOUNDARY$$ExternalSyntheticOutline0.m(this.disabledLabelColor, _BOUNDARY$$ExternalSyntheticOutline0.m(this.disabledContainerColor, _BOUNDARY$$ExternalSyntheticOutline0.m(this.trailingIconColor, _BOUNDARY$$ExternalSyntheticOutline0.m(this.leadingIconColor, _BOUNDARY$$ExternalSyntheticOutline0.m(this.labelColor, Long.hashCode(this.containerColor) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }
}
