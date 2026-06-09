package com.github.kr328.clash.app.main.proxy.vm;

import com.github.kr328.clash.Clash;
import com.github.kr328.clash.app.api.ProxyProviders;
import com.github.kr328.clash.app.main.proxy.vm.DataViewModel;
import com.github.kr328.clash.app.main.proxy.vm.ReloadAction;
import com.github.kr328.clash.misc.Logger;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
public final class UIViewModel$urlTest$1$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ DataViewModel.Group $group;
    public final /* synthetic */ UrlTestKey$Provider $key;
    public final /* synthetic */ Function0 $releaseKey;
    public int label;
    public final /* synthetic */ UIViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UIViewModel$urlTest$1$1(UIViewModel uIViewModel, UrlTestKey$Provider urlTestKey$Provider, Function0 function0, DataViewModel.Group group, Continuation continuation) {
        super(2, continuation);
        this.this$0 = uIViewModel;
        this.$key = urlTestKey$Provider;
        this.$releaseKey = function0;
        this.$group = group;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new UIViewModel$urlTest$1$1(this.this$0, this.$key, this.$releaseKey, this.$group, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((UIViewModel$urlTest$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        UrlTestKey$Provider urlTestKey$Provider = this.$key;
        UIViewModel uIViewModel = this.this$0;
        Function0 function0 = this.$releaseKey;
        try {
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ProxyProviders proxyProviders = uIViewModel.context.api.proxyProviders;
                    String str = urlTestKey$Provider.name;
                    this.label = 1;
                    if (proxyProviders.test(str, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                DataViewModel dataViewModel = uIViewModel.data;
                String str2 = urlTestKey$Provider.name;
                dataViewModel.getClass();
                Logger.debug$default("Proxy", "Reload single provider", null, null, 12);
                dataViewModel.reload.mo581trySendJP2dKIU(new ReloadAction.Provider(str2));
            } catch (Exception e) {
                ArrayList arrayList = Logger.providers;
                Logger.log(3, "Proxy", "UrlTest failed", e, new Clash.AnonymousClass1.C00151.C00161(25, this.$group));
            }
            function0.invoke();
            return Unit.INSTANCE;
        } catch (Throwable th) {
            function0.invoke();
            throw th;
        }
    }
}
