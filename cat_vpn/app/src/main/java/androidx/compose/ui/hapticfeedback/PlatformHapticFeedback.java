package androidx.compose.ui.hapticfeedback;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class PlatformHapticFeedback implements HapticFeedback {
    public final View view;

    public PlatformHapticFeedback(View view) {
        this.view = view;
    }

    /* JADX INFO: renamed from: performHapticFeedback-CdsT49E, reason: not valid java name */
    public final void m324performHapticFeedbackCdsT49E() {
        this.view.performHapticFeedback(9);
    }
}
