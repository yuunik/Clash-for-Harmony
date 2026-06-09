package androidx.compose.ui.text.android;

import android.os.Build;
import android.text.StaticLayout;

/* JADX INFO: loaded from: classes.dex */
public final class StaticLayoutFactory23 implements StaticLayoutFactoryImpl {
    @Override // androidx.compose.ui.text.android.StaticLayoutFactoryImpl
    public StaticLayout create(StaticLayoutParams staticLayoutParams) {
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(staticLayoutParams.text, staticLayoutParams.start, staticLayoutParams.end, staticLayoutParams.paint, staticLayoutParams.width);
        builderObtain.setTextDirection(staticLayoutParams.textDir);
        builderObtain.setAlignment(staticLayoutParams.alignment);
        builderObtain.setMaxLines(staticLayoutParams.maxLines);
        builderObtain.setEllipsize(staticLayoutParams.ellipsize);
        builderObtain.setEllipsizedWidth(staticLayoutParams.ellipsizedWidth);
        builderObtain.setLineSpacing(staticLayoutParams.lineSpacingExtra, staticLayoutParams.lineSpacingMultiplier);
        builderObtain.setIncludePad(staticLayoutParams.includePadding);
        builderObtain.setBreakStrategy(staticLayoutParams.breakStrategy);
        builderObtain.setHyphenationFrequency(staticLayoutParams.hyphenationFrequency);
        builderObtain.setIndents(staticLayoutParams.leftIndents, staticLayoutParams.rightIndents);
        int i = Build.VERSION.SDK_INT;
        if (i >= 26) {
            StaticLayoutFactory26.setJustificationMode(builderObtain, staticLayoutParams.justificationMode);
        }
        if (i >= 28) {
            StaticLayoutFactory28.setUseLineSpacingFromFallbacks(builderObtain, staticLayoutParams.useFallbackLineSpacing);
        }
        if (i >= 33) {
            StaticLayoutFactory33.setLineBreakConfig(builderObtain, staticLayoutParams.lineBreakStyle, staticLayoutParams.lineBreakWordStyle);
        }
        return builderObtain.build();
    }
}
