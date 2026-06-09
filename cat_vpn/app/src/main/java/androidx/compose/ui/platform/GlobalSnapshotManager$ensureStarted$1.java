package androidx.compose.ui.platform;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ReceiveChannel;

/* JADX INFO: loaded from: classes.dex */
public final class GlobalSnapshotManager$ensureStarted$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Channel $channel;
    public ReceiveChannel L$0;
    public BufferedChannel.BufferedChannelIterator L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GlobalSnapshotManager$ensureStarted$1(Channel channel, Continuation continuation) {
        super(2, continuation);
        this.$channel = channel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new GlobalSnapshotManager$ensureStarted$1(this.$channel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GlobalSnapshotManager$ensureStarted$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0034 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0043 A[Catch: all -> 0x0077, TryCatch #0 {all -> 0x0077, blocks: (B:16:0x003b, B:18:0x0043, B:19:0x004b, B:27:0x0062, B:29:0x0065, B:32:0x006e, B:33:0x006f, B:20:0x004c, B:22:0x0058), top: B:44:0x003b, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0070  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0035 -> B:44:0x003b). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r7.label
            r2 = 1
            if (r1 == 0) goto L1d
            if (r1 != r2) goto L15
            kotlinx.coroutines.channels.BufferedChannel$BufferedChannelIterator r1 = r7.L$1
            kotlinx.coroutines.channels.ReceiveChannel r3 = r7.L$0
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L79
            r4 = r3
            r3 = r1
            r1 = r0
            r0 = r7
            goto L3b
        L15:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1d:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlinx.coroutines.channels.Channel r3 = r7.$channel
            kotlinx.coroutines.channels.BufferedChannel$BufferedChannelIterator r8 = r3.iterator()     // Catch: java.lang.Throwable -> L79
            r1 = r8
            r8 = r7
        L28:
            r8.L$0 = r3     // Catch: java.lang.Throwable -> L79
            r8.L$1 = r1     // Catch: java.lang.Throwable -> L79
            r8.label = r2     // Catch: java.lang.Throwable -> L79
            java.lang.Object r4 = r1.hasNext(r8)     // Catch: java.lang.Throwable -> L79
            if (r4 != r0) goto L35
            return r0
        L35:
            r6 = r0
            r0 = r8
            r8 = r4
            r4 = r3
            r3 = r1
            r1 = r6
        L3b:
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch: java.lang.Throwable -> L77
            boolean r8 = r8.booleanValue()     // Catch: java.lang.Throwable -> L77
            if (r8 == 0) goto L70
            java.lang.Object r8 = r3.next()     // Catch: java.lang.Throwable -> L77
            kotlin.Unit r8 = (kotlin.Unit) r8     // Catch: java.lang.Throwable -> L77
            java.lang.Object r8 = androidx.compose.runtime.snapshots.SnapshotKt.lock     // Catch: java.lang.Throwable -> L77
            monitor-enter(r8)     // Catch: java.lang.Throwable -> L77
            java.util.concurrent.atomic.AtomicReference r5 = androidx.compose.runtime.snapshots.SnapshotKt.currentGlobalSnapshot     // Catch: java.lang.Throwable -> L6d
            java.lang.Object r5 = r5.get()     // Catch: java.lang.Throwable -> L6d
            androidx.compose.runtime.snapshots.GlobalSnapshot r5 = (androidx.compose.runtime.snapshots.GlobalSnapshot) r5     // Catch: java.lang.Throwable -> L6d
            java.util.Set r5 = r5.modified     // Catch: java.lang.Throwable -> L6d
            if (r5 == 0) goto L61
            boolean r5 = r5.isEmpty()     // Catch: java.lang.Throwable -> L6d
            r5 = r5 ^ r2
            if (r5 != r2) goto L61
            r5 = r2
            goto L62
        L61:
            r5 = 0
        L62:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L77
            if (r5 == 0) goto L68
            androidx.compose.runtime.snapshots.SnapshotKt.access$advanceGlobalSnapshot()     // Catch: java.lang.Throwable -> L77
        L68:
            r8 = r0
            r0 = r1
            r1 = r3
            r3 = r4
            goto L28
        L6d:
            r0 = move-exception
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L77
            throw r0     // Catch: java.lang.Throwable -> L77
        L70:
            r8 = 0
            okio.Utf8.cancelConsumed(r4, r8)
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L77:
            r8 = move-exception
            goto L7b
        L79:
            r8 = move-exception
            r4 = r3
        L7b:
            throw r8     // Catch: java.lang.Throwable -> L7c
        L7c:
            r0 = move-exception
            okio.Utf8.cancelConsumed(r4, r8)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.GlobalSnapshotManager$ensureStarted$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
