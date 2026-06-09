package com.github.kr328.clash.app.main.proxy.vm;

import com.github.kr328.clash.MainActivity;
import com.github.kr328.clash.app.api.General;
import com.github.kr328.clash.app.main.proxy.vm.DataViewModel;
import com.github.kr328.clash.misc.Logger;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
public final class UIViewModel$select$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ DataViewModel.Group $group;
    public final /* synthetic */ DataViewModel.Proxy $proxy;
    public int label;
    public final /* synthetic */ UIViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UIViewModel$select$1(UIViewModel uIViewModel, DataViewModel.Group group, DataViewModel.Proxy proxy, Continuation continuation) {
        super(2, continuation);
        this.this$0 = uIViewModel;
        this.$group = group;
        this.$proxy = proxy;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new UIViewModel$select$1(this.this$0, this.$group, this.$proxy, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((UIViewModel$select$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        DataViewModel.Proxy proxy = this.$proxy;
        DataViewModel.Group group = this.$group;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                General general = this.this$0.context.api.proxies;
                String str = group.name;
                String str2 = proxy.name;
                this.label = 1;
                if (general.put(str, str2, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            group.now$delegate.setValue(proxy.name);
        } catch (Exception e) {
            ArrayList arrayList = Logger.providers;
            Logger.log(3, "Proxy", "Select failed", e, new MainActivity.AnonymousClass2.AnonymousClass1(group, 11, proxy));
        }
        return Unit.INSTANCE;
    }
}
