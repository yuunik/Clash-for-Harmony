package com.github.kr328.clash.app.main.settings;

import com.github.kr328.clash.VpnService$createTun$1$1;
import com.github.kr328.clash.app.api.General;
import com.github.kr328.clash.app.api.Network$Outbound;
import com.github.kr328.clash.app.api.Network$patchOutbound$$inlined$request$default$1;
import com.github.kr328.clash.app.api.client.RequestBuilder;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class ViewModel$setOutbound$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Network$Outbound $outbound;
    public int label;
    public final /* synthetic */ ViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewModel$setOutbound$1(ViewModel viewModel, Network$Outbound network$Outbound, Continuation continuation) {
        super(2, continuation);
        this.this$0 = viewModel;
        this.$outbound = network$Outbound;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ViewModel$setOutbound$1(this.this$0, this.$outbound, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ViewModel$setOutbound$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        Unit unit = Unit.INSTANCE;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                General general = this.this$0.context.api.network;
                Network$Outbound network$Outbound = this.$outbound;
                this.label = 1;
                Object objWithContext = Sui.withContext(Dispatchers.IO, new Network$patchOutbound$$inlined$request$default$1(network$Outbound, general.api.http, "/network/outbound", RequestBuilder.Method.PATCH, VpnService$createTun$1$1.INSTANCE$8, null), this);
                if (objWithContext != coroutineSingletons) {
                    objWithContext = unit;
                }
                if (objWithContext == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (Exception unused) {
        }
        return unit;
    }
}
