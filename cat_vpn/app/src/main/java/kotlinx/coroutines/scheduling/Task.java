package kotlinx.coroutines.scheduling;

import okhttp3.TlsVersion;

/* JADX INFO: loaded from: classes.dex */
public abstract class Task implements Runnable {
    public long submissionTime;
    public TlsVersion.Companion taskContext;

    public Task(long j, TlsVersion.Companion companion) {
        this.submissionTime = j;
        this.taskContext = companion;
    }
}
