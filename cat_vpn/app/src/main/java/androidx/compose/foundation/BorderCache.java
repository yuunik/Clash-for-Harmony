package androidx.compose.foundation;

import androidx.compose.ui.graphics.AndroidImageBitmap;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import kotlin.UnsignedKt;

/* JADX INFO: loaded from: classes.dex */
public final class BorderCache {
    public AndroidImageBitmap imageBitmap = null;
    public Canvas canvas = null;
    public CanvasDrawScope canvasDrawScope = null;
    public Path borderPath = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BorderCache)) {
            return false;
        }
        BorderCache borderCache = (BorderCache) obj;
        return UnsignedKt.areEqual(this.imageBitmap, borderCache.imageBitmap) && UnsignedKt.areEqual(this.canvas, borderCache.canvas) && UnsignedKt.areEqual(this.canvasDrawScope, borderCache.canvasDrawScope) && UnsignedKt.areEqual(this.borderPath, borderCache.borderPath);
    }

    public final int hashCode() {
        AndroidImageBitmap androidImageBitmap = this.imageBitmap;
        int iHashCode = (androidImageBitmap == null ? 0 : androidImageBitmap.hashCode()) * 31;
        Canvas canvas = this.canvas;
        int iHashCode2 = (iHashCode + (canvas == null ? 0 : canvas.hashCode())) * 31;
        CanvasDrawScope canvasDrawScope = this.canvasDrawScope;
        int iHashCode3 = (iHashCode2 + (canvasDrawScope == null ? 0 : canvasDrawScope.hashCode())) * 31;
        Path path = this.borderPath;
        return iHashCode3 + (path != null ? path.hashCode() : 0);
    }

    public final String toString() {
        return "BorderCache(imageBitmap=" + this.imageBitmap + ", canvas=" + this.canvas + ", canvasDrawScope=" + this.canvasDrawScope + ", borderPath=" + this.borderPath + ')';
    }
}
