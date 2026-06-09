package androidx.compose.ui.input.rotary;

import androidx.compose.ui.Modifier;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class RotaryInputModifierNodeImpl extends Modifier.Node implements RotaryInputModifierNode {
    public Function1 onEvent;
    public Function1 onPreEvent = null;

    public RotaryInputModifierNodeImpl(Function1 function1) {
        this.onEvent = function1;
    }
}
