package androidx.compose.ui.platform;

import androidx.compose.ui.Modifier;

/* JADX INFO: loaded from: classes.dex */
public abstract class InspectableValueKt {
    public static final boolean isDebugInspectorInfoEnabled = false;

    public static final Modifier inspectableWrapper(Modifier modifier, Modifier modifier2) {
        InspectableModifier inspectableModifier = new InspectableModifier();
        return modifier.then(inspectableModifier).then(modifier2).then(inspectableModifier.end);
    }
}
