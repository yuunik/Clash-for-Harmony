package com.github.kr328.clash.app.api;

import com.github.kr328.clash.app.api.client.WebSocketSession;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.channels.ReceiveChannel;

/* JADX INFO: loaded from: classes.dex */
public final class Connections$countPoll$1$1$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ ProducerScope $$this$channelFlow;
    public /* synthetic */ Object L$0;
    public ReceiveChannel L$1;
    public BufferedChannel.BufferedChannelIterator L$2;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Connections$countPoll$1$1$1(ProducerScope producerScope, Continuation continuation) {
        super(2, continuation);
        this.$$this$channelFlow = producerScope;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        Connections$countPoll$1$1$1 connections$countPoll$1$1$1 = new Connections$countPoll$1$1$1(this.$$this$channelFlow, continuation);
        connections$countPoll$1$1$1.L$0 = obj;
        return connections$countPoll$1$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((Connections$countPoll$1$1$1) create((WebSocketSession) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0051 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0061 A[Catch: all -> 0x007e, TRY_LEAVE, TryCatch #2 {all -> 0x007e, blocks: (B:22:0x0059, B:24:0x0061), top: B:42:0x0059 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0080  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0078 -> B:18:0x0043). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r8.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L31
            if (r1 == r3) goto L20
            if (r1 != r2) goto L18
            kotlinx.coroutines.channels.BufferedChannel$BufferedChannelIterator r1 = r8.L$2
            kotlinx.coroutines.channels.ReceiveChannel r4 = r8.L$1
            java.lang.Object r5 = r8.L$0
            kotlinx.coroutines.channels.ProducerScope r5 = (kotlinx.coroutines.channels.ProducerScope) r5
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L87
            goto L42
        L18:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L20:
            kotlinx.coroutines.channels.BufferedChannel$BufferedChannelIterator r1 = r8.L$2
            kotlinx.coroutines.channels.ReceiveChannel r4 = r8.L$1
            java.lang.Object r5 = r8.L$0
            kotlinx.coroutines.channels.ProducerScope r5 = (kotlinx.coroutines.channels.ProducerScope) r5
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L87
            r6 = r5
            r5 = r4
            r4 = r1
            r1 = r0
            r0 = r8
            goto L59
        L31:
            kotlin.ResultKt.throwOnFailure(r9)
            java.lang.Object r9 = r8.L$0
            com.github.kr328.clash.app.api.client.WebSocketSession r9 = (com.github.kr328.clash.app.api.client.WebSocketSession) r9
            com.github.kr328.clash.app.api.client.WebSocketSession$Impl r9 = (com.github.kr328.clash.app.api.client.WebSocketSession.Impl) r9
            kotlinx.coroutines.channels.ReceiveChannel r4 = r9.receiver
            kotlinx.coroutines.channels.BufferedChannel$BufferedChannelIterator r1 = r4.iterator()     // Catch: java.lang.Throwable -> L87
            kotlinx.coroutines.channels.ProducerScope r5 = r8.$$this$channelFlow
        L42:
            r9 = r8
        L43:
            r9.L$0 = r5     // Catch: java.lang.Throwable -> L87
            r9.L$1 = r4     // Catch: java.lang.Throwable -> L87
            r9.L$2 = r1     // Catch: java.lang.Throwable -> L87
            r9.label = r3     // Catch: java.lang.Throwable -> L87
            java.lang.Object r6 = r1.hasNext(r9)     // Catch: java.lang.Throwable -> L87
            if (r6 != r0) goto L52
            return r0
        L52:
            r7 = r0
            r0 = r9
            r9 = r6
            r6 = r5
            r5 = r4
            r4 = r1
            r1 = r7
        L59:
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch: java.lang.Throwable -> L7e
            boolean r9 = r9.booleanValue()     // Catch: java.lang.Throwable -> L7e
            if (r9 == 0) goto L80
            java.lang.Object r9 = r4.next()     // Catch: java.lang.Throwable -> L7e
            com.github.kr328.clash.app.api.Connections$Count r9 = (com.github.kr328.clash.app.api.Connections$Count) r9     // Catch: java.lang.Throwable -> L7e
            r0.L$0 = r6     // Catch: java.lang.Throwable -> L7e
            r0.L$1 = r5     // Catch: java.lang.Throwable -> L7e
            r0.L$2 = r4     // Catch: java.lang.Throwable -> L7e
            r0.label = r2     // Catch: java.lang.Throwable -> L7e
            kotlinx.coroutines.channels.ProducerCoroutine r6 = (kotlinx.coroutines.channels.ProducerCoroutine) r6     // Catch: java.lang.Throwable -> L7e
            java.lang.Object r9 = r6.send(r9, r0)     // Catch: java.lang.Throwable -> L7e
            if (r9 != r1) goto L78
            return r1
        L78:
            r9 = r0
            r0 = r1
            r1 = r4
            r4 = r5
            r5 = r6
            goto L43
        L7e:
            r9 = move-exception
            goto L89
        L80:
            r9 = 0
            okio.Utf8.cancelConsumed(r5, r9)
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        L87:
            r9 = move-exception
            r5 = r4
        L89:
            throw r9     // Catch: java.lang.Throwable -> L8a
        L8a:
            r0 = move-exception
            okio.Utf8.cancelConsumed(r5, r9)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.app.api.Connections$countPoll$1$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
