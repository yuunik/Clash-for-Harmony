package com.github.kr328.clash;

import android.content.Context;
import android.content.Intent;
import android.net.Network;
import android.net.Uri;
import android.os.RemoteException;
import android.system.Os;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.ui.ActualKt;
import androidx.compose.ui.platform.DisposableSaveableStateRegistry;
import com.github.kr328.clash.MainApp;
import com.github.kr328.clash.app.api.General;
import com.github.kr328.clash.app.api.client.RemoteError;
import com.github.kr328.clash.app.component.AppInfo;
import com.github.kr328.clash.app.core.CoreManager;
import com.github.kr328.clash.app.main.proxy.vm.DataViewModel;
import com.github.kr328.clash.app.main.proxy.vm.ReloadAction;
import com.github.kr328.clash.app.pref.LaunchMode;
import com.github.kr328.clash.app.pref.PropertiesKt;
import com.github.kr328.clash.app.util.FlowsKt$unwrap$1;
import com.github.kr328.clash.app.vm.ViewModelsKt$createViewModel$1$invoke$$inlined$onDispose$1;
import com.github.kr328.clash.app.window.insets.InsetsController;
import com.github.kr328.clash.core.ParcelStage;
import com.github.kr328.clash.core.RunUpdate;
import com.github.kr328.clash.misc.Logger;
import com.github.kr328.clash.misc.Logger$log$builder$1;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.internal.ContextScope;
import okio.Okio;
import okio.Utf8;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class Clash implements CoroutineScope {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    public final ReadonlyStateFlow appToken;
    public final StateFlowImpl appTokenState;
    public final Context context;
    public final ReadonlyStateFlow stage;
    public final StateFlowImpl stageState;
    public final /* synthetic */ ContextScope $$delegate_0 = UnsignedKt.CoroutineScope(Dispatchers.IO);
    public final AtomicInteger launchId$delegate = new AtomicInteger(0);

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(Clash.class, "launchId", "getLaunchId()I", 0);
        Reflection.factory.getClass();
        $$delegatedProperties = new KProperty[]{mutablePropertyReference1Impl};
    }

    public Clash(Context context) {
        this.context = context;
        StateFlowImpl stateFlowImplMutableStateFlow = ActualKt.MutableStateFlow(CoreManager.Stage.Dead.INSTANCE);
        this.stageState = stateFlowImplMutableStateFlow;
        StateFlowImpl stateFlowImplMutableStateFlow2 = ActualKt.MutableStateFlow("");
        this.appTokenState = stateFlowImplMutableStateFlow2;
        this.stage = new ReadonlyStateFlow(stateFlowImplMutableStateFlow);
        this.appToken = new ReadonlyStateFlow(stateFlowImplMutableStateFlow2);
        UnsignedKt.checkRadix(8);
        Os.umask(Integer.parseInt("077", 8));
        context.getFilesDir().mkdirs();
        Sui.launch$default(this, null, 0, new AnonymousClass1(null), 3);
    }

    public static final Object access$runCore(Clash clash, LaunchMode launchMode, Continuation continuation) {
        clash.getClass();
        LinkedHashMap linkedHashMap = AliveLocks.locks;
        synchronized (linkedHashMap) {
            linkedHashMap.clear();
            AliveLocks.updateLocksStatusLocked();
        }
        Context context = clash.context;
        MainApp mainApp = MainApp.app;
        context.stopService(new Intent(MainApp.Companion.getCurrent(), (Class<?>) VpnService.class));
        int launchId = clash.getLaunchId() + 1;
        AtomicInteger atomicInteger = clash.launchId$delegate;
        KProperty kProperty = $$delegatedProperties[0];
        atomicInteger.set(launchId);
        clash.stageState.setValue(CoreManager.Stage.Initializing.INSTANCE);
        clash.appTokenState.setValue("");
        Object objCoroutineScope = UnsignedKt.coroutineScope(new Clash$runCore$2(clash, launchMode, null), continuation);
        return objCoroutineScope == CoroutineSingletons.COROUTINE_SUSPENDED ? objCoroutineScope : Unit.INSTANCE;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.coroutineContext;
    }

    public final int getLaunchId() {
        AtomicInteger atomicInteger = this.launchId$delegate;
        KProperty kProperty = $$delegatedProperties[0];
        return atomicInteger.get();
    }

    /* JADX INFO: renamed from: com.github.kr328.clash.Clash$1, reason: invalid class name */
    public final class AnonymousClass1 extends SuspendLambda implements Function2 {
        public int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return Clash.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Clash clash = Clash.this;
                FlowsKt$unwrap$1 flowsKt$unwrap$1AsStateFlow = Okio.asStateFlow(Utf8.getStore(clash.context), PropertiesKt.PropLaunchMode);
                C00151 c00151 = new C00151(clash, null);
                this.label = 1;
                if (ResultKt.collectLatest(flowsKt$unwrap$1AsStateFlow, c00151, this) == coroutineSingletons) {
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

        /* JADX INFO: renamed from: com.github.kr328.clash.Clash$1$1, reason: invalid class name and collision with other inner class name */
        public final class C00151 extends SuspendLambda implements Function2 {
            public /* synthetic */ Object L$0;
            public int label;
            public final /* synthetic */ Clash this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00151(Clash clash, Continuation continuation) {
                super(2, continuation);
                this.this$0 = clash;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C00151 c00151 = new C00151(this.this$0, continuation);
                c00151.L$0 = obj;
                return c00151;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C00151) create((LaunchMode) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                StateFlowImpl stateFlowImpl;
                CoreManager.Stage.Failed failed;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                CoreManager.Stage.Failed.Reason reason = CoreManager.Stage.Failed.Reason.ElevateFailed;
                Clash clash = this.this$0;
                try {
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        LaunchMode launchMode = (LaunchMode) this.L$0;
                        Logger.debug$default("Clash", "Launch mode changed", null, new C00161(0, launchMode), 4);
                        this.label = 1;
                        if (Clash.access$runCore(clash, launchMode, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                } catch (RemoteException e) {
                    Logger.debug$default("Clash", "Elevate failed", e, null, 8);
                    stateFlowImpl = clash.stageState;
                    failed = new CoreManager.Stage.Failed(reason, "Unable to connect to shizuku");
                    stateFlowImpl.setValue(failed);
                } catch (TimeoutCancellationException e2) {
                    Logger.debug$default("Clash", "Elevate timeout", e2, null, 8);
                    stateFlowImpl = clash.stageState;
                    failed = new CoreManager.Stage.Failed(reason, "Unable to connect to shizuku");
                    stateFlowImpl.setValue(failed);
                } catch (Exception e3) {
                    Logger.debug$default("Clash", "Core failed", e3, null, 8);
                    StateFlowImpl stateFlowImpl2 = clash.stageState;
                    CoreManager.Stage.Failed.Reason reason2 = CoreManager.Stage.Failed.Reason.Unknown;
                    String message = e3.getMessage();
                    if (message == null) {
                        message = e3.toString();
                    }
                    stateFlowImpl2.setValue(new CoreManager.Stage.Failed(reason2, message));
                }
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.github.kr328.clash.Clash$1$1$1, reason: invalid class name and collision with other inner class name */
            public final class C00161 extends Lambda implements Function1 {
                public final /* synthetic */ Object $mode;
                public final /* synthetic */ int $r8$classId;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public /* synthetic */ C00161(int i, Object obj) {
                    super(1);
                    this.$r8$classId = i;
                    this.$mode = obj;
                }

                public final DisposableEffectResult invoke() {
                    int i = this.$r8$classId;
                    int i2 = 10;
                    Object obj = this.$mode;
                    switch (i) {
                        case 3:
                            return new MainActivity$onCreate$2$1$invoke$$inlined$onDispose$1(8, (DisposableSaveableStateRegistry) obj);
                        case 15:
                            return new MainActivity$onCreate$2$1$invoke$$inlined$onDispose$1(i2, (CoroutineScope) obj);
                        default:
                            InsetsController insetsController = (InsetsController) obj;
                            insetsController.getClass();
                            UUID uuidRandomUUID = UUID.randomUUID();
                            insetsController.drawingUnderInsets.add(uuidRandomUUID);
                            return new ViewModelsKt$createViewModel$1$invoke$$inlined$onDispose$1(insetsController, i2, uuidRandomUUID);
                    }
                }

                public final Comparable invoke(AppInfo appInfo) {
                    int i = this.$r8$classId;
                    Object obj = this.$mode;
                    switch (i) {
                        case 18:
                            return Boolean.valueOf(!((Set) obj).contains(appInfo.getPackageName()));
                        default:
                            return appInfo.loadLabel((Context) obj);
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:14:0x0027  */
                @Override // kotlin.jvm.functions.Function1
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final java.lang.Object invoke(java.lang.Object r11) {
                    /*
                        Method dump skipped, instruction units count: 392
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.Clash.AnonymousClass1.C00151.C00161.invoke(java.lang.Object):java.lang.Object");
                }

                public final void invoke(Logger$log$builder$1 logger$log$builder$1) {
                    int i = this.$r8$classId;
                    Object obj = this.$mode;
                    switch (i) {
                        case 0:
                            logger$log$builder$1.value((LaunchMode) obj, "mode");
                            break;
                        case 8:
                            logger$log$builder$1.value(((ParcelStage) obj).stage, "state");
                            break;
                        case 9:
                            logger$log$builder$1.value((Uri) obj, "uri");
                            break;
                        case 10:
                            logger$log$builder$1.value((RunUpdate) obj, "update");
                            break;
                        case 11:
                            logger$log$builder$1.value((CoreManager.Stage) obj, "stage");
                            break;
                        case 13:
                            logger$log$builder$1.value((Network) obj, "network");
                            break;
                        case 14:
                            logger$log$builder$1.value((Intent) obj, "intent");
                            break;
                        case 17:
                            logger$log$builder$1.value((RemoteError) obj, "value");
                            break;
                        case 20:
                            logger$log$builder$1.value((General.Config.Mode) obj, "newMode");
                            break;
                        case 24:
                            logger$log$builder$1.value((ReloadAction) obj, "action");
                            break;
                        case 25:
                            logger$log$builder$1.value(((DataViewModel.Group) obj).name, "group");
                            break;
                        case 26:
                            DataViewModel.Proxy proxy = (DataViewModel.Proxy) obj;
                            logger$log$builder$1.value(proxy.provider.name, "provider");
                            logger$log$builder$1.value(proxy.name, "proxy");
                            break;
                        default:
                            logger$log$builder$1.value(((Exception) obj).toString(), "err");
                            break;
                    }
                }
            }
        }
    }
}
