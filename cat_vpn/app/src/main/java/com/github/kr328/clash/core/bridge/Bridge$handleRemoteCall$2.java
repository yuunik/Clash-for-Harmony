package com.github.kr328.clash.core.bridge;

import com.github.kr328.clash.core.bridge.Channel;
import java.nio.ByteBuffer;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
public final class Bridge$handleRemoteCall$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ ByteBuffer $data;
    public final /* synthetic */ Channel.FileDescriptor $fd;
    public final /* synthetic */ int $method;
    public final /* synthetic */ Dispatcher$Receiver $receiver;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ Bridge this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Bridge$handleRemoteCall$2(int i, Bridge bridge, Channel.FileDescriptor fileDescriptor, Dispatcher$Receiver dispatcher$Receiver, ByteBuffer byteBuffer, Continuation continuation) {
        super(2, continuation);
        this.this$0 = bridge;
        this.$receiver = dispatcher$Receiver;
        this.$method = i;
        this.$fd = fileDescriptor;
        this.$data = byteBuffer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        Bridge$handleRemoteCall$2 bridge$handleRemoteCall$2 = new Bridge$handleRemoteCall$2(this.$method, this.this$0, this.$fd, this.$receiver, this.$data, continuation);
        bridge$handleRemoteCall$2.L$0 = obj;
        return bridge$handleRemoteCall$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((Bridge$handleRemoteCall$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00d1, code lost:
    
        if (r4 == r2) goto L22;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00c3 A[Catch: Exception -> 0x00c8, TryCatch #1 {Exception -> 0x00c8, blocks: (B:23:0x00d1, B:15:0x0059, B:17:0x00c3, B:20:0x00ca), top: B:38:0x00d1 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00ca A[Catch: Exception -> 0x00c8, TryCatch #1 {Exception -> 0x00c8, blocks: (B:23:0x00d1, B:15:0x0059, B:17:0x00c3, B:20:0x00ca), top: B:38:0x00d1 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00da  */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.lang.Object, kotlinx.coroutines.Deferred] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v15, types: [kotlinx.coroutines.Deferred] */
    /* JADX WARN: Type inference failed for: r0v17 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instruction units count: 277
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.core.bridge.Bridge$handleRemoteCall$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
