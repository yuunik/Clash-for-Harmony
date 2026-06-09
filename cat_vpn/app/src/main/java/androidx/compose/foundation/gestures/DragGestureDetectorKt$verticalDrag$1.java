package androidx.compose.foundation.gestures;

import androidx.compose.ui.input.pointer.SuspendingPointerInputFilter;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$LongRef;

/* JADX INFO: loaded from: classes.dex */
public final class DragGestureDetectorKt$verticalDrag$1 extends ContinuationImpl {
    public Function1 L$0;
    public SuspendingPointerInputFilter.PointerEventHandlerCoroutine L$1;
    public SuspendingPointerInputFilter.PointerEventHandlerCoroutine L$2;
    public Ref$LongRef L$3;
    public int label;
    public /* synthetic */ Object result;

    public DragGestureDetectorKt$verticalDrag$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return DragGestureDetectorKt.m26verticalDragjO51t88(null, 0L, null, this);
    }
}
