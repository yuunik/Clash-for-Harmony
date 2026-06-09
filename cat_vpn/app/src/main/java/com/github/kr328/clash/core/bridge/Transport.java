package com.github.kr328.clash.core.bridge;

import com.github.kr328.clash.core.bridge.Channel;
import java.nio.ByteBuffer;
import kotlin.UnsignedKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexImpl;

/* JADX INFO: loaded from: classes.dex */
public final class Transport {
    public final Channel channel;
    public final MutexImpl readLock = UnsignedKt.Mutex$default();
    public final MutexImpl writeLock = UnsignedKt.Mutex$default();

    /* JADX INFO: renamed from: com.github.kr328.clash.core.bridge.Transport$readHeader$1, reason: invalid class name */
    public final class AnonymousClass1 extends ContinuationImpl {
        public ByteBuffer L$0;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Transport.this.readHeader(this);
        }
    }

    /* JADX INFO: renamed from: com.github.kr328.clash.core.bridge.Transport$readMessage$1, reason: invalid class name and case insensitive filesystem */
    public final class C00411 extends ContinuationImpl {
        public Object L$0;
        public Object L$1;
        public Channel.FileDescriptor L$2;
        public ByteBuffer L$3;
        public ByteBuffer L$4;
        public int label;
        public /* synthetic */ Object result;

        public C00411(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Transport.this.readMessage(this);
        }
    }

    /* JADX INFO: renamed from: com.github.kr328.clash.core.bridge.Transport$writeMessage$1, reason: invalid class name and case insensitive filesystem */
    public final class C00421 extends ContinuationImpl {
        public Object L$0;
        public Message L$1;
        public Mutex L$2;
        public int label;
        public /* synthetic */ Object result;

        public C00421(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Transport.this.writeMessage(null, this);
        }
    }

    public Transport(Channel channel) {
        this.channel = channel;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.io.Serializable readHeader(kotlin.coroutines.Continuation r10) throws java.lang.Throwable {
        /*
            r9 = this;
            boolean r0 = r10 instanceof com.github.kr328.clash.core.bridge.Transport.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r10
            com.github.kr328.clash.core.bridge.Transport$readHeader$1 r0 = (com.github.kr328.clash.core.bridge.Transport.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.github.kr328.clash.core.bridge.Transport$readHeader$1 r0 = new com.github.kr328.clash.core.bridge.Transport$readHeader$1
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            java.nio.ByteBuffer r0 = r0.L$0
            kotlin.ResultKt.throwOnFailure(r10)
            goto L57
        L29:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L31:
            kotlin.ResultKt.throwOnFailure(r10)
            r10 = 20
            java.nio.ByteBuffer r10 = java.nio.ByteBuffer.allocate(r10)
            r0.L$0 = r10
            r0.label = r3
            com.github.kr328.clash.core.bridge.Channel r2 = r9.channel
            com.github.kr328.clash.core.AndroidChannel r2 = (com.github.kr328.clash.core.AndroidChannel) r2
            r2.getClass()
            kotlinx.coroutines.scheduling.DefaultIoScheduler r3 = kotlinx.coroutines.Dispatchers.IO
            com.github.kr328.clash.core.AndroidChannel$readFully$2 r4 = new com.github.kr328.clash.core.AndroidChannel$readFully$2
            r5 = 0
            r4.<init>(r10, r2, r5)
            java.lang.Object r0 = rikka.sui.Sui.withContext(r3, r4, r0)
            if (r0 != r1) goto L54
            return r1
        L54:
            r8 = r0
            r0 = r10
            r10 = r8
        L57:
            com.github.kr328.clash.core.bridge.Channel$FileDescriptor r10 = (com.github.kr328.clash.core.bridge.Channel.FileDescriptor) r10
            r0.flip()
            com.github.kr328.clash.core.bridge.Message$Header r7 = new com.github.kr328.clash.core.bridge.Message$Header
            java.util.List r1 = com.github.kr328.clash.core.bridge.Message.Type.all
            int r2 = r0.getInt()
            java.lang.Object r1 = r1.get(r2)
            r2 = r1
            com.github.kr328.clash.core.bridge.Message$Type r2 = (com.github.kr328.clash.core.bridge.Message.Type) r2
            long r3 = r0.getLong()
            int r5 = r0.getInt()
            int r6 = r0.getInt()
            r1 = r7
            r1.<init>(r2, r3, r5, r6)
            kotlin.Pair r0 = new kotlin.Pair
            r0.<init>(r7, r10)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.core.bridge.Transport.readHeader(kotlin.coroutines.Continuation):java.io.Serializable");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00bf A[Catch: all -> 0x003f, TryCatch #1 {all -> 0x003f, blocks: (B:14:0x0038, B:36:0x00bb, B:38:0x00bf, B:39:0x00c4), top: B:48:0x0038 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r0v13, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object readMessage(kotlin.coroutines.Continuation r12) {
        /*
            Method dump skipped, instruction units count: 226
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.core.bridge.Transport.readMessage(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r2v11, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object writeMessage(com.github.kr328.clash.core.bridge.Message r17, kotlin.coroutines.Continuation r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 225
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.core.bridge.Transport.writeMessage(com.github.kr328.clash.core.bridge.Message, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
