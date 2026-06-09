package androidx.compose.ui.geometry;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import kotlin.UnsignedKt;

/* JADX INFO: loaded from: classes.dex */
public final class RoundRect {
    public final float bottom;
    public final long bottomLeftCornerRadius;
    public final long bottomRightCornerRadius;
    public final float left;
    public final float right;
    public final float top;
    public final long topLeftCornerRadius;
    public final long topRightCornerRadius;

    static {
        int i = CornerRadius.$r8$clinit;
        UnsignedKt.m563RoundRectgG7oq9Y(0.0f, 0.0f, 0.0f, 0.0f, CornerRadius.Zero);
    }

    public RoundRect(float f, float f2, float f3, float f4, long j, long j2, long j3, long j4) {
        this.left = f;
        this.top = f2;
        this.right = f3;
        this.bottom = f4;
        this.topLeftCornerRadius = j;
        this.topRightCornerRadius = j2;
        this.bottomRightCornerRadius = j3;
        this.bottomLeftCornerRadius = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RoundRect)) {
            return false;
        }
        RoundRect roundRect = (RoundRect) obj;
        return Float.compare(this.left, roundRect.left) == 0 && Float.compare(this.top, roundRect.top) == 0 && Float.compare(this.right, roundRect.right) == 0 && Float.compare(this.bottom, roundRect.bottom) == 0 && CornerRadius.m197equalsimpl0(this.topLeftCornerRadius, roundRect.topLeftCornerRadius) && CornerRadius.m197equalsimpl0(this.topRightCornerRadius, roundRect.topRightCornerRadius) && CornerRadius.m197equalsimpl0(this.bottomRightCornerRadius, roundRect.bottomRightCornerRadius) && CornerRadius.m197equalsimpl0(this.bottomLeftCornerRadius, roundRect.bottomLeftCornerRadius);
    }

    public final int hashCode() {
        int iM = _BOUNDARY$$ExternalSyntheticOutline0.m(this.bottom, _BOUNDARY$$ExternalSyntheticOutline0.m(this.right, _BOUNDARY$$ExternalSyntheticOutline0.m(this.top, Float.hashCode(this.left) * 31, 31), 31), 31);
        int i = CornerRadius.$r8$clinit;
        return Long.hashCode(this.bottomLeftCornerRadius) + _BOUNDARY$$ExternalSyntheticOutline0.m(this.bottomRightCornerRadius, _BOUNDARY$$ExternalSyntheticOutline0.m(this.topRightCornerRadius, _BOUNDARY$$ExternalSyntheticOutline0.m(this.topLeftCornerRadius, iM, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb;
        float fM199getYimpl;
        String str = UnsignedKt.toStringAsFixed(this.left) + ", " + UnsignedKt.toStringAsFixed(this.top) + ", " + UnsignedKt.toStringAsFixed(this.right) + ", " + UnsignedKt.toStringAsFixed(this.bottom);
        long j = this.topLeftCornerRadius;
        long j2 = this.topRightCornerRadius;
        boolean zM197equalsimpl0 = CornerRadius.m197equalsimpl0(j, j2);
        long j3 = this.bottomRightCornerRadius;
        long j4 = this.bottomLeftCornerRadius;
        if (zM197equalsimpl0 && CornerRadius.m197equalsimpl0(j2, j3) && CornerRadius.m197equalsimpl0(j3, j4)) {
            if (CornerRadius.m198getXimpl(j) == CornerRadius.m199getYimpl(j)) {
                sb = new StringBuilder("RoundRect(rect=");
                sb.append(str);
                sb.append(", radius=");
                fM199getYimpl = CornerRadius.m198getXimpl(j);
            } else {
                sb = new StringBuilder("RoundRect(rect=");
                sb.append(str);
                sb.append(", x=");
                sb.append(UnsignedKt.toStringAsFixed(CornerRadius.m198getXimpl(j)));
                sb.append(", y=");
                fM199getYimpl = CornerRadius.m199getYimpl(j);
            }
            sb.append(UnsignedKt.toStringAsFixed(fM199getYimpl));
        } else {
            StringBuilder sb2 = new StringBuilder("RoundRect(rect=");
            sb2.append(str);
            sb2.append(", topLeft=");
            sb2.append((Object) CornerRadius.m200toStringimpl(j));
            sb2.append(", topRight=");
            sb2.append((Object) CornerRadius.m200toStringimpl(j2));
            sb2.append(", bottomRight=");
            sb2.append((Object) CornerRadius.m200toStringimpl(j3));
            sb2.append(", bottomLeft=");
            sb2.append((Object) CornerRadius.m200toStringimpl(j4));
            sb = sb2;
        }
        sb.append(')');
        return sb.toString();
    }
}
