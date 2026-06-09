package com.github.kr328.clash.app.util;

import com.github.kr328.clash.app.util.TaskState;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
public final class TaskRunner$submit$launchedJob$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Object $request;
    public final /* synthetic */ Task $task;
    public int label;
    public final /* synthetic */ TaskRunner this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TaskRunner$submit$launchedJob$1(Task task, Object obj, TaskRunner taskRunner, Continuation continuation) {
        super(2, continuation);
        this.$task = task;
        this.$request = obj;
        this.this$0 = taskRunner;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new TaskRunner$submit$launchedJob$1(this.$task, this.$request, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TaskRunner$submit$launchedJob$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        Unit unit = Unit.INSTANCE;
        TaskRunner taskRunner = this.this$0;
        Object obj2 = this.$request;
        Task task = this.$task;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                TaskRunner$submit$launchedJob$1$report$1 taskRunner$submit$launchedJob$1$report$1 = new TaskRunner$submit$launchedJob$1$report$1(task, obj2);
                task.state.setValue(new TaskState.Executing(obj2, null));
                Function3 function3 = taskRunner.handler;
                this.label = 1;
                obj = function3.invoke(taskRunner$submit$launchedJob$1$report$1, obj2, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (CancellationException unused) {
            taskRunner.runningTask.compareAndSet(task, null);
            return unit;
        } catch (Exception e) {
            obj = new Result.Failure(e);
        }
        task.state.setValue(new TaskState.Executed(obj2, obj));
        return unit;
    }
}
