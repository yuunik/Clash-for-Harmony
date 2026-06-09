package com.github.kr328.clash.core.bridge;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
public final class Bridge$incomingJob$1 extends SuspendLambda implements Function2 {
    public /* synthetic */ Object L$0;
    public Message L$1;
    public int label;
    public final /* synthetic */ Bridge this$0;

    /* JADX INFO: renamed from: com.github.kr328.clash.core.bridge.Bridge$incomingJob$1$1, reason: invalid class name */
    public final class AnonymousClass1 extends SuspendLambda implements Function2 {
        public final /* synthetic */ Message $msg;
        public final /* synthetic */ Dispatcher$Receiver $receiver;
        public int label;
        public final /* synthetic */ Bridge this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Bridge bridge, Dispatcher$Receiver dispatcher$Receiver, Message message, Continuation continuation) {
            super(2, continuation);
            this.this$0 = bridge;
            this.$receiver = dispatcher$Receiver;
            this.$msg = message;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.this$0, this.$receiver, this.$msg, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x005e A[PHI: r14
  0x005e: PHI (r14v4 com.github.kr328.clash.core.bridge.Channel$FileDescriptor) = 
  (r14v2 com.github.kr328.clash.core.bridge.Channel$FileDescriptor)
  (r14v10 com.github.kr328.clash.core.bridge.Channel$FileDescriptor)
 binds: [B:22:0x005c, B:17:0x0044] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) throws java.io.IOException {
            /*
                r13 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r13.label
                kotlin.Unit r2 = kotlin.Unit.INSTANCE
                r3 = 1
                com.github.kr328.clash.core.bridge.Dispatcher$Receiver r4 = r13.$receiver
                com.github.kr328.clash.core.bridge.Message r5 = r13.$msg
                if (r1 == 0) goto L1b
                if (r1 != r3) goto L13
                kotlin.ResultKt.throwOnFailure(r14)     // Catch: java.lang.Exception -> L47 java.lang.Throwable -> L64
                goto L3f
            L13:
                java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r14.<init>(r0)
                throw r14
            L1b:
                kotlin.ResultKt.throwOnFailure(r14)
                com.github.kr328.clash.core.bridge.Bridge r8 = r13.this$0     // Catch: java.lang.Exception -> L47 java.lang.Throwable -> L64
                com.github.kr328.clash.core.bridge.Dispatcher$Receiver r10 = r13.$receiver     // Catch: java.lang.Exception -> L47 java.lang.Throwable -> L64
                int r7 = r5.method     // Catch: java.lang.Exception -> L47 java.lang.Throwable -> L64
                java.nio.ByteBuffer r11 = r5.data     // Catch: java.lang.Exception -> L47 java.lang.Throwable -> L64
                com.github.kr328.clash.core.bridge.Channel$FileDescriptor r9 = r5.fd     // Catch: java.lang.Exception -> L47 java.lang.Throwable -> L64
                r13.label = r3     // Catch: java.lang.Exception -> L47 java.lang.Throwable -> L64
                r8.getClass()     // Catch: java.lang.Exception -> L47 java.lang.Throwable -> L64
                com.github.kr328.clash.core.bridge.Bridge$handleRemoteCall$2 r14 = new com.github.kr328.clash.core.bridge.Bridge$handleRemoteCall$2     // Catch: java.lang.Exception -> L47 java.lang.Throwable -> L64
                r12 = 0
                r6 = r14
                r6.<init>(r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Exception -> L47 java.lang.Throwable -> L64
                java.lang.Object r14 = kotlin.UnsignedKt.coroutineScope(r14, r13)     // Catch: java.lang.Exception -> L47 java.lang.Throwable -> L64
                if (r14 != r0) goto L3b
                goto L3c
            L3b:
                r14 = r2
            L3c:
                if (r14 != r0) goto L3f
                return r0
            L3f:
                r4.close()
                com.github.kr328.clash.core.bridge.Channel$FileDescriptor r14 = r5.fd
                if (r14 == 0) goto L63
                goto L5e
            L47:
                r14 = move-exception
                java.util.ArrayList r0 = com.github.kr328.clash.misc.Logger.providers     // Catch: java.lang.Throwable -> L64
                java.lang.String r0 = "Bridge"
                java.lang.String r1 = "Handle remote call failed"
                kotlin.collections.AbstractMap$toString$1 r3 = new kotlin.collections.AbstractMap$toString$1     // Catch: java.lang.Throwable -> L64
                r6 = 3
                r3.<init>(r6, r5)     // Catch: java.lang.Throwable -> L64
                com.github.kr328.clash.misc.Logger.log(r6, r0, r1, r14, r3)     // Catch: java.lang.Throwable -> L64
                r4.close()
                com.github.kr328.clash.core.bridge.Channel$FileDescriptor r14 = r5.fd
                if (r14 == 0) goto L63
            L5e:
                com.github.kr328.clash.core.AndroidChannel$AndroidFileDescriptor r14 = (com.github.kr328.clash.core.AndroidChannel.AndroidFileDescriptor) r14
                r14.close()
            L63:
                return r2
            L64:
                r14 = move-exception
                r4.close()
                com.github.kr328.clash.core.bridge.Channel$FileDescriptor r0 = r5.fd
                if (r0 == 0) goto L71
                com.github.kr328.clash.core.AndroidChannel$AndroidFileDescriptor r0 = (com.github.kr328.clash.core.AndroidChannel.AndroidFileDescriptor) r0
                r0.close()
            L71:
                throw r14
            */
            throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.core.bridge.Bridge$incomingJob$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Bridge$incomingJob$1(Bridge bridge, Continuation continuation) {
        super(2, continuation);
        this.this$0 = bridge;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        Bridge$incomingJob$1 bridge$incomingJob$1 = new Bridge$incomingJob$1(this.this$0, continuation);
        bridge$incomingJob$1.L$0 = obj;
        return bridge$incomingJob$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((Bridge$incomingJob$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0043 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0059 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0067 A[Catch: EOFException -> 0x0097, TryCatch #0 {EOFException -> 0x0097, blocks: (B:7:0x0013, B:23:0x005d, B:25:0x0067, B:27:0x006d, B:29:0x0071, B:30:0x0077, B:15:0x0033, B:19:0x0047, B:12:0x0025), top: B:34:0x0007 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x005a -> B:23:0x005d). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) throws java.io.IOException {
        /*
            r11 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r11.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L2b
            if (r1 == r4) goto L21
            if (r1 != r3) goto L19
            com.github.kr328.clash.core.bridge.Message r1 = r11.L$1
            java.lang.Object r5 = r11.L$0
            kotlinx.coroutines.CoroutineScope r5 = (kotlinx.coroutines.CoroutineScope) r5
            kotlin.ResultKt.throwOnFailure(r12)     // Catch: java.io.EOFException -> L97
            r6 = r1
            r1 = r11
            goto L5d
        L19:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L21:
            java.lang.Object r1 = r11.L$0
            kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
            kotlin.ResultKt.throwOnFailure(r12)     // Catch: java.io.EOFException -> L97
            r5 = r1
            r1 = r11
            goto L47
        L2b:
            kotlin.ResultKt.throwOnFailure(r12)
            java.lang.Object r12 = r11.L$0
            kotlinx.coroutines.CoroutineScope r12 = (kotlinx.coroutines.CoroutineScope) r12
            r1 = r11
        L33:
            com.github.kr328.clash.core.bridge.Bridge r5 = r1.this$0     // Catch: java.io.EOFException -> L97
            com.github.kr328.clash.core.bridge.Transport r5 = r5.transport     // Catch: java.io.EOFException -> L97
            r1.L$0 = r12     // Catch: java.io.EOFException -> L97
            r1.L$1 = r2     // Catch: java.io.EOFException -> L97
            r1.label = r4     // Catch: java.io.EOFException -> L97
            java.lang.Object r5 = r5.readMessage(r1)     // Catch: java.io.EOFException -> L97
            if (r5 != r0) goto L44
            return r0
        L44:
            r10 = r5
            r5 = r12
            r12 = r10
        L47:
            com.github.kr328.clash.core.bridge.Message r12 = (com.github.kr328.clash.core.bridge.Message) r12     // Catch: java.io.EOFException -> L97
            com.github.kr328.clash.core.bridge.Bridge r6 = r1.this$0     // Catch: java.io.EOFException -> L97
            androidx.compose.ui.platform.WeakCache r6 = r6.dispatcher     // Catch: java.io.EOFException -> L97
            r1.L$0 = r5     // Catch: java.io.EOFException -> L97
            r1.L$1 = r12     // Catch: java.io.EOFException -> L97
            r1.label = r3     // Catch: java.io.EOFException -> L97
            java.lang.Object r6 = r6.dispatchMessage(r12, r1)     // Catch: java.io.EOFException -> L97
            if (r6 != r0) goto L5a
            return r0
        L5a:
            r10 = r6
            r6 = r12
            r12 = r10
        L5d:
            com.github.kr328.clash.core.bridge.Bridge r7 = r1.this$0     // Catch: java.io.EOFException -> L97
            java.lang.Boolean r12 = (java.lang.Boolean) r12     // Catch: java.io.EOFException -> L97
            boolean r12 = r12.booleanValue()     // Catch: java.io.EOFException -> L97
            if (r12 != 0) goto L95
            com.github.kr328.clash.core.bridge.Message$Type r12 = r6.type     // Catch: java.io.EOFException -> L97
            com.github.kr328.clash.core.bridge.Message$Type r8 = com.github.kr328.clash.core.bridge.Message.Type.Call     // Catch: java.io.EOFException -> L97
            if (r12 == r8) goto L77
            com.github.kr328.clash.core.bridge.Channel$FileDescriptor r12 = r6.fd     // Catch: java.io.EOFException -> L97
            if (r12 == 0) goto L95
            com.github.kr328.clash.core.AndroidChannel$AndroidFileDescriptor r12 = (com.github.kr328.clash.core.AndroidChannel.AndroidFileDescriptor) r12     // Catch: java.io.EOFException -> L97
            r12.close()     // Catch: java.io.EOFException -> L97
            goto L95
        L77:
            androidx.compose.ui.platform.WeakCache r12 = r7.dispatcher     // Catch: java.io.EOFException -> L97
            long r8 = r6.callId     // Catch: java.io.EOFException -> L97
            com.github.kr328.clash.core.bridge.Dispatcher$Receiver r12 = r12.newReceiver(r8)     // Catch: java.io.EOFException -> L97
            kotlin.coroutines.CoroutineContext r8 = r5.getCoroutineContext()     // Catch: java.io.EOFException -> L97
            kotlinx.coroutines.Job r8 = rikka.sui.Sui.getJob(r8)     // Catch: java.io.EOFException -> L97
            kotlinx.coroutines.SupervisorJobImpl r9 = new kotlinx.coroutines.SupervisorJobImpl     // Catch: java.io.EOFException -> L97
            r9.<init>(r8)     // Catch: java.io.EOFException -> L97
            com.github.kr328.clash.core.bridge.Bridge$incomingJob$1$1 r8 = new com.github.kr328.clash.core.bridge.Bridge$incomingJob$1$1     // Catch: java.io.EOFException -> L97
            r8.<init>(r7, r12, r6, r2)     // Catch: java.io.EOFException -> L97
            r12 = 0
            rikka.sui.Sui.launch$default(r5, r9, r12, r8, r3)     // Catch: java.io.EOFException -> L97
        L95:
            r12 = r5
            goto L33
        L97:
            java.lang.String r12 = "Unexpected core dead"
            r0 = 12
            java.lang.String r1 = "Bridge"
            com.github.kr328.clash.misc.Logger.warn$default(r1, r12, r2, r2, r0)
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.core.bridge.Bridge$incomingJob$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
