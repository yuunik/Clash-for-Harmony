package com.github.kr328.clash;

import android.app.PendingIntent;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Network;
import android.net.ProxyInfo;
import android.net.VpnService;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import com.github.kr328.clash.Clash;
import com.github.kr328.clash.MainApp;
import com.github.kr328.clash.app.api.client.Client;
import com.github.kr328.clash.core.CoreState;
import com.github.kr328.clash.events.NetworkObserver;
import com.github.kr328.clash.events.NetworkObserver$preferNetwork$1;
import com.github.kr328.clash.misc.Logger;
import com.github.kr328.clash.model.Subnet;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.LinesSequence;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.EmptySequence;
import kotlin.sequences.GeneratorSequence;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredImpl;
import kotlinx.coroutines.CompletedExceptionally;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.flow.CallbackFlowBuilder;
import kotlinx.coroutines.internal.ContextScope;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class VpnService extends android.net.VpnService implements CoroutineScope {
    public static boolean consumed;
    public static Pending pending;
    public final /* synthetic */ ContextScope $$delegate_0 = UnsignedKt.MainScope();
    public static final int NotificationId = 1448103519;
    public static final BufferedChannel Events = UnsignedKt.Channel$default(-2, null, 6);
    public static final AtomicReference socketMarker = new AtomicReference();

    public enum Event {
        RequestStart,
        Revoked
    }

    public final class Pending {
        public final CoreState configure;
        public final CompletableDeferred result;

        public Pending(CoreState coreState, CompletableDeferredImpl completableDeferredImpl) {
            this.configure = coreState;
            this.result = completableDeferredImpl;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Pending)) {
                return false;
            }
            Pending pending = (Pending) obj;
            return UnsignedKt.areEqual(this.configure, pending.configure) && UnsignedKt.areEqual(this.result, pending.result);
        }

        public final int hashCode() {
            return this.result.hashCode() + (this.configure.hashCode() * 31);
        }

        public final String toString() {
            return "Pending(configure=" + this.configure + ", result=" + this.result + ")";
        }
    }

    /* JADX INFO: renamed from: com.github.kr328.clash.VpnService$onCreate$2, reason: invalid class name */
    public final class AnonymousClass2 extends SuspendLambda implements Function2 {
        public int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return VpnService.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Notifier notifier = new Notifier(VpnService.this, false);
                int i2 = VpnService.NotificationId;
                this.label = 1;
                if (notifier.showStatusNotification(i2, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: com.github.kr328.clash.VpnService$onCreate$3, reason: invalid class name */
    public final class AnonymousClass3 extends SuspendLambda implements Function2 {
        public int label;

        /* JADX INFO: renamed from: com.github.kr328.clash.VpnService$onCreate$3$1, reason: invalid class name */
        public final class AnonymousClass1 extends SuspendLambda implements Function2 {
            public /* synthetic */ Object L$0;
            public final /* synthetic */ VpnService this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(VpnService vpnService, Continuation continuation) {
                super(2, continuation);
                this.this$0 = vpnService;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AnonymousClass1 anonymousClass1 = (AnonymousClass1) create((Network) obj, (Continuation) obj2);
                Unit unit = Unit.INSTANCE;
                anonymousClass1.invokeSuspend(unit);
                return unit;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                ResultKt.throwOnFailure(obj);
                Network network = (Network) this.L$0;
                Logger.debug$default("VpnService", "Prefer network changed", null, new Clash.AnonymousClass1.C00151.C00161(13, network), 4);
                this.this$0.setUnderlyingNetworks(network != null ? new Network[]{network} : null);
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass3(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return VpnService.this.new AnonymousClass3(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (!(Build.VERSION.SDK_INT >= 29)) {
                    Logger.debug$default("VpnService", "Start network observer", null, null, 12);
                    ListBuilder listBuilder = NetworkObserver.TransportPriorities;
                    VpnService vpnService = VpnService.this;
                    CallbackFlowBuilder callbackFlowBuilderCallbackFlow = ResultKt.callbackFlow(new NetworkObserver$preferNetwork$1(vpnService, null));
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(vpnService, null);
                    this.label = 1;
                    if (ResultKt.collectLatest(callbackFlowBuilderCallbackFlow, anonymousClass1, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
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

    public final ParcelFileDescriptor createTun(CoreState coreState) throws PackageManager.NameNotFoundException {
        VpnService.Builder builder = new VpnService.Builder(this);
        builder.addAddress("172.19.0.1", 30);
        int i__offset = coreState.__offset(4);
        byte b = i__offset != 0 ? coreState.bb.get(i__offset + coreState.bb_pos) : (byte) 0;
        if (b == 0) {
            builder.addRoute("0.0.0.0", 0);
        } else if (b == 1) {
            String[] stringArray = getResources().getStringArray(R.array.bypass_private_route);
            for (Subnet subnet : new GeneratorSequence(stringArray.length == 0 ? EmptySequence.INSTANCE : new LinesSequence(1, stringArray), VpnService$createTun$1$1.INSTANCE)) {
                builder.addRoute(subnet.address, subnet.length);
            }
            builder.addRoute("172.19.0.2", 32);
        }
        CoreState coreState2 = new CoreState();
        int i__offset2 = coreState.__offset(8);
        if (i__offset2 != 0) {
            coreState2.__reset(coreState.__indirect(i__offset2 + coreState.bb_pos), coreState.bb);
        } else {
            coreState2 = null;
        }
        int i__offset3 = coreState2.__offset(4);
        byte b2 = i__offset3 != 0 ? coreState2.bb.get(i__offset3 + coreState2.bb_pos) : (byte) 0;
        int i = 6;
        if (b2 != 0) {
            if (b2 == 1) {
                int i__offset4 = coreState2.__offset(6);
                int i__vector_len = i__offset4 != 0 ? coreState2.__vector_len(i__offset4) : 0;
                ArrayList<String> arrayList = new ArrayList(i__vector_len);
                for (int i2 = 0; i2 < i__vector_len; i2++) {
                    int i__offset5 = coreState2.__offset(6);
                    arrayList.add(i__offset5 != 0 ? coreState2.__string((i2 * 4) + coreState2.__vector(i__offset5)) : null);
                }
                for (String str : arrayList) {
                    builder.addAllowedApplication(str);
                    Logger.debug$default("VPN", "addAllowedApplication", null, new Client.AnonymousClass1(str, 5), 4);
                }
                builder.addAllowedApplication(getPackageName());
            } else if (b2 == 2) {
                int i__offset6 = coreState2.__offset(6);
                int i__vector_len2 = i__offset6 != 0 ? coreState2.__vector_len(i__offset6) : 0;
                ArrayList<String> arrayList2 = new ArrayList(i__vector_len2);
                for (int i3 = 0; i3 < i__vector_len2; i3++) {
                    int i__offset7 = coreState2.__offset(6);
                    arrayList2.add(i__offset7 != 0 ? coreState2.__string((i3 * 4) + coreState2.__vector(i__offset7)) : null);
                }
                for (String str2 : arrayList2) {
                    if (!UnsignedKt.areEqual(str2, getPackageName())) {
                        builder.addDisallowedApplication(str2);
                        Logger.debug$default("VPN", "addDisallowedApplication", null, new Client.AnonymousClass1(str2, i), 4);
                    }
                }
            }
        }
        builder.setBlocking(false);
        builder.setMtu(9000);
        builder.setSession(getString(R.string.i18n_app_name));
        builder.addDnsServer("172.19.0.2");
        MainApp mainApp = MainApp.app;
        builder.setConfigureIntent(PendingIntent.getActivity(this, NotificationId, new Intent(MainApp.Companion.getCurrent(), (Class<?>) MainActivity.class), 201326592));
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 29) {
            builder.setMetered(false);
        }
        CoreState coreState3 = new CoreState();
        int i__offset8 = coreState.__offset(6);
        if (i__offset8 != 0) {
            coreState3.__reset(coreState.__indirect(i__offset8 + coreState.bb_pos), coreState.bb);
        } else {
            coreState3 = null;
        }
        ProxyInfo proxyInfo = UnsignedKt.toProxyInfo(coreState3);
        if (proxyInfo != null) {
            Logger.debug$default("VpnService", "Create VPN with SystemProxy", null, null, 12);
            if (i4 >= 29) {
                builder.setHttpProxy(proxyInfo);
            }
        }
        builder.allowBypass();
        return builder.establish();
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.coroutineContext;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        Logger.debug$default("VpnService", "onCreate", null, null, 12);
        DaemonService.Companion.getClass();
        DaemonService.vpnServiceAvailable = true;
        DaemonService.handler.post(new DaemonService$Companion$$ExternalSyntheticLambda0());
        socketMarker.set(new Clash.AnonymousClass1.C00151.C00161(12, this));
        Sui.launch$default(this, null, 0, new AnonymousClass2(null), 3);
        Sui.launch$default(this, null, 0, new AnonymousClass3(null), 3);
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        Logger.debug$default("VpnService", "onDestroy", null, null, 12);
        UnsignedKt.cancel$default(this);
        DaemonService.Companion.getClass();
        DaemonService.vpnServiceAvailable = false;
        DaemonService.handler.post(new DaemonService$Companion$$ExternalSyntheticLambda0());
        socketMarker.set(null);
        consumed = false;
    }

    @Override // android.net.VpnService
    public final void onRevoke() {
        super.onRevoke();
        Logger.debug$default("VpnService", "onRevoke", null, null, 12);
        Events.mo581trySendJP2dKIU(Event.Revoked);
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        Object failure;
        Logger.debug$default("VpnService", "onStartCommand", null, new Clash.AnonymousClass1.C00151.C00161(14, intent), 4);
        if (!(intent != null && intent.getBooleanExtra("pendingValid", false))) {
            if (!(!(Events.mo581trySendJP2dKIU(Event.RequestStart) instanceof ChannelResult.Failed))) {
            }
            return 2;
        }
        Pending pending2 = pending;
        if (pending2 != null) {
            try {
                failure = createTun(pending2.configure);
                if (failure == null) {
                    throw new IllegalStateException("Tun is null");
                }
            } catch (Throwable th) {
                failure = new Result.Failure(th);
            }
            Throwable thM547exceptionOrNullimpl = Result.m547exceptionOrNullimpl(failure);
            CompletableDeferredImpl completableDeferredImpl = (CompletableDeferredImpl) pending2.result;
            if (thM547exceptionOrNullimpl == null) {
                completableDeferredImpl.makeCompleting$kotlinx_coroutines_core(failure);
            } else {
                completableDeferredImpl.getClass();
                completableDeferredImpl.makeCompleting$kotlinx_coroutines_core(new CompletedExceptionally(thM547exceptionOrNullimpl, false));
            }
            consumed = true;
            return 1;
        }
        stopSelf();
        return 2;
    }
}
