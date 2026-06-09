package com.github.kr328.clash.app.main.profiles.editor;

import com.github.kr328.clash.app.main.profiles.editor.Action;
import com.github.kr328.clash.app.main.profiles.editor.FileID;
import com.github.kr328.clash.app.shell.FilePicker;
import com.github.kr328.clash.app.shell.ShellFile;
import com.github.kr328.clash.app.util.TaskRunner;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
public final class EditPageKt$EditPage$1$1$1$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ FilePicker $filePicker;
    public final /* synthetic */ ViewModel $model;
    public FileID.Config L$1;
    public TaskRunner L$2;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditPageKt$EditPage$1$1$1$2(FilePicker filePicker, ViewModel viewModel, Continuation continuation) {
        super(2, continuation);
        this.$filePicker = filePicker;
        this.$model = viewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new EditPageKt$EditPage$1$1$1$2(this.$filePicker, this.$model, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((EditPageKt$EditPage$1$1$1$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        TaskRunner taskRunner;
        FileID.Config config;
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
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                taskRunner = this.L$2;
                config = this.L$1;
                ResultKt.throwOnFailure(obj);
                taskRunner.submit(new Action.UploadFile(config, (byte[]) obj));
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
        }
        ShellFile shellFile = (ShellFile) obj;
        if (shellFile != null) {
            TaskRunner taskRunner2 = this.$model.tasks;
            FileID.Config config2 = FileID.Config.INSTANCE;
            this.L$1 = config2;
            this.L$2 = taskRunner2;
            this.label = 2;
            obj = shellFile.readBytes(this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
            taskRunner = taskRunner2;
            config = config2;
            taskRunner.submit(new Action.UploadFile(config, (byte[]) obj));
        }
        return Unit.INSTANCE;
    }
}
