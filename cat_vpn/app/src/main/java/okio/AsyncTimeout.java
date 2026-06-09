package okio;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import okio.Options;

/* JADX INFO: loaded from: classes.dex */
public class AsyncTimeout extends Timeout {
    public static final long IDLE_TIMEOUT_MILLIS;
    public static final long IDLE_TIMEOUT_NANOS;
    public static AsyncTimeout head;
    public boolean inQueue;
    public AsyncTimeout next;
    public long timeoutAt;

    public final class Watchdog extends Thread {
        public Watchdog() {
            super("Okio Watchdog");
            setDaemon(true);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            AsyncTimeout asyncTimeoutAwaitTimeout$okio;
            while (true) {
                try {
                    synchronized (AsyncTimeout.class) {
                        AsyncTimeout asyncTimeout = AsyncTimeout.head;
                        asyncTimeoutAwaitTimeout$okio = Options.Companion.awaitTimeout$okio();
                        if (asyncTimeoutAwaitTimeout$okio == AsyncTimeout.head) {
                            AsyncTimeout.head = null;
                            return;
                        }
                    }
                    if (asyncTimeoutAwaitTimeout$okio != null) {
                        asyncTimeoutAwaitTimeout$okio.timedOut();
                    }
                } catch (InterruptedException unused) {
                }
            }
        }
    }

    static {
        long millis = TimeUnit.SECONDS.toMillis(60L);
        IDLE_TIMEOUT_MILLIS = millis;
        IDLE_TIMEOUT_NANOS = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0062 A[Catch: all -> 0x007b, TRY_LEAVE, TryCatch #0 {, blocks: (B:8:0x0010, B:10:0x0016, B:12:0x001c, B:13:0x002b, B:16:0x0033, B:18:0x003f, B:21:0x0047, B:22:0x004c, B:24:0x0050, B:28:0x005a, B:30:0x0062, B:20:0x0043, B:33:0x0069, B:34:0x006e, B:35:0x006f, B:36:0x007a), top: B:40:0x0010 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void enter() {
        /*
            r9 = this;
            long r0 = r9.timeoutNanos
            boolean r2 = r9.hasDeadline
            r3 = 0
            int r3 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r3 != 0) goto Ld
            if (r2 != 0) goto Ld
            return
        Ld:
            java.lang.Class<okio.AsyncTimeout> r4 = okio.AsyncTimeout.class
            monitor-enter(r4)
            boolean r5 = r9.inQueue     // Catch: java.lang.Throwable -> L7b
            r6 = 1
            r5 = r5 ^ r6
            if (r5 == 0) goto L6f
            r9.inQueue = r6     // Catch: java.lang.Throwable -> L7b
            okio.AsyncTimeout r5 = okio.AsyncTimeout.head     // Catch: java.lang.Throwable -> L7b
            if (r5 != 0) goto L2b
            okio.AsyncTimeout r5 = new okio.AsyncTimeout     // Catch: java.lang.Throwable -> L7b
            r5.<init>()     // Catch: java.lang.Throwable -> L7b
            okio.AsyncTimeout.head = r5     // Catch: java.lang.Throwable -> L7b
            okio.AsyncTimeout$Watchdog r5 = new okio.AsyncTimeout$Watchdog     // Catch: java.lang.Throwable -> L7b
            r5.<init>()     // Catch: java.lang.Throwable -> L7b
            r5.start()     // Catch: java.lang.Throwable -> L7b
        L2b:
            long r5 = java.lang.System.nanoTime()     // Catch: java.lang.Throwable -> L7b
            if (r3 == 0) goto L3d
            if (r2 == 0) goto L3d
            long r2 = r9.deadlineNanoTime()     // Catch: java.lang.Throwable -> L7b
            long r2 = r2 - r5
            long r0 = java.lang.Math.min(r0, r2)     // Catch: java.lang.Throwable -> L7b
            goto L3f
        L3d:
            if (r3 == 0) goto L41
        L3f:
            long r0 = r0 + r5
            goto L47
        L41:
            if (r2 == 0) goto L69
            long r0 = r9.deadlineNanoTime()     // Catch: java.lang.Throwable -> L7b
        L47:
            r9.timeoutAt = r0     // Catch: java.lang.Throwable -> L7b
            long r0 = r0 - r5
            okio.AsyncTimeout r2 = okio.AsyncTimeout.head     // Catch: java.lang.Throwable -> L7b
        L4c:
            okio.AsyncTimeout r3 = r2.next     // Catch: java.lang.Throwable -> L7b
            if (r3 == 0) goto L5a
            long r7 = r3.timeoutAt     // Catch: java.lang.Throwable -> L7b
            long r7 = r7 - r5
            int r7 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r7 >= 0) goto L58
            goto L5a
        L58:
            r2 = r3
            goto L4c
        L5a:
            r9.next = r3     // Catch: java.lang.Throwable -> L7b
            r2.next = r9     // Catch: java.lang.Throwable -> L7b
            okio.AsyncTimeout r0 = okio.AsyncTimeout.head     // Catch: java.lang.Throwable -> L7b
            if (r2 != r0) goto L67
            java.lang.Class<okio.AsyncTimeout> r0 = okio.AsyncTimeout.class
            r0.notify()     // Catch: java.lang.Throwable -> L7b
        L67:
            monitor-exit(r4)
            return
        L69:
            java.lang.AssertionError r0 = new java.lang.AssertionError     // Catch: java.lang.Throwable -> L7b
            r0.<init>()     // Catch: java.lang.Throwable -> L7b
            throw r0     // Catch: java.lang.Throwable -> L7b
        L6f:
            java.lang.String r0 = "Unbalanced enter/exit"
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L7b
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L7b
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L7b
            throw r1     // Catch: java.lang.Throwable -> L7b
        L7b:
            r0 = move-exception
            monitor-exit(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.AsyncTimeout.enter():void");
    }

    public final boolean exit() {
        synchronized (AsyncTimeout.class) {
            if (this.inQueue) {
                this.inQueue = false;
                AsyncTimeout asyncTimeout = head;
                while (asyncTimeout != null) {
                    AsyncTimeout asyncTimeout2 = asyncTimeout.next;
                    if (asyncTimeout2 == this) {
                        asyncTimeout.next = this.next;
                        this.next = null;
                    } else {
                        asyncTimeout = asyncTimeout2;
                    }
                }
                return true;
            }
            return false;
        }
    }

    public InterruptedIOException newTimeoutException(IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    public void timedOut() {
    }
}
