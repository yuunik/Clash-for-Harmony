package com.github.kr328.clash.events;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.core.content.ContextCompat$Api23Impl;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public final class NetworkObserver$preferNetwork$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Context $context;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetworkObserver$preferNetwork$1(Context context, Continuation continuation) {
        super(2, continuation);
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        NetworkObserver$preferNetwork$1 networkObserver$preferNetwork$1 = new NetworkObserver$preferNetwork$1(this.$context, continuation);
        networkObserver$preferNetwork$1.L$0 = obj;
        return networkObserver$preferNetwork$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NetworkObserver$preferNetwork$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final ProducerScope producerScope = (ProducerScope) this.L$0;
            final ConnectivityManager connectivityManager = (ConnectivityManager) ContextCompat$Api23Impl.getSystemService(this.$context, ConnectivityManager.class);
            ConnectivityManager.NetworkCallback networkCallback = new ConnectivityManager.NetworkCallback() { // from class: com.github.kr328.clash.events.NetworkObserver$preferNetwork$1$callback$1
                public final ArrayList networks = new ArrayList();

                /* JADX WARN: Removed duplicated region for block: B:20:0x005e  */
                /* JADX WARN: Removed duplicated region for block: B:27:0x0082 A[EDGE_INSN: B:40:0x0082->B:27:0x0082 BREAK  A[LOOP:2: B:21:0x0065->B:26:0x007f]] */
                /* JADX WARN: Removed duplicated region for block: B:29:0x0085  */
                @Override // android.net.ConnectivityManager.NetworkCallback
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final void onAvailable(android.net.Network r12) {
                    /*
                        r11 = this;
                        java.util.ArrayList r0 = r11.networks
                        r0.add(r12)
                        java.util.Iterator r12 = r0.iterator()
                        boolean r0 = r12.hasNext()
                        if (r0 != 0) goto L12
                        r12 = 0
                        goto L8e
                    L12:
                        java.lang.Object r0 = r12.next()
                        boolean r1 = r12.hasNext()
                        if (r1 != 0) goto L1f
                    L1c:
                        r12 = r0
                        goto L8e
                    L1f:
                        r1 = r0
                        android.net.Network r1 = (android.net.Network) r1
                        android.net.ConnectivityManager r2 = r1
                        android.net.NetworkCapabilities r1 = r2.getNetworkCapabilities(r1)
                        r3 = 0
                        r4 = -1
                        if (r1 == 0) goto L50
                        kotlin.collections.builders.ListBuilder r5 = com.github.kr328.clash.events.NetworkObserver.TransportPriorities
                        java.util.Iterator r5 = r5.iterator()
                        r6 = r3
                    L33:
                        r7 = r5
                        kotlin.collections.builders.ListBuilder$Itr r7 = (kotlin.collections.builders.ListBuilder.Itr) r7
                        boolean r8 = r7.hasNext()
                        if (r8 == 0) goto L50
                        java.lang.Object r7 = r7.next()
                        java.lang.Number r7 = (java.lang.Number) r7
                        int r7 = r7.intValue()
                        boolean r7 = r1.hasTransport(r7)
                        if (r7 == 0) goto L4d
                        goto L51
                    L4d:
                        int r6 = r6 + 1
                        goto L33
                    L50:
                        r6 = r4
                    L51:
                        java.lang.Object r1 = r12.next()
                        r5 = r1
                        android.net.Network r5 = (android.net.Network) r5
                        android.net.NetworkCapabilities r5 = r2.getNetworkCapabilities(r5)
                        if (r5 == 0) goto L82
                        kotlin.collections.builders.ListBuilder r7 = com.github.kr328.clash.events.NetworkObserver.TransportPriorities
                        java.util.Iterator r7 = r7.iterator()
                        r8 = r3
                    L65:
                        r9 = r7
                        kotlin.collections.builders.ListBuilder$Itr r9 = (kotlin.collections.builders.ListBuilder.Itr) r9
                        boolean r10 = r9.hasNext()
                        if (r10 == 0) goto L82
                        java.lang.Object r9 = r9.next()
                        java.lang.Number r9 = (java.lang.Number) r9
                        int r9 = r9.intValue()
                        boolean r9 = r5.hasTransport(r9)
                        if (r9 == 0) goto L7f
                        goto L83
                    L7f:
                        int r8 = r8 + 1
                        goto L65
                    L82:
                        r8 = r4
                    L83:
                        if (r6 <= r8) goto L87
                        r0 = r1
                        r6 = r8
                    L87:
                        boolean r1 = r12.hasNext()
                        if (r1 != 0) goto L51
                        goto L1c
                    L8e:
                        android.net.Network r12 = (android.net.Network) r12
                        kotlinx.coroutines.channels.ProducerScope r0 = r2
                        okio.Utf8.trySendBlocking(r0, r12)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.events.NetworkObserver$preferNetwork$1$callback$1.onAvailable(android.net.Network):void");
                }

                @Override // android.net.ConnectivityManager.NetworkCallback
                public final void onLosing(Network network, int i2) {
                    this.networks.remove(network);
                    Utf8.trySendBlocking(producerScope, network);
                }
            };
            NetworkRequest.Builder builder = new NetworkRequest.Builder();
            builder.addCapability(15);
            builder.addCapability(12);
            builder.addCapability(13);
            connectivityManager.registerNetworkCallback(builder.build(), networkCallback);
            NodeCoordinator.AnonymousClass1 anonymousClass1 = new NodeCoordinator.AnonymousClass1(connectivityManager, 23, networkCallback);
            this.label = 1;
            if (UnsignedKt.awaitClose(producerScope, anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
