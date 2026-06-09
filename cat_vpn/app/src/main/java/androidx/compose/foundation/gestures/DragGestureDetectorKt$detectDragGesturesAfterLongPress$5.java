package androidx.compose.foundation.gestures;

import androidx.compose.ui.input.pointer.SuspendingPointerInputFilter;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final class DragGestureDetectorKt$detectDragGesturesAfterLongPress$5 extends RestrictedSuspendLambda implements Function2 {
    public final /* synthetic */ Function2 $onDrag;
    public final /* synthetic */ Function0 $onDragCancel;
    public final /* synthetic */ Function0 $onDragEnd;
    public final /* synthetic */ Function1 $onDragStart;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DragGestureDetectorKt$detectDragGesturesAfterLongPress$5(Continuation continuation, Function0 function0, Function0 function02, Function1 function1, Function2 function2) {
        super(2, continuation);
        this.$onDragStart = function1;
        this.$onDragEnd = function0;
        this.$onDragCancel = function02;
        this.$onDrag = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DragGestureDetectorKt$detectDragGesturesAfterLongPress$5 dragGestureDetectorKt$detectDragGesturesAfterLongPress$5 = new DragGestureDetectorKt$detectDragGesturesAfterLongPress$5(continuation, this.$onDragEnd, this.$onDragCancel, this.$onDragStart, this.$onDrag);
        dragGestureDetectorKt$detectDragGesturesAfterLongPress$5.L$0 = obj;
        return dragGestureDetectorKt$detectDragGesturesAfterLongPress$5;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DragGestureDetectorKt$detectDragGesturesAfterLongPress$5) create((SuspendingPointerInputFilter.PointerEventHandlerCoroutine) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0057 A[Catch: CancellationException -> 0x00a4, TryCatch #0 {CancellationException -> 0x00a4, blocks: (B:8:0x0015, B:31:0x0078, B:33:0x0080, B:35:0x008e, B:37:0x009a, B:39:0x009e, B:46:0x00a9, B:47:0x00ac, B:48:0x00af, B:49:0x00b5, B:13:0x0025, B:25:0x0053, B:27:0x0057, B:16:0x002d, B:22:0x0044, B:19:0x0039), top: B:54:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0080 A[Catch: CancellationException -> 0x00a4, TryCatch #0 {CancellationException -> 0x00a4, blocks: (B:8:0x0015, B:31:0x0078, B:33:0x0080, B:35:0x008e, B:37:0x009a, B:39:0x009e, B:46:0x00a9, B:47:0x00ac, B:48:0x00af, B:49:0x00b5, B:13:0x0025, B:25:0x0053, B:27:0x0057, B:16:0x002d, B:22:0x0044, B:19:0x0039), top: B:54:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b5 A[Catch: CancellationException -> 0x00a4, TRY_LEAVE, TryCatch #0 {CancellationException -> 0x00a4, blocks: (B:8:0x0015, B:31:0x0078, B:33:0x0080, B:35:0x008e, B:37:0x009a, B:39:0x009e, B:46:0x00a9, B:47:0x00ac, B:48:0x00af, B:49:0x00b5, B:13:0x0025, B:25:0x0053, B:27:0x0057, B:16:0x002d, B:22:0x0044, B:19:0x0039), top: B:54:0x0009 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r9.label
            kotlin.jvm.functions.Function0 r2 = r9.$onDragCancel
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L31
            if (r1 == r5) goto L29
            if (r1 == r4) goto L21
            if (r1 != r3) goto L19
            java.lang.Object r0 = r9.L$0
            androidx.compose.ui.input.pointer.SuspendingPointerInputFilter$PointerEventHandlerCoroutine r0 = (androidx.compose.ui.input.pointer.SuspendingPointerInputFilter.PointerEventHandlerCoroutine) r0
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.util.concurrent.CancellationException -> La4
            goto L78
        L19:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L21:
            java.lang.Object r1 = r9.L$0
            androidx.compose.ui.input.pointer.SuspendingPointerInputFilter$PointerEventHandlerCoroutine r1 = (androidx.compose.ui.input.pointer.SuspendingPointerInputFilter.PointerEventHandlerCoroutine) r1
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.util.concurrent.CancellationException -> La4
            goto L53
        L29:
            java.lang.Object r1 = r9.L$0
            androidx.compose.ui.input.pointer.SuspendingPointerInputFilter$PointerEventHandlerCoroutine r1 = (androidx.compose.ui.input.pointer.SuspendingPointerInputFilter.PointerEventHandlerCoroutine) r1
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.util.concurrent.CancellationException -> La4
            goto L44
        L31:
            kotlin.ResultKt.throwOnFailure(r10)
            java.lang.Object r10 = r9.L$0
            r1 = r10
            androidx.compose.ui.input.pointer.SuspendingPointerInputFilter$PointerEventHandlerCoroutine r1 = (androidx.compose.ui.input.pointer.SuspendingPointerInputFilter.PointerEventHandlerCoroutine) r1
            r9.L$0 = r1     // Catch: java.util.concurrent.CancellationException -> La4
            r9.label = r5     // Catch: java.util.concurrent.CancellationException -> La4
            java.lang.Object r10 = androidx.compose.foundation.gestures.TapGestureDetectorKt.awaitFirstDown$default(r1, r9, r4)     // Catch: java.util.concurrent.CancellationException -> La4
            if (r10 != r0) goto L44
            return r0
        L44:
            androidx.compose.ui.input.pointer.PointerInputChange r10 = (androidx.compose.ui.input.pointer.PointerInputChange) r10     // Catch: java.util.concurrent.CancellationException -> La4
            long r6 = r10.id     // Catch: java.util.concurrent.CancellationException -> La4
            r9.L$0 = r1     // Catch: java.util.concurrent.CancellationException -> La4
            r9.label = r4     // Catch: java.util.concurrent.CancellationException -> La4
            java.lang.Object r10 = androidx.compose.foundation.gestures.DragGestureDetectorKt.m22awaitLongPressOrCancellationrnUCldI(r6, r1, r9)     // Catch: java.util.concurrent.CancellationException -> La4
            if (r10 != r0) goto L53
            return r0
        L53:
            androidx.compose.ui.input.pointer.PointerInputChange r10 = (androidx.compose.ui.input.pointer.PointerInputChange) r10     // Catch: java.util.concurrent.CancellationException -> La4
            if (r10 == 0) goto Lb8
            kotlin.jvm.functions.Function1 r4 = r9.$onDragStart     // Catch: java.util.concurrent.CancellationException -> La4
            long r6 = r10.position     // Catch: java.util.concurrent.CancellationException -> La4
            androidx.compose.ui.geometry.Offset r8 = new androidx.compose.ui.geometry.Offset     // Catch: java.util.concurrent.CancellationException -> La4
            r8.<init>(r6)     // Catch: java.util.concurrent.CancellationException -> La4
            r4.invoke(r8)     // Catch: java.util.concurrent.CancellationException -> La4
            long r6 = r10.id     // Catch: java.util.concurrent.CancellationException -> La4
            androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGestures$5$2 r10 = new androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGestures$5$2     // Catch: java.util.concurrent.CancellationException -> La4
            kotlin.jvm.functions.Function2 r4 = r9.$onDrag     // Catch: java.util.concurrent.CancellationException -> La4
            r10.<init>(r5, r4)     // Catch: java.util.concurrent.CancellationException -> La4
            r9.L$0 = r1     // Catch: java.util.concurrent.CancellationException -> La4
            r9.label = r3     // Catch: java.util.concurrent.CancellationException -> La4
            java.lang.Object r10 = androidx.compose.foundation.gestures.DragGestureDetectorKt.m24dragjO51t88(r1, r6, r10, r9)     // Catch: java.util.concurrent.CancellationException -> La4
            if (r10 != r0) goto L77
            return r0
        L77:
            r0 = r1
        L78:
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch: java.util.concurrent.CancellationException -> La4
            boolean r10 = r10.booleanValue()     // Catch: java.util.concurrent.CancellationException -> La4
            if (r10 == 0) goto Lb5
            androidx.compose.ui.input.pointer.SuspendingPointerInputFilter r10 = androidx.compose.ui.input.pointer.SuspendingPointerInputFilter.this     // Catch: java.util.concurrent.CancellationException -> La4
            androidx.compose.ui.input.pointer.PointerEvent r10 = r10.currentEvent     // Catch: java.util.concurrent.CancellationException -> La4
            java.util.List r10 = r10.changes     // Catch: java.util.concurrent.CancellationException -> La4
            int r0 = r10.size()     // Catch: java.util.concurrent.CancellationException -> La4
            r1 = 0
            r3 = r1
        L8c:
            if (r3 >= r0) goto Laf
            java.lang.Object r4 = r10.get(r3)     // Catch: java.util.concurrent.CancellationException -> La4
            androidx.compose.ui.input.pointer.PointerInputChange r4 = (androidx.compose.ui.input.pointer.PointerInputChange) r4     // Catch: java.util.concurrent.CancellationException -> La4
            boolean r6 = r4.isConsumed()     // Catch: java.util.concurrent.CancellationException -> La4
            if (r6 != 0) goto La6
            boolean r6 = r4.previousPressed     // Catch: java.util.concurrent.CancellationException -> La4
            if (r6 == 0) goto La6
            boolean r6 = r4.pressed     // Catch: java.util.concurrent.CancellationException -> La4
            if (r6 != 0) goto La6
            r6 = r5
            goto La7
        La4:
            r10 = move-exception
            goto Lbb
        La6:
            r6 = r1
        La7:
            if (r6 == 0) goto Lac
            r4.consume()     // Catch: java.util.concurrent.CancellationException -> La4
        Lac:
            int r3 = r3 + 1
            goto L8c
        Laf:
            kotlin.jvm.functions.Function0 r10 = r9.$onDragEnd     // Catch: java.util.concurrent.CancellationException -> La4
            r10.invoke()     // Catch: java.util.concurrent.CancellationException -> La4
            goto Lb8
        Lb5:
            r2.invoke()     // Catch: java.util.concurrent.CancellationException -> La4
        Lb8:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        Lbb:
            r2.invoke()
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGesturesAfterLongPress$5.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
