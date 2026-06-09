package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.NotImplementedError;
import kotlin.UnsignedKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.scheduling.Task;
import kotlinx.coroutines.scheduling.TasksKt;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public abstract class DispatchedTask extends Task {
    public int resumeMode;

    public DispatchedTask(int i) {
        super(0L, TasksKt.NonBlockingContext);
        this.resumeMode = i;
    }

    public abstract void cancelCompletedResult$kotlinx_coroutines_core(Object obj, CancellationException cancellationException);

    public abstract Continuation getDelegate$kotlinx_coroutines_core();

    public Throwable getExceptionalResult$kotlinx_coroutines_core(Object obj) {
        CompletedExceptionally completedExceptionally = obj instanceof CompletedExceptionally ? (CompletedExceptionally) obj : null;
        if (completedExceptionally != null) {
            return completedExceptionally.cause;
        }
        return null;
    }

    public Object getSuccessfulResult$kotlinx_coroutines_core(Object obj) {
        return obj;
    }

    public final void handleFatalException(Throwable th, Throwable th2) {
        if (th == null && th2 == null) {
            return;
        }
        if (th != null && th2 != null) {
            UnsignedKt.addSuppressed(th, th2);
        }
        if (th == null) {
            th = th2;
        }
        Sui.handleCoroutineException(getDelegate$kotlinx_coroutines_core().getContext(), new NotImplementedError("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0044  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() {
        /*
            r13 = this;
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            okhttp3.TlsVersion$Companion r1 = r13.taskContext
            kotlin.coroutines.Continuation r2 = r13.getDelegate$kotlinx_coroutines_core()     // Catch: java.lang.Throwable -> L98
            kotlinx.coroutines.internal.DispatchedContinuation r2 = (kotlinx.coroutines.internal.DispatchedContinuation) r2     // Catch: java.lang.Throwable -> L98
            kotlin.coroutines.Continuation r3 = r2.continuation     // Catch: java.lang.Throwable -> L98
            java.lang.Object r2 = r2.countOrElement     // Catch: java.lang.Throwable -> L98
            kotlin.coroutines.CoroutineContext r4 = r3.getContext()     // Catch: java.lang.Throwable -> L98
            java.lang.Object r2 = androidx.compose.ui.ActualKt.updateThreadContext(r4, r2)     // Catch: java.lang.Throwable -> L98
            kotlinx.coroutines.internal.Symbol r5 = androidx.compose.ui.ActualKt.NO_THREAD_ELEMENTS     // Catch: java.lang.Throwable -> L98
            r6 = 0
            if (r2 == r5) goto L20
            kotlinx.coroutines.UndispatchedCoroutine r5 = kotlin.ResultKt.updateUndispatchedCompletion(r3, r4, r2)     // Catch: java.lang.Throwable -> L98
            goto L21
        L20:
            r5 = r6
        L21:
            kotlin.coroutines.CoroutineContext r7 = r3.getContext()     // Catch: java.lang.Throwable -> L5d
            java.lang.Object r8 = r13.takeState$kotlinx_coroutines_core()     // Catch: java.lang.Throwable -> L5d
            java.lang.Throwable r9 = r13.getExceptionalResult$kotlinx_coroutines_core(r8)     // Catch: java.lang.Throwable -> L5d
            if (r9 != 0) goto L44
            int r10 = r13.resumeMode     // Catch: java.lang.Throwable -> L5d
            r11 = 1
            if (r10 == r11) goto L39
            r12 = 2
            if (r10 != r12) goto L38
            goto L39
        L38:
            r11 = 0
        L39:
            if (r11 == 0) goto L44
            kotlin.UInt$Companion r10 = kotlin.UInt.Companion.$$INSTANCE$2     // Catch: java.lang.Throwable -> L5d
            kotlin.coroutines.CoroutineContext$Element r7 = r7.get(r10)     // Catch: java.lang.Throwable -> L5d
            kotlinx.coroutines.Job r7 = (kotlinx.coroutines.Job) r7     // Catch: java.lang.Throwable -> L5d
            goto L45
        L44:
            r7 = r6
        L45:
            if (r7 == 0) goto L5f
            boolean r10 = r7.isActive()     // Catch: java.lang.Throwable -> L5d
            if (r10 != 0) goto L5f
            java.util.concurrent.CancellationException r7 = r7.getCancellationException()     // Catch: java.lang.Throwable -> L5d
            r13.cancelCompletedResult$kotlinx_coroutines_core(r8, r7)     // Catch: java.lang.Throwable -> L5d
            kotlin.Result$Failure r8 = new kotlin.Result$Failure     // Catch: java.lang.Throwable -> L5d
            r8.<init>(r7)     // Catch: java.lang.Throwable -> L5d
            r3.resumeWith(r8)     // Catch: java.lang.Throwable -> L5d
            goto L6e
        L5d:
            r3 = move-exception
            goto L8c
        L5f:
            if (r9 == 0) goto L67
            kotlin.Result$Failure r7 = new kotlin.Result$Failure     // Catch: java.lang.Throwable -> L5d
            r7.<init>(r9)     // Catch: java.lang.Throwable -> L5d
            goto L6b
        L67:
            java.lang.Object r7 = r13.getSuccessfulResult$kotlinx_coroutines_core(r8)     // Catch: java.lang.Throwable -> L5d
        L6b:
            r3.resumeWith(r7)     // Catch: java.lang.Throwable -> L5d
        L6e:
            if (r5 == 0) goto L76
            boolean r3 = r5.clearThreadContext()     // Catch: java.lang.Throwable -> L98
            if (r3 == 0) goto L79
        L76:
            androidx.compose.ui.ActualKt.restoreThreadContext(r4, r2)     // Catch: java.lang.Throwable -> L98
        L79:
            r1.getClass()     // Catch: java.lang.Throwable -> L7d
            goto L84
        L7d:
            r0 = move-exception
            kotlin.Result$Failure r1 = new kotlin.Result$Failure
            r1.<init>(r0)
            r0 = r1
        L84:
            java.lang.Throwable r0 = kotlin.Result.m547exceptionOrNullimpl(r0)
            r13.handleFatalException(r6, r0)
            goto Lab
        L8c:
            if (r5 == 0) goto L94
            boolean r5 = r5.clearThreadContext()     // Catch: java.lang.Throwable -> L98
            if (r5 == 0) goto L97
        L94:
            androidx.compose.ui.ActualKt.restoreThreadContext(r4, r2)     // Catch: java.lang.Throwable -> L98
        L97:
            throw r3     // Catch: java.lang.Throwable -> L98
        L98:
            r2 = move-exception
            r1.getClass()     // Catch: java.lang.Throwable -> L9d
            goto La4
        L9d:
            r0 = move-exception
            kotlin.Result$Failure r1 = new kotlin.Result$Failure
            r1.<init>(r0)
            r0 = r1
        La4:
            java.lang.Throwable r0 = kotlin.Result.m547exceptionOrNullimpl(r0)
            r13.handleFatalException(r2, r0)
        Lab:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.DispatchedTask.run():void");
    }

    public abstract Object takeState$kotlinx_coroutines_core();
}
