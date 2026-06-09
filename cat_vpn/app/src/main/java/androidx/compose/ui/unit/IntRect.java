package androidx.compose.ui.unit;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import kotlin.ResultKt;

/* JADX INFO: loaded from: classes.dex */
public final class IntRect {
    public static final IntRect Zero = new IntRect(0, 0, 0, 0);
    public final int bottom;
    public final int left;
    public final int right;
    public final int top;

    public IntRect(int i, int i2, int i3, int i4) {
        this.left = i;
        this.top = i2;
        this.right = i3;
        this.bottom = i4;
    }

    public static IntRect copy$default(IntRect intRect, int i, int i2, int i3) {
        int i4 = (i3 & 1) != 0 ? intRect.left : 0;
        if ((i3 & 2) != 0) {
            i = intRect.top;
        }
        int i5 = (i3 & 4) != 0 ? intRect.right : 0;
        if ((i3 & 8) != 0) {
            i2 = intRect.bottom;
        }
        intRect.getClass();
        return new IntRect(i4, i, i5, i2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IntRect)) {
            return false;
        }
        IntRect intRect = (IntRect) obj;
        return this.left == intRect.left && this.top == intRect.top && this.right == intRect.right && this.bottom == intRect.bottom;
    }

    /* JADX INFO: renamed from: getTopLeft-nOcc-ac, reason: not valid java name */
    public final long m466getTopLeftnOccac() {
        return ResultKt.IntOffset(this.left, this.top);
    }

    public final int hashCode() {
        return Integer.hashCode(this.bottom) + _BOUNDARY$$ExternalSyntheticOutline0.m(this.right, _BOUNDARY$$ExternalSyntheticOutline0.m(this.top, Integer.hashCode(this.left) * 31, 31), 31);
    }

    public final boolean overlaps(IntRect intRect) {
        return this.right > intRect.left && intRect.right > this.left && this.bottom > intRect.top && intRect.bottom > this.top;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("IntRect.fromLTRB(");
        sb.append(this.left);
        sb.append(", ");
        sb.append(this.top);
        sb.append(", ");
        sb.append(this.right);
        sb.append(", ");
        return _BOUNDARY$$ExternalSyntheticOutline0.m(sb, this.bottom, ')');
    }
}
