package com.github.kr328.clash.app.main.settings;

import com.github.kr328.clash.VpnService$createTun$1$1;
import com.github.kr328.clash.app.api.Profiles;
import com.github.kr328.clash.app.api.Profiles$getConfig$$inlined$request$default$1;
import com.github.kr328.clash.app.api.client.RequestBuilder;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.Dispatchers;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class ViewModel$profiles$2 extends SuspendLambda implements Function1 {
    public int label;
    public final /* synthetic */ ViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewModel$profiles$2(ViewModel viewModel, Continuation continuation) {
        super(1, continuation);
        this.this$0 = viewModel;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return new ViewModel$profiles$2(this.this$0, (Continuation) obj).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Profiles profiles = this.this$0.context.api.profiles;
            this.label = 1;
            obj = Sui.withContext(Dispatchers.IO, new Profiles$getConfig$$inlined$request$default$1(profiles.api.http, "/profiles/config", RequestBuilder.Method.GET, VpnService$createTun$1$1.INSTANCE$9, null), this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
