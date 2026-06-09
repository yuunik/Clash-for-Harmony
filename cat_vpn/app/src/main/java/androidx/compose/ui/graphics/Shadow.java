package androidx.compose.ui.graphics;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import androidx.compose.ui.geometry.Offset;

/* JADX INFO: loaded from: classes.dex */
public final class Shadow {
    public static final Shadow None = new Shadow();
    public final float blurRadius;
    public final long color;
    public final long offset;

    public Shadow() {
        this(Matrix.Color(4278190080L), Offset.Zero, 0.0f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Shadow)) {
            return false;
        }
        Shadow shadow = (Shadow) obj;
        if (Color.m252equalsimpl0(this.color, shadow.color) && Offset.m201equalsimpl0(this.offset, shadow.offset)) {
            return (this.blurRadius > shadow.blurRadius ? 1 : (this.blurRadius == shadow.blurRadius ? 0 : -1)) == 0;
        }
        return false;
    }

    public final int hashCode() {
        int i = Color.$r8$clinit;
        int iHashCode = Long.hashCode(this.color) * 31;
        int i2 = Offset.$r8$clinit;
        return Float.hashCode(this.blurRadius) + _BOUNDARY$$ExternalSyntheticOutline0.m(this.offset, iHashCode, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Shadow(color=");
        sb.append((Object) Color.m258toStringimpl(this.color));
        sb.append(", offset=");
        sb.append((Object) Offset.m208toStringimpl(this.offset));
        sb.append(", blurRadius=");
        return _BOUNDARY$$ExternalSyntheticOutline0.m(sb, this.blurRadius, ')');
    }

    public Shadow(long j, long j2, float f) {
        this.color = j;
        this.offset = j2;
        this.blurRadius = f;
    }
}
