package com.github.kr328.clash.core.bridge;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final class Bridge$handleRemoteCall$2$quit$1$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ int $method;
    public final /* synthetic */ Dispatcher$Receiver $receiver;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ Bridge this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Bridge$handleRemoteCall$2$quit$1$2(Bridge bridge, Dispatcher$Receiver dispatcher$Receiver, int i, Continuation continuation) {
        super(2, continuation);
        this.this$0 = bridge;
        this.$receiver = dispatcher$Receiver;
        this.$method = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        Bridge$handleRemoteCall$2$quit$1$2 bridge$handleRemoteCall$2$quit$1$2 = new Bridge$handleRemoteCall$2$quit$1$2(this.this$0, this.$receiver, this.$method, continuation);
        bridge$handleRemoteCall$2$quit$1$2.L$0 = obj;
        return bridge$handleRemoteCall$2$quit$1$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((Bridge$handleRemoteCall$2$quit$1$2) create((Pair) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0062  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) throws java.lang.Throwable {
        /*
            r12 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r12.label
            r2 = 1
            if (r1 == 0) goto L1b
            if (r1 != r2) goto L13
            java.lang.Object r0 = r12.L$0
            kotlin.Pair r0 = (kotlin.Pair) r0
            kotlin.ResultKt.throwOnFailure(r13)     // Catch: java.lang.Throwable -> L11
            goto L4a
        L11:
            r13 = move-exception
            goto L5c
        L13:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L1b:
            kotlin.ResultKt.throwOnFailure(r13)
            java.lang.Object r13 = r12.L$0
            kotlin.Pair r13 = (kotlin.Pair) r13
            com.github.kr328.clash.core.bridge.Bridge r1 = r12.this$0     // Catch: java.lang.Throwable -> L58
            com.github.kr328.clash.core.bridge.Transport r1 = r1.transport     // Catch: java.lang.Throwable -> L58
            com.github.kr328.clash.core.bridge.Message r10 = new com.github.kr328.clash.core.bridge.Message     // Catch: java.lang.Throwable -> L58
            com.github.kr328.clash.core.bridge.Message$Type r4 = com.github.kr328.clash.core.bridge.Message.Type.Done     // Catch: java.lang.Throwable -> L58
            com.github.kr328.clash.core.bridge.Dispatcher$Receiver r3 = r12.$receiver     // Catch: java.lang.Throwable -> L58
            long r5 = r3.callId     // Catch: java.lang.Throwable -> L58
            int r7 = r12.$method     // Catch: java.lang.Throwable -> L58
            java.lang.Object r3 = r13.second     // Catch: java.lang.Throwable -> L58
            r8 = r3
            com.github.kr328.clash.core.bridge.Channel$FileDescriptor r8 = (com.github.kr328.clash.core.bridge.Channel.FileDescriptor) r8     // Catch: java.lang.Throwable -> L58
            java.lang.Object r3 = r13.first     // Catch: java.lang.Throwable -> L58
            r9 = r3
            java.nio.ByteBuffer r9 = (java.nio.ByteBuffer) r9     // Catch: java.lang.Throwable -> L58
            r3 = r10
            r3.<init>(r4, r5, r7, r8, r9)     // Catch: java.lang.Throwable -> L58
            r12.L$0 = r13     // Catch: java.lang.Throwable -> L58
            r12.label = r2     // Catch: java.lang.Throwable -> L58
            java.lang.Object r1 = r1.writeMessage(r10, r12)     // Catch: java.lang.Throwable -> L58
            if (r1 != r0) goto L49
            return r0
        L49:
            r0 = r13
        L4a:
            java.lang.Object r13 = r0.second
            com.github.kr328.clash.core.bridge.Channel$FileDescriptor r13 = (com.github.kr328.clash.core.bridge.Channel.FileDescriptor) r13
            if (r13 == 0) goto L55
            com.github.kr328.clash.core.AndroidChannel$AndroidFileDescriptor r13 = (com.github.kr328.clash.core.AndroidChannel.AndroidFileDescriptor) r13
            r13.close()
        L55:
            java.lang.Boolean r13 = java.lang.Boolean.TRUE
            return r13
        L58:
            r0 = move-exception
            r11 = r0
            r0 = r13
            r13 = r11
        L5c:
            java.lang.Object r0 = r0.second
            com.github.kr328.clash.core.bridge.Channel$FileDescriptor r0 = (com.github.kr328.clash.core.bridge.Channel.FileDescriptor) r0
            if (r0 == 0) goto L67
            com.github.kr328.clash.core.AndroidChannel$AndroidFileDescriptor r0 = (com.github.kr328.clash.core.AndroidChannel.AndroidFileDescriptor) r0
            r0.close()
        L67:
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.core.bridge.Bridge$handleRemoteCall$2$quit$1$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
