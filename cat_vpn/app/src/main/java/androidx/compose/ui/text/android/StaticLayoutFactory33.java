package androidx.compose.ui.text.android;

import android.text.StaticLayout;
import com.github.kr328.clash.NotifierReceiver$$ExternalSyntheticApiModelOutline0;

/* JADX INFO: loaded from: classes.dex */
public abstract class StaticLayoutFactory33 {
    public static final boolean isFallbackLineSpacingEnabled(StaticLayout staticLayout) {
        return staticLayout.isFallbackLineSpacingEnabled();
    }

    public static final void setLineBreakConfig(StaticLayout.Builder builder, int i, int i2) {
        NotifierReceiver$$ExternalSyntheticApiModelOutline0.m515m();
        builder.setLineBreakConfig(NotifierReceiver$$ExternalSyntheticApiModelOutline0.m512m().setLineBreakStyle(i).setLineBreakWordStyle(i2).build());
    }
}
