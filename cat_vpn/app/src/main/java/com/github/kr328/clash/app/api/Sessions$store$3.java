package com.github.kr328.clash.app.api;

import com.github.kr328.clash.app.api.client.WebSocketSession;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final class Sessions$store$3 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Function1 $onProgressUpdated;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Sessions$store$3(Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.$onProgressUpdated = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        Sessions$store$3 sessions$store$3 = new Sessions$store$3(this.$onProgressUpdated, continuation);
        sessions$store$3.L$0 = obj;
        return sessions$store$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((Sessions$store$3) create((WebSocketSession) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Path cross not found for [B:15:0x0044, B:28:0x0061], limit reached: 29 */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0034 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0035  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0035 -> B:13:0x003a). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) throws com.github.kr328.clash.app.api.client.ResponseException {
        /*
            r7 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r7.label
            r2 = 1
            if (r1 == 0) goto L1c
            if (r1 != r2) goto L14
            java.lang.Object r1 = r7.L$0
            com.github.kr328.clash.app.api.client.WebSocketSession r1 = (com.github.kr328.clash.app.api.client.WebSocketSession) r1
            kotlin.ResultKt.throwOnFailure(r8)
            r3 = r1
            r1 = r0
            r0 = r7
            goto L3a
        L14:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1c:
            kotlin.ResultKt.throwOnFailure(r8)
            java.lang.Object r8 = r7.L$0
            com.github.kr328.clash.app.api.client.WebSocketSession r8 = (com.github.kr328.clash.app.api.client.WebSocketSession) r8
            r1 = r8
            r8 = r7
        L25:
            r3 = r1
            com.github.kr328.clash.app.api.client.WebSocketSession$Impl r3 = (com.github.kr328.clash.app.api.client.WebSocketSession.Impl) r3
            kotlinx.coroutines.channels.ReceiveChannel r3 = r3.receiver
            r8.L$0 = r1
            r8.label = r2
            java.lang.Object r3 = r3.receive(r8)
            if (r3 != r0) goto L35
            return r0
        L35:
            r6 = r0
            r0 = r8
            r8 = r3
            r3 = r1
            r1 = r6
        L3a:
            com.github.kr328.clash.app.api.Sessions$StoreStatus r8 = (com.github.kr328.clash.app.api.Sessions$StoreStatus) r8
            com.github.kr328.clash.app.api.Sessions$StoreStatus$Stage r4 = r8.stage
            int r4 = r4.ordinal()
            if (r4 == 0) goto L61
            if (r4 == r2) goto L61
            r5 = 2
            if (r4 == r5) goto L50
            r8 = 3
            if (r4 == r8) goto L4d
            goto L66
        L4d:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L50:
            com.github.kr328.clash.app.api.client.ResponseException r0 = new com.github.kr328.clash.app.api.client.ResponseException
            com.github.kr328.clash.app.api.client.RemoteError r1 = new com.github.kr328.clash.app.api.client.RemoteError
            java.lang.String r8 = r8.error
            if (r8 != 0) goto L5a
            java.lang.String r8 = "Unknown"
        L5a:
            r1.<init>(r8)
            r0.<init>(r1)
            throw r0
        L61:
            kotlin.jvm.functions.Function1 r4 = r0.$onProgressUpdated
            r4.invoke(r8)
        L66:
            r8 = r0
            r0 = r1
            r1 = r3
            goto L25
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.app.api.Sessions$store$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
