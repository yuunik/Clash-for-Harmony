package androidx.compose.runtime;

import androidx.compose.ui.Alignment;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public interface MonotonicFrameClock extends CoroutineContext.Element {
    @Override // kotlin.coroutines.CoroutineContext.Element
    default CoroutineContext.Key getKey() {
        return Alignment.Companion.$$INSTANCE;
    }

    Object withFrameNanos(Function1 function1, Continuation continuation);
}
