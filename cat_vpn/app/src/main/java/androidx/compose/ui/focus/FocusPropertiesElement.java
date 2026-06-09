package androidx.compose.ui.focus;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import kotlin.UnsignedKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
final class FocusPropertiesElement extends ModifierNodeElement {
    public final Function1 scope;

    public FocusPropertiesElement(Function1 function1) {
        this.scope = function1;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node create() {
        return new FocusPropertiesModifierNodeImpl(this.scope);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FocusPropertiesElement) && UnsignedKt.areEqual(this.scope, ((FocusPropertiesElement) obj).scope);
    }

    public final int hashCode() {
        return this.scope.hashCode();
    }

    public final String toString() {
        return "FocusPropertiesElement(scope=" + this.scope + ')';
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node update(Modifier.Node node) {
        FocusPropertiesModifierNodeImpl focusPropertiesModifierNodeImpl = (FocusPropertiesModifierNodeImpl) node;
        focusPropertiesModifierNodeImpl.focusPropertiesScope = this.scope;
        return focusPropertiesModifierNodeImpl;
    }
}
