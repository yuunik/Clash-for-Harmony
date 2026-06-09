package androidx.compose.ui.semantics;

import androidx.compose.ui.CombinedModifier;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final class SemanticsPropertyKey {
    public final Function2 mergePolicy;
    public final String name;

    public /* synthetic */ SemanticsPropertyKey(String str) {
        this(str, CombinedModifier.AnonymousClass1.INSTANCE$27);
    }

    public final void setValue(SemanticsPropertyReceiver semanticsPropertyReceiver, Object obj) {
        ((SemanticsConfiguration) semanticsPropertyReceiver).set(this, obj);
    }

    public final String toString() {
        return "SemanticsPropertyKey: " + this.name;
    }

    public SemanticsPropertyKey(String str, Function2 function2) {
        this.name = str;
        this.mergePolicy = function2;
    }
}
