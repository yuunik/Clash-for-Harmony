package androidx.compose.ui.semantics;

import androidx.compose.ui.node.LayoutNode;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public final class SemanticsOwner {
    public final LayoutNode rootNode;

    public SemanticsOwner(LayoutNode layoutNode) {
        this.rootNode = layoutNode;
    }

    public final SemanticsNode getUnmergedRootSemanticsNode() {
        return new SemanticsNode(Utf8.getOuterSemantics(this.rootNode), false);
    }
}
