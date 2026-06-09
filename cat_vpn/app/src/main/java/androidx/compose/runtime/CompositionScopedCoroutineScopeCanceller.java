package androidx.compose.runtime;

import kotlin.UnsignedKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.internal.ContextScope;

/* JADX INFO: loaded from: classes.dex */
public final class CompositionScopedCoroutineScopeCanceller implements RememberObserver {
    public final CoroutineScope coroutineScope;

    public CompositionScopedCoroutineScopeCanceller(ContextScope contextScope) {
        this.coroutineScope = contextScope;
    }

    @Override // androidx.compose.runtime.RememberObserver
    public final void onAbandoned() {
        UnsignedKt.cancel$default(this.coroutineScope);
    }

    @Override // androidx.compose.runtime.RememberObserver
    public final void onForgotten() {
        UnsignedKt.cancel$default(this.coroutineScope);
    }

    @Override // androidx.compose.runtime.RememberObserver
    public final void onRemembered() {
    }
}
