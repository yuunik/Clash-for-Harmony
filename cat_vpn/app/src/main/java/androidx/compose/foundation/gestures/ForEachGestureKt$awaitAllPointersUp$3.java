package androidx.compose.foundation.gestures;

import androidx.compose.ui.ActualKt;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilter;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
public final class ForEachGestureKt$awaitAllPointersUp$3 extends ContinuationImpl {
    public SuspendingPointerInputFilter.PointerEventHandlerCoroutine L$0;
    public int label;
    public /* synthetic */ Object result;

    public ForEachGestureKt$awaitAllPointersUp$3(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return ActualKt.awaitAllPointersUp(null, this);
    }
}
