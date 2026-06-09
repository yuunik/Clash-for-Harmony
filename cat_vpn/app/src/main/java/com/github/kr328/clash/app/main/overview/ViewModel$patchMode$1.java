package com.github.kr328.clash.app.main.overview;

import com.github.kr328.clash.Clash;
import com.github.kr328.clash.VpnService$createTun$1$1;
import com.github.kr328.clash.app.api.General;
import com.github.kr328.clash.app.api.General$patch$$inlined$request$default$1;
import com.github.kr328.clash.app.api.client.RequestBuilder;
import com.github.kr328.clash.misc.Logger;
import java.util.ArrayList;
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
public final class ViewModel$patchMode$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ General.Config.Mode $m;
    public int label;
    public final /* synthetic */ ViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewModel$patchMode$1(ViewModel viewModel, General.Config.Mode mode, Continuation continuation) {
        super(2, continuation);
        this.this$0 = viewModel;
        this.$m = mode;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ViewModel$patchMode$1(this.this$0, this.$m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ViewModel$patchMode$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        Unit unit = Unit.INSTANCE;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ArrayList arrayList = Logger.providers;
            General.Config.Mode mode = this.$m;
            Logger.debug$default("Overview", "Patch mode", null, new Clash.AnonymousClass1.C00151.C00161(20, mode), 4);
            General general = this.this$0.context.api.general;
            General.Config config = new General.Config(mode);
            this.label = 1;
            Object objWithContext = Sui.withContext(Dispatchers.IO, new General$patch$$inlined$request$default$1(config, general.api.http, "/general", RequestBuilder.Method.PATCH, VpnService$createTun$1$1.INSTANCE$8, null), this);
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
        return unit;
    }
}
