package androidx.compose.ui.node;

import androidx.compose.ui.Modifier;

/* JADX INFO: loaded from: classes.dex */
public final class ModifierNodeOwnerScope implements OwnerScope {
    public final ObserverNode observerNode;

    public ModifierNodeOwnerScope(ObserverNode observerNode) {
        this.observerNode = observerNode;
    }

    @Override // androidx.compose.ui.node.OwnerScope
    public final boolean isValidOwnerScope() {
        return ((Modifier.Node) this.observerNode).node.isAttached;
    }
}
