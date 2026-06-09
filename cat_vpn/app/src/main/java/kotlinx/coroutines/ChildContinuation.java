package kotlinx.coroutines;

import kotlin.Unit;

/* JADX INFO: loaded from: classes.dex */
public final class ChildContinuation extends JobCancellingNode {
    public final CancellableContinuationImpl child;

    public ChildContinuation(CancellableContinuationImpl cancellableContinuationImpl) {
        this.child = cancellableContinuationImpl;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x003b, code lost:
    
        r2 = true;
     */
    @Override // kotlinx.coroutines.JobNode
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void invoke(java.lang.Throwable r9) {
        /*
            r8 = this;
            kotlinx.coroutines.JobSupport r9 = r8.getJob()
            kotlinx.coroutines.CancellableContinuationImpl r0 = r8.child
            java.lang.Throwable r9 = r0.getContinuationCancellationCause(r9)
            boolean r1 = r0.isReusable()
            r2 = 0
            if (r1 != 0) goto L12
            goto L4e
        L12:
            kotlin.coroutines.Continuation r1 = r0.delegate
            kotlinx.coroutines.internal.DispatchedContinuation r1 = (kotlinx.coroutines.internal.DispatchedContinuation) r1
        L16:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r3 = kotlinx.coroutines.internal.DispatchedContinuation._reusableCancellableContinuation$FU
            java.lang.Object r4 = r3.get(r1)
            kotlinx.coroutines.internal.Symbol r5 = kotlin.ResultKt.REUSABLE_CLAIMED
            boolean r6 = kotlin.UnsignedKt.areEqual(r4, r5)
            r7 = 1
            if (r6 == 0) goto L37
        L25:
            boolean r4 = r3.compareAndSet(r1, r5, r9)
            if (r4 == 0) goto L2d
            r3 = r7
            goto L34
        L2d:
            java.lang.Object r4 = r3.get(r1)
            if (r4 == r5) goto L25
            r3 = r2
        L34:
            if (r3 == 0) goto L16
            goto L3b
        L37:
            boolean r5 = r4 instanceof java.lang.Throwable
            if (r5 == 0) goto L3d
        L3b:
            r2 = r7
            goto L4e
        L3d:
            r5 = 0
            boolean r5 = r3.compareAndSet(r1, r4, r5)
            if (r5 == 0) goto L45
            goto L4c
        L45:
            java.lang.Object r5 = r3.get(r1)
            if (r5 == r4) goto L3d
            r7 = r2
        L4c:
            if (r7 == 0) goto L16
        L4e:
            if (r2 == 0) goto L51
            goto L5d
        L51:
            r0.cancel(r9)
            boolean r9 = r0.isReusable()
            if (r9 != 0) goto L5d
            r0.detachChild$kotlinx_coroutines_core()
        L5d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.ChildContinuation.invoke(java.lang.Throwable):void");
    }
}
