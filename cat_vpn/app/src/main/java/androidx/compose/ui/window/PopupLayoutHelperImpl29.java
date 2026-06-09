package androidx.compose.ui.window;

import android.graphics.Rect;
import android.view.View;
import androidx.compose.ui.Alignment;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class PopupLayoutHelperImpl29 extends Alignment.Companion {
    @Override // androidx.compose.ui.Alignment.Companion
    public final void setGestureExclusionRects(View view, int i, int i2) {
        view.setSystemGestureExclusionRects(Sui.mutableListOf(new Rect(0, 0, i, i2)));
    }
}
