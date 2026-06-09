package androidx.compose.ui.text.input;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import androidx.compose.ui.platform.AndroidComposeView;
import okhttp3.ConnectionPool;
import okhttp3.TlsVersion;

/* JADX INFO: loaded from: classes.dex */
public final class ImmHelper30 implements ImmHelper {
    public ImmHelper21 _immHelper21;
    public final View view;

    public ImmHelper30(AndroidComposeView androidComposeView) {
        this.view = androidComposeView;
    }

    public final ConnectionPool getInsetsControllerCompat() {
        Window window;
        View view = this.view;
        View view2 = view;
        while (true) {
            Object parent = view2.getParent();
            View view3 = parent instanceof View ? (View) parent : null;
            if (view3 == null) {
                break;
            }
            view2 = view3;
        }
        Context context = view2.getContext();
        while (true) {
            if (!(context instanceof Activity)) {
                if (!(context instanceof ContextWrapper)) {
                    window = null;
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            } else {
                window = ((Activity) context).getWindow();
                break;
            }
        }
        if (window == null || window.getDecorView() != view2) {
            window = null;
        }
        if (window != null) {
            return new ConnectionPool(window, view);
        }
        return null;
    }

    @Override // androidx.compose.ui.text.input.ImmHelper
    public void hideSoftInput(InputMethodManager inputMethodManager) {
        ConnectionPool insetsControllerCompat = getInsetsControllerCompat();
        if (insetsControllerCompat != null) {
            ((TlsVersion.Companion) insetsControllerCompat.delegate).hide();
            return;
        }
        ImmHelper21 immHelper21 = this._immHelper21;
        if (immHelper21 == null) {
            immHelper21 = new ImmHelper21(this.view);
            this._immHelper21 = immHelper21;
        }
        immHelper21.hideSoftInput(inputMethodManager);
    }

    @Override // androidx.compose.ui.text.input.ImmHelper
    public void showSoftInput(InputMethodManager inputMethodManager) {
        ConnectionPool insetsControllerCompat = getInsetsControllerCompat();
        if (insetsControllerCompat != null) {
            ((TlsVersion.Companion) insetsControllerCompat.delegate).show();
            return;
        }
        ImmHelper21 immHelper21 = this._immHelper21;
        if (immHelper21 == null) {
            immHelper21 = new ImmHelper21(this.view);
            this._immHelper21 = immHelper21;
        }
        immHelper21.showSoftInput(inputMethodManager);
    }
}
