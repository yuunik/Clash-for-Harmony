package com.github.kr328.clash.core.bridge;

import androidx.compose.ui.platform.WeakCache;
import kotlin.UnsignedKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.StandaloneCoroutine;
import kotlinx.coroutines.channels.BufferedChannel;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class Bridge implements Handler, AutoCloseable {
    public final WeakCache dispatcher = new WeakCache(9);
    public final StandaloneCoroutine incomingJob;
    public final Handler platform;
    public final Transport transport;

    /* JADX INFO: renamed from: com.github.kr328.clash.core.bridge.Bridge$call$1, reason: invalid class name */
    public final class AnonymousClass1 extends ContinuationImpl {
        public int I$0;
        public AutoCloseable L$0;
        public Object L$1;
        public Dispatcher$Receiver L$2;
        public BufferedChannel.BufferedChannelIterator L$3;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Bridge.this.call(0, null, null, this);
        }
    }

    public Bridge(CoroutineScope coroutineScope, Channel channel, UnsignedKt unsignedKt) {
        this.platform = unsignedKt;
        this.transport = new Transport(channel);
        this.incomingJob = Sui.launch$default(coroutineScope, null, 0, new Bridge$incomingJob$1(this, null), 3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x0134: INVOKE 
  (r7v1 ?? I:com.github.kr328.clash.core.bridge.Bridge$call$2$1)
  (r12v0 ?? I:com.github.kr328.clash.core.bridge.Bridge)
  (r10 I:com.github.kr328.clash.core.bridge.Dispatcher$Receiver)
  (r4 I:int)
  (r8 I:kotlin.coroutines.Continuation)
 DIRECT call: com.github.kr328.clash.core.bridge.Bridge$call$2$1.<init>(com.github.kr328.clash.core.bridge.Bridge, com.github.kr328.clash.core.bridge.Dispatcher$Receiver, int, kotlin.coroutines.Continuation):void A[Catch: all -> 0x0056, MD:(com.github.kr328.clash.core.bridge.Bridge, com.github.kr328.clash.core.bridge.Dispatcher$Receiver, int, kotlin.coroutines.Continuation):void (m)] (LINE:309), block:B:68:0x012f */
    /* JADX WARN: Not initialized variable reg: 11, insn: 0x0137: IPUT (r11 I:java.lang.AutoCloseable), (r2 I:com.github.kr328.clash.core.bridge.Bridge$call$1) A[Catch: all -> 0x0056] (LINE:312) com.github.kr328.clash.core.bridge.Bridge.call.1.L$0 java.lang.AutoCloseable, block:B:68:0x012f */
    /* JADX WARN: Not initialized variable reg: 11, insn: 0x014d: MOVE (r4 I:??[OBJECT, ARRAY]) = (r11 I:??[OBJECT, ARRAY]) (LINE:334), block:B:74:0x014d */
    /* JADX WARN: Not initialized variable reg: 12, insn: 0x0134: INVOKE 
  (r7v1 ?? I:com.github.kr328.clash.core.bridge.Bridge$call$2$1)
  (r12 I:com.github.kr328.clash.core.bridge.Bridge)
  (r10 I:com.github.kr328.clash.core.bridge.Dispatcher$Receiver)
  (r4 I:int)
  (r8 I:kotlin.coroutines.Continuation)
 DIRECT call: com.github.kr328.clash.core.bridge.Bridge$call$2$1.<init>(com.github.kr328.clash.core.bridge.Bridge, com.github.kr328.clash.core.bridge.Dispatcher$Receiver, int, kotlin.coroutines.Continuation):void A[Catch: all -> 0x0056, MD:(com.github.kr328.clash.core.bridge.Bridge, com.github.kr328.clash.core.bridge.Dispatcher$Receiver, int, kotlin.coroutines.Continuation):void (m)] (LINE:309), block:B:68:0x012f */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d3 A[Catch: all -> 0x0056, CancellationException -> 0x0059, TRY_LEAVE, TryCatch #4 {CancellationException -> 0x0059, blocks: (B:21:0x0051, B:40:0x00cb, B:42:0x00d3, B:50:0x00ec, B:51:0x00f1, B:53:0x00f4, B:54:0x00f9, B:55:0x0108, B:56:0x0109, B:60:0x0115, B:61:0x011a, B:62:0x0121, B:63:0x0122, B:64:0x0129, B:37:0x00ae), top: B:85:0x0025, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0122 A[Catch: all -> 0x0056, CancellationException -> 0x0059, TryCatch #4 {CancellationException -> 0x0059, blocks: (B:21:0x0051, B:40:0x00cb, B:42:0x00d3, B:50:0x00ec, B:51:0x00f1, B:53:0x00f4, B:54:0x00f9, B:55:0x0108, B:56:0x0109, B:60:0x0115, B:61:0x011a, B:62:0x0121, B:63:0x0122, B:64:0x0129, B:37:0x00ae), top: B:85:0x0025, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r10v0, types: [com.github.kr328.clash.core.bridge.Dispatcher$Receiver] */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4, types: [com.github.kr328.clash.core.bridge.Dispatcher$Receiver] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v7, types: [java.lang.AutoCloseable] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.AutoCloseable] */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r12v0, types: [com.github.kr328.clash.core.bridge.Bridge] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.AutoCloseable] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v8, types: [com.github.kr328.clash.core.bridge.Dispatcher$Receiver, java.lang.Object] */
    @Override // com.github.kr328.clash.core.bridge.Handler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.io.Serializable call(int r17, java.nio.ByteBuffer r18, com.github.kr328.clash.core.bridge.Channel.FileDescriptor r19, kotlin.coroutines.Continuation r20) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 344
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.core.bridge.Bridge.call(int, java.nio.ByteBuffer, com.github.kr328.clash.core.bridge.Channel$FileDescriptor, kotlin.coroutines.Continuation):java.io.Serializable");
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.incomingJob.cancel(null);
    }
}
