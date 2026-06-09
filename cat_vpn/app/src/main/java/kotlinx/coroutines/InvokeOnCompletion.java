package kotlinx.coroutines;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class InvokeOnCompletion extends JobNode {
    public final /* synthetic */ int $r8$classId;
    public final Object handler;

    public /* synthetic */ InvokeOnCompletion(int i, Object obj) {
        this.$r8$classId = i;
        this.handler = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Unit unit = Unit.INSTANCE;
        switch (this.$r8$classId) {
            case 0:
                invoke((Throwable) obj);
                break;
            case 1:
                invoke((Throwable) obj);
                break;
            case 2:
                invoke((Throwable) obj);
                break;
            default:
                invoke((Throwable) obj);
                break;
        }
        return unit;
    }

    @Override // kotlinx.coroutines.JobNode
    public final void invoke(Throwable th) {
        int i = this.$r8$classId;
        Object obj = this.handler;
        switch (i) {
            case 0:
                ((Function1) obj).invoke(th);
                break;
            case 1:
                ((DisposableHandle) obj).dispose();
                break;
            case 2:
                Object state$kotlinx_coroutines_core = getJob().getState$kotlinx_coroutines_core();
                CancellableContinuationImpl cancellableContinuationImpl = (CancellableContinuationImpl) obj;
                if (!(state$kotlinx_coroutines_core instanceof CompletedExceptionally)) {
                    cancellableContinuationImpl.resumeWith(ResultKt.unboxState(state$kotlinx_coroutines_core));
                } else {
                    cancellableContinuationImpl.resumeWith(new Result.Failure(((CompletedExceptionally) state$kotlinx_coroutines_core).cause));
                }
                break;
            default:
                ((Continuation) obj).resumeWith(Unit.INSTANCE);
                break;
        }
    }
}
