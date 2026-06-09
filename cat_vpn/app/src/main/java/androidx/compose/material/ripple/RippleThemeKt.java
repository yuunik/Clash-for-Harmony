package androidx.compose.material.ripple;

import androidx.compose.material3.ShapesKt$LocalShapes$1;
import androidx.compose.runtime.StaticProvidableCompositionLocal;

/* JADX INFO: loaded from: classes.dex */
public abstract class RippleThemeKt {
    public static final StaticProvidableCompositionLocal LocalRippleTheme = new StaticProvidableCompositionLocal(ShapesKt$LocalShapes$1.INSTANCE$11);
    public static final RippleAlpha LightThemeHighContrastRippleAlpha = new RippleAlpha(0.16f, 0.24f, 0.08f, 0.24f);
    public static final RippleAlpha LightThemeLowContrastRippleAlpha = new RippleAlpha(0.08f, 0.12f, 0.04f, 0.12f);
}
