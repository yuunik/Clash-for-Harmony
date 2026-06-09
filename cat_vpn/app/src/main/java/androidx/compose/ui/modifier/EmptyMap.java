package androidx.compose.ui.modifier;

import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class EmptyMap extends _UtilKt {
    public static final EmptyMap INSTANCE = new EmptyMap();

    @Override // okio._UtilKt
    public final boolean contains$ui_release(ModifierLocal modifierLocal) {
        return false;
    }

    @Override // okio._UtilKt
    public final Object get$ui_release(ProvidableModifierLocal providableModifierLocal) {
        throw new IllegalStateException("".toString());
    }
}
