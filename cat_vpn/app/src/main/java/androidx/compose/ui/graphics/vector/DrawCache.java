package androidx.compose.ui.graphics.vector;

import androidx.compose.ui.graphics.AndroidCanvas;
import androidx.compose.ui.graphics.AndroidImageBitmap;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.unit.IntSize;

/* JADX INFO: loaded from: classes.dex */
public final class DrawCache {
    public final CanvasDrawScope cacheScope;
    public AndroidCanvas cachedCanvas;
    public AndroidImageBitmap mCachedImage;
    public long size;

    public DrawCache() {
        int i = IntSize.$r8$clinit;
        this.size = 0L;
        this.cacheScope = new CanvasDrawScope();
    }
}
