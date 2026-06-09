package okhttp3.internal.concurrent;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.UnsignedKt;
import okhttp3.TlsVersion;
import okhttp3.internal.Util;
import okhttp3.internal.Util$$ExternalSyntheticLambda0;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public final class TaskRunner {
    public static final TlsVersion.Companion Companion = new TlsVersion.Companion(3, 0);
    public static final TaskRunner INSTANCE = new TaskRunner(new RealBackend(new Util$$ExternalSyntheticLambda0(UnsignedKt.stringPlus(" TaskRunner", Util.okHttpName), true)));
    public static final Logger logger = Logger.getLogger(TaskRunner.class.getName());
    public final RealBackend backend;
    public boolean coordinatorWaiting;
    public long coordinatorWakeUpAt;
    public int nextQueueName = 10000;
    public final ArrayList busyQueues = new ArrayList();
    public final ArrayList readyQueues = new ArrayList();
    public final TaskRunner$runnable$1 runnable = new Runnable() { // from class: okhttp3.internal.concurrent.TaskRunner$runnable$1
        @Override // java.lang.Runnable
        public final void run() {
            Task taskAwaitTaskToRun;
            long jNanoTime;
            while (true) {
                TaskRunner taskRunner = this.this$0;
                synchronized (taskRunner) {
                    taskAwaitTaskToRun = taskRunner.awaitTaskToRun();
                }
                if (taskAwaitTaskToRun == null) {
                    return;
                }
                TaskQueue taskQueue = taskAwaitTaskToRun.queue;
                TaskRunner taskRunner2 = this.this$0;
                boolean zIsLoggable = TaskRunner.Companion.getLogger().isLoggable(Level.FINE);
                if (zIsLoggable) {
                    taskQueue.taskRunner.backend.getClass();
                    jNanoTime = System.nanoTime();
                    TaskRunner.Companion.getLogger().fine(taskQueue.name + ' ' + String.format("%-22s", Arrays.copyOf(new Object[]{"starting"}, 1)) + ": " + taskAwaitTaskToRun.name);
                } else {
                    jNanoTime = -1;
                }
                try {
                    TaskRunner.access$runTask(taskRunner2, taskAwaitTaskToRun);
                    if (zIsLoggable) {
                        taskQueue.taskRunner.backend.getClass();
                        TaskRunner.Companion.getLogger().fine(taskQueue.name + ' ' + String.format("%-22s", Arrays.copyOf(new Object[]{UnsignedKt.stringPlus(Utf8.formatDuration(System.nanoTime() - jNanoTime), "finished run in ")}, 1)) + ": " + taskAwaitTaskToRun.name);
                    }
                } finally {
                }
            }
        }
    };

    public final class RealBackend {
        public final ThreadPoolExecutor executor;

        public RealBackend(Util$$ExternalSyntheticLambda0 util$$ExternalSyntheticLambda0) {
            this.executor = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), util$$ExternalSyntheticLambda0);
        }
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [okhttp3.internal.concurrent.TaskRunner$runnable$1] */
    public TaskRunner(RealBackend realBackend) {
        this.backend = realBackend;
    }

    public static final void access$runTask(TaskRunner taskRunner, Task task) {
        taskRunner.getClass();
        byte[] bArr = Util.EMPTY_BYTE_ARRAY;
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        threadCurrentThread.setName(task.name);
        try {
            long jRunOnce = task.runOnce();
            synchronized (taskRunner) {
                taskRunner.afterRun(task, jRunOnce);
            }
            threadCurrentThread.setName(name);
        } catch (Throwable th) {
            synchronized (taskRunner) {
                taskRunner.afterRun(task, -1L);
                threadCurrentThread.setName(name);
                throw th;
            }
        }
    }

    public final void afterRun(Task task, long j) {
        byte[] bArr = Util.EMPTY_BYTE_ARRAY;
        TaskQueue taskQueue = task.queue;
        if (!(taskQueue.activeTask == task)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        boolean z = taskQueue.cancelActiveTask;
        taskQueue.cancelActiveTask = false;
        taskQueue.activeTask = null;
        this.busyQueues.remove(taskQueue);
        if (j != -1 && !z && !taskQueue.shutdown) {
            taskQueue.scheduleAndDecide$okhttp(task, j, true);
        }
        if (!taskQueue.futureTasks.isEmpty()) {
            this.readyQueues.add(taskQueue);
        }
    }

    /* JADX WARN: Finally extract failed */
    public final Task awaitTaskToRun() {
        boolean z;
        byte[] bArr = Util.EMPTY_BYTE_ARRAY;
        while (true) {
            ArrayList arrayList = this.readyQueues;
            if (arrayList.isEmpty()) {
                return null;
            }
            RealBackend realBackend = this.backend;
            realBackend.getClass();
            long jNanoTime = System.nanoTime();
            Iterator it = arrayList.iterator();
            long jMin = Long.MAX_VALUE;
            Task task = null;
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                Task task2 = (Task) ((TaskQueue) it.next()).futureTasks.get(0);
                long jMax = Math.max(0L, task2.nextExecuteNanoTime - jNanoTime);
                if (jMax > 0) {
                    jMin = Math.min(jMax, jMin);
                } else {
                    if (task != null) {
                        z = true;
                        break;
                    }
                    task = task2;
                }
            }
            if (task != null) {
                byte[] bArr2 = Util.EMPTY_BYTE_ARRAY;
                task.nextExecuteNanoTime = -1L;
                TaskQueue taskQueue = task.queue;
                taskQueue.futureTasks.remove(task);
                arrayList.remove(taskQueue);
                taskQueue.activeTask = task;
                this.busyQueues.add(taskQueue);
                if (z || (!this.coordinatorWaiting && (!arrayList.isEmpty()))) {
                    realBackend.executor.execute(this.runnable);
                }
                return task;
            }
            if (this.coordinatorWaiting) {
                if (jMin < this.coordinatorWakeUpAt - jNanoTime) {
                    notify();
                }
                return null;
            }
            this.coordinatorWaiting = true;
            this.coordinatorWakeUpAt = jNanoTime + jMin;
            try {
                try {
                    long j = jMin / 1000000;
                    long j2 = jMin - (1000000 * j);
                    if (j > 0 || jMin > 0) {
                        wait(j, (int) j2);
                    }
                } catch (InterruptedException unused) {
                    cancelAll();
                }
                this.coordinatorWaiting = false;
            } catch (Throwable th) {
                this.coordinatorWaiting = false;
                throw th;
            }
        }
    }

    public final void cancelAll() {
        ArrayList arrayList = this.busyQueues;
        int size = arrayList.size() - 1;
        if (size >= 0) {
            while (true) {
                int i = size - 1;
                ((TaskQueue) arrayList.get(size)).cancelAllAndDecide$okhttp();
                if (i < 0) {
                    break;
                } else {
                    size = i;
                }
            }
        }
        ArrayList arrayList2 = this.readyQueues;
        int size2 = arrayList2.size() - 1;
        if (size2 < 0) {
            return;
        }
        while (true) {
            int i2 = size2 - 1;
            TaskQueue taskQueue = (TaskQueue) arrayList2.get(size2);
            taskQueue.cancelAllAndDecide$okhttp();
            if (taskQueue.futureTasks.isEmpty()) {
                arrayList2.remove(size2);
            }
            if (i2 < 0) {
                return;
            } else {
                size2 = i2;
            }
        }
    }

    public final void kickCoordinator$okhttp(TaskQueue taskQueue) {
        byte[] bArr = Util.EMPTY_BYTE_ARRAY;
        if (taskQueue.activeTask == null) {
            boolean z = !taskQueue.futureTasks.isEmpty();
            ArrayList arrayList = this.readyQueues;
            if (!z) {
                arrayList.remove(taskQueue);
            } else if (!arrayList.contains(taskQueue)) {
                arrayList.add(taskQueue);
            }
        }
        boolean z2 = this.coordinatorWaiting;
        RealBackend realBackend = this.backend;
        if (!z2) {
            realBackend.executor.execute(this.runnable);
        } else {
            realBackend.getClass();
            notify();
        }
    }

    public final TaskQueue newQueue() {
        int i;
        synchronized (this) {
            i = this.nextQueueName;
            this.nextQueueName = i + 1;
        }
        return new TaskQueue(this, UnsignedKt.stringPlus(Integer.valueOf(i), "Q"));
    }
}
