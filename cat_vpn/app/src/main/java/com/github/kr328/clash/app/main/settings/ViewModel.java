package com.github.kr328.clash.app.main.settings;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import android.content.res.Resources;
import androidx.compose.material3.SnackbarHostState;
import com.github.kr328.clash.R;
import com.github.kr328.clash.VpnService$createTun$1$1;
import com.github.kr328.clash.app.api.API;
import com.github.kr328.clash.app.api.General;
import com.github.kr328.clash.app.api.Listeners$Listener;
import com.github.kr328.clash.app.api.Network$Resolver;
import com.github.kr328.clash.app.api.Network$patchResolver$$inlined$request$default$1;
import com.github.kr328.clash.app.api.Profiles;
import com.github.kr328.clash.app.api.Profiles$patchConfig$$inlined$request$default$1;
import com.github.kr328.clash.app.api.client.RequestBuilder;
import com.github.kr328.clash.app.pref.LaunchMode;
import com.github.kr328.clash.app.pref.PropertiesKt;
import com.github.kr328.clash.app.pref.Property;
import com.github.kr328.clash.app.pref.StoreProvider;
import com.github.kr328.clash.app.util.FlowsKt$unwrap$1;
import com.github.kr328.clash.app.vm.BaseViewModel;
import com.github.kr328.clash.app.vm.ViewModelContext;
import com.github.kr328.clash.i18n.FormatterKt$DefaultFormatter$1;
import com.github.kr328.clash.misc.Logger$warn$1;
import java.util.List;
import kotlin.ResultKt;
import kotlin.SynchronizedLazyImpl;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.CallbackFlowBuilder;
import kotlinx.coroutines.flow.SafeFlow;
import okio.Okio;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class ViewModel extends BaseViewModel {
    public final List availableLaunchModes;
    public final FlowsKt$unwrap$1 colorMode;
    public final FlowsKt$unwrap$1 currentLaunchMode;
    public final CallbackFlowBuilder fakeIP;
    public final CallbackFlowBuilder hosts;
    public final CallbackFlowBuilder iface;
    public final SafeFlow ifaceSupported;
    public final SafeFlow listeners;
    public final CallbackFlowBuilder outbound;
    public final CallbackFlowBuilder profiles;
    public final CallbackFlowBuilder resolver;
    public final SynchronizedLazyImpl runAsIsInstalled$delegate;
    public final SynchronizedLazyImpl shizukuState$delegate;

    /* JADX INFO: renamed from: com.github.kr328.clash.app.main.settings.ViewModel$setListenerConfig$1, reason: invalid class name */
    public final class AnonymousClass1 extends SuspendLambda implements Function2 {
        public final /* synthetic */ Listeners$Listener.Config $cfg;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Listeners$Listener.Config config, Continuation continuation) {
            super(2, continuation);
            this.$cfg = config;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ViewModel.this.new AnonymousClass1(this.$cfg, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            ViewModel viewModel = ViewModel.this;
            try {
            } catch (Exception e) {
                ViewModelContext viewModelContext = viewModel.context;
                SnackbarHostState snackbarHostState = viewModelContext.toast;
                String message = e.getMessage();
                if (message == null) {
                    message = "Unknown";
                }
                FormatterKt$DefaultFormatter$1 formatterKt$DefaultFormatter$1 = FormatterKt$DefaultFormatter$1.INSTANCE;
                Resources resources = viewModelContext.texts.RES;
                String str = (String) formatterKt$DefaultFormatter$1.format(_BOUNDARY$$ExternalSyntheticOutline0.m(resources, 0), resources.getString(R.string.i18n_settings_errors_set_listener_cfg), new Object[]{message});
                this.label = 2;
                if (SnackbarHostState.showSnackbar$default(snackbarHostState, str, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                General general = viewModel.context.api.listeners;
                Listeners$Listener.Config config = this.$cfg;
                this.label = 1;
                if (general.patchConfig(config, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.github.kr328.clash.app.main.settings.ViewModel$setProfiles$1, reason: invalid class name and case insensitive filesystem */
    public final class C00391 extends SuspendLambda implements Function2 {
        public final /* synthetic */ Profiles.Config $cfg;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00391(Profiles.Config config, Continuation continuation) {
            super(2, continuation);
            this.$cfg = config;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ViewModel.this.new C00391(this.$cfg, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C00391) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            Unit unit = Unit.INSTANCE;
            ViewModel viewModel = ViewModel.this;
            try {
            } catch (Exception e) {
                ViewModelContext viewModelContext = viewModel.context;
                SnackbarHostState snackbarHostState = viewModelContext.toast;
                String message = e.getMessage();
                if (message == null) {
                    message = "Unknown";
                }
                FormatterKt$DefaultFormatter$1 formatterKt$DefaultFormatter$1 = FormatterKt$DefaultFormatter$1.INSTANCE;
                Resources resources = viewModelContext.texts.RES;
                String str = (String) formatterKt$DefaultFormatter$1.format(_BOUNDARY$$ExternalSyntheticOutline0.m(resources, 0), resources.getString(R.string.i18n_settings_errors_update_profiles), new Object[]{message});
                this.label = 2;
                if (SnackbarHostState.showSnackbar$default(snackbarHostState, str, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Profiles profiles = viewModel.context.api.profiles;
                Profiles.Config config = this.$cfg;
                this.label = 1;
                Object objWithContext = Sui.withContext(Dispatchers.IO, new Profiles$patchConfig$$inlined$request$default$1(config, profiles.api.http, "/profiles/config", RequestBuilder.Method.PATCH, VpnService$createTun$1$1.INSTANCE$8, null), this);
                if (objWithContext != coroutineSingletons) {
                    objWithContext = unit;
                }
                if (objWithContext == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return unit;
                }
                ResultKt.throwOnFailure(obj);
            }
            return unit;
        }
    }

    /* JADX INFO: renamed from: com.github.kr328.clash.app.main.settings.ViewModel$setResolver$1, reason: invalid class name and case insensitive filesystem */
    public final class C00401 extends SuspendLambda implements Function2 {
        public final /* synthetic */ Network$Resolver $resolver;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00401(Network$Resolver network$Resolver, Continuation continuation) {
            super(2, continuation);
            this.$resolver = network$Resolver;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ViewModel.this.new C00401(this.$resolver, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C00401) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            Unit unit = Unit.INSTANCE;
            ViewModel viewModel = ViewModel.this;
            try {
            } catch (Exception e) {
                ViewModelContext viewModelContext = viewModel.context;
                SnackbarHostState snackbarHostState = viewModelContext.toast;
                String message = e.getMessage();
                if (message == null) {
                    message = "Unknown";
                }
                FormatterKt$DefaultFormatter$1 formatterKt$DefaultFormatter$1 = FormatterKt$DefaultFormatter$1.INSTANCE;
                Resources resources = viewModelContext.texts.RES;
                String str = (String) formatterKt$DefaultFormatter$1.format(_BOUNDARY$$ExternalSyntheticOutline0.m(resources, 0), resources.getString(R.string.i18n_settings_errors_update_resolver), new Object[]{message});
                this.label = 2;
                if (SnackbarHostState.showSnackbar$default(snackbarHostState, str, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                General general = viewModel.context.api.network;
                Network$Resolver network$Resolver = this.$resolver;
                this.label = 1;
                Object objWithContext = Sui.withContext(Dispatchers.IO, new Network$patchResolver$$inlined$request$default$1(network$Resolver, general.api.http, "/network/resolver", RequestBuilder.Method.PATCH, VpnService$createTun$1$1.INSTANCE$8, null), this);
                if (objWithContext != coroutineSingletons) {
                    objWithContext = unit;
                }
                if (objWithContext == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return unit;
                }
                ResultKt.throwOnFailure(obj);
            }
            return unit;
        }
    }

    public ViewModel(ViewModelContext viewModelContext) {
        super(viewModelContext);
        this.availableLaunchModes = Sui.listOf(LaunchMode.Basic, LaunchMode.Shizuku);
        Property.EnumProperty enumProperty = PropertiesKt.PropLaunchMode;
        StoreProvider storeProvider = viewModelContext.store;
        this.currentLaunchMode = Okio.asStateFlow(storeProvider, enumProperty);
        this.runAsIsInstalled$delegate = new SynchronizedLazyImpl(new ViewModel$shizukuState$2(this, 2));
        this.shizukuState$delegate = new SynchronizedLazyImpl(new ViewModel$shizukuState$2(this, 0));
        this.listeners = new SafeFlow(new ViewModel$listeners$1(this, null));
        Logger$warn$1 logger$warn$1 = Logger$warn$1.INSTANCE$6;
        ViewModel$outbound$2 viewModel$outbound$2 = new ViewModel$outbound$2(this, null);
        API api = viewModelContext.api;
        this.outbound = ResultKt.subscribe(api, logger$warn$1, viewModel$outbound$2);
        this.fakeIP = ResultKt.subscribe(api, Logger$warn$1.INSTANCE$3, new ViewModel$fakeIP$2(this, null));
        this.hosts = ResultKt.subscribe(api, Logger$warn$1.INSTANCE$4, new ViewModel$hosts$2(this, null));
        this.ifaceSupported = new SafeFlow(2, Okio.asStateFlow(storeProvider, enumProperty));
        this.iface = ResultKt.subscribe(api, Logger$warn$1.INSTANCE$5, new ViewModel$iface$2(this, null));
        this.resolver = ResultKt.subscribe(api, Logger$warn$1.INSTANCE$8, new ViewModel$resolver$2(this, null));
        this.profiles = ResultKt.subscribe(api, Logger$warn$1.INSTANCE$7, new ViewModel$profiles$2(this, null));
        this.colorMode = Okio.asStateFlow(storeProvider, PropertiesKt.PropColorMode);
    }

    public final void setListenerConfig(Listeners$Listener.Config config) {
        Sui.launch$default(this, null, 0, new AnonymousClass1(config, null), 3);
    }

    public final void setProfiles(Profiles.Config config) {
        Sui.launch$default(this, null, 0, new C00391(config, null), 3);
    }

    public final void setResolver(Network$Resolver network$Resolver) {
        Sui.launch$default(this, null, 0, new C00401(network$Resolver, null), 3);
    }
}
