package androidx.compose.ui.graphics.drawscope;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.StrokeJoin;
import kotlin.UnsignedKt;

/* JADX INFO: loaded from: classes.dex */
public final class Stroke extends DrawStyle {
    public final int cap;
    public final int join;
    public final float miter;
    public final float width;

    public Stroke(float f, float f2, int i, int i2, int i3) {
        f = (i3 & 1) != 0 ? 0.0f : f;
        f2 = (i3 & 2) != 0 ? 4.0f : f2;
        i = (i3 & 4) != 0 ? 0 : i;
        i2 = (i3 & 8) != 0 ? 0 : i2;
        this.width = f;
        this.miter = f2;
        this.cap = i;
        this.join = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Stroke)) {
            return false;
        }
        Stroke stroke = (Stroke) obj;
        if (!(this.width == stroke.width)) {
            return false;
        }
        if (!(this.miter == stroke.miter)) {
            return false;
        }
        if (!(this.cap == stroke.cap)) {
            return false;
        }
        if (!(this.join == stroke.join)) {
            return false;
        }
        stroke.getClass();
        return UnsignedKt.areEqual(null, null);
    }

    public final int hashCode() {
        return ((Integer.hashCode(this.join) + _BOUNDARY$$ExternalSyntheticOutline0.m(this.cap, _BOUNDARY$$ExternalSyntheticOutline0.m(this.miter, Float.hashCode(this.width) * 31, 31), 31)) * 31) + 0;
    }

    public final String toString() {
        return "Stroke(width=" + this.width + ", miter=" + this.miter + ", cap=" + ((Object) StrokeCap.m279toStringimpl(this.cap)) + ", join=" + ((Object) StrokeJoin.m280toStringimpl(this.join)) + ", pathEffect=null)";
    }
}
