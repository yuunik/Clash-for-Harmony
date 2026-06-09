package androidx.compose.ui.layout;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import kotlin.UnsignedKt;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes.dex */
final class LayoutModifierElement extends ModifierNodeElement {
    public final Function3 measure;

    public LayoutModifierElement(Function3 function3) {
        this.measure = function3;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node create() {
        return new LayoutModifierImpl(this.measure);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LayoutModifierElement) && UnsignedKt.areEqual(this.measure, ((LayoutModifierElement) obj).measure);
    }

    public final int hashCode() {
        return this.measure.hashCode();
    }

    public final String toString() {
        return "LayoutModifierElement(measure=" + this.measure + ')';
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node update(Modifier.Node node) {
        LayoutModifierImpl layoutModifierImpl = (LayoutModifierImpl) node;
        layoutModifierImpl.measureBlock = this.measure;
        return layoutModifierImpl;
    }
}
