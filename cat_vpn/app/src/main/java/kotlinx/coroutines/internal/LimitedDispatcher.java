package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.DefaultExecutorKt;
import kotlinx.coroutines.Delay;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.android.HandlerContext;
import kotlinx.coroutines.scheduling.UnlimitedIoScheduler;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class LimitedDispatcher extends CoroutineDispatcher implements Delay {
    public static final AtomicIntegerFieldUpdater runningWorkers$FU = AtomicIntegerFieldUpdater.newUpdater(LimitedDispatcher.class, "runningWorkers");
    public final /* synthetic */ Delay $$delegate_0;
    public final CoroutineDispatcher dispatcher;
    public final int parallelism;
    public final LockFreeTaskQueue queue;
    private volatile int runningWorkers;
    public final Object workerAllocationLock;

    public final class Worker implements Runnable {
        public final /* synthetic */ int $r8$classId = 1;
        public Object currentTask;
        public final /* synthetic */ CoroutineDispatcher this$0;

        public Worker(CancellableContinuationImpl cancellableContinuationImpl, HandlerContext handlerContext) {
            this.currentTask = cancellableContinuationImpl;
            this.this$0 = handlerContext;
        }

        @Override // java.lang.Runnable
        public final void run() {
            CoroutineDispatcher coroutineDispatcher = this.this$0;
            switch (this.$r8$classId) {
                case 0:
                    int i = 0;
                    while (true) {
                        try {
                            ((Runnable) this.currentTask).run();
                        } catch (Throwable th) {
                            Sui.handleCoroutineException(EmptyCoroutineContext.INSTANCE, th);
                        }
                        LimitedDispatcher limitedDispatcher = (LimitedDispatcher) coroutineDispatcher;
                        Runnable runnableObtainTaskOrDeallocateWorker = limitedDispatcher.obtainTaskOrDeallocateWorker();
                        if (runnableObtainTaskOrDeallocateWorker == null) {
                            break;
                        } else {
                            this.currentTask = runnableObtainTaskOrDeallocateWorker;
                            i++;
                            if (i >= 16) {
                                CoroutineDispatcher coroutineDispatcher2 = limitedDispatcher.dispatcher;
                                if (coroutineDispatcher2.isDispatchNeeded()) {
                                    coroutineDispatcher2.dispatch(limitedDispatcher, this);
                                    break;
                                }
                            }
                        }
                        break;
                    }
                    break;
                default:
                    ((CancellableContinuation) this.currentTask).resumeUndispatched((HandlerContext) coroutineDispatcher);
                    break;
            }
        }

        public Worker(LimitedDispatcher limitedDispatcher, Runnable runnable) {
            this.this$0 = limitedDispatcher;
            this.currentTask = runnable;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LimitedDispatcher(int i) {
        UnlimitedIoScheduler unlimitedIoScheduler = UnlimitedIoScheduler.INSTANCE;
        this.dispatcher = unlimitedIoScheduler;
        this.parallelism = i;
        Delay delay = unlimitedIoScheduler instanceof Delay ? (Delay) unlimitedIoScheduler : null;
        this.$$delegate_0 = delay == null ? DefaultExecutorKt.DefaultDelay : delay;
        this.queue = new LockFreeTaskQueue();
        this.workerAllocationLock = new Object();
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public final void dispatch(CoroutineContext coroutineContext, Runnable runnable) {
        boolean z;
        Runnable runnableObtainTaskOrDeallocateWorker;
        this.queue.addLast(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = runningWorkers$FU;
        if (atomicIntegerFieldUpdater.get(this) < this.parallelism) {
            synchronized (this.workerAllocationLock) {
                if (atomicIntegerFieldUpdater.get(this) >= this.parallelism) {
                    z = false;
                } else {
                    atomicIntegerFieldUpdater.incrementAndGet(this);
                    z = true;
                }
            }
            if (!z || (runnableObtainTaskOrDeallocateWorker = obtainTaskOrDeallocateWorker()) == null) {
                return;
            }
            this.dispatcher.dispatch(this, new Worker(this, runnableObtainTaskOrDeallocateWorker));
        }
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public final void dispatchYield(CoroutineContext coroutineContext, Runnable runnable) {
        boolean z;
        Runnable runnableObtainTaskOrDeallocateWorker;
        this.queue.addLast(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = runningWorkers$FU;
        if (atomicIntegerFieldUpdater.get(this) < this.parallelism) {
            synchronized (this.workerAllocationLock) {
                if (atomicIntegerFieldUpdater.get(this) >= this.parallelism) {
                    z = false;
                } else {
                    atomicIntegerFieldUpdater.incrementAndGet(this);
                    z = true;
                }
            }
            if (!z || (runnableObtainTaskOrDeallocateWorker = obtainTaskOrDeallocateWorker()) == null) {
                return;
            }
            this.dispatcher.dispatchYield(this, new Worker(this, runnableObtainTaskOrDeallocateWorker));
        }
    }

    @Override // kotlinx.coroutines.Delay
    public final DisposableHandle invokeOnTimeout(long j, Runnable runnable, CoroutineContext coroutineContext) {
        return this.$$delegate_0.invokeOnTimeout(j, runnable, coroutineContext);
    }

    public final Runnable obtainTaskOrDeallocateWorker() {
        while (true) {
            Runnable runnable = (Runnable) this.queue.removeFirstOrNull();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.workerAllocationLock) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = runningWorkers$FU;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                if (this.queue.getSize() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }

    @Override // kotlinx.coroutines.Delay
    public final void scheduleResumeAfterDelay(long j, CancellableContinuationImpl cancellableContinuationImpl) {
        this.$$delegate_0.scheduleResumeAfterDelay(j, cancellableContinuationImpl);
    }
}
