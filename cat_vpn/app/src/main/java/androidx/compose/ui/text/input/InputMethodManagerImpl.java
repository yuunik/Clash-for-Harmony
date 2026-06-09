package androidx.compose.ui.text.input;

import android.os.Build;
import android.view.View;
import androidx.compose.ui.node.LayoutNode$_foldedChildren$1;
import androidx.compose.ui.platform.AndroidComposeView;
import kotlin.Lazy;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public final class InputMethodManagerImpl {
    public final ImmHelper helper;
    public final Lazy imm$delegate = Utf8.lazy(3, new LayoutNode$_foldedChildren$1(25, this));
    public final View view;

    public InputMethodManagerImpl(AndroidComposeView androidComposeView) {
        this.view = androidComposeView;
        this.helper = Build.VERSION.SDK_INT < 30 ? new ImmHelper21(androidComposeView) : new ImmHelper30(androidComposeView);
    }
}
