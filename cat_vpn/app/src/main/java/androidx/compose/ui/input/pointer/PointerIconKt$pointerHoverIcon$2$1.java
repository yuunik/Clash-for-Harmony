package androidx.compose.ui.input.pointer;

import androidx.compose.ui.input.pointer.SuspendingPointerInputFilter;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final class PointerIconKt$pointerHoverIcon$2$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ boolean $overrideDescendants;
    public final /* synthetic */ PointerIconService $pointerIconService;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX INFO: renamed from: androidx.compose.ui.input.pointer.PointerIconKt$pointerHoverIcon$2$1$1, reason: invalid class name */
    public final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2 {
        public final /* synthetic */ boolean $overrideDescendants;
        public final /* synthetic */ PointerIconService $pointerIconService;
        public /* synthetic */ Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(boolean z, PointerIconService pointerIconService, PointerIcon pointerIcon, Continuation continuation) {
            super(2, continuation);
            this.$overrideDescendants = z;
            this.$pointerIconService = pointerIconService;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$overrideDescendants, this.$pointerIconService, null, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((SuspendingPointerInputFilter.PointerEventHandlerCoroutine) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Path cross not found for [B:22:0x004d, B:25:0x0063], limit reached: 33 */
        /* JADX WARN: Removed duplicated region for block: B:11:0x002a  */
        /* JADX WARN: Removed duplicated region for block: B:12:0x002d  */
        /* JADX WARN: Removed duplicated region for block: B:15:0x0039 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:16:0x003a  */
        /* JADX WARN: Removed duplicated region for block: B:19:0x0048  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x004a  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x0069  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x003a -> B:17:0x0040). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                r12 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r12.label
                r2 = 1
                if (r1 == 0) goto L1d
                if (r1 != r2) goto L15
                java.lang.Object r1 = r12.L$0
                androidx.compose.ui.input.pointer.SuspendingPointerInputFilter$PointerEventHandlerCoroutine r1 = (androidx.compose.ui.input.pointer.SuspendingPointerInputFilter.PointerEventHandlerCoroutine) r1
                kotlin.ResultKt.throwOnFailure(r13)
                r3 = r2
                r2 = r1
                r1 = r0
                r0 = r12
                goto L40
            L15:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r0)
                throw r13
            L1d:
                kotlin.ResultKt.throwOnFailure(r13)
                java.lang.Object r13 = r12.L$0
                androidx.compose.ui.input.pointer.SuspendingPointerInputFilter$PointerEventHandlerCoroutine r13 = (androidx.compose.ui.input.pointer.SuspendingPointerInputFilter.PointerEventHandlerCoroutine) r13
                r1 = r13
                r13 = r12
            L26:
                boolean r3 = r13.$overrideDescendants
                if (r3 == 0) goto L2d
                androidx.compose.ui.input.pointer.PointerEventPass r3 = androidx.compose.ui.input.pointer.PointerEventPass.Main
                goto L2f
            L2d:
                androidx.compose.ui.input.pointer.PointerEventPass r3 = androidx.compose.ui.input.pointer.PointerEventPass.Initial
            L2f:
                r13.L$0 = r1
                r13.label = r2
                java.lang.Object r3 = r1.awaitPointerEvent(r3, r13)
                if (r3 != r0) goto L3a
                return r0
            L3a:
                r11 = r0
                r0 = r13
                r13 = r3
                r3 = r2
                r2 = r1
                r1 = r11
            L40:
                androidx.compose.ui.input.pointer.PointerEvent r13 = (androidx.compose.ui.input.pointer.PointerEvent) r13
                int r4 = r13.type
                r5 = 2
                r6 = 0
                if (r4 != r5) goto L4a
                r4 = r3
                goto L4b
            L4a:
                r4 = r6
            L4b:
                if (r4 == 0) goto L63
                java.util.List r4 = r13.changes
                java.lang.Object r4 = r4.get(r6)
                androidx.compose.ui.input.pointer.PointerInputChange r4 = (androidx.compose.ui.input.pointer.PointerInputChange) r4
                androidx.compose.ui.input.pointer.SuspendingPointerInputFilter r5 = androidx.compose.ui.input.pointer.SuspendingPointerInputFilter.this
                long r7 = r5.boundsSize
                long r9 = androidx.compose.ui.geometry.Size.Zero
                boolean r4 = okio.Utf8.m637isOutOfBoundsjwHxaWs(r4, r7, r9)
                if (r4 == 0) goto L63
                r4 = r3
                goto L64
            L63:
                r4 = r6
            L64:
                int r13 = r13.type
                r5 = 5
                if (r13 != r5) goto L6a
                r6 = r3
            L6a:
                if (r6 != 0) goto L77
                if (r4 != 0) goto L77
                androidx.compose.ui.input.pointer.PointerIconService r13 = r0.$pointerIconService
                androidx.compose.ui.platform.AndroidComposeView$pointerIconService$1 r13 = (androidx.compose.ui.platform.AndroidComposeView$pointerIconService$1) r13
                androidx.compose.ui.platform.AndroidComposeView r13 = r13.this$0
                r13.getClass()
            L77:
                r13 = r0
                r0 = r1
                r1 = r2
                r2 = r3
                goto L26
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.input.pointer.PointerIconKt$pointerHoverIcon$2$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PointerIconKt$pointerHoverIcon$2$1(boolean z, PointerIconService pointerIconService, PointerIcon pointerIcon, Continuation continuation) {
        super(2, continuation);
        this.$overrideDescendants = z;
        this.$pointerIconService = pointerIconService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        PointerIconKt$pointerHoverIcon$2$1 pointerIconKt$pointerHoverIcon$2$1 = new PointerIconKt$pointerHoverIcon$2$1(this.$overrideDescendants, this.$pointerIconService, null, continuation);
        pointerIconKt$pointerHoverIcon$2$1.L$0 = obj;
        return pointerIconKt$pointerHoverIcon$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PointerIconKt$pointerHoverIcon$2$1) create((PointerInputScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            PointerInputScope pointerInputScope = (PointerInputScope) this.L$0;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$overrideDescendants, this.$pointerIconService, null, null);
            this.label = 1;
            if (((SuspendingPointerInputFilter) pointerInputScope).awaitPointerEventScope(anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
