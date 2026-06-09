package com.github.kr328.clash.app.api.client;

import com.github.kr328.clash.app.api.client.WebSocketSession;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.serialization.KSerializer;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class WebSocket$open$3 extends SuspendLambda implements Function2 {
    public final /* synthetic */ KSerializer $rxSerializer;
    public final /* synthetic */ Function2 $session;
    public final /* synthetic */ KSerializer $txSerializer;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX INFO: renamed from: com.github.kr328.clash.app.api.client.WebSocket$open$3$1, reason: invalid class name */
    public final class AnonymousClass1 extends SuspendLambda implements Function2 {
        public final /* synthetic */ WebSocketSession $$this$openRaw;
        public final /* synthetic */ Channel $rx;
        public final /* synthetic */ KSerializer $rxSerializer;
        public Channel L$0;
        public KSerializer L$1;
        public ReceiveChannel L$2;
        public BufferedChannel.BufferedChannelIterator L$3;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(WebSocketSession webSocketSession, Continuation continuation, Channel channel, KSerializer kSerializer) {
            super(2, continuation);
            this.$$this$openRaw = webSocketSession;
            this.$rx = channel;
            this.$rxSerializer = kSerializer;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$$this$openRaw, continuation, this.$rx, this.$rxSerializer);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:26:0x0065 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0066  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x0074 A[Catch: all -> 0x00a0, TryCatch #0 {all -> 0x00a0, blocks: (B:24:0x0055, B:28:0x006c, B:30:0x0074, B:32:0x007e, B:37:0x00a2, B:39:0x00a6), top: B:58:0x0055 }] */
        /* JADX WARN: Removed duplicated region for block: B:43:0x00c4  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x00c1 -> B:14:0x002e). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                Method dump skipped, instruction units count: 225
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.app.api.client.WebSocket$open$3.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.github.kr328.clash.app.api.client.WebSocket$open$3$2, reason: invalid class name */
    public final class AnonymousClass2 extends SuspendLambda implements Function2 {
        public final /* synthetic */ WebSocketSession $$this$openRaw;
        public final /* synthetic */ Channel $tx;
        public final /* synthetic */ KSerializer $txSerializer;
        public WebSocketSession L$0;
        public KSerializer L$1;
        public ReceiveChannel L$2;
        public BufferedChannel.BufferedChannelIterator L$3;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(WebSocketSession webSocketSession, Continuation continuation, Channel channel, KSerializer kSerializer) {
            super(2, continuation);
            this.$tx = channel;
            this.$$this$openRaw = webSocketSession;
            this.$txSerializer = kSerializer;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$$this$openRaw, continuation, this.$tx, this.$txSerializer);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x0053 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:24:0x0054  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0063 A[Catch: all -> 0x009b, TRY_LEAVE, TryCatch #5 {all -> 0x009b, blocks: (B:25:0x005b, B:27:0x0063), top: B:61:0x005b }] */
        /* JADX WARN: Removed duplicated region for block: B:31:0x008b  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0088 -> B:9:0x0019). Please report as a decompilation issue!!! */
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
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L35
                if (r1 == r3) goto L25
                if (r1 != r2) goto L1d
                kotlinx.coroutines.channels.BufferedChannel$BufferedChannelIterator r1 = r13.L$3
                kotlinx.coroutines.channels.ReceiveChannel r4 = r13.L$2
                kotlinx.serialization.KSerializer r5 = r13.L$1
                com.github.kr328.clash.app.api.client.WebSocketSession r6 = r13.L$0
                kotlin.ResultKt.throwOnFailure(r14)     // Catch: java.lang.Throwable -> L32
                r14 = r6
                r6 = r13
            L19:
                r11 = r5
                r5 = r1
                r1 = r11
                goto L43
            L1d:
                java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r14.<init>(r0)
                throw r14
            L25:
                kotlinx.coroutines.channels.BufferedChannel$BufferedChannelIterator r1 = r13.L$3
                kotlinx.coroutines.channels.ReceiveChannel r4 = r13.L$2
                kotlinx.serialization.KSerializer r5 = r13.L$1
                com.github.kr328.clash.app.api.client.WebSocketSession r6 = r13.L$0
                kotlin.ResultKt.throwOnFailure(r14)     // Catch: java.lang.Throwable -> L32
                r7 = r13
                goto L5b
            L32:
                r14 = move-exception
                goto La0
            L35:
                kotlin.ResultKt.throwOnFailure(r14)
                kotlinx.coroutines.channels.Channel r4 = r13.$tx     // Catch: java.lang.Exception -> Laa
                com.github.kr328.clash.app.api.client.WebSocketSession r14 = r13.$$this$openRaw     // Catch: java.lang.Exception -> Laa
                kotlinx.serialization.KSerializer r1 = r13.$txSerializer     // Catch: java.lang.Exception -> Laa
                kotlinx.coroutines.channels.BufferedChannel$BufferedChannelIterator r5 = r4.iterator()     // Catch: java.lang.Throwable -> L32
                r6 = r13
            L43:
                r6.L$0 = r14     // Catch: java.lang.Throwable -> L9e
                r6.L$1 = r1     // Catch: java.lang.Throwable -> L9e
                r6.L$2 = r4     // Catch: java.lang.Throwable -> L9e
                r6.L$3 = r5     // Catch: java.lang.Throwable -> L9e
                r6.label = r3     // Catch: java.lang.Throwable -> L9e
                java.lang.Object r7 = r5.hasNext(r6)     // Catch: java.lang.Throwable -> L9e
                if (r7 != r0) goto L54
                return r0
            L54:
                r11 = r6
                r6 = r14
                r14 = r7
                r7 = r11
                r12 = r5
                r5 = r1
                r1 = r12
            L5b:
                java.lang.Boolean r14 = (java.lang.Boolean) r14     // Catch: java.lang.Throwable -> L9b
                boolean r14 = r14.booleanValue()     // Catch: java.lang.Throwable -> L9b
                if (r14 == 0) goto L8b
                java.lang.Object r14 = r1.next()     // Catch: java.lang.Throwable -> L9b
                r8 = r6
                com.github.kr328.clash.app.api.client.WebSocketSession$Impl r8 = (com.github.kr328.clash.app.api.client.WebSocketSession.Impl) r8     // Catch: java.lang.Throwable -> L9b
                kotlinx.coroutines.channels.SendChannel r8 = r8.sender     // Catch: java.lang.Throwable -> L9b
                com.github.kr328.clash.app.api.client.WebSocket$Message$Text r9 = new com.github.kr328.clash.app.api.client.WebSocket$Message$Text     // Catch: java.lang.Throwable -> L9b
                kotlinx.serialization.json.JsonImpl r10 = com.github.kr328.clash.app.api.client.JsonKt.AppJson     // Catch: java.lang.Throwable -> L9b
                java.lang.String r14 = r10.encodeToString(r5, r14)     // Catch: java.lang.Throwable -> L9b
                r9.<init>(r14)     // Catch: java.lang.Throwable -> L9b
                r7.L$0 = r6     // Catch: java.lang.Throwable -> L9b
                r7.L$1 = r5     // Catch: java.lang.Throwable -> L9b
                r7.L$2 = r4     // Catch: java.lang.Throwable -> L9b
                r7.L$3 = r1     // Catch: java.lang.Throwable -> L9b
                r7.label = r2     // Catch: java.lang.Throwable -> L9b
                java.lang.Object r14 = r8.send(r9, r7)     // Catch: java.lang.Throwable -> L9b
                if (r14 != r0) goto L88
                return r0
            L88:
                r14 = r6
                r6 = r7
                goto L19
            L8b:
                r14 = 0
                okio.Utf8.cancelConsumed(r4, r14)     // Catch: java.lang.Exception -> L99
                com.github.kr328.clash.app.api.client.WebSocketSession r0 = r7.$$this$openRaw     // Catch: java.lang.Exception -> L99
                com.github.kr328.clash.app.api.client.WebSocketSession$Impl r0 = (com.github.kr328.clash.app.api.client.WebSocketSession.Impl) r0     // Catch: java.lang.Exception -> L99
                kotlinx.coroutines.channels.SendChannel r0 = r0.sender     // Catch: java.lang.Exception -> L99
                r0.close(r14)     // Catch: java.lang.Exception -> L99
                goto Lb5
            L99:
                r14 = move-exception
                goto Lac
            L9b:
                r14 = move-exception
                r6 = r7
                goto La1
            L9e:
                r14 = move-exception
                goto La1
            La0:
                r6 = r13
            La1:
                throw r14     // Catch: java.lang.Throwable -> La2
            La2:
                r0 = move-exception
                okio.Utf8.cancelConsumed(r4, r14)     // Catch: java.lang.Exception -> La7
                throw r0     // Catch: java.lang.Exception -> La7
            La7:
                r14 = move-exception
                r7 = r6
                goto Lac
            Laa:
                r14 = move-exception
                r7 = r13
            Lac:
                com.github.kr328.clash.app.api.client.WebSocketSession r0 = r7.$$this$openRaw
                com.github.kr328.clash.app.api.client.WebSocketSession$Impl r0 = (com.github.kr328.clash.app.api.client.WebSocketSession.Impl) r0
                kotlinx.coroutines.channels.SendChannel r0 = r0.sender
                r0.close(r14)
            Lb5:
                kotlin.Unit r14 = kotlin.Unit.INSTANCE
                return r14
            */
            throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.app.api.client.WebSocket$open$3.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebSocket$open$3(KSerializer kSerializer, KSerializer kSerializer2, Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.$rxSerializer = kSerializer;
        this.$txSerializer = kSerializer2;
        this.$session = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        WebSocket$open$3 webSocket$open$3 = new WebSocket$open$3(this.$rxSerializer, this.$txSerializer, this.$session, continuation);
        webSocket$open$3.L$0 = obj;
        return webSocket$open$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((WebSocket$open$3) create((WebSocketSession) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            WebSocketSession webSocketSession = (WebSocketSession) this.L$0;
            BufferedChannel bufferedChannelChannel$default = UnsignedKt.Channel$default(1, null, 6);
            BufferedChannel bufferedChannelChannel$default2 = UnsignedKt.Channel$default(1, null, 6);
            Sui.launch$default(webSocketSession, null, 0, new AnonymousClass1(webSocketSession, null, bufferedChannelChannel$default, this.$rxSerializer), 3);
            Sui.launch$default(webSocketSession, null, 0, new AnonymousClass2(webSocketSession, null, bufferedChannelChannel$default2, this.$txSerializer), 3);
            WebSocketSession.Impl impl = new WebSocketSession.Impl(webSocketSession, bufferedChannelChannel$default2, bufferedChannelChannel$default);
            this.label = 1;
            obj = this.$session.invoke(impl, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
