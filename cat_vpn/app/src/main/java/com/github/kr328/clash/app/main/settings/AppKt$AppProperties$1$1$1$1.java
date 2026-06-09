package com.github.kr328.clash.app.main.settings;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import android.content.res.Resources;
import androidx.compose.material3.SnackbarHostState;
import com.github.kr328.clash.R;
import com.github.kr328.clash.app.shell.AutoStartState;
import com.github.kr328.clash.app.shell.AutoStartState$setEnabled$2;
import com.github.kr328.clash.app.vm.ViewModelContext;
import com.github.kr328.clash.i18n.FormatterKt$DefaultFormatter$1;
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
public final class AppKt$AppProperties$1$1$1$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ AutoStartState $autoStartState;
    public final /* synthetic */ boolean $it;
    public final /* synthetic */ ViewModel $vm;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppKt$AppProperties$1$1$1$1(AutoStartState autoStartState, boolean z, ViewModel viewModel, Continuation continuation) {
        super(2, continuation);
        this.$autoStartState = autoStartState;
        this.$it = z;
        this.$vm = viewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AppKt$AppProperties$1$1$1$1(this.$autoStartState, this.$it, this.$vm, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AppKt$AppProperties$1$1$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        Unit unit = Unit.INSTANCE;
        try {
        } catch (Exception e) {
            ViewModelContext viewModelContext = this.$vm.context;
            SnackbarHostState snackbarHostState = viewModelContext.toast;
            String message = e.getMessage();
            if (message == null) {
                message = e.toString();
            }
            FormatterKt$DefaultFormatter$1 formatterKt$DefaultFormatter$1 = FormatterKt$DefaultFormatter$1.INSTANCE;
            Resources resources = viewModelContext.texts.RES;
            String str = (String) formatterKt$DefaultFormatter$1.format(_BOUNDARY$$ExternalSyntheticOutline0.m(resources, 0), resources.getString(R.string.i18n_settings_app_app_auto_start_error), new Object[]{message});
            this.label = 2;
            if (SnackbarHostState.showSnackbar$default(snackbarHostState, str, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            AutoStartState autoStartState = this.$autoStartState;
            boolean z = this.$it;
            this.label = 1;
            autoStartState.getClass();
            Object objWithContext = Sui.withContext(Dispatchers.IO, new AutoStartState$setEnabled$2(autoStartState, z, null), this);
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
