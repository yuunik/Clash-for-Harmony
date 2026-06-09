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
public final class Events$events$1$1$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ ProducerScope $$this$channelFlow;
    public /* synthetic */ Object L$0;
    public ReceiveChannel L$1;
    public BufferedChannel.BufferedChannelIterator L$2;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Events$events$1$1$1(ProducerScope producerScope, Continuation continuation) {
        super(2, continuation);
        this.$$this$channelFlow = producerScope;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        Events$events$1$1$1 events$events$1$1$1 = new Events$events$1$1$1(this.$$this$channelFlow, continuation);
        events$events$1$1$1.L$0 = obj;
        return events$events$1$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((Events$events$1$1$1) create((WebSocketSession) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0075 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0082 A[Catch: all -> 0x00ae, TRY_LEAVE, TryCatch #0 {all -> 0x00ae, blocks: (B:10:0x001d, B:25:0x0067, B:29:0x007a, B:31:0x0082, B:38:0x009b, B:43:0x00b0, B:46:0x00cd, B:49:0x00ea, B:19:0x004f, B:22:0x0060), top: B:58:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0107  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x0098 -> B:25:0x0067). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instruction units count: 276
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.app.api.Events$events$1$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
