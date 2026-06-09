package com.github.kr328.clash.app.main.overview;

import com.github.kr328.clash.app.api.Executor$Status;
import com.github.kr328.clash.app.api.Listeners$Listener;
import com.github.kr328.clash.app.main.overview.AppStatus;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: classes.dex */
public final class ViewModel$appStatus$1 extends SuspendLambda implements Function3 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object L$0;
    public /* synthetic */ Object L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ViewModel$appStatus$1(int i, Continuation continuation) {
        super(3, continuation);
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Unit unit = Unit.INSTANCE;
        switch (this.$r8$classId) {
            case 0:
                ViewModel$appStatus$1 viewModel$appStatus$1 = new ViewModel$appStatus$1(0, (Continuation) obj3);
                viewModel$appStatus$1.L$0 = (Executor$Status) obj;
                viewModel$appStatus$1.L$1 = (List) obj2;
                return viewModel$appStatus$1.invokeSuspend(unit);
            default:
                ViewModel$appStatus$1 viewModel$appStatus$12 = new ViewModel$appStatus$1(1, (Continuation) obj3);
                viewModel$appStatus$12.L$0 = (FlowCollector) obj;
                viewModel$appStatus$12.L$1 = (Object[]) obj2;
                return viewModel$appStatus$12.invokeSuspend(unit);
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = true;
        switch (this.$r8$classId) {
            case 0:
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Executor$Status executor$Status = (Executor$Status) this.L$0;
                List list = (List) this.L$1;
                String str = executor$Status.error;
                if (str != null) {
                    return new AppStatus.Error(str);
                }
                UUID uuid = executor$Status.profileId;
                if (uuid != null) {
                    if (!(uuid.getMostSignificantBits() == 0 && uuid.getLeastSignificantBits() == 0)) {
                        if (!(list instanceof Collection) || !list.isEmpty()) {
                            Iterator it = list.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (((Listeners$Listener) ((Pair) it.next()).second).enabled) {
                                        z = false;
                                    }
                                }
                            }
                        }
                        return z ? AppStatus.Idle.INSTANCE : AppStatus.Idle.INSTANCE$2;
                    }
                }
                return AppStatus.Idle.INSTANCE$1;
            default:
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    FlowCollector flowCollector = (FlowCollector) this.L$0;
                    List list2 = FilesKt__UtilsKt.toList((Listeners$Listener.Config[]) ((Object[]) this.L$1));
                    this.label = 1;
                    if (flowCollector.emit(list2, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
        }
    }
}
