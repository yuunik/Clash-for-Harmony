package com.github.kr328.clash.app.main.profiles.creator;

import com.github.kr328.clash.app.shell.FilePicker;
import com.github.kr328.clash.app.shell.ShellFile;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
public final class CreateFieldsKt$CreateFilePicker$1$1$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ FilePicker $filePicker;
    public final /* synthetic */ Function1 $onFileUpdated;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreateFieldsKt$CreateFilePicker$1$1$1(FilePicker filePicker, Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.$filePicker = filePicker;
        this.$onFileUpdated = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new CreateFieldsKt$CreateFilePicker$1$1$1(this.$filePicker, this.$onFileUpdated, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CreateFieldsKt$CreateFilePicker$1$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = this.$filePicker.pick(this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        ShellFile shellFile = (ShellFile) obj;
        if (shellFile != null) {
            this.$onFileUpdated.invoke(shellFile);
        }
        return Unit.INSTANCE;
    }
}
