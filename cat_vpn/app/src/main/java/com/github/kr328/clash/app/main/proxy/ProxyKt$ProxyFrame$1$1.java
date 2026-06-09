package com.github.kr328.clash.app.main.proxy;

import com.github.kr328.clash.app.main.proxy.layout.ProxyListLayoutState;
import com.github.kr328.clash.app.main.proxy.vm.PropertiesKt;
import com.github.kr328.clash.app.main.proxy.vm.UIViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
public final class ProxyKt$ProxyFrame$1$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ UIViewModel $model;
    public final /* synthetic */ ProxyListLayoutState $state;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProxyKt$ProxyFrame$1$1(UIViewModel uIViewModel, ProxyListLayoutState proxyListLayoutState, Continuation continuation) {
        super(2, continuation);
        this.$model = uIViewModel;
        this.$state = proxyListLayoutState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ProxyKt$ProxyFrame$1$1(this.$model, this.$state, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ProxyKt$ProxyFrame$1$1 proxyKt$ProxyFrame$1$1 = (ProxyKt$ProxyFrame$1$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        proxyKt$ProxyFrame$1$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ResultKt.throwOnFailure(obj);
        PropertiesKt.PropProxyOffset.put(this.$model.context.store, new Integer((int) this.$state.getOffset()));
        return Unit.INSTANCE;
    }
}
