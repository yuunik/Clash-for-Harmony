package androidx.compose.material3;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.Color;

/* JADX INFO: loaded from: classes.dex */
public final class CheckboxColors {
    public final long checkedBorderColor;
    public final long checkedBoxColor;
    public final long checkedCheckmarkColor;
    public final long disabledBorderColor;
    public final long disabledCheckedBoxColor;
    public final long disabledIndeterminateBorderColor;
    public final long disabledIndeterminateBoxColor;
    public final long disabledUncheckedBoxColor;
    public final long uncheckedBorderColor;
    public final long uncheckedBoxColor;
    public final long uncheckedCheckmarkColor;

    public CheckboxColors(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11) {
        this.checkedCheckmarkColor = j;
        this.uncheckedCheckmarkColor = j2;
        this.checkedBoxColor = j3;
        this.uncheckedBoxColor = j4;
        this.disabledCheckedBoxColor = j5;
        this.disabledUncheckedBoxColor = j6;
        this.disabledIndeterminateBoxColor = j7;
        this.checkedBorderColor = j8;
        this.uncheckedBorderColor = j9;
        this.disabledBorderColor = j10;
        this.disabledIndeterminateBorderColor = j11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof CheckboxColors)) {
            return false;
        }
        CheckboxColors checkboxColors = (CheckboxColors) obj;
        return Color.m252equalsimpl0(this.checkedCheckmarkColor, checkboxColors.checkedCheckmarkColor) && Color.m252equalsimpl0(this.uncheckedCheckmarkColor, checkboxColors.uncheckedCheckmarkColor) && Color.m252equalsimpl0(this.checkedBoxColor, checkboxColors.checkedBoxColor) && Color.m252equalsimpl0(this.uncheckedBoxColor, checkboxColors.uncheckedBoxColor) && Color.m252equalsimpl0(this.disabledCheckedBoxColor, checkboxColors.disabledCheckedBoxColor) && Color.m252equalsimpl0(this.disabledUncheckedBoxColor, checkboxColors.disabledUncheckedBoxColor) && Color.m252equalsimpl0(this.disabledIndeterminateBoxColor, checkboxColors.disabledIndeterminateBoxColor) && Color.m252equalsimpl0(this.checkedBorderColor, checkboxColors.checkedBorderColor) && Color.m252equalsimpl0(this.uncheckedBorderColor, checkboxColors.uncheckedBorderColor) && Color.m252equalsimpl0(this.disabledBorderColor, checkboxColors.disabledBorderColor) && Color.m252equalsimpl0(this.disabledIndeterminateBorderColor, checkboxColors.disabledIndeterminateBorderColor);
    }

    public final int hashCode() {
        int i = Color.$r8$clinit;
        return Long.hashCode(this.disabledIndeterminateBorderColor) + _BOUNDARY$$ExternalSyntheticOutline0.m(this.disabledBorderColor, _BOUNDARY$$ExternalSyntheticOutline0.m(this.uncheckedBorderColor, _BOUNDARY$$ExternalSyntheticOutline0.m(this.checkedBorderColor, _BOUNDARY$$ExternalSyntheticOutline0.m(this.disabledIndeterminateBoxColor, _BOUNDARY$$ExternalSyntheticOutline0.m(this.disabledUncheckedBoxColor, _BOUNDARY$$ExternalSyntheticOutline0.m(this.disabledCheckedBoxColor, _BOUNDARY$$ExternalSyntheticOutline0.m(this.uncheckedBoxColor, _BOUNDARY$$ExternalSyntheticOutline0.m(this.checkedBoxColor, _BOUNDARY$$ExternalSyntheticOutline0.m(this.uncheckedCheckmarkColor, Long.hashCode(this.checkedCheckmarkColor) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }
}
