package com.github.kr328.clash.app.api;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: loaded from: classes.dex */
public final class Events$events$1 extends SuspendLambda implements Function2 {
    public /* synthetic */ Object L$0;
    public Events L$1;
    public int label;
    public final /* synthetic */ Events this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Events$events$1(Events events, Continuation continuation) {
        super(2, continuation);
        this.this$0 = events;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        Events$events$1 events$events$1 = new Events$events$1(this.this$0, continuation);
        events$events$1.L$0 = obj;
        return events$events$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((Events$events$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:0|2|(1:51)|(4:(1:(1:(1:6)(2:7|8))(7:9|54|10|11|24|25|26))(1:14)|49|20|(1:22)(4:23|24|25|26))|15|16|56|17|52|18|19|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0082, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0083, code lost:
    
        r17 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x008b, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x008c, code lost:
    
        r15 = r15;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0075 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b7 A[RETURN] */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00b5 -> B:16:0x0043). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) throws java.lang.Throwable {
        /*
            r18 = this;
            r1 = r18
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r0 = r1.label
            java.lang.String r3 = "Events finished"
            r4 = 12
            java.lang.String r5 = "Events"
            r6 = 0
            r7 = 2
            r8 = 1
            if (r0 == 0) goto L36
            if (r0 == r8) goto L27
            if (r0 != r7) goto L1f
            com.github.kr328.clash.app.api.Events r0 = r1.L$1
            java.lang.Object r9 = r1.L$0
            kotlinx.coroutines.channels.ProducerScope r9 = (kotlinx.coroutines.channels.ProducerScope) r9
            kotlin.ResultKt.throwOnFailure(r19)
            goto L40
        L1f:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L27:
            com.github.kr328.clash.app.api.Events r9 = r1.L$1
            java.lang.Object r0 = r1.L$0
            r10 = r0
            kotlinx.coroutines.channels.ProducerScope r10 = (kotlinx.coroutines.channels.ProducerScope) r10
            kotlin.ResultKt.throwOnFailure(r19)     // Catch: java.lang.Throwable -> L33
            r15 = r1
            goto L78
        L33:
            r0 = move-exception
            r15 = r1
            goto L87
        L36:
            kotlin.ResultKt.throwOnFailure(r19)
            java.lang.Object r0 = r1.L$0
            r9 = r0
            kotlinx.coroutines.channels.ProducerScope r9 = (kotlinx.coroutines.channels.ProducerScope) r9
            com.github.kr328.clash.app.api.Events r0 = r1.this$0
        L40:
            r15 = r1
            r10 = r9
            r9 = r0
        L43:
            java.lang.String r0 = "Restart events receivers"
            com.github.kr328.clash.misc.Logger.debug$default(r5, r0, r6, r6, r4)     // Catch: java.lang.Exception -> L8b kotlinx.serialization.SerializationException -> Lb8 com.github.kr328.clash.app.api.client.ResponseException -> Lba java.util.concurrent.CancellationException -> Lbc
            com.github.kr328.clash.app.api.API r0 = r9.api     // Catch: java.lang.Throwable -> L82
            com.github.kr328.clash.app.api.client.Http r11 = r0.ws     // Catch: java.lang.Throwable -> L82
            java.lang.String r12 = "/events"
            com.github.kr328.clash.app.api.Events$events$1$1$1 r0 = new com.github.kr328.clash.app.api.Events$events$1$1$1     // Catch: java.lang.Throwable -> L82
            r0.<init>(r10, r6)     // Catch: java.lang.Throwable -> L82
            kotlinx.serialization.json.JsonImpl r13 = com.github.kr328.clash.app.api.client.JsonKt.AppJson     // Catch: java.lang.Throwable -> L82
            r13.getClass()     // Catch: java.lang.Throwable -> L82
            com.github.kr328.clash.app.api.Events$Event$Payload$Companion r13 = com.github.kr328.clash.app.api.Events.Event.Payload.Companion     // Catch: java.lang.Throwable -> L82
            kotlinx.serialization.KSerializer r14 = r13.serializer()     // Catch: java.lang.Throwable -> L82
            kotlinx.serialization.json.JsonElement$Companion r13 = kotlinx.serialization.json.JsonElement.Companion     // Catch: java.lang.Throwable -> L82
            kotlinx.serialization.KSerializer r13 = r13.serializer()     // Catch: java.lang.Throwable -> L82
            r15.L$0 = r10     // Catch: java.lang.Throwable -> L82
            r15.L$1 = r9     // Catch: java.lang.Throwable -> L82
            r15.label = r8     // Catch: java.lang.Throwable -> L82
            r17 = r15
            r15 = r0
            r16 = r17
            java.lang.Object r0 = r11.open(r12, r13, r14, r15, r16)     // Catch: java.lang.Throwable -> L80
            if (r0 != r2) goto L76
            return r2
        L76:
            r15 = r17
        L78:
            com.github.kr328.clash.misc.Logger.debug$default(r5, r3, r6, r6, r4)     // Catch: java.lang.Exception -> L7e kotlinx.serialization.SerializationException -> Lb8 com.github.kr328.clash.app.api.client.ResponseException -> Lba java.util.concurrent.CancellationException -> Lbc
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L7e:
            r0 = move-exception
            goto L94
        L80:
            r0 = move-exception
            goto L85
        L82:
            r0 = move-exception
            r17 = r15
        L85:
            r15 = r17
        L87:
            com.github.kr328.clash.misc.Logger.debug$default(r5, r3, r6, r6, r4)     // Catch: java.lang.Exception -> L7e kotlinx.serialization.SerializationException -> Lb8 com.github.kr328.clash.app.api.client.ResponseException -> Lba java.util.concurrent.CancellationException -> Lbc
            throw r0     // Catch: java.lang.Exception -> L7e kotlinx.serialization.SerializationException -> Lb8 com.github.kr328.clash.app.api.client.ResponseException -> Lba java.util.concurrent.CancellationException -> Lbc
        L8b:
            r0 = move-exception
            r17 = r15
            r15 = r17
            goto L94
        L91:
            r0 = move-exception
            r17 = r15
        L94:
            com.github.kr328.clash.Clash$1$1$1 r11 = new com.github.kr328.clash.Clash$1$1$1
            r12 = 28
            r11.<init>(r12, r0)
            r0 = 4
            java.lang.String r12 = "Retry"
            java.lang.String r13 = "api request failed"
            com.github.kr328.clash.misc.Logger.warn$default(r12, r13, r6, r11, r0)
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.SECONDS
            r11 = 5
            long r11 = r0.toMillis(r11)
            r15.L$0 = r10
            r15.L$1 = r9
            r15.label = r7
            java.lang.Object r0 = kotlin.ResultKt.delay(r11, r15)
            if (r0 != r2) goto L43
            return r2
        Lb8:
            r0 = move-exception
            throw r0
        Lba:
            r0 = move-exception
            throw r0
        Lbc:
            r0 = move-exception
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.app.api.Events$events$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
