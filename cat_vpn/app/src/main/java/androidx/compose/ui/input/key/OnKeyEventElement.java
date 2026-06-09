package androidx.compose.ui.input.key;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import kotlin.UnsignedKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class OnKeyEventElement extends ModifierNodeElement {
    public final Function1 onKeyEvent;

    public OnKeyEventElement(Function1 function1) {
        this.onKeyEvent = function1;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node create() {
        return new KeyInputInputModifierNodeImpl(this.onKeyEvent, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof OnKeyEventElement) && UnsignedKt.areEqual(this.onKeyEvent, ((OnKeyEventElement) obj).onKeyEvent);
    }

    public final int hashCode() {
        return this.onKeyEvent.hashCode();
    }

    public final String toString() {
        return "OnKeyEventElement(onKeyEvent=" + this.onKeyEvent + ')';
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node update(Modifier.Node node) {
        KeyInputInputModifierNodeImpl keyInputInputModifierNodeImpl = (KeyInputInputModifierNodeImpl) node;
        keyInputInputModifierNodeImpl.onEvent = this.onKeyEvent;
        keyInputInputModifierNodeImpl.onPreEvent = null;
        return keyInputInputModifierNodeImpl;
    }
}
