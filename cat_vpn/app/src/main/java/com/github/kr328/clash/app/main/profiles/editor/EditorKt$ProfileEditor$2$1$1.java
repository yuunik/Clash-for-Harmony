package com.github.kr328.clash.app.main.profiles.editor;

import androidx.compose.runtime.State;
import com.github.kr328.clash.app.main.profiles.editor.Action;
import com.github.kr328.clash.app.util.TaskState;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
public final class EditorKt$ProfileEditor$2$1$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ State $model$delegate;
    public final /* synthetic */ Function0 $onCloseRequest;
    public final /* synthetic */ TaskState $state;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditorKt$ProfileEditor$2$1$1(TaskState taskState, Function0 function0, State state, Continuation continuation) {
        super(2, continuation);
        this.$state = taskState;
        this.$onCloseRequest = function0;
        this.$model$delegate = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new EditorKt$ProfileEditor$2$1$1(this.$state, this.$onCloseRequest, this.$model$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        EditorKt$ProfileEditor$2$1$1 editorKt$ProfileEditor$2$1$1 = (EditorKt$ProfileEditor$2$1$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        editorKt$ProfileEditor$2$1$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ResultKt.throwOnFailure(obj);
        if (((TaskState.Executed) this.$state).request instanceof Action.Store) {
            this.$onCloseRequest.invoke();
        }
        ((ViewModel) this.$model$delegate.getValue()).tasks.reset();
        return Unit.INSTANCE;
    }
}
