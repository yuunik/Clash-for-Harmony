package com.github.kr328.clash.app.api.client;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ReceiveChannel;
import okhttp3.WebSocket;

/* JADX INFO: loaded from: classes.dex */
public final class WebSocket$openRaw$3$senderJob$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Channel $sender;
    public final /* synthetic */ WebSocket $ws;
    public WebSocket L$0;
    public ReceiveChannel L$1;
    public BufferedChannel.BufferedChannelIterator L$2;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebSocket$openRaw$3$senderJob$1(Continuation continuation, Channel channel, WebSocket webSocket) {
        super(2, continuation);
        this.$sender = channel;
        this.$ws = webSocket;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new WebSocket$openRaw$3$senderJob$1(continuation, this.$sender, this.$ws);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((WebSocket$openRaw$3$senderJob$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0041 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0051 A[Catch: all -> 0x0099, TryCatch #3 {all -> 0x0099, blocks: (B:20:0x0049, B:22:0x0051, B:24:0x005b, B:25:0x006d, B:27:0x0071), top: B:52:0x0049 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008a A[Catch: all -> 0x0097, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0097, blocks: (B:41:0x00a4, B:42:0x00a7, B:29:0x008a, B:39:0x00a2), top: B:49:0x0008, inners: #0 }] */
    /* JADX WARN: Type inference failed for: r0v0, types: [kotlin.coroutines.intrinsics.CoroutineSingletons] */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.github.kr328.clash.app.api.client.WebSocket$openRaw$3$senderJob$1] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0042 -> B:52:0x0049). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) throws java.lang.Throwable {
        /*
            r11 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r11.label
            r2 = 0
            r3 = 1000(0x3e8, float:1.401E-42)
            r4 = 1
            if (r1 == 0) goto L26
            if (r1 != r4) goto L1e
            kotlinx.coroutines.channels.BufferedChannel$BufferedChannelIterator r1 = r11.L$2
            kotlinx.coroutines.channels.ReceiveChannel r5 = r11.L$1
            okhttp3.WebSocket r6 = r11.L$0
            kotlin.ResultKt.throwOnFailure(r12)     // Catch: java.lang.Throwable -> L1b
            r7 = r6
            r6 = r5
            r5 = r1
            r1 = r0
            r0 = r11
            goto L49
        L1b:
            r12 = move-exception
            goto La1
        L1e:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L26:
            kotlin.ResultKt.throwOnFailure(r12)
            kotlinx.coroutines.channels.Channel r5 = r11.$sender     // Catch: java.lang.Throwable -> La8
            okhttp3.WebSocket r12 = r11.$ws     // Catch: java.lang.Throwable -> La8
            kotlinx.coroutines.channels.BufferedChannel$BufferedChannelIterator r1 = r5.iterator()     // Catch: java.lang.Throwable -> L1b
            r6 = r12
            r12 = r11
        L33:
            r12.L$0 = r6     // Catch: java.lang.Throwable -> L9c
            r12.L$1 = r5     // Catch: java.lang.Throwable -> L9c
            r12.L$2 = r1     // Catch: java.lang.Throwable -> L9c
            r12.label = r4     // Catch: java.lang.Throwable -> L9c
            java.lang.Object r7 = r1.hasNext(r12)     // Catch: java.lang.Throwable -> L9c
            if (r7 != r0) goto L42
            return r0
        L42:
            r10 = r0
            r0 = r12
            r12 = r7
            r7 = r6
            r6 = r5
            r5 = r1
            r1 = r10
        L49:
            java.lang.Boolean r12 = (java.lang.Boolean) r12     // Catch: java.lang.Throwable -> L99
            boolean r12 = r12.booleanValue()     // Catch: java.lang.Throwable -> L99
            if (r12 == 0) goto L8a
            java.lang.Object r12 = r5.next()     // Catch: java.lang.Throwable -> L99
            com.github.kr328.clash.app.api.client.WebSocket$Message r12 = (com.github.kr328.clash.app.api.client.WebSocket$Message) r12     // Catch: java.lang.Throwable -> L99
            boolean r8 = r12 instanceof com.github.kr328.clash.app.api.client.WebSocket$Message.Bytes     // Catch: java.lang.Throwable -> L99
            if (r8 == 0) goto L6d
            okio.ByteString r8 = okio.ByteString.EMPTY     // Catch: java.lang.Throwable -> L99
            com.github.kr328.clash.app.api.client.WebSocket$Message$Bytes r12 = (com.github.kr328.clash.app.api.client.WebSocket$Message.Bytes) r12     // Catch: java.lang.Throwable -> L99
            byte[] r12 = r12.bytes     // Catch: java.lang.Throwable -> L99
            okio.ByteString r12 = okio.Options.Companion.of$default(r12)     // Catch: java.lang.Throwable -> L99
            r8 = r7
            okhttp3.internal.ws.RealWebSocket r8 = (okhttp3.internal.ws.RealWebSocket) r8     // Catch: java.lang.Throwable -> L99
            r9 = 2
            r8.send(r9, r12)     // Catch: java.lang.Throwable -> L99
            goto L84
        L6d:
            boolean r8 = r12 instanceof com.github.kr328.clash.app.api.client.WebSocket$Message.Text     // Catch: java.lang.Throwable -> L99
            if (r8 == 0) goto L84
            com.github.kr328.clash.app.api.client.WebSocket$Message$Text r12 = (com.github.kr328.clash.app.api.client.WebSocket$Message.Text) r12     // Catch: java.lang.Throwable -> L99
            java.lang.String r12 = r12.text     // Catch: java.lang.Throwable -> L99
            r8 = r7
            okhttp3.internal.ws.RealWebSocket r8 = (okhttp3.internal.ws.RealWebSocket) r8     // Catch: java.lang.Throwable -> L99
            r8.getClass()     // Catch: java.lang.Throwable -> L99
            okio.ByteString r9 = okio.ByteString.EMPTY     // Catch: java.lang.Throwable -> L99
            okio.ByteString r12 = okio.Options.Companion.encodeUtf8(r12)     // Catch: java.lang.Throwable -> L99
            r8.send(r4, r12)     // Catch: java.lang.Throwable -> L99
        L84:
            r12 = r0
            r0 = r1
            r1 = r5
            r5 = r6
            r6 = r7
            goto L33
        L8a:
            okio.Utf8.cancelConsumed(r6, r2)     // Catch: java.lang.Throwable -> L97
            okhttp3.WebSocket r12 = r0.$ws
            okhttp3.internal.ws.RealWebSocket r12 = (okhttp3.internal.ws.RealWebSocket) r12
            r12.close(r2, r3)
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
        L97:
            r12 = move-exception
            goto Laa
        L99:
            r12 = move-exception
            r5 = r6
            goto La2
        L9c:
            r0 = move-exception
            r10 = r0
            r0 = r12
            r12 = r10
            goto La2
        La1:
            r0 = r11
        La2:
            throw r12     // Catch: java.lang.Throwable -> La3
        La3:
            r1 = move-exception
            okio.Utf8.cancelConsumed(r5, r12)     // Catch: java.lang.Throwable -> L97
            throw r1     // Catch: java.lang.Throwable -> L97
        La8:
            r12 = move-exception
            r0 = r11
        Laa:
            okhttp3.WebSocket r0 = r0.$ws
            okhttp3.internal.ws.RealWebSocket r0 = (okhttp3.internal.ws.RealWebSocket) r0
            r0.close(r2, r3)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.app.api.client.WebSocket$openRaw$3$senderJob$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
