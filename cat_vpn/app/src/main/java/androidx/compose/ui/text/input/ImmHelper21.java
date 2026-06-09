package androidx.compose.ui.text.input;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import rikka.shizuku.ShizukuServiceConnection$$ExternalSyntheticLambda0;

/* JADX INFO: loaded from: classes.dex */
public final class ImmHelper21 implements ImmHelper {
    public final View view;

    public ImmHelper21(View view) {
        this.view = view;
    }

    @Override // androidx.compose.ui.text.input.ImmHelper
    public void hideSoftInput(InputMethodManager inputMethodManager) {
        inputMethodManager.hideSoftInputFromWindow(this.view.getWindowToken(), 0);
    }

    @Override // androidx.compose.ui.text.input.ImmHelper
    public void showSoftInput(InputMethodManager inputMethodManager) {
        this.view.post(new ShizukuServiceConnection$$ExternalSyntheticLambda0(inputMethodManager, 1, this));
    }
}
