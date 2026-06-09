package androidx.compose.ui;

import androidx.compose.ui.Modifier;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public final class ComposedModifier extends Utf8 implements Modifier.Element {
    public final Function3 factory;

    public ComposedModifier(Function1 function1, Function3 function3) {
        this.factory = function3;
    }
}
