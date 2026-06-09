package com.github.kr328.clash.app.main.overview;

import com.github.kr328.clash.VpnService$createTun$1$1;
import com.github.kr328.clash.app.api.Bandwidth$reset$$inlined$request$default$1;
import com.github.kr328.clash.app.api.Connections$countReset$$inlined$request$default$1;
import com.github.kr328.clash.app.api.General;
import com.github.kr328.clash.app.api.client.RequestBuilder;
import com.github.kr328.clash.misc.Logger;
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
public final class ViewModel$resetStatistics$1 extends SuspendLambda implements Function2 {
    public int label;
    public final /* synthetic */ ViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewModel$resetStatistics$1(ViewModel viewModel, Continuation continuation) {
        super(2, continuation);
        this.this$0 = viewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ViewModel$resetStatistics$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ViewModel$resetStatistics$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        VpnService$createTun$1$1 vpnService$createTun$1$1 = VpnService$createTun$1$1.INSTANCE$9;
        RequestBuilder.Method method = RequestBuilder.Method.DELETE;
        Unit unit = Unit.INSTANCE;
        ViewModel viewModel = this.this$0;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Logger.debug$default("Overview", "Reset statistics", null, null, 12);
            General general = viewModel.context.api.connections;
            this.label = 1;
            Object objWithContext = Sui.withContext(Dispatchers.IO, new Connections$countReset$$inlined$request$default$1(general.api.http, "/connections/count", method, vpnService$createTun$1$1, null), this);
            if (objWithContext != coroutineSingletons) {
                objWithContext = unit;
            }
            if (objWithContext == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        General general2 = viewModel.context.api.bandwidth;
        this.label = 2;
        Object objWithContext2 = Sui.withContext(Dispatchers.IO, new Bandwidth$reset$$inlined$request$default$1(general2.api.http, "/bandwidth", method, vpnService$createTun$1$1, null), this);
        if (objWithContext2 != coroutineSingletons) {
            objWithContext2 = unit;
        }
        return objWithContext2 == coroutineSingletons ? coroutineSingletons : unit;
    }
}
