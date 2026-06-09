package androidx.compose.foundation;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.RectangleShapeKt$RectangleShape$1;
import androidx.compose.ui.unit.Dp;

/* JADX INFO: loaded from: classes.dex */
public abstract class ClipScrollableContainerKt {
    public static final Modifier HorizontalScrollableClipModifier;
    public static final float MaxSupportedElevation;
    public static final Modifier VerticalScrollableClipModifier;

    static {
        int i = Dp.$r8$clinit;
        MaxSupportedElevation = 30;
        int i2 = Modifier.$r8$clinit;
        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
        HorizontalScrollableClipModifier = ClipKt.clip(companion, new RectangleShapeKt$RectangleShape$1(1));
        VerticalScrollableClipModifier = ClipKt.clip(companion, new RectangleShapeKt$RectangleShape$1(2));
    }
}
