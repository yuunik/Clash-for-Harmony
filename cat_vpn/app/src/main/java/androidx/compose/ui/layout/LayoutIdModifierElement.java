package androidx.compose.ui.layout;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import kotlin.UnsignedKt;

/* JADX INFO: loaded from: classes.dex */
final class LayoutIdModifierElement extends ModifierNodeElement {
    public final Object layoutId;

    public LayoutIdModifierElement(String str) {
        this.layoutId = str;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node create() {
        return new LayoutIdModifier(this.layoutId);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LayoutIdModifierElement) && UnsignedKt.areEqual(this.layoutId, ((LayoutIdModifierElement) obj).layoutId);
    }

    public final int hashCode() {
        return this.layoutId.hashCode();
    }

    public final String toString() {
        return "LayoutIdModifierElement(layoutId=" + this.layoutId + ')';
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node update(Modifier.Node node) {
        LayoutIdModifier layoutIdModifier = (LayoutIdModifier) node;
        layoutIdModifier.layoutId = this.layoutId;
        return layoutIdModifier;
    }
}
