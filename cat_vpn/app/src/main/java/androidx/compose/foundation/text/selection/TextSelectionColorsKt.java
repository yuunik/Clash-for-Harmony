package androidx.compose.foundation.text.selection;

import androidx.compose.material3.ShapesKt$LocalShapes$1;
import androidx.compose.runtime.DynamicProvidableCompositionLocal;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Matrix;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public abstract class TextSelectionColorsKt {
    public static final TextSelectionColors DefaultTextSelectionColors;
    public static final DynamicProvidableCompositionLocal LocalTextSelectionColors = _UtilKt.compositionLocalOf$default(ShapesKt$LocalShapes$1.INSTANCE$10);

    static {
        long jColor = Matrix.Color(4282550004L);
        DefaultTextSelectionColors = new TextSelectionColors(jColor, Matrix.Color(Color.m257getRedimpl(jColor), Color.m256getGreenimpl(jColor), Color.m254getBlueimpl(jColor), 0.4f, Color.m255getColorSpaceimpl(jColor)));
    }
}
