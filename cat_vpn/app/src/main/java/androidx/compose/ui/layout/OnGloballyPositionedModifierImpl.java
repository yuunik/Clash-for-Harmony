package androidx.compose.ui.layout;

import kotlin.UnsignedKt;
import kotlin.jvm.functions.Function1;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public final class OnGloballyPositionedModifierImpl extends Utf8 implements OnGloballyPositionedModifier {
    public final Function1 callback;

    public OnGloballyPositionedModifierImpl(Function1 function1) {
        this.callback = function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OnGloballyPositionedModifierImpl)) {
            return false;
        }
        return UnsignedKt.areEqual(this.callback, ((OnGloballyPositionedModifierImpl) obj).callback);
    }

    public final int hashCode() {
        return this.callback.hashCode();
    }

    @Override // androidx.compose.ui.layout.OnGloballyPositionedModifier
    public final void onGloballyPositioned(LayoutCoordinates layoutCoordinates) {
        this.callback.invoke(layoutCoordinates);
    }
}
