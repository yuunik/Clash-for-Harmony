package kotlinx.coroutines.flow.internal;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: classes.dex */
public abstract class ChannelFlowOperator extends ChannelFlow {
    public final Flow flow;

    public ChannelFlowOperator(int i, CoroutineContext coroutineContext, BufferOverflow bufferOverflow, Flow flow) {
        super(coroutineContext, i, bufferOverflow);
        this.flow = flow;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x006f  */
    @Override // kotlinx.coroutines.flow.internal.ChannelFlow, kotlinx.coroutines.flow.Flow
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object collect(kotlinx.coroutines.flow.FlowCollector r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            int r2 = r6.capacity
            r3 = -3
            if (r2 != r3) goto L6f
            kotlin.coroutines.CoroutineContext r2 = r8.getContext()
            kotlin.coroutines.CoroutineContext r3 = r6.context
            kotlin.coroutines.CoroutineContext r3 = r2.plus(r3)
            boolean r4 = kotlin.UnsignedKt.areEqual(r3, r2)
            if (r4 == 0) goto L20
            java.lang.Object r7 = r6.flowCollect(r7, r8)
            if (r7 != r0) goto L76
            goto L75
        L20:
            kotlin.UInt$Companion r4 = kotlin.UInt.Companion.$$INSTANCE
            kotlin.coroutines.CoroutineContext$Element r5 = r3.get(r4)
            kotlin.coroutines.CoroutineContext$Element r2 = r2.get(r4)
            boolean r2 = kotlin.UnsignedKt.areEqual(r5, r2)
            if (r2 == 0) goto L6f
            kotlin.coroutines.CoroutineContext r2 = r8.getContext()
            boolean r4 = r7 instanceof kotlinx.coroutines.flow.internal.SendingCollector
            if (r4 == 0) goto L3a
            r4 = 1
            goto L3c
        L3a:
            boolean r4 = r7 instanceof kotlinx.coroutines.flow.internal.NopCollector
        L3c:
            if (r4 == 0) goto L3f
            goto L45
        L3f:
            kotlinx.coroutines.flow.DistinctFlowImpl$collect$2 r4 = new kotlinx.coroutines.flow.DistinctFlowImpl$collect$2
            r4.<init>(r7, r2)
            r7 = r4
        L45:
            kotlinx.coroutines.flow.internal.ChannelFlowOperator$collectWithContextUndispatched$2 r2 = new kotlinx.coroutines.flow.internal.ChannelFlowOperator$collectWithContextUndispatched$2
            r4 = 0
            r2.<init>(r6, r4)
            java.lang.Object r4 = androidx.compose.ui.ActualKt.threadContextElements(r3)
            java.lang.Object r4 = androidx.compose.ui.ActualKt.updateThreadContext(r3, r4)
            kotlinx.coroutines.flow.internal.StackFrameContinuation r5 = new kotlinx.coroutines.flow.internal.StackFrameContinuation     // Catch: java.lang.Throwable -> L6a
            r5.<init>(r8, r3)     // Catch: java.lang.Throwable -> L6a
            r8 = 2
            okio.Utf8.beforeCheckcastToFunctionOfArity(r8, r2)     // Catch: java.lang.Throwable -> L6a
            java.lang.Object r7 = r2.invoke(r7, r5)     // Catch: java.lang.Throwable -> L6a
            androidx.compose.ui.ActualKt.restoreThreadContext(r3, r4)
            if (r7 != r0) goto L66
            goto L67
        L66:
            r7 = r1
        L67:
            if (r7 != r0) goto L76
            goto L75
        L6a:
            r7 = move-exception
            androidx.compose.ui.ActualKt.restoreThreadContext(r3, r4)
            throw r7
        L6f:
            java.lang.Object r7 = super.collect(r7, r8)
            if (r7 != r0) goto L76
        L75:
            r1 = r7
        L76:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.internal.ChannelFlowOperator.collect(kotlinx.coroutines.flow.FlowCollector, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    public final Object collectTo(ProducerScope producerScope, Continuation continuation) {
        Object objFlowCollect = flowCollect(new SendingCollector(producerScope), continuation);
        return objFlowCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objFlowCollect : Unit.INSTANCE;
    }

    public abstract Object flowCollect(FlowCollector flowCollector, Continuation continuation);

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    public final String toString() {
        return this.flow + " -> " + super.toString();
    }
}
