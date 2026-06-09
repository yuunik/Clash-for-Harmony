package androidx.compose.material3;

import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.material3.tokens.FilledButtonTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Matrix;
import okio.Okio;

/* JADX INFO: loaded from: classes.dex */
public abstract class ButtonDefaults {
    public static final PaddingValuesImpl ContentPadding;
    public static final PaddingValuesImpl TextButtonContentPadding;
    public static final float MinWidth = 58;
    public static final float MinHeight = 40;

    static {
        float f = 24;
        float f2 = 8;
        ContentPadding = new PaddingValuesImpl(f, f2, f, f2);
        float f3 = 12;
        TextButtonContentPadding = new PaddingValuesImpl(f3, f2, f3, f2);
        float f4 = FilledButtonTokens.ContainerElevation;
    }

    /* JADX INFO: renamed from: textButtonColors-ro_MJ88, reason: not valid java name */
    public static ButtonColors m104textButtonColorsro_MJ88(long j, Composer composer, int i) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startReplaceableGroup(-1402274782);
        long jColor = 0;
        long j2 = (i & 1) != 0 ? Color.Transparent : 0L;
        long color = (i & 2) != 0 ? ColorSchemeKt.toColor(Okio.LabelTextColor, composerImpl) : j;
        long j3 = (i & 4) != 0 ? Color.Transparent : 0L;
        if ((i & 8) != 0) {
            long color2 = ColorSchemeKt.toColor(Okio.DisabledLabelTextColor, composerImpl);
            jColor = Matrix.Color(Color.m257getRedimpl(color2), Color.m256getGreenimpl(color2), Color.m254getBlueimpl(color2), 0.38f, Color.m255getColorSpaceimpl(color2));
        }
        ButtonColors buttonColors = new ButtonColors(j2, color, j3, jColor);
        composerImpl.end(false);
        return buttonColors;
    }
}
