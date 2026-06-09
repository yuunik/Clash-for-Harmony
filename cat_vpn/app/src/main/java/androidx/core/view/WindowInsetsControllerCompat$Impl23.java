package androidx.core.view;

import android.R;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import androidx.activity.ComponentActivity$$ExternalSyntheticLambda0;
import okhttp3.TlsVersion;

/* JADX INFO: loaded from: classes.dex */
public class WindowInsetsControllerCompat$Impl23 extends WindowInsetsControllerCompat$Impl20 {
    public WindowInsetsControllerCompat$Impl23(final Window window, final View view) {
        new TlsVersion.Companion(window, view) { // from class: androidx.core.view.WindowInsetsControllerCompat$Impl20
            public final View mView;
            public final Window mWindow;

            {
                super(14);
                this.mWindow = window;
                this.mView = view;
            }

            @Override // okhttp3.TlsVersion.Companion
            public final void hide() {
                int i;
                for (int i2 = 1; i2 <= 256; i2 <<= 1) {
                    if ((8 & i2) != 0) {
                        if (i2 != 1) {
                            i = 2;
                            if (i2 != 2) {
                                if (i2 == 8) {
                                    Window window2 = this.mWindow;
                                    ((InputMethodManager) window2.getContext().getSystemService("input_method")).hideSoftInputFromWindow(window2.getDecorView().getWindowToken(), 0);
                                }
                            }
                        } else {
                            i = 4;
                        }
                        setSystemUiFlag(i);
                    }
                }
            }

            public final void setSystemUiFlag(int i) {
                View decorView = this.mWindow.getDecorView();
                decorView.setSystemUiVisibility(i | decorView.getSystemUiVisibility());
            }

            @Override // okhttp3.TlsVersion.Companion
            public final void show() {
                for (int i = 1; i <= 256; i <<= 1) {
                    int i2 = 8;
                    if ((8 & i) != 0) {
                        Window window2 = this.mWindow;
                        if (i == 1) {
                            View decorView = window2.getDecorView();
                            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (-5));
                            window2.clearFlags(1024);
                        } else if (i == 2) {
                            View decorView2 = window2.getDecorView();
                            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & (-3));
                        } else if (i == 8) {
                            View viewFindViewById = this.mView;
                            if (viewFindViewById.isInEditMode() || viewFindViewById.onCheckIsTextEditor()) {
                                viewFindViewById.requestFocus();
                            } else {
                                viewFindViewById = window2.getCurrentFocus();
                            }
                            if (viewFindViewById == null) {
                                viewFindViewById = window2.findViewById(R.id.content);
                            }
                            if (viewFindViewById != null && viewFindViewById.hasWindowFocus()) {
                                viewFindViewById.post(new ComponentActivity$$ExternalSyntheticLambda0(i2, viewFindViewById));
                            }
                        }
                    }
                }
            }
        };
    }
}
