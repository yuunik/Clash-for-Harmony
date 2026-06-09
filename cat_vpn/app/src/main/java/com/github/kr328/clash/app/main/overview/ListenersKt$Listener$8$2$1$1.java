package com.github.kr328.clash.app.main.overview;

import androidx.compose.material3.SnackbarHostState;
import com.github.kr328.clash.R;
import com.github.kr328.clash.app.api.Listeners$Listener;
import com.github.kr328.clash.app.shell.Clipboard;
import com.github.kr328.clash.app.shell.Clipboard$setText$2;
import com.github.kr328.clash.app.vm.ViewModelContext;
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
public final class ListenersKt$Listener$8$2$1$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Clipboard $clipboard;
    public final /* synthetic */ Listeners$Listener $listener;
    public final /* synthetic */ ViewModel $model;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ListenersKt$Listener$8$2$1$1(Clipboard clipboard, Listeners$Listener listeners$Listener, ViewModel viewModel, Continuation continuation) {
        super(2, continuation);
        this.$clipboard = clipboard;
        this.$listener = listeners$Listener;
        this.$model = viewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ListenersKt$Listener$8$2$1$1(this.$clipboard, this.$listener, this.$model, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ListenersKt$Listener$8$2$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String str = ((Listeners$Listener.Status.ExternalController) this.$listener.status).secret;
            this.label = 1;
            Clipboard clipboard = this.$clipboard;
            clipboard.getClass();
            if (Sui.withContext(Dispatchers.Default, new Clipboard$setText$2(clipboard, str, null), this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
        }
        ViewModelContext viewModelContext = this.$model.context;
        SnackbarHostState snackbarHostState = viewModelContext.toast;
        String string = viewModelContext.texts.RES.getString(R.string.i18n_overview_listeners_toasts_copied);
        this.label = 2;
        if (SnackbarHostState.showSnackbar$default(snackbarHostState, string, this) == coroutineSingletons) {
            return coroutineSingletons;
        }
        return Unit.INSTANCE;
    }
}
