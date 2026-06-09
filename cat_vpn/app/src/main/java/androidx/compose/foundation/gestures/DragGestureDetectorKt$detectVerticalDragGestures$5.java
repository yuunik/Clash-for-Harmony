package androidx.compose.foundation.gestures;

import androidx.compose.ui.input.pointer.SuspendingPointerInputFilter;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$FloatRef;

/* JADX INFO: loaded from: classes.dex */
public final class DragGestureDetectorKt$detectVerticalDragGestures$5 extends RestrictedSuspendLambda implements Function2 {
    public final /* synthetic */ Function0 $onDragCancel;
    public final /* synthetic */ Function0 $onDragEnd;
    public final /* synthetic */ Function1 $onDragStart;
    public final /* synthetic */ Function2 $onVerticalDrag;
    public /* synthetic */ Object L$0;
    public Ref$FloatRef L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DragGestureDetectorKt$detectVerticalDragGestures$5(Continuation continuation, Function0 function0, Function0 function02, Function1 function1, Function2 function2) {
        super(2, continuation);
        this.$onDragStart = function1;
        this.$onVerticalDrag = function2;
        this.$onDragEnd = function0;
        this.$onDragCancel = function02;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DragGestureDetectorKt$detectVerticalDragGestures$5 dragGestureDetectorKt$detectVerticalDragGestures$5 = new DragGestureDetectorKt$detectVerticalDragGestures$5(continuation, this.$onDragEnd, this.$onDragCancel, this.$onDragStart, this.$onVerticalDrag);
        dragGestureDetectorKt$detectVerticalDragGestures$5.L$0 = obj;
        return dragGestureDetectorKt$detectVerticalDragGestures$5;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DragGestureDetectorKt$detectVerticalDragGestures$5) create((SuspendingPointerInputFilter.PointerEventHandlerCoroutine) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a0  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r13.label
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L2e
            if (r1 == r4) goto L26
            if (r1 == r3) goto L1c
            if (r1 != r2) goto L14
            kotlin.ResultKt.throwOnFailure(r14)
            goto L95
        L14:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L1c:
            kotlin.jvm.internal.Ref$FloatRef r1 = r13.L$1
            java.lang.Object r4 = r13.L$0
            androidx.compose.ui.input.pointer.SuspendingPointerInputFilter$PointerEventHandlerCoroutine r4 = (androidx.compose.ui.input.pointer.SuspendingPointerInputFilter.PointerEventHandlerCoroutine) r4
            kotlin.ResultKt.throwOnFailure(r14)
            goto L64
        L26:
            java.lang.Object r1 = r13.L$0
            androidx.compose.ui.input.pointer.SuspendingPointerInputFilter$PointerEventHandlerCoroutine r1 = (androidx.compose.ui.input.pointer.SuspendingPointerInputFilter.PointerEventHandlerCoroutine) r1
            kotlin.ResultKt.throwOnFailure(r14)
            goto L43
        L2e:
            kotlin.ResultKt.throwOnFailure(r14)
            java.lang.Object r14 = r13.L$0
            androidx.compose.ui.input.pointer.SuspendingPointerInputFilter$PointerEventHandlerCoroutine r14 = (androidx.compose.ui.input.pointer.SuspendingPointerInputFilter.PointerEventHandlerCoroutine) r14
            r13.L$0 = r14
            r13.label = r4
            java.lang.Object r1 = androidx.compose.foundation.gestures.TapGestureDetectorKt.awaitFirstDown$default(r14, r13, r3)
            if (r1 != r0) goto L40
            return r0
        L40:
            r12 = r1
            r1 = r14
            r14 = r12
        L43:
            androidx.compose.ui.input.pointer.PointerInputChange r14 = (androidx.compose.ui.input.pointer.PointerInputChange) r14
            kotlin.jvm.internal.Ref$FloatRef r11 = new kotlin.jvm.internal.Ref$FloatRef
            r11.<init>()
            long r6 = r14.id
            int r8 = r14.type
            androidx.compose.ui.ComposedModifierKt$materialize$result$1 r9 = new androidx.compose.ui.ComposedModifierKt$materialize$result$1
            r9.<init>(r4, r11)
            r13.L$0 = r1
            r13.L$1 = r11
            r13.label = r3
            r5 = r1
            r10 = r13
            java.lang.Object r14 = androidx.compose.foundation.gestures.DragGestureDetectorKt.m23awaitVerticalPointerSlopOrCancellationgDDlDlE(r5, r6, r8, r9, r10)
            if (r14 != r0) goto L62
            return r0
        L62:
            r4 = r1
            r1 = r11
        L64:
            androidx.compose.ui.input.pointer.PointerInputChange r14 = (androidx.compose.ui.input.pointer.PointerInputChange) r14
            if (r14 == 0) goto La5
            androidx.compose.ui.geometry.Offset r5 = new androidx.compose.ui.geometry.Offset
            long r6 = r14.position
            r5.<init>(r6)
            kotlin.jvm.functions.Function1 r6 = r13.$onDragStart
            r6.invoke(r5)
            float r1 = r1.element
            java.lang.Float r5 = new java.lang.Float
            r5.<init>(r1)
            kotlin.jvm.functions.Function2 r1 = r13.$onVerticalDrag
            r1.invoke(r14, r5)
            androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGestures$5$2 r5 = new androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGestures$5$2
            r5.<init>(r3, r1)
            r1 = 0
            r13.L$0 = r1
            r13.L$1 = r1
            r13.label = r2
            long r1 = r14.id
            java.lang.Object r14 = androidx.compose.foundation.gestures.DragGestureDetectorKt.m26verticalDragjO51t88(r4, r1, r5, r13)
            if (r14 != r0) goto L95
            return r0
        L95:
            java.lang.Boolean r14 = (java.lang.Boolean) r14
            boolean r14 = r14.booleanValue()
            if (r14 == 0) goto La0
            kotlin.jvm.functions.Function0 r14 = r13.$onDragEnd
            goto La2
        La0:
            kotlin.jvm.functions.Function0 r14 = r13.$onDragCancel
        La2:
            r14.invoke()
        La5:
            kotlin.Unit r14 = kotlin.Unit.INSTANCE
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.DragGestureDetectorKt$detectVerticalDragGestures$5.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
