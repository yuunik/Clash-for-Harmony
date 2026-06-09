package androidx.compose.foundation;

import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Matrix;
import kotlin.UnsignedKt;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class OverscrollConfiguration {
    public final PaddingValuesImpl drawPadding;
    public final long glowColor;

    public OverscrollConfiguration() {
        long jColor = Matrix.Color(4284900966L);
        PaddingValuesImpl paddingValuesImplM663PaddingValuesYgX7TsA$default = Sui.m663PaddingValuesYgX7TsA$default(0.0f, 3);
        this.glowColor = jColor;
        this.drawPadding = paddingValuesImplM663PaddingValuesYgX7TsA$default;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!UnsignedKt.areEqual(OverscrollConfiguration.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        OverscrollConfiguration overscrollConfiguration = (OverscrollConfiguration) obj;
        return Color.m252equalsimpl0(this.glowColor, overscrollConfiguration.glowColor) && UnsignedKt.areEqual(this.drawPadding, overscrollConfiguration.drawPadding);
    }

    public final int hashCode() {
        int i = Color.$r8$clinit;
        return this.drawPadding.hashCode() + (Long.hashCode(this.glowColor) * 31);
    }

    public final String toString() {
        return "OverscrollConfiguration(glowColor=" + ((Object) Color.m258toStringimpl(this.glowColor)) + ", drawPadding=" + this.drawPadding + ')';
    }
}
