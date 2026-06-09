package com.github.kr328.clash.app.api;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: loaded from: classes.dex */
public final class Connections$countPoll$1 extends SuspendLambda implements Function2 {
    public /* synthetic */ Object L$0;
    public General L$1;
    public int label;
    public final /* synthetic */ General this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Connections$countPoll$1(General general, Continuation continuation) {
        super(2, continuation);
        this.this$0 = general;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        Connections$countPoll$1 connections$countPoll$1 = new Connections$countPoll$1(this.this$0, continuation);
        connections$countPoll$1.L$0 = obj;
        return connections$countPoll$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((Connections$countPoll$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0061 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0092 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0090 -> B:7:0x0017). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) throws com.github.kr328.clash.app.api.client.ResponseException {
        /*
            r13 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r13.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L2e
            if (r1 == r4) goto L21
            if (r1 != r3) goto L19
            com.github.kr328.clash.app.api.General r1 = r13.L$1
            java.lang.Object r5 = r13.L$0
            kotlinx.coroutines.channels.ProducerScope r5 = (kotlinx.coroutines.channels.ProducerScope) r5
            kotlin.ResultKt.throwOnFailure(r14)
            r11 = r13
        L17:
            r14 = r5
            goto L38
        L19:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L21:
            com.github.kr328.clash.app.api.General r1 = r13.L$1
            java.lang.Object r5 = r13.L$0
            kotlinx.coroutines.channels.ProducerScope r5 = (kotlinx.coroutines.channels.ProducerScope) r5
            kotlin.ResultKt.throwOnFailure(r14)     // Catch: java.lang.Exception -> L2b kotlinx.serialization.SerializationException -> L65 com.github.kr328.clash.app.api.client.ResponseException -> L67 java.util.concurrent.CancellationException -> L69
            goto L62
        L2b:
            r14 = move-exception
            r11 = r13
            goto L6f
        L2e:
            kotlin.ResultKt.throwOnFailure(r14)
            java.lang.Object r14 = r13.L$0
            kotlinx.coroutines.channels.ProducerScope r14 = (kotlinx.coroutines.channels.ProducerScope) r14
            com.github.kr328.clash.app.api.General r1 = r13.this$0
            r11 = r13
        L38:
            com.github.kr328.clash.app.api.API r5 = r1.api     // Catch: kotlinx.serialization.SerializationException -> L65 com.github.kr328.clash.app.api.client.ResponseException -> L67 java.util.concurrent.CancellationException -> L69 java.lang.Exception -> L6b
            com.github.kr328.clash.app.api.client.Http r5 = r5.ws     // Catch: kotlinx.serialization.SerializationException -> L65 com.github.kr328.clash.app.api.client.ResponseException -> L67 java.util.concurrent.CancellationException -> L69 java.lang.Exception -> L6b
            java.lang.String r6 = "/connections/count"
            com.github.kr328.clash.app.api.Connections$countPoll$1$1$1 r9 = new com.github.kr328.clash.app.api.Connections$countPoll$1$1$1     // Catch: kotlinx.serialization.SerializationException -> L65 com.github.kr328.clash.app.api.client.ResponseException -> L67 java.util.concurrent.CancellationException -> L69 java.lang.Exception -> L6b
            r9.<init>(r14, r2)     // Catch: kotlinx.serialization.SerializationException -> L65 com.github.kr328.clash.app.api.client.ResponseException -> L67 java.util.concurrent.CancellationException -> L69 java.lang.Exception -> L6b
            kotlinx.serialization.json.JsonImpl r7 = com.github.kr328.clash.app.api.client.JsonKt.AppJson     // Catch: kotlinx.serialization.SerializationException -> L65 com.github.kr328.clash.app.api.client.ResponseException -> L67 java.util.concurrent.CancellationException -> L69 java.lang.Exception -> L6b
            r7.getClass()     // Catch: kotlinx.serialization.SerializationException -> L65 com.github.kr328.clash.app.api.client.ResponseException -> L67 java.util.concurrent.CancellationException -> L69 java.lang.Exception -> L6b
            com.github.kr328.clash.app.api.Connections$Count$Companion r7 = com.github.kr328.clash.app.api.Connections$Count.Companion     // Catch: kotlinx.serialization.SerializationException -> L65 com.github.kr328.clash.app.api.client.ResponseException -> L67 java.util.concurrent.CancellationException -> L69 java.lang.Exception -> L6b
            kotlinx.serialization.KSerializer r8 = r7.serializer()     // Catch: kotlinx.serialization.SerializationException -> L65 com.github.kr328.clash.app.api.client.ResponseException -> L67 java.util.concurrent.CancellationException -> L69 java.lang.Exception -> L6b
            kotlinx.serialization.json.JsonElement$Companion r7 = kotlinx.serialization.json.JsonElement.Companion     // Catch: kotlinx.serialization.SerializationException -> L65 com.github.kr328.clash.app.api.client.ResponseException -> L67 java.util.concurrent.CancellationException -> L69 java.lang.Exception -> L6b
            kotlinx.serialization.KSerializer r7 = r7.serializer()     // Catch: kotlinx.serialization.SerializationException -> L65 com.github.kr328.clash.app.api.client.ResponseException -> L67 java.util.concurrent.CancellationException -> L69 java.lang.Exception -> L6b
            r11.L$0 = r14     // Catch: kotlinx.serialization.SerializationException -> L65 com.github.kr328.clash.app.api.client.ResponseException -> L67 java.util.concurrent.CancellationException -> L69 java.lang.Exception -> L6b
            r11.L$1 = r1     // Catch: kotlinx.serialization.SerializationException -> L65 com.github.kr328.clash.app.api.client.ResponseException -> L67 java.util.concurrent.CancellationException -> L69 java.lang.Exception -> L6b
            r11.label = r4     // Catch: kotlinx.serialization.SerializationException -> L65 com.github.kr328.clash.app.api.client.ResponseException -> L67 java.util.concurrent.CancellationException -> L69 java.lang.Exception -> L6b
            r10 = r11
            java.lang.Object r14 = r5.open(r6, r7, r8, r9, r10)     // Catch: kotlinx.serialization.SerializationException -> L65 com.github.kr328.clash.app.api.client.ResponseException -> L67 java.util.concurrent.CancellationException -> L69 java.lang.Exception -> L6b
            if (r14 != r0) goto L62
            return r0
        L62:
            kotlin.Unit r14 = kotlin.Unit.INSTANCE
            return r14
        L65:
            r14 = move-exception
            goto L93
        L67:
            r14 = move-exception
            goto L94
        L69:
            r14 = move-exception
            goto L95
        L6b:
            r5 = move-exception
            r12 = r5
            r5 = r14
            r14 = r12
        L6f:
            com.github.kr328.clash.Clash$1$1$1 r6 = new com.github.kr328.clash.Clash$1$1$1
            r7 = 28
            r6.<init>(r7, r14)
            r14 = 4
            java.lang.String r7 = "Retry"
            java.lang.String r8 = "api request failed"
            com.github.kr328.clash.misc.Logger.warn$default(r7, r8, r2, r6, r14)
            java.util.concurrent.TimeUnit r14 = java.util.concurrent.TimeUnit.SECONDS
            r6 = 5
            long r6 = r14.toMillis(r6)
            r11.L$0 = r5
            r11.L$1 = r1
            r11.label = r3
            java.lang.Object r14 = kotlin.ResultKt.delay(r6, r11)
            if (r14 != r0) goto L17
            return r0
        L93:
            throw r14
        L94:
            throw r14
        L95:
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.app.api.Connections$countPoll$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
