package androidx.compose.foundation.gestures;

import androidx.compose.ui.modifier.ModifierLocalProvider;
import androidx.compose.ui.modifier.ProvidableModifierLocal;

/* JADX INFO: loaded from: classes.dex */
public final class ModifierLocalScrollableContainerProvider implements ModifierLocalProvider {
    public static final ModifierLocalScrollableContainerProvider INSTANCE = new ModifierLocalScrollableContainerProvider();
    public static final ProvidableModifierLocal key = ScrollableKt.ModifierLocalScrollableContainer;
    public static final boolean value = true;

    @Override // androidx.compose.ui.modifier.ModifierLocalProvider
    public final ProvidableModifierLocal getKey() {
        return key;
    }

    @Override // androidx.compose.ui.modifier.ModifierLocalProvider
    public final Object getValue() {
        return Boolean.valueOf(value);
    }
}
