package okhttp3.internal.concurrent;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;
import kotlin.UnsignedKt;
import okhttp3.internal.Util;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public final class TaskQueue {
    public Task activeTask;
    public boolean cancelActiveTask;
    public final ArrayList futureTasks = new ArrayList();
    public final String name;
    public boolean shutdown;
    public final TaskRunner taskRunner;

    public TaskQueue(TaskRunner taskRunner, String str) {
        this.taskRunner = taskRunner;
        this.name = str;
    }

    public final void cancelAll() {
        byte[] bArr = Util.EMPTY_BYTE_ARRAY;
        synchronized (this.taskRunner) {
            if (cancelAllAndDecide$okhttp()) {
                this.taskRunner.kickCoordinator$okhttp(this);
            }
        }
    }

    public final boolean cancelAllAndDecide$okhttp() {
        Task task = this.activeTask;
        if (task != null && task.cancelable) {
            this.cancelActiveTask = true;
        }
        ArrayList arrayList = this.futureTasks;
        int size = arrayList.size() - 1;
        boolean z = false;
        if (size >= 0) {
            while (true) {
                int i = size - 1;
                if (((Task) arrayList.get(size)).cancelable) {
                    Task task2 = (Task) arrayList.get(size);
                    if (TaskRunner.Companion.getLogger().isLoggable(Level.FINE)) {
                        TaskRunner.Companion.getLogger().fine(this.name + ' ' + String.format("%-22s", Arrays.copyOf(new Object[]{"canceled"}, 1)) + ": " + task2.name);
                    }
                    arrayList.remove(size);
                    z = true;
                }
                if (i < 0) {
                    break;
                }
                size = i;
            }
        }
        return z;
    }

    public final void schedule(Task task, long j) {
        synchronized (this.taskRunner) {
            if (!this.shutdown) {
                if (scheduleAndDecide$okhttp(task, j, false)) {
                    this.taskRunner.kickCoordinator$okhttp(this);
                }
            } else if (task.cancelable) {
                if (TaskRunner.Companion.getLogger().isLoggable(Level.FINE)) {
                    TaskRunner.Companion.getLogger().fine(this.name + ' ' + String.format("%-22s", Arrays.copyOf(new Object[]{"schedule canceled (queue is shutdown)"}, 1)) + ": " + task.name);
                }
            } else {
                if (TaskRunner.Companion.getLogger().isLoggable(Level.FINE)) {
                    TaskRunner.Companion.getLogger().fine(this.name + ' ' + String.format("%-22s", Arrays.copyOf(new Object[]{"schedule failed (queue is shutdown)"}, 1)) + ": " + task.name);
                }
                throw new RejectedExecutionException();
            }
        }
    }

    public final boolean scheduleAndDecide$okhttp(Task task, long j, boolean z) {
        String duration;
        String str;
        TaskQueue taskQueue = task.queue;
        if (taskQueue != this) {
            if (!(taskQueue == null)) {
                throw new IllegalStateException("task is in multiple queues".toString());
            }
            task.queue = this;
        }
        this.taskRunner.backend.getClass();
        long jNanoTime = System.nanoTime();
        long j2 = jNanoTime + j;
        ArrayList arrayList = this.futureTasks;
        int iIndexOf = arrayList.indexOf(task);
        if (iIndexOf != -1) {
            if (task.nextExecuteNanoTime <= j2) {
                if (TaskRunner.Companion.getLogger().isLoggable(Level.FINE)) {
                    TaskRunner.Companion.getLogger().fine(this.name + ' ' + String.format("%-22s", Arrays.copyOf(new Object[]{"already scheduled"}, 1)) + ": " + task.name);
                }
                return false;
            }
            arrayList.remove(iIndexOf);
        }
        task.nextExecuteNanoTime = j2;
        if (TaskRunner.Companion.getLogger().isLoggable(Level.FINE)) {
            long j3 = j2 - jNanoTime;
            if (z) {
                duration = Utf8.formatDuration(j3);
                str = "run again after ";
            } else {
                duration = Utf8.formatDuration(j3);
                str = "scheduled after ";
            }
            TaskRunner.Companion.getLogger().fine(this.name + ' ' + String.format("%-22s", Arrays.copyOf(new Object[]{UnsignedKt.stringPlus(duration, str)}, 1)) + ": " + task.name);
        }
        Iterator it = arrayList.iterator();
        int size = 0;
        while (true) {
            if (!it.hasNext()) {
                size = -1;
                break;
            }
            if (((Task) it.next()).nextExecuteNanoTime - jNanoTime > j) {
                break;
            }
            size++;
        }
        if (size == -1) {
            size = arrayList.size();
        }
        arrayList.add(size, task);
        return size == 0;
    }

    public final void shutdown() {
        byte[] bArr = Util.EMPTY_BYTE_ARRAY;
        synchronized (this.taskRunner) {
            this.shutdown = true;
            if (cancelAllAndDecide$okhttp()) {
                this.taskRunner.kickCoordinator$okhttp(this);
            }
        }
    }

    public final String toString() {
        return this.name;
    }
}
