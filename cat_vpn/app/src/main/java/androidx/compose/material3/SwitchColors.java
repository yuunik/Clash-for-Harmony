package androidx.compose.material3;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.Color;

/* JADX INFO: loaded from: classes.dex */
public final class SwitchColors {
    public final long checkedBorderColor;
    public final long checkedIconColor;
    public final long checkedThumbColor;
    public final long checkedTrackColor;
    public final long disabledCheckedBorderColor;
    public final long disabledCheckedIconColor;
    public final long disabledCheckedThumbColor;
    public final long disabledCheckedTrackColor;
    public final long disabledUncheckedBorderColor;
    public final long disabledUncheckedIconColor;
    public final long disabledUncheckedThumbColor;
    public final long disabledUncheckedTrackColor;
    public final long uncheckedBorderColor;
    public final long uncheckedIconColor;
    public final long uncheckedThumbColor;
    public final long uncheckedTrackColor;

    public SwitchColors(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16) {
        this.checkedThumbColor = j;
        this.checkedTrackColor = j2;
        this.checkedBorderColor = j3;
        this.checkedIconColor = j4;
        this.uncheckedThumbColor = j5;
        this.uncheckedTrackColor = j6;
        this.uncheckedBorderColor = j7;
        this.uncheckedIconColor = j8;
        this.disabledCheckedThumbColor = j9;
        this.disabledCheckedTrackColor = j10;
        this.disabledCheckedBorderColor = j11;
        this.disabledCheckedIconColor = j12;
        this.disabledUncheckedThumbColor = j13;
        this.disabledUncheckedTrackColor = j14;
        this.disabledUncheckedBorderColor = j15;
        this.disabledUncheckedIconColor = j16;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof SwitchColors)) {
            return false;
        }
        SwitchColors switchColors = (SwitchColors) obj;
        return Color.m252equalsimpl0(this.checkedThumbColor, switchColors.checkedThumbColor) && Color.m252equalsimpl0(this.checkedTrackColor, switchColors.checkedTrackColor) && Color.m252equalsimpl0(this.checkedBorderColor, switchColors.checkedBorderColor) && Color.m252equalsimpl0(this.checkedIconColor, switchColors.checkedIconColor) && Color.m252equalsimpl0(this.uncheckedThumbColor, switchColors.uncheckedThumbColor) && Color.m252equalsimpl0(this.uncheckedTrackColor, switchColors.uncheckedTrackColor) && Color.m252equalsimpl0(this.uncheckedBorderColor, switchColors.uncheckedBorderColor) && Color.m252equalsimpl0(this.uncheckedIconColor, switchColors.uncheckedIconColor) && Color.m252equalsimpl0(this.disabledCheckedThumbColor, switchColors.disabledCheckedThumbColor) && Color.m252equalsimpl0(this.disabledCheckedTrackColor, switchColors.disabledCheckedTrackColor) && Color.m252equalsimpl0(this.disabledCheckedBorderColor, switchColors.disabledCheckedBorderColor) && Color.m252equalsimpl0(this.disabledCheckedIconColor, switchColors.disabledCheckedIconColor) && Color.m252equalsimpl0(this.disabledUncheckedThumbColor, switchColors.disabledUncheckedThumbColor) && Color.m252equalsimpl0(this.disabledUncheckedTrackColor, switchColors.disabledUncheckedTrackColor) && Color.m252equalsimpl0(this.disabledUncheckedBorderColor, switchColors.disabledUncheckedBorderColor) && Color.m252equalsimpl0(this.disabledUncheckedIconColor, switchColors.disabledUncheckedIconColor);
    }

    public final int hashCode() {
        int i = Color.$r8$clinit;
        return Long.hashCode(this.disabledUncheckedIconColor) + _BOUNDARY$$ExternalSyntheticOutline0.m(this.disabledUncheckedBorderColor, _BOUNDARY$$ExternalSyntheticOutline0.m(this.disabledUncheckedTrackColor, _BOUNDARY$$ExternalSyntheticOutline0.m(this.disabledUncheckedThumbColor, _BOUNDARY$$ExternalSyntheticOutline0.m(this.disabledCheckedIconColor, _BOUNDARY$$ExternalSyntheticOutline0.m(this.disabledCheckedBorderColor, _BOUNDARY$$ExternalSyntheticOutline0.m(this.disabledCheckedTrackColor, _BOUNDARY$$ExternalSyntheticOutline0.m(this.disabledCheckedThumbColor, _BOUNDARY$$ExternalSyntheticOutline0.m(this.uncheckedIconColor, _BOUNDARY$$ExternalSyntheticOutline0.m(this.uncheckedBorderColor, _BOUNDARY$$ExternalSyntheticOutline0.m(this.uncheckedTrackColor, _BOUNDARY$$ExternalSyntheticOutline0.m(this.uncheckedThumbColor, _BOUNDARY$$ExternalSyntheticOutline0.m(this.checkedIconColor, _BOUNDARY$$ExternalSyntheticOutline0.m(this.checkedBorderColor, _BOUNDARY$$ExternalSyntheticOutline0.m(this.checkedTrackColor, Long.hashCode(this.checkedThumbColor) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }
}
