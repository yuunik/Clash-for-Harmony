package androidx.compose.ui.focus;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import kotlin.UnsignedKt;

/* JADX INFO: loaded from: classes.dex */
final class FocusRequesterElement extends ModifierNodeElement {
    public final FocusRequester focusRequester;

    public FocusRequesterElement(FocusRequester focusRequester) {
        this.focusRequester = focusRequester;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node create() {
        return new FocusRequesterModifierNodeImpl(this.focusRequester);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FocusRequesterElement) && UnsignedKt.areEqual(this.focusRequester, ((FocusRequesterElement) obj).focusRequester);
    }

    public final int hashCode() {
        return this.focusRequester.hashCode();
    }

    public final String toString() {
        return "FocusRequesterElement(focusRequester=" + this.focusRequester + ')';
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node update(Modifier.Node node) {
        FocusRequesterModifierNodeImpl focusRequesterModifierNodeImpl = (FocusRequesterModifierNodeImpl) node;
        focusRequesterModifierNodeImpl.focusRequester.focusRequesterNodes.remove(focusRequesterModifierNodeImpl);
        FocusRequester focusRequester = this.focusRequester;
        focusRequesterModifierNodeImpl.focusRequester = focusRequester;
        focusRequester.focusRequesterNodes.add(focusRequesterModifierNodeImpl);
        return focusRequesterModifierNodeImpl;
    }
}
