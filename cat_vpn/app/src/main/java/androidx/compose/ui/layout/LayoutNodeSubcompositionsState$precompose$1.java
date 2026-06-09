package androidx.compose.ui.layout;

import android.os.Trace;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.MeasureAndLayoutDelegate;
import androidx.compose.ui.node.Owner;
import androidx.compose.ui.platform.AndroidComposeView;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class LayoutNodeSubcompositionsState$precompose$1 {
    public final /* synthetic */ Object $slotId;
    public final /* synthetic */ LayoutNodeSubcompositionsState this$0;

    public LayoutNodeSubcompositionsState$precompose$1(LayoutNodeSubcompositionsState layoutNodeSubcompositionsState, Object obj) {
        this.this$0 = layoutNodeSubcompositionsState;
        this.$slotId = obj;
    }

    /* JADX INFO: renamed from: premeasure-0kLqBqw, reason: not valid java name */
    public final void m341premeasure0kLqBqw(long j, int i) {
        LayoutNodeSubcompositionsState layoutNodeSubcompositionsState = this.this$0;
        LayoutNode layoutNode = (LayoutNode) layoutNodeSubcompositionsState.precomposeMap.get(this.$slotId);
        if (layoutNode == null || !layoutNode.isAttached()) {
            return;
        }
        int size = layoutNode.getChildren$ui_release().size();
        if (i < 0 || i >= size) {
            throw new IndexOutOfBoundsException("Index (" + i + ") is out of bound of [0, " + size + ')');
        }
        if (!(!layoutNode.isPlaced)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        LayoutNode layoutNode2 = layoutNodeSubcompositionsState.root;
        layoutNode2.ignoreRemeasureRequests = true;
        Owner ownerRequireOwner = Sui.requireOwner(layoutNode);
        LayoutNode layoutNode3 = (LayoutNode) layoutNode.getChildren$ui_release().get(i);
        MeasureAndLayoutDelegate measureAndLayoutDelegate = ((AndroidComposeView) ownerRequireOwner).measureAndLayoutDelegate;
        Trace.beginSection("AndroidOwner:measureAndLayout");
        try {
            measureAndLayoutDelegate.m366measureAndLayout0kLqBqw(layoutNode3, j);
            measureAndLayoutDelegate.dispatchOnPositionedCallbacks(false);
            Trace.endSection();
            layoutNode2.ignoreRemeasureRequests = false;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }
}
