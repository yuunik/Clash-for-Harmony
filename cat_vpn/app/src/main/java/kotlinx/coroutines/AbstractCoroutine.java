package kotlinx.coroutines;

import androidx.compose.ui.ActualKt;
import androidx.startup.StartupException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.UInt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function2;
import okio.Utf8;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractCoroutine extends JobSupport implements Continuation, CoroutineScope {
    public final CoroutineContext context;

    public AbstractCoroutine(CoroutineContext coroutineContext, boolean z) {
        super(z);
        initParentJob((Job) coroutineContext.get(UInt.Companion.$$INSTANCE$2));
        this.context = coroutineContext.plus(this);
    }

    @Override // kotlinx.coroutines.JobSupport
    public final String cancellationExceptionMessage() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override // kotlin.coroutines.Continuation
    public final CoroutineContext getContext() {
        return this.context;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.context;
    }

    @Override // kotlinx.coroutines.JobSupport
    public final void handleOnCompletionException$kotlinx_coroutines_core(StartupException startupException) {
        Sui.handleCoroutineException(this.context, startupException);
    }

    @Override // kotlinx.coroutines.JobSupport, kotlinx.coroutines.Job
    public boolean isActive() {
        return super.isActive();
    }

    @Override // kotlinx.coroutines.JobSupport
    public String nameString$kotlinx_coroutines_core() {
        return super.nameString$kotlinx_coroutines_core();
    }

    public void onCancelled(Throwable th, boolean z) {
    }

    public void onCompleted(Object obj) {
    }

    @Override // kotlinx.coroutines.JobSupport
    public final void onCompletionInternal(Object obj) {
        if (!(obj instanceof CompletedExceptionally)) {
            onCompleted(obj);
            return;
        }
        CompletedExceptionally completedExceptionally = (CompletedExceptionally) obj;
        Throwable th = completedExceptionally.cause;
        completedExceptionally.getClass();
        onCancelled(th, CompletedExceptionally._handled$FU.get(completedExceptionally) != 0);
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        Throwable thM547exceptionOrNullimpl = Result.m547exceptionOrNullimpl(obj);
        if (thM547exceptionOrNullimpl != null) {
            obj = new CompletedExceptionally(thM547exceptionOrNullimpl, false);
        }
        Object objMakeCompletingOnce$kotlinx_coroutines_core = makeCompletingOnce$kotlinx_coroutines_core(obj);
        if (objMakeCompletingOnce$kotlinx_coroutines_core == ResultKt.COMPLETING_WAITING_CHILDREN) {
            return;
        }
        afterResume(objMakeCompletingOnce$kotlinx_coroutines_core);
    }

    public final void start$enumunboxing$(int i, AbstractCoroutine abstractCoroutine, Function2 function2) {
        Object failure;
        if (i == 0) {
            throw null;
        }
        int i2 = i - 1;
        Unit unit = Unit.INSTANCE;
        if (i2 == 0) {
            try {
                ResultKt.resumeCancellableWith(ResultKt.intercepted(ResultKt.createCoroutineUnintercepted(abstractCoroutine, this, function2)), unit, null);
                return;
            } catch (Throwable th) {
                resumeWith(new Result.Failure(th));
                throw th;
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                ResultKt.intercepted(ResultKt.createCoroutineUnintercepted(abstractCoroutine, this, function2)).resumeWith(unit);
                return;
            }
            if (i2 != 3) {
                throw new StartupException();
            }
            try {
                CoroutineContext coroutineContext = this.context;
                Object objUpdateThreadContext = ActualKt.updateThreadContext(coroutineContext, null);
                try {
                    Utf8.beforeCheckcastToFunctionOfArity(2, function2);
                    failure = function2.invoke(abstractCoroutine, this);
                    if (failure == CoroutineSingletons.COROUTINE_SUSPENDED) {
                        return;
                    }
                } finally {
                    ActualKt.restoreThreadContext(coroutineContext, objUpdateThreadContext);
                }
            } catch (Throwable th2) {
                failure = new Result.Failure(th2);
            }
            resumeWith(failure);
        }
    }
}
