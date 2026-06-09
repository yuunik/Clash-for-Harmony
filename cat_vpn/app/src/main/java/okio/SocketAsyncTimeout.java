package okio;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.UnsignedKt;
import okhttp3.internal.concurrent.TaskQueue$execute$1;
import okhttp3.internal.connection.RealCall;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.Http2Connection;
import okhttp3.internal.http2.Http2Stream;

/* JADX INFO: loaded from: classes.dex */
public final class SocketAsyncTimeout extends AsyncTimeout {
    public final /* synthetic */ int $r8$classId = 0;
    public final Object socket;

    public SocketAsyncTimeout(Socket socket) {
        this.socket = socket;
    }

    public final void exitAndThrowIfTimedOut() {
        if (exit()) {
            throw newTimeoutException(null);
        }
    }

    @Override // okio.AsyncTimeout
    public final InterruptedIOException newTimeoutException(IOException iOException) {
        switch (this.$r8$classId) {
            case 0:
                SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
                if (iOException != null) {
                    socketTimeoutException.initCause(iOException);
                }
                return socketTimeoutException;
            case 1:
            default:
                return super.newTimeoutException(iOException);
            case 2:
                SocketTimeoutException socketTimeoutException2 = new SocketTimeoutException("timeout");
                if (iOException != null) {
                    socketTimeoutException2.initCause(iOException);
                }
                return socketTimeoutException2;
        }
    }

    @Override // okio.AsyncTimeout
    public final void timedOut() {
        Level level;
        StringBuilder sb;
        Logger logger;
        Throwable th;
        switch (this.$r8$classId) {
            case 0:
                Object obj = this.socket;
                try {
                    ((Socket) obj).close();
                    return;
                } catch (AssertionError e) {
                    if (!Okio.isAndroidGetsocknameError(e)) {
                        throw e;
                    }
                    Logger logger2 = Okio__JvmOkioKt.logger;
                    level = Level.WARNING;
                    sb = new StringBuilder("Failed to close timed out socket ");
                    th = e;
                    logger = logger2;
                    sb.append((Socket) obj);
                    logger.log(level, sb.toString(), th);
                    return;
                } catch (Exception e2) {
                    Logger logger3 = Okio__JvmOkioKt.logger;
                    level = Level.WARNING;
                    sb = new StringBuilder("Failed to close timed out socket ");
                    th = e2;
                    logger = logger3;
                    sb.append((Socket) obj);
                    logger.log(level, sb.toString(), th);
                    return;
                }
            case 1:
                ((RealCall) this.socket).cancel();
                return;
            default:
                ((Http2Stream) this.socket).closeLater(ErrorCode.CANCEL);
                Http2Connection http2Connection = ((Http2Stream) this.socket).connection;
                synchronized (http2Connection) {
                    long j = http2Connection.degradedPongsReceived;
                    long j2 = http2Connection.degradedPingsSent;
                    if (j < j2) {
                        return;
                    }
                    http2Connection.degradedPingsSent = j2 + 1;
                    http2Connection.degradedPongDeadlineNs = System.nanoTime() + ((long) 1000000000);
                    http2Connection.writerQueue.schedule(new TaskQueue$execute$1(1, http2Connection, UnsignedKt.stringPlus(" ping", http2Connection.connectionName)), 0L);
                    return;
                }
        }
    }

    public SocketAsyncTimeout(RealCall realCall) {
        this.socket = realCall;
    }

    public SocketAsyncTimeout(Http2Stream http2Stream) {
        this.socket = http2Stream;
    }
}
