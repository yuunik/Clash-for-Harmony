package androidx.compose.ui.input.rotary;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.platform.AndroidComposeView$semanticsModifier$1;
import kotlin.UnsignedKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class OnRotaryScrollEventElement extends ModifierNodeElement {
    public final Function1 onRotaryScrollEvent = AndroidComposeView$semanticsModifier$1.INSTANCE$15;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node create() {
        return new RotaryInputModifierNodeImpl(this.onRotaryScrollEvent);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof OnRotaryScrollEventElement) && UnsignedKt.areEqual(this.onRotaryScrollEvent, ((OnRotaryScrollEventElement) obj).onRotaryScrollEvent);
    }

    public final int hashCode() {
        return this.onRotaryScrollEvent.hashCode();
    }

    public final String toString() {
        return "OnRotaryScrollEventElement(onRotaryScrollEvent=" + this.onRotaryScrollEvent + ')';
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node update(Modifier.Node node) {
        RotaryInputModifierNodeImpl rotaryInputModifierNodeImpl = (RotaryInputModifierNodeImpl) node;
        rotaryInputModifierNodeImpl.onEvent = this.onRotaryScrollEvent;
        rotaryInputModifierNodeImpl.onPreEvent = null;
        return rotaryInputModifierNodeImpl;
    }
}
