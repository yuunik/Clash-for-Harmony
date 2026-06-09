package com.github.kr328.clash;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import android.content.Context;
import android.graphics.Insets;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.OnBackPressedDispatcher.OnBackPressedCancellable;
import androidx.activity.compose.ComponentActivityKt;
import androidx.compose.material3.SwitchKt$Switch$3$invoke$$inlined$onDispose$1;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.ActualKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.unit.DensityImpl;
import androidx.compose.ui.window.PopupLayout;
import androidx.compose.ui.window.PopupPositionProvider;
import androidx.core.app.ActivityCompat$Api23Impl;
import androidx.core.app.ActivityCompat$Api31Impl;
import androidx.core.app.ActivityCompat$Api32Impl;
import androidx.core.os.BuildCompat;
import androidx.lifecycle.ViewModelStoreOwner;
import com.github.kr328.clash.app.AppKt$App$1$1;
import com.github.kr328.clash.app.api.Listeners$Type;
import com.github.kr328.clash.app.api.Network$Outbound;
import com.github.kr328.clash.app.api.Profiles;
import com.github.kr328.clash.app.api.client.RequestBuilder;
import com.github.kr328.clash.app.core.ManagerKt;
import com.github.kr328.clash.app.main.overview.ViewModel;
import com.github.kr328.clash.app.main.overview.ViewModel$setListenerEnabled$1;
import com.github.kr328.clash.app.main.proxy.vm.DataViewModel;
import com.github.kr328.clash.app.main.settings.AppKt$AppProperties$1$1$1$1;
import com.github.kr328.clash.app.main.settings.ViewModel$setOutbound$1;
import com.github.kr328.clash.app.pref.Property;
import com.github.kr328.clash.app.pref.StoreProviderKt;
import com.github.kr328.clash.app.shell.AutoStartState;
import com.github.kr328.clash.app.text.TextKt;
import com.github.kr328.clash.app.util.FlowsKt$unwrap$1;
import com.github.kr328.clash.app.util.MutableStateSet;
import com.github.kr328.clash.app.vm.BaseViewModel;
import com.github.kr328.clash.app.vm.ViewModelsKt$createViewModel$1$invoke$$inlined$onDispose$1;
import com.github.kr328.clash.app.window.insets.LayoutInsets;
import com.github.kr328.clash.app.window.navigation.BackHandlerKt;
import com.github.kr328.clash.app.window.navigation.OnBackPressedHandlerNode;
import com.github.kr328.clash.core.Poller;
import com.github.kr328.clash.core.Poller$$ExternalSyntheticLambda0;
import com.github.kr328.clash.i18n.I18n;
import com.github.kr328.clash.i18n.I18nComposable;
import com.github.kr328.clash.i18n.I18nImpl;
import com.github.kr328.clash.misc.Logger$log$builder$1;
import com.github.kr328.clash.misc.Logger$warn$1;
import java.io.FileDescriptor;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.ResultKt;
import kotlin.SynchronizedLazyImpl;
import kotlin.UInt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.sequences.FilteringSequence;
import kotlin.sequences.GeneratorSequence;
import kotlin.sequences.SequencesKt;
import kotlin.sequences.SequencesKt___SequencesJvmKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.android.HandlerContext;
import kotlinx.coroutines.sync.MutexImpl;
import okio.Okio;
import okio.Utf8;
import okio._UtilKt;
import rikka.shizuku.Shizuku;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class MainActivity extends NightAwareActivity {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final SynchronizedLazyImpl clash$delegate = new SynchronizedLazyImpl(new AppKt$App$1$1(2, this));

    /* JADX INFO: renamed from: com.github.kr328.clash.MainActivity$onCreate$2, reason: invalid class name */
    public final class AnonymousClass2 extends Lambda implements Function2 {
        public final /* synthetic */ I18nImpl $i18n;
        public final /* synthetic */ I18nImpl $i18nComposable;
        public final /* synthetic */ int $r8$classId = 0;
        public final /* synthetic */ Store $store;
        public final /* synthetic */ MutableState $windowInsets$delegate;

        /* JADX INFO: renamed from: com.github.kr328.clash.MainActivity$onCreate$2$1, reason: invalid class name */
        public final class AnonymousClass1 extends Lambda implements Function1 {
            public final /* synthetic */ Object $onBackPressedHandler;
            public final /* synthetic */ int $r8$classId;
            public final /* synthetic */ Object this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(OnBackPressedHandlerNode onBackPressedHandlerNode, OnBackPressedHandlerNode onBackPressedHandlerNode2) {
                super(1);
                this.$r8$classId = 17;
                this.$onBackPressedHandler = onBackPressedHandlerNode;
                this.this$0 = onBackPressedHandlerNode2;
            }

            public final DisposableEffectResult invoke() {
                int i = this.$r8$classId;
                int i2 = 0;
                Object obj = this.this$0;
                Object obj2 = this.$onBackPressedHandler;
                switch (i) {
                    case 0:
                        MainActivity$onCreate$2$1$onBackPressedCallback$1 mainActivity$onCreate$2$1$onBackPressedCallback$1 = new MainActivity$onCreate$2$1$onBackPressedCallback$1((OnBackPressedHandlerNode) obj2);
                        OnBackPressedDispatcher onBackPressedDispatcher = ((MainActivity) obj).mOnBackPressedDispatcher;
                        onBackPressedDispatcher.onBackPressedCallbacks.addLast(mainActivity$onCreate$2$1$onBackPressedCallback$1);
                        mainActivity$onCreate$2$1$onBackPressedCallback$1.cancellables.add(onBackPressedDispatcher.new OnBackPressedCancellable(mainActivity$onCreate$2$1$onBackPressedCallback$1));
                        if (Build.VERSION.SDK_INT >= 33) {
                            onBackPressedDispatcher.updateBackInvokedCallbackState$activity_release();
                        }
                        return new MainActivity$onCreate$2$1$invoke$$inlined$onDispose$1(i2, mainActivity$onCreate$2$1$onBackPressedCallback$1);
                    case 1:
                        PopupLayout popupLayout = (PopupLayout) obj;
                        popupLayout.setPositionProvider((PopupPositionProvider) obj2);
                        popupLayout.updatePosition();
                        return new SwitchKt$Switch$3$invoke$$inlined$onDispose$1(3);
                    case 16:
                        return new ViewModelsKt$createViewModel$1$invoke$$inlined$onDispose$1((BaseViewModel) obj, i2, (CoroutineScope) obj2);
                    default:
                        OnBackPressedHandlerNode onBackPressedHandlerNode = (OnBackPressedHandlerNode) obj2;
                        OnBackPressedHandlerNode onBackPressedHandlerNode2 = (OnBackPressedHandlerNode) obj;
                        onBackPressedHandlerNode.children.add(onBackPressedHandlerNode2);
                        return new ViewModelsKt$createViewModel$1$invoke$$inlined$onDispose$1(onBackPressedHandlerNode, 11, onBackPressedHandlerNode2);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public /* synthetic */ AnonymousClass1(Object obj, int i, Object obj2) {
                super(1);
                this.$r8$classId = i;
                this.this$0 = obj;
                this.$onBackPressedHandler = obj2;
            }

            /* JADX WARN: Removed duplicated region for block: B:49:0x00ca  */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invoke(java.lang.Object r13) {
                /*
                    Method dump skipped, instruction units count: 412
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.MainActivity.AnonymousClass2.AnonymousClass1.invoke(java.lang.Object):java.lang.Object");
            }

            public final void invoke(Logger$log$builder$1 logger$log$builder$1) {
                int i = this.$r8$classId;
                Object obj = this.$onBackPressedHandler;
                Object obj2 = this.this$0;
                switch (i) {
                    case 4:
                        logger$log$builder$1.value((RequestBuilder.Method) obj2, "method");
                        logger$log$builder$1.value((String) obj, "path");
                        break;
                    case 8:
                        logger$log$builder$1.value(((Profiles.Profile) obj2).id, "id");
                        logger$log$builder$1.value((Exception) obj, "err");
                        break;
                    case 11:
                        logger$log$builder$1.value(((DataViewModel.Group) obj2).name, "group");
                        logger$log$builder$1.value(((DataViewModel.Proxy) obj).name, "proxy");
                        break;
                    default:
                        logger$log$builder$1.value(((Property) obj2).key, "key");
                        logger$log$builder$1.value(((FlowsKt$unwrap$1) obj).getValue(), "value");
                        break;
                }
            }

            public final void invoke(Throwable th) {
                switch (this.$r8$classId) {
                    case 2:
                        ((Context) this.this$0).unbindService((ForwardService$Companion$startActivityForResult$2$conn$1) this.$onBackPressedHandler);
                        return;
                    case 3:
                        UInt.Companion companion = ShizukuService.Companion;
                        Shizuku.unbindUserService(UInt.Companion.args((Context) this.this$0), true);
                        return;
                    case 19:
                        Poller poller = Poller.INSTANCE;
                        FileDescriptor fileDescriptor = (FileDescriptor) this.this$0;
                        Poller.OnceCallback onceCallback = (Poller.OnceCallback) this.$onBackPressedHandler;
                        LinkedHashMap linkedHashMap = Poller.subscriptions;
                        synchronized (linkedHashMap) {
                            CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) linkedHashMap.get(fileDescriptor);
                            if (copyOnWriteArrayList != null && copyOnWriteArrayList.remove(onceCallback)) {
                                if (copyOnWriteArrayList.isEmpty()) {
                                    linkedHashMap.remove(fileDescriptor);
                                    Poller.pollerHandler.getLooper().getQueue().removeOnFileDescriptorEventListener(fileDescriptor);
                                } else {
                                    Poller.pollerHandler.getLooper().getQueue().addOnFileDescriptorEventListener(fileDescriptor, Poller.getEvents(copyOnWriteArrayList), new Poller$$ExternalSyntheticLambda0(0));
                                }
                            }
                        }
                        return;
                    case 20:
                        ((IBinder) this.this$0).unlinkToDeath((IBinder.DeathRecipient) this.$onBackPressedHandler, 0);
                        return;
                    case 21:
                        ((HandlerContext) this.this$0).handler.removeCallbacks((Runnable) this.$onBackPressedHandler);
                        return;
                    default:
                        ((MutexImpl) this.this$0).unlock(this.$onBackPressedHandler);
                        return;
                }
            }

            public final void invoke(boolean z) {
                int i = this.$r8$classId;
                Object obj = this.$onBackPressedHandler;
                Object obj2 = this.this$0;
                switch (i) {
                    case 6:
                        ViewModel viewModel = (ViewModel) obj2;
                        Listeners$Type listeners$Type = (Listeners$Type) obj;
                        MutableStateSet mutableStateSet = viewModel.operatingListeners;
                        if (!mutableStateSet.contains(listeners$Type)) {
                            mutableStateSet.add(listeners$Type);
                            Sui.launch$default(viewModel, null, 0, new ViewModel$setListenerEnabled$1(viewModel, listeners$Type, z, null), 3);
                            break;
                        }
                        break;
                    case 12:
                        com.github.kr328.clash.app.main.settings.ViewModel viewModel2 = (com.github.kr328.clash.app.main.settings.ViewModel) obj2;
                        Sui.launch$default(viewModel2, null, 0, new AppKt$AppProperties$1$1$1$1((AutoStartState) obj, z, viewModel2, null), 3);
                        break;
                    default:
                        com.github.kr328.clash.app.main.settings.ViewModel viewModel3 = (com.github.kr328.clash.app.main.settings.ViewModel) obj2;
                        ((Network$Outbound) obj).getClass();
                        Network$Outbound network$Outbound = new Network$Outbound(z);
                        viewModel3.getClass();
                        Sui.launch$default(viewModel3, null, 0, new ViewModel$setOutbound$1(viewModel3, network$Outbound, null), 3);
                        break;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Store store, I18nImpl i18nImpl, I18nImpl i18nImpl2, ParcelableSnapshotMutableState parcelableSnapshotMutableState) {
            super(2);
            this.$store = store;
            this.$i18n = i18nImpl;
            this.$i18nComposable = i18nImpl2;
            this.$windowInsets$delegate = parcelableSnapshotMutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            Unit unit = Unit.INSTANCE;
            switch (this.$r8$classId) {
                case 0:
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    break;
                default:
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    break;
            }
            return unit;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Store store, I18nImpl i18nImpl, I18nImpl i18nImpl2, MainActivity mainActivity, MutableState mutableState) {
            super(2);
            this.$store = store;
            this.$i18n = i18nImpl;
            this.$i18nComposable = i18nImpl2;
            MainActivity.this = mainActivity;
            this.$windowInsets$delegate = mutableState;
        }

        public final void invoke(Composer composer, int i) {
            int i2 = this.$r8$classId;
            MainActivity mainActivity = MainActivity.this;
            int i3 = 0;
            switch (i2) {
                case 0:
                    if ((i & 11) == 2) {
                        ComposerImpl composerImpl = (ComposerImpl) composer;
                        if (composerImpl.getSkipping()) {
                            composerImpl.skipToGroupEnd();
                        }
                    }
                    MainActivity$onCreate$2$onBackPressedHandler$1 mainActivity$onCreate$2$onBackPressedHandler$1 = new Function0() { // from class: com.github.kr328.clash.MainActivity$onCreate$2$onBackPressedHandler$1
                        @Override // kotlin.jvm.functions.Function0
                        public final /* bridge */ /* synthetic */ Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    StaticProvidableCompositionLocal staticProvidableCompositionLocal = BackHandlerKt.LocalOnBackPressedHandlerNode;
                    ComposerImpl composerImpl2 = (ComposerImpl) composer;
                    Object objM0m = _BOUNDARY$$ExternalSyntheticOutline0.m0m(composerImpl2, 1685068531, -492369756);
                    if (objM0m == Alignment.Companion.Empty) {
                        objM0m = new OnBackPressedHandlerNode(mainActivity$onCreate$2$onBackPressedHandler$1);
                        composerImpl2.updateValue(objM0m);
                    }
                    composerImpl2.end(false);
                    OnBackPressedHandlerNode onBackPressedHandlerNode = (OnBackPressedHandlerNode) objM0m;
                    composerImpl2.end(false);
                    composerImpl2.startReplaceableGroup(-290139123);
                    if (!onBackPressedHandlerNode.children.isEmpty()) {
                        UnsignedKt.DisposableEffect(onBackPressedHandlerNode, new AnonymousClass1(mainActivity, i3, onBackPressedHandlerNode), composerImpl2);
                    }
                    composerImpl2.end(false);
                    BackHandlerKt.UseRootBackPressedHandler(onBackPressedHandlerNode, Okio.composableLambda(composerImpl2, 959831483, new AnonymousClass2(this.$store, this.$i18n, this.$i18nComposable, MainActivity.this, this.$windowInsets$delegate)), composerImpl2, 56);
                    break;
                default:
                    if ((i & 11) == 2) {
                        ComposerImpl composerImpl3 = (ComposerImpl) composer;
                        if (composerImpl3.getSkipping()) {
                            composerImpl3.skipToGroupEnd();
                        }
                    }
                    StaticProvidableCompositionLocal staticProvidableCompositionLocal2 = StoreProviderKt.LocalStoreProvider;
                    Store store = this.$store;
                    StaticProvidableCompositionLocal staticProvidableCompositionLocal3 = ManagerKt.LocalCoreManager;
                    int i4 = MainActivity.$r8$clinit;
                    _UtilKt.CompositionLocalProvider(new ProvidedValue[]{staticProvidableCompositionLocal2.provides(store), TextKt.LocalI18n.provides(new I18n(this.$i18n)), TextKt.LocalI18nComposable.provides(new I18nComposable(this.$i18nComposable)), staticProvidableCompositionLocal3.provides((RemoteClash) mainActivity.clash$delegate.getValue())}, Okio.composableLambda(composer, -198033157, new MainActivity$onCreate$2$2$1(mainActivity, store, this.$windowInsets$delegate, i3)), composer, 56);
                    break;
            }
        }
    }

    @Override // com.github.kr328.clash.NightAwareActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            window.setDecorFitsSystemWindows(false);
        } else {
            window.getDecorView().setSystemUiVisibility(window.getDecorView().getSystemUiVisibility() | 1024 | 256 | 512);
        }
        if (i >= 28) {
            window.getAttributes().layoutInDisplayCutoutMode = 1;
        }
        Window window2 = getWindow();
        if (i >= 29) {
            window2.getDecorView().setForceDarkAllowed(false);
        }
        Sui.launch$default(this, null, 0, new MainActivity$launchWindowColorModeSync$1(this, null), 3);
        if ((i >= 33) && ActualKt.checkSelfPermission(this, "android.permission.POST_NOTIFICATIONS") != 0) {
            if (!((BuildCompat.isAtLeastT() || !TextUtils.equals("android.permission.POST_NOTIFICATIONS", "android.permission.POST_NOTIFICATIONS")) ? i >= 32 ? ActivityCompat$Api32Impl.shouldShowRequestPermissionRationale(this, "android.permission.POST_NOTIFICATIONS") : i == 31 ? ActivityCompat$Api31Impl.shouldShowRequestPermissionRationale(this, "android.permission.POST_NOTIFICATIONS") : ActivityCompat$Api23Impl.shouldShowRequestPermissionRationale(this, "android.permission.POST_NOTIFICATIONS") : false)) {
                Sui.launch$default(this, null, 0, new MainActivity$requestNotificationPermission$1(this, null), 3);
            }
        }
        final ParcelableSnapshotMutableState parcelableSnapshotMutableStateMutableStateOf$default = _UtilKt.mutableStateOf$default(LayoutInsets.Zero);
        getWindow().getDecorView().setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: com.github.kr328.clash.MainActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnApplyWindowInsetsListener
            public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                LayoutInsets layoutInsets;
                int i2 = MainActivity.$r8$clinit;
                DensityImpl densityImplDensity = ResultKt.Density(this.f$0);
                int i3 = Build.VERSION.SDK_INT;
                if (i3 >= 30) {
                    Insets insets = windowInsets.getInsets(WindowInsets.Type.systemBars());
                    layoutInsets = new LayoutInsets(densityImplDensity.mo33toDpu2uoSUM(insets.left), densityImplDensity.mo33toDpu2uoSUM(insets.top), densityImplDensity.mo33toDpu2uoSUM(insets.right), densityImplDensity.mo33toDpu2uoSUM(insets.bottom));
                } else {
                    layoutInsets = new LayoutInsets(densityImplDensity.mo33toDpu2uoSUM(windowInsets.getSystemWindowInsetLeft()), densityImplDensity.mo33toDpu2uoSUM(windowInsets.getSystemWindowInsetTop()), densityImplDensity.mo33toDpu2uoSUM(windowInsets.getSystemWindowInsetRight()), densityImplDensity.mo33toDpu2uoSUM(windowInsets.getSystemWindowInsetBottom()));
                }
                parcelableSnapshotMutableStateMutableStateOf$default.setValue(layoutInsets);
                return i3 >= 30 ? WindowInsets.CONSUMED : windowInsets.consumeSystemWindowInsets();
            }
        });
        ComposableLambdaImpl composableLambdaImplComposableLambdaInstance = Okio.composableLambdaInstance(new AnonymousClass2(Utf8.getStore(this), new I18nImpl(getResources()), new I18nImpl(getResources()), parcelableSnapshotMutableStateMutableStateOf$default), true, -239933041);
        ViewGroup.LayoutParams layoutParams = ComponentActivityKt.DefaultActivityContentLayoutParams;
        View childAt = ((ViewGroup) getWindow().getDecorView().findViewById(android.R.id.content)).getChildAt(0);
        ComposeView composeView = childAt instanceof ComposeView ? (ComposeView) childAt : null;
        if (composeView != null) {
            composeView.setParentCompositionContext(null);
            composeView.setContent(composableLambdaImplComposableLambdaInstance);
            return;
        }
        ComposeView composeView2 = new ComposeView(this);
        composeView2.setParentCompositionContext(null);
        composeView2.setContent(composableLambdaImplComposableLambdaInstance);
        View decorView = getWindow().getDecorView();
        if (_UtilKt.get(decorView) == null) {
            decorView.setTag(R.id.view_tree_lifecycle_owner, this);
        }
        if (((ViewModelStoreOwner) SequencesKt.firstOrNull(new FilteringSequence(new GeneratorSequence(SequencesKt___SequencesJvmKt.generateSequence(decorView, VpnService$createTun$1$1.INSTANCE$3), VpnService$createTun$1$1.INSTANCE$4), false, Logger$warn$1.INSTANCE$27))) == null) {
            decorView.setTag(R.id.view_tree_view_model_store_owner, this);
        }
        if (Utf8.get(decorView) == null) {
            decorView.setTag(R.id.view_tree_saved_state_registry_owner, this);
        }
        setContentView(composeView2, ComponentActivityKt.DefaultActivityContentLayoutParams);
    }
}
