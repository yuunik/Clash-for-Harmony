package com.github.kr328.clash;

import android.content.Context;
import android.os.RemoteCallbackList;
import com.github.kr328.clash.Clash;
import com.github.kr328.clash.app.core.CoreManager;
import com.github.kr328.clash.core.IShizukuCallback;
import com.github.kr328.clash.core.IShizukuService;
import com.github.kr328.clash.core.ParcelStage;
import com.github.kr328.clash.misc.Logger;
import com.github.kr328.clash.misc.Logger$warn$1;
import java.util.ArrayList;
import kotlin.UInt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.StandaloneCoroutine;
import kotlinx.coroutines.SupervisorJobImpl;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import okio.Okio;
import okio.Utf8;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class ShizukuService extends IShizukuService.Stub implements CoroutineScope {
    public static final UInt.Companion Companion = new UInt.Companion();
    public static final int NotificationId = 1398426453;
    public final /* synthetic */ ContextScope $$delegate_0;
    public String appToken;
    public final RemoteCallbackList callbacks;
    public final Context context;
    public final StandaloneCoroutine coreJob;
    public final StandaloneCoroutine notificationJob;
    public final Notifier notifier;
    public CoreManager.Stage stage;

    /* JADX INFO: renamed from: com.github.kr328.clash.ShizukuService$1, reason: invalid class name */
    public final class AnonymousClass1 extends SuspendLambda implements Function2 {
        public /* synthetic */ Object L$0;
        public int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = ShizukuService.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }

        /* JADX WARN: Can't wrap try/catch for region: R(14:0|2|(1:32)|(1:(1:(9:6|7|31|21|36|22|(1:24)(1:25)|26|27)(2:9|10))(2:11|12))(3:14|15|(1:17))|34|18|(1:20)|31|21|36|22|(0)(0)|26|27) */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:24:0x0064  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x0065 A[Catch: all -> 0x007c, TRY_LEAVE, TryCatch #2 {all -> 0x007c, blocks: (B:22:0x0058, B:25:0x0065), top: B:36:0x0058 }] */
        /* JADX WARN: Type inference failed for: r1v11 */
        /* JADX WARN: Type inference failed for: r1v12 */
        /* JADX WARN: Type inference failed for: r1v8 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r8.label
                r2 = 12
                java.lang.String r3 = "Shizuku"
                r4 = 0
                r5 = 2
                r6 = 1
                com.github.kr328.clash.ShizukuService r7 = com.github.kr328.clash.ShizukuService.this
                if (r1 == 0) goto L2b
                if (r1 == r6) goto L23
                if (r1 != r5) goto L1b
                java.lang.Object r0 = r8.L$0
                kotlinx.coroutines.CoroutineScope r0 = (kotlinx.coroutines.CoroutineScope) r0
                kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L52
                goto L52
            L1b:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r0)
                throw r9
            L23:
                java.lang.Object r1 = r8.L$0
                kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
                kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L45
                goto L45
            L2b:
                kotlin.ResultKt.throwOnFailure(r9)
                java.lang.Object r9 = r8.L$0
                r1 = r9
                kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
                java.lang.String r9 = "Process monitor started"
                com.github.kr328.clash.misc.Logger.debug$default(r3, r9, r4, r4, r2)
                kotlinx.coroutines.StandaloneCoroutine r9 = r7.notificationJob     // Catch: java.lang.Throwable -> L45
                r8.L$0 = r1     // Catch: java.lang.Throwable -> L45
                r8.label = r6     // Catch: java.lang.Throwable -> L45
                java.lang.Object r9 = r9.join(r8)     // Catch: java.lang.Throwable -> L45
                if (r9 != r0) goto L45
                return r0
            L45:
                kotlinx.coroutines.StandaloneCoroutine r9 = r7.coreJob     // Catch: java.lang.Throwable -> L52
                r8.L$0 = r1     // Catch: java.lang.Throwable -> L52
                r8.label = r5     // Catch: java.lang.Throwable -> L52
                java.lang.Object r9 = r9.join(r8)     // Catch: java.lang.Throwable -> L52
                if (r9 != r0) goto L52
                return r0
            L52:
                java.lang.String r9 = "Tasks exited"
                com.github.kr328.clash.misc.Logger.debug$default(r3, r9, r4, r4, r2)
                r9 = 0
                android.content.Context r0 = r7.context     // Catch: java.lang.Throwable -> L7c
                java.lang.Class<android.net.ConnectivityManager> r1 = android.net.ConnectivityManager.class
                java.lang.Object r0 = androidx.core.content.ContextCompat$Api23Impl.getSystemService(r0, r1)     // Catch: java.lang.Throwable -> L7c
                android.net.ConnectivityManager r0 = (android.net.ConnectivityManager) r0     // Catch: java.lang.Throwable -> L7c
                if (r0 != 0) goto L65
                goto L7c
            L65:
                java.lang.Class r1 = r0.getClass()     // Catch: java.lang.Throwable -> L7c
                java.lang.Class[] r5 = new java.lang.Class[r6]     // Catch: java.lang.Throwable -> L7c
                java.lang.Class<android.net.ProxyInfo> r7 = android.net.ProxyInfo.class
                r5[r9] = r7     // Catch: java.lang.Throwable -> L7c
                java.lang.String r7 = "setGlobalProxy"
                java.lang.reflect.Method r1 = r1.getMethod(r7, r5)     // Catch: java.lang.Throwable -> L7c
                java.lang.Object[] r5 = new java.lang.Object[r6]     // Catch: java.lang.Throwable -> L7c
                r5[r9] = r4     // Catch: java.lang.Throwable -> L7c
                r1.invoke(r0, r5)     // Catch: java.lang.Throwable -> L7c
            L7c:
                java.lang.String r0 = "Process exit"
                com.github.kr328.clash.misc.Logger.debug$default(r3, r0, r4, r4, r2)
                java.lang.System.exit(r9)
                java.lang.RuntimeException r9 = new java.lang.RuntimeException
                java.lang.String r0 = "System.exit returned normally, while it was supposed to halt JVM."
                r9.<init>(r0)
                throw r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.ShizukuService.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public ShizukuService(Context context) {
        this.context = context;
        DefaultIoScheduler defaultIoScheduler = Dispatchers.IO;
        ContextScope contextScopeCoroutineScope = UnsignedKt.CoroutineScope(defaultIoScheduler);
        this.$$delegate_0 = contextScopeCoroutineScope;
        try {
            Okio.initializeShizukuActivityManagerCompat();
            this.notifier = new Notifier(context, true);
            this.callbacks = new RemoteCallbackList();
            this.stage = CoreManager.Stage.Initializing.INSTANCE;
            this.appToken = "";
            this.notificationJob = Sui.launch$default(this, null, 0, new ShizukuService$notificationJob$1(this, null), 3);
            this.coreJob = Sui.launch$default(this, new SupervisorJobImpl(Sui.getJob(contextScopeCoroutineScope.coroutineContext)), 0, new ShizukuService$coreJob$1(this, null), 2);
            Sui.launch$default(UnsignedKt.CoroutineScope(defaultIoScheduler), null, 0, new AnonymousClass1(null), 3);
        } catch (Exception e) {
            ArrayList arrayList = Logger.providers;
            Logger.log(4, "Shizuku", "Initialize failed", e, Logger$warn$1.INSTANCE$24);
            System.exit(-1);
            throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
        }
    }

    public static final void access$setStage(ShizukuService shizukuService, CoreManager.Stage stage) {
        shizukuService.stage = stage;
        RemoteCallbackList remoteCallbackList = shizukuService.callbacks;
        try {
            int iBeginBroadcast = remoteCallbackList.beginBroadcast();
            for (int i = 0; i < iBeginBroadcast; i++) {
                try {
                    ((IShizukuCallback) remoteCallbackList.getBroadcastItem(i)).stageUpdated(new ParcelStage(stage));
                } catch (Exception e) {
                    ArrayList arrayList = Logger.providers;
                    Logger.log(1, "Shizuku", "Push stage failed", e, new Clash.AnonymousClass1.C00151.C00161(11, stage));
                }
            }
        } finally {
            remoteCallbackList.finishBroadcast();
        }
    }

    @Override // com.github.kr328.clash.core.IShizukuService
    public final void destroy() {
        Logger.debug$default("Shizuku", "Destroying", null, null, 12);
        UnsignedKt.cancel$default(this);
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.coroutineContext;
    }

    @Override // com.github.kr328.clash.core.IShizukuService
    public final void registerCallback(IShizukuCallback iShizukuCallback) {
        ArrayList arrayList = Logger.providers;
        Logger.debug$default("Shizuku", "Register callback", null, VpnService$createTun$1$1.INSTANCE$7, 4);
        this.callbacks.register(iShizukuCallback);
        try {
            iShizukuCallback.stageUpdated(new ParcelStage(this.stage));
            iShizukuCallback.appTokenUpdated(this.appToken);
        } catch (Throwable unused) {
        }
    }

    @Override // com.github.kr328.clash.core.IShizukuService
    public final void toggleTimeZoneChanged() {
        Utf8.trySendBlocking(TimeZoneReceiver.TimeZoneChangedEvents, Unit.INSTANCE);
    }

    @Override // com.github.kr328.clash.core.IShizukuService
    public final void unregisterCallback(IShizukuCallback iShizukuCallback) {
        this.callbacks.unregister(iShizukuCallback);
    }
}
