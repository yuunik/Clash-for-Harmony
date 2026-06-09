package androidx.compose.ui.text.platform;

import androidx.compose.runtime.State;

/* JADX INFO: loaded from: classes.dex */
public final class ImmutableBool implements State {
    public final boolean value;

    public ImmutableBool(boolean z) {
        this.value = z;
    }

    @Override // androidx.compose.runtime.State
    public final Object getValue() {
        return Boolean.valueOf(this.value);
    }
}
