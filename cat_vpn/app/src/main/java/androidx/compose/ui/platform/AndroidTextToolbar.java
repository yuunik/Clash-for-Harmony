package androidx.compose.ui.platform;

import android.view.ActionMode;
import android.view.View;
import androidx.compose.ui.node.LayoutNode$_foldedChildren$1;
import okhttp3.Request;

/* JADX INFO: loaded from: classes.dex */
public final class AndroidTextToolbar implements TextToolbar {
    public ActionMode actionMode;
    public final View view;
    public final Request textActionModeCallback = new Request(new LayoutNode$_foldedChildren$1(22, this));
    public int status = 2;

    public AndroidTextToolbar(View view) {
        this.view = view;
    }
}
