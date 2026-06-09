package androidx.compose.ui.draw;

import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.GraphicsLayerScopeKt;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.TransformOrigin;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public abstract class ClipKt {
    public static final Modifier alpha(Modifier modifier, float f) {
        return !((f > 1.0f ? 1 : (f == 1.0f ? 0 : -1)) == 0) ? Matrix.m265graphicsLayerAp8cVGQ(modifier, (126971 & 1) != 0 ? 1.0f : 0.0f, (126971 & 2) != 0 ? 1.0f : 0.0f, (126971 & 4) != 0 ? 1.0f : f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, (126971 & 512) != 0 ? 8.0f : 0.0f, (126971 & 1024) != 0 ? TransformOrigin.Center : 0L, (126971 & 2048) != 0 ? Matrix.RectangleShape : null, (126971 & 4096) != 0 ? false : true, (126971 & 16384) != 0 ? GraphicsLayerScopeKt.DefaultShadowColor : 0L, (126971 & 32768) != 0 ? GraphicsLayerScopeKt.DefaultShadowColor : 0L, 0) : modifier;
    }

    public static final Modifier clip(Modifier modifier, Shape shape) {
        return Matrix.m265graphicsLayerAp8cVGQ(modifier, (126971 & 1) != 0 ? 1.0f : 0.0f, (126971 & 2) != 0 ? 1.0f : 0.0f, (126971 & 4) != 0 ? 1.0f : 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, (126971 & 512) != 0 ? 8.0f : 0.0f, (126971 & 1024) != 0 ? TransformOrigin.Center : 0L, (126971 & 2048) != 0 ? Matrix.RectangleShape : shape, (126971 & 4096) != 0 ? false : true, (126971 & 16384) != 0 ? GraphicsLayerScopeKt.DefaultShadowColor : 0L, (126971 & 32768) != 0 ? GraphicsLayerScopeKt.DefaultShadowColor : 0L, 0);
    }

    public static final Modifier clipToBounds(Modifier modifier) {
        return Matrix.m265graphicsLayerAp8cVGQ(modifier, (126971 & 1) != 0 ? 1.0f : 0.0f, (126971 & 2) != 0 ? 1.0f : 0.0f, (126971 & 4) != 0 ? 1.0f : 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, (126971 & 512) != 0 ? 8.0f : 0.0f, (126971 & 1024) != 0 ? TransformOrigin.Center : 0L, (126971 & 2048) != 0 ? Matrix.RectangleShape : null, (126971 & 4096) != 0 ? false : true, (126971 & 16384) != 0 ? GraphicsLayerScopeKt.DefaultShadowColor : 0L, (126971 & 32768) != 0 ? GraphicsLayerScopeKt.DefaultShadowColor : 0L, 0);
    }

    public static final Modifier drawBehind(Modifier modifier, Function1 function1) {
        return modifier.then(new DrawBehindElement(function1));
    }

    public static final Modifier drawWithContent(Modifier modifier, Function1 function1) {
        return modifier.then(new DrawWithContentElement(function1));
    }

    public static Modifier paint$default(Modifier modifier, Painter painter, Alignment alignment, ContentScale contentScale, float f, ColorFilter colorFilter, int i) {
        boolean z = (i & 2) != 0;
        if ((i & 4) != 0) {
            alignment = Alignment.Companion.Center;
        }
        Alignment alignment2 = alignment;
        if ((i & 8) != 0) {
            contentScale = Alignment.Companion.Inside;
        }
        ContentScale contentScale2 = contentScale;
        if ((i & 16) != 0) {
            f = 1.0f;
        }
        float f2 = f;
        if ((i & 32) != 0) {
            colorFilter = null;
        }
        return modifier.then(new PainterModifierNodeElement(painter, z, alignment2, contentScale2, f2, colorFilter));
    }
}
