package okhttp3;

import java.util.ArrayDeque;
import java.util.concurrent.ThreadPoolExecutor;
import okhttp3.internal.connection.RealCall;

/* JADX INFO: loaded from: classes.dex */
public final class Dispatcher {
    public ThreadPoolExecutor executorServiceOrNull;
    public final ArrayDeque readyAsyncCalls = new ArrayDeque();
    public final ArrayDeque runningAsyncCalls = new ArrayDeque();
    public final ArrayDeque runningSyncCalls = new ArrayDeque();

    public final void finished$okhttp(RealCall.AsyncCall asyncCall) {
        asyncCall.callsPerHost.decrementAndGet();
        ArrayDeque arrayDeque = this.runningAsyncCalls;
        synchronized (this) {
            if (!arrayDeque.remove(asyncCall)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
            synchronized (this) {
            }
            promoteAndExecute();
        }
        promoteAndExecute();
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0030, code lost:
    
        if (r3 < 5) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0033, code lost:
    
        r1.remove();
        r2.callsPerHost.incrementAndGet();
        r0.add(r2);
        r14.runningAsyncCalls.add(r2);
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void promoteAndExecute() {
        /*
            r14 = this;
            byte[] r0 = okhttp3.internal.Util.EMPTY_BYTE_ARRAY
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            monitor-enter(r14)
            java.util.ArrayDeque r1 = r14.readyAsyncCalls     // Catch: java.lang.Throwable -> Lc4
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> Lc4
        Le:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> Lc4
            if (r2 == 0) goto L44
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> Lc4
            okhttp3.internal.connection.RealCall$AsyncCall r2 = (okhttp3.internal.connection.RealCall.AsyncCall) r2     // Catch: java.lang.Throwable -> Lc4
            java.util.ArrayDeque r3 = r14.runningAsyncCalls     // Catch: java.lang.Throwable -> Lc4
            int r3 = r3.size()     // Catch: java.lang.Throwable -> Lc4
            monitor-enter(r14)     // Catch: java.lang.Throwable -> Lc4
            monitor-exit(r14)     // Catch: java.lang.Throwable -> Lc4
            r4 = 64
            if (r3 < r4) goto L27
            goto L44
        L27:
            java.util.concurrent.atomic.AtomicInteger r3 = r2.callsPerHost     // Catch: java.lang.Throwable -> Lc4
            int r3 = r3.get()     // Catch: java.lang.Throwable -> Lc4
            monitor-enter(r14)     // Catch: java.lang.Throwable -> Lc4
            monitor-exit(r14)     // Catch: java.lang.Throwable -> Lc4
            r4 = 5
            if (r3 < r4) goto L33
            goto Le
        L33:
            r1.remove()     // Catch: java.lang.Throwable -> Lc4
            java.util.concurrent.atomic.AtomicInteger r3 = r2.callsPerHost     // Catch: java.lang.Throwable -> Lc4
            r3.incrementAndGet()     // Catch: java.lang.Throwable -> Lc4
            r0.add(r2)     // Catch: java.lang.Throwable -> Lc4
            java.util.ArrayDeque r3 = r14.runningAsyncCalls     // Catch: java.lang.Throwable -> Lc4
            r3.add(r2)     // Catch: java.lang.Throwable -> Lc4
            goto Le
        L44:
            monitor-enter(r14)     // Catch: java.lang.Throwable -> Lc4
            java.util.ArrayDeque r1 = r14.runningAsyncCalls     // Catch: java.lang.Throwable -> Lc1
            r1.size()     // Catch: java.lang.Throwable -> Lc1
            java.util.ArrayDeque r1 = r14.runningSyncCalls     // Catch: java.lang.Throwable -> Lc1
            r1.size()     // Catch: java.lang.Throwable -> Lc1
            monitor-exit(r14)     // Catch: java.lang.Throwable -> Lc4
            monitor-exit(r14)
            int r1 = r0.size()
            r2 = 0
            r3 = r2
        L57:
            if (r3 >= r1) goto Lc0
            int r4 = r3 + 1
            java.lang.Object r3 = r0.get(r3)
            okhttp3.internal.connection.RealCall$AsyncCall r3 = (okhttp3.internal.connection.RealCall.AsyncCall) r3
            monitor-enter(r14)
            java.util.concurrent.ThreadPoolExecutor r5 = r14.executorServiceOrNull     // Catch: java.lang.Throwable -> Lbd
            if (r5 != 0) goto L88
            java.util.concurrent.ThreadPoolExecutor r5 = new java.util.concurrent.ThreadPoolExecutor     // Catch: java.lang.Throwable -> Lbd
            r7 = 0
            r8 = 2147483647(0x7fffffff, float:NaN)
            r9 = 60
            java.util.concurrent.TimeUnit r11 = java.util.concurrent.TimeUnit.SECONDS     // Catch: java.lang.Throwable -> Lbd
            java.util.concurrent.SynchronousQueue r12 = new java.util.concurrent.SynchronousQueue     // Catch: java.lang.Throwable -> Lbd
            r12.<init>()     // Catch: java.lang.Throwable -> Lbd
            java.lang.String r6 = okhttp3.internal.Util.okHttpName     // Catch: java.lang.Throwable -> Lbd
            java.lang.String r13 = " Dispatcher"
            java.lang.String r6 = kotlin.UnsignedKt.stringPlus(r13, r6)     // Catch: java.lang.Throwable -> Lbd
            okhttp3.internal.Util$$ExternalSyntheticLambda0 r13 = new okhttp3.internal.Util$$ExternalSyntheticLambda0     // Catch: java.lang.Throwable -> Lbd
            r13.<init>(r6, r2)     // Catch: java.lang.Throwable -> Lbd
            r6 = r5
            r6.<init>(r7, r8, r9, r11, r12, r13)     // Catch: java.lang.Throwable -> Lbd
            r14.executorServiceOrNull = r5     // Catch: java.lang.Throwable -> Lbd
        L88:
            java.util.concurrent.ThreadPoolExecutor r5 = r14.executorServiceOrNull     // Catch: java.lang.Throwable -> Lbd
            monitor-exit(r14)
            okhttp3.internal.connection.RealCall r6 = okhttp3.internal.connection.RealCall.this
            okhttp3.OkHttpClient r7 = r6.client
            okhttp3.Dispatcher r7 = r7.dispatcher
            byte[] r7 = okhttp3.internal.Util.EMPTY_BYTE_ARRAY
            r5.execute(r3)     // Catch: java.lang.Throwable -> L97 java.util.concurrent.RejectedExecutionException -> L99
            goto Lb3
        L97:
            r0 = move-exception
            goto Lb5
        L99:
            r5 = move-exception
            java.io.InterruptedIOException r7 = new java.io.InterruptedIOException     // Catch: java.lang.Throwable -> L97
            java.lang.String r8 = "executor rejected"
            r7.<init>(r8)     // Catch: java.lang.Throwable -> L97
            r7.initCause(r5)     // Catch: java.lang.Throwable -> L97
            r6.noMoreExchanges$okhttp(r7)     // Catch: java.lang.Throwable -> L97
            okhttp3.Callback r5 = r3.responseCallback     // Catch: java.lang.Throwable -> L97
            r5.onFailure(r7)     // Catch: java.lang.Throwable -> L97
            okhttp3.OkHttpClient r5 = r6.client
            okhttp3.Dispatcher r5 = r5.dispatcher
            r5.finished$okhttp(r3)
        Lb3:
            r3 = r4
            goto L57
        Lb5:
            okhttp3.OkHttpClient r1 = r6.client
            okhttp3.Dispatcher r1 = r1.dispatcher
            r1.finished$okhttp(r3)
            throw r0
        Lbd:
            r0 = move-exception
            monitor-exit(r14)
            throw r0
        Lc0:
            return
        Lc1:
            r0 = move-exception
            monitor-exit(r14)     // Catch: java.lang.Throwable -> Lc4
            throw r0     // Catch: java.lang.Throwable -> Lc4
        Lc4:
            r0 = move-exception
            monitor-exit(r14)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.Dispatcher.promoteAndExecute():void");
    }
}
