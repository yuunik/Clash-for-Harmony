package com.github.kr328.clash.app.main.proxy.vm;

import androidx.startup.StartupException;
import com.github.kr328.clash.Clash;
import com.github.kr328.clash.app.api.ProxyProviders;
import com.github.kr328.clash.app.main.proxy.vm.DataViewModel;
import com.github.kr328.clash.app.main.proxy.vm.ReloadAction;
import com.github.kr328.clash.app.util.MutableStateSet;
import com.github.kr328.clash.app.vm.BaseViewModel;
import com.github.kr328.clash.app.vm.ViewModelContext;
import com.github.kr328.clash.misc.Logger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class UIViewModel extends BaseViewModel {
    public final DataViewModel data;
    public final MutableStateSet urlTesting;
    public final MutableStateSet visibleGroups;

    /* JADX INFO: renamed from: com.github.kr328.clash.app.main.proxy.vm.UIViewModel$urlTest$2, reason: invalid class name */
    public final class AnonymousClass2 extends SuspendLambda implements Function2 {
        public final /* synthetic */ UrlTestKey$Proxy $key;
        public final /* synthetic */ DataViewModel.Proxy $proxy;
        public final /* synthetic */ Function0 $releaseKey;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(UrlTestKey$Proxy urlTestKey$Proxy, Function0 function0, DataViewModel.Proxy proxy, Continuation continuation) {
            super(2, continuation);
            this.$key = urlTestKey$Proxy;
            this.$releaseKey = function0;
            this.$proxy = proxy;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return UIViewModel.this.new AnonymousClass2(this.$key, this.$releaseKey, this.$proxy, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            UrlTestKey$Proxy urlTestKey$Proxy = this.$key;
            UIViewModel uIViewModel = UIViewModel.this;
            Function0 function0 = this.$releaseKey;
            try {
                try {
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        ProxyProviders proxyProviders = uIViewModel.context.api.proxyProviders;
                        String str = urlTestKey$Proxy.providerName;
                        String str2 = urlTestKey$Proxy.name;
                        this.label = 1;
                        if (proxyProviders.test(str, str2, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    DataViewModel dataViewModel = uIViewModel.data;
                    String str3 = urlTestKey$Proxy.providerName;
                    dataViewModel.getClass();
                    Logger.debug$default("Proxy", "Reload single provider", null, null, 12);
                    dataViewModel.reload.mo581trySendJP2dKIU(new ReloadAction.Provider(str3));
                } catch (Exception e) {
                    ArrayList arrayList = Logger.providers;
                    Logger.log(3, "Proxy", "UrlTest failed", e, new Clash.AnonymousClass1.C00151.C00161(26, this.$proxy));
                }
                function0.invoke();
                return Unit.INSTANCE;
            } catch (Throwable th) {
                function0.invoke();
                throw th;
            }
        }
    }

    public UIViewModel(ViewModelContext viewModelContext, DataViewModel dataViewModel) {
        super(viewModelContext);
        this.data = dataViewModel;
        dataViewModel.reload();
        Collection collection = (Collection) PropertiesKt.PropVisibleGroups.get(viewModelContext.store);
        MutableStateSet mutableStateSet = new MutableStateSet();
        mutableStateSet.addAll(collection);
        this.visibleGroups = mutableStateSet;
        this.urlTesting = new MutableStateSet();
    }

    public final List getGroups() {
        return (List) this.data.groups$delegate.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [com.github.kr328.clash.app.main.proxy.vm.UIViewModel$holdUrlTesting$1] */
    /* JADX WARN: Type inference failed for: r0v7, types: [com.github.kr328.clash.app.main.proxy.vm.UIViewModel$holdUrlTesting$1] */
    public final AnonymousClass1 holdUrlTesting(final Sui sui) {
        boolean z = sui instanceof UrlTestKey$Provider;
        MutableStateSet mutableStateSet = this.urlTesting;
        if (z) {
            if (!mutableStateSet.add(sui)) {
                return null;
            }
            final int i = 0;
            return new Function0(this) { // from class: com.github.kr328.clash.app.main.proxy.vm.UIViewModel.holdUrlTesting.1
                public final /* synthetic */ UIViewModel this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                    this.this$0 = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final /* bridge */ /* synthetic */ Object invoke() {
                    Unit unit = Unit.INSTANCE;
                    switch (i) {
                        case 0:
                            m530invoke();
                            break;
                        default:
                            m530invoke();
                            break;
                    }
                    return unit;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m530invoke() {
                    int i2 = i;
                    Sui sui2 = sui;
                    UIViewModel uIViewModel = this.this$0;
                    switch (i2) {
                        case 0:
                            uIViewModel.urlTesting.remove(sui2);
                            break;
                        default:
                            uIViewModel.urlTesting.remove(sui2);
                            break;
                    }
                }
            };
        }
        if (!(sui instanceof UrlTestKey$Proxy)) {
            throw new StartupException();
        }
        if (mutableStateSet.contains(new UrlTestKey$Provider(((UrlTestKey$Proxy) sui).providerName)) || !mutableStateSet.add(sui)) {
            return null;
        }
        final int i2 = 1;
        return new Function0(this) { // from class: com.github.kr328.clash.app.main.proxy.vm.UIViewModel.holdUrlTesting.1
            public final /* synthetic */ UIViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.this$0 = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* bridge */ /* synthetic */ Object invoke() {
                Unit unit = Unit.INSTANCE;
                switch (i2) {
                    case 0:
                        m530invoke();
                        break;
                    default:
                        m530invoke();
                        break;
                }
                return unit;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m530invoke() {
                int i22 = i2;
                Sui sui2 = sui;
                UIViewModel uIViewModel = this.this$0;
                switch (i22) {
                    case 0:
                        uIViewModel.urlTesting.remove(sui2);
                        break;
                    default:
                        uIViewModel.urlTesting.remove(sui2);
                        break;
                }
            }
        };
    }

    public final boolean isVisible(DataViewModel.Group group) {
        return this.visibleGroups.contains(group.name);
    }

    public final void setVisible(DataViewModel.Group group, boolean z) {
        String str = group.name;
        MutableStateSet mutableStateSet = this.visibleGroups;
        if (z) {
            mutableStateSet.add(str);
        } else {
            mutableStateSet.remove(str);
        }
        PropertiesKt.PropVisibleGroups.put(this.context.store, CollectionsKt___CollectionsKt.toSet(mutableStateSet));
    }

    public final void urlTest(DataViewModel.Group group) {
        Iterator it = group.providers.iterator();
        while (it.hasNext()) {
            UrlTestKey$Provider urlTestKey$Provider = new UrlTestKey$Provider(((DataViewModel.Provider) it.next()).name);
            AnonymousClass1 anonymousClass1HoldUrlTesting = holdUrlTesting(urlTestKey$Provider);
            if (anonymousClass1HoldUrlTesting != null) {
                Sui.launch$default(this, null, 0, new UIViewModel$urlTest$1$1(this, urlTestKey$Provider, anonymousClass1HoldUrlTesting, group, null), 3);
            }
        }
    }
}
