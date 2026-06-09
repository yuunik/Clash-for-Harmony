package androidx.compose.foundation;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpSize;

/* JADX INFO: loaded from: classes.dex */
public final class MagnifierStyle {
    public static final MagnifierStyle Default;
    public static final MagnifierStyle TextDefault;
    public final long size;
    public final boolean useTextDefault;

    static {
        long j = DpSize.Unspecified;
        Default = new MagnifierStyle(false, j, Float.NaN, Float.NaN, true, false);
        TextDefault = new MagnifierStyle(true, j, Float.NaN, Float.NaN, true, false);
    }

    public MagnifierStyle(boolean z, long j, float f, float f2, boolean z2, boolean z3) {
        this.useTextDefault = z;
        this.size = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MagnifierStyle)) {
            return false;
        }
        MagnifierStyle magnifierStyle = (MagnifierStyle) obj;
        if (this.useTextDefault != magnifierStyle.useTextDefault) {
            return false;
        }
        return ((this.size > magnifierStyle.size ? 1 : (this.size == magnifierStyle.size ? 0 : -1)) == 0) && Dp.m455equalsimpl0(Float.NaN, Float.NaN) && Dp.m455equalsimpl0(Float.NaN, Float.NaN);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.useTextDefault) * 31;
        int i = DpSize.$r8$clinit;
        return Boolean.hashCode(false) + ((Boolean.hashCode(true) + _BOUNDARY$$ExternalSyntheticOutline0.m(Float.NaN, _BOUNDARY$$ExternalSyntheticOutline0.m(Float.NaN, _BOUNDARY$$ExternalSyntheticOutline0.m(this.size, iHashCode, 31), 31), 31)) * 31);
    }

    public final String toString() {
        if (this.useTextDefault) {
            return "MagnifierStyle.TextDefault";
        }
        return "MagnifierStyle(size=" + ((Object) DpSize.m461toStringimpl(this.size)) + ", cornerRadius=" + ((Object) Dp.m456toStringimpl(Float.NaN)) + ", elevation=" + ((Object) Dp.m456toStringimpl(Float.NaN)) + ", clippingEnabled=true, fishEyeEnabled=false)";
    }
}
