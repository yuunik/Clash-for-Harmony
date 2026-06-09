package com.github.kr328.clash.app.main.profiles;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import android.content.res.Resources;
import androidx.compose.material3.SnackbarHostState;
import com.github.kr328.clash.R;
import com.github.kr328.clash.VpnService$createTun$1$1;
import com.github.kr328.clash.app.api.Executor$Config;
import com.github.kr328.clash.app.api.Executor$patchConfig$$inlined$request$default$1;
import com.github.kr328.clash.app.api.General;
import com.github.kr328.clash.app.api.client.RequestBuilder;
import com.github.kr328.clash.app.main.profiles.ViewModel$delete$1;
import com.github.kr328.clash.app.vm.ViewModelContext;
import com.github.kr328.clash.i18n.FormatterKt$DefaultFormatter$1;
import com.github.kr328.clash.misc.Logger;
import java.util.ArrayList;
import java.util.UUID;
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
public final class ViewModel$select$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ UUID $id;
    public int label;
    public final /* synthetic */ ViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewModel$select$1(ViewModel viewModel, UUID uuid, Continuation continuation) {
        super(2, continuation);
        this.this$0 = viewModel;
        this.$id = uuid;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ViewModel$select$1(this.this$0, this.$id, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ViewModel$select$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        Unit unit = Unit.INSTANCE;
        ViewModel viewModel = this.this$0;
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
            String str = (String) formatterKt$DefaultFormatter$1.format(_BOUNDARY$$ExternalSyntheticOutline0.m(resources, 0), resources.getString(R.string.i18n_profiles_status_errors_select), new Object[]{message});
            this.label = 2;
            if (SnackbarHostState.showSnackbar$default(snackbarHostState, str, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ArrayList arrayList = Logger.providers;
            UUID uuid = this.$id;
            Logger.debug$default("Profiles", "select", null, new ViewModel$delete$1.AnonymousClass1(uuid, 2), 4);
            General general = viewModel.context.api.executor;
            Executor$Config executor$Config = new Executor$Config(uuid);
            this.label = 1;
            Object objWithContext = Sui.withContext(Dispatchers.IO, new Executor$patchConfig$$inlined$request$default$1(executor$Config, general.api.http, "/executor/config", RequestBuilder.Method.PATCH, VpnService$createTun$1$1.INSTANCE$8, null), this);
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
