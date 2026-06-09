package androidx.compose.material3;

import android.graphics.PathMeasure;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.AndroidPathMeasure;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.graphics.Path;

/* JADX INFO: loaded from: classes.dex */
public final class CheckDrawingCache {
    public final Path checkPath;
    public final AndroidPathMeasure pathMeasure;
    public final Path pathToDraw;

    public CheckDrawingCache() {
        AndroidPath androidPathPath = Matrix.Path();
        AndroidPathMeasure androidPathMeasure = new AndroidPathMeasure(new PathMeasure());
        AndroidPath androidPathPath2 = Matrix.Path();
        this.checkPath = androidPathPath;
        this.pathMeasure = androidPathMeasure;
        this.pathToDraw = androidPathPath2;
    }
}
