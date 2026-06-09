package okhttp3.internal.http2;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.ArrayDeque;
import okhttp3.Headers;
import okhttp3.internal.Util;
import okio.Buffer;
import okio.Sink;
import okio.SocketAsyncTimeout;
import okio.Source;
import okio.Timeout;

/* JADX INFO: loaded from: classes.dex */
public final class Http2Stream {
    public final Http2Connection connection;
    public ErrorCode errorCode;
    public IOException errorException;
    public boolean hasResponseHeaders;
    public final ArrayDeque headersQueue;
    public final int id;
    public long readBytesAcknowledged;
    public long readBytesTotal;
    public final SocketAsyncTimeout readTimeout;
    public final FramingSink sink;
    public final FramingSource source;
    public long writeBytesMaximum;
    public long writeBytesTotal;
    public final SocketAsyncTimeout writeTimeout;

    public final class FramingSink implements Sink {
        public boolean closed;
        public final boolean finished;
        public final Buffer sendBuffer = new Buffer();

        public FramingSink(boolean z) {
            this.finished = z;
        }

        @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            boolean z;
            Http2Stream http2Stream = Http2Stream.this;
            byte[] bArr = Util.EMPTY_BYTE_ARRAY;
            synchronized (http2Stream) {
                if (this.closed) {
                    return;
                }
                synchronized (http2Stream) {
                    z = http2Stream.errorCode == null;
                }
                Http2Stream http2Stream2 = Http2Stream.this;
                if (!http2Stream2.sink.finished) {
                    if (this.sendBuffer.size > 0) {
                        while (this.sendBuffer.size > 0) {
                            emitFrame(true);
                        }
                    } else if (z) {
                        http2Stream2.connection.writeData(http2Stream2.id, true, null, 0L);
                    }
                }
                synchronized (Http2Stream.this) {
                    this.closed = true;
                }
                Http2Stream.this.connection.flush();
                Http2Stream.this.cancelStreamIfNecessary$okhttp();
            }
        }

        public final void emitFrame(boolean z) {
            long jMin;
            boolean z2;
            Http2Stream http2Stream = Http2Stream.this;
            synchronized (http2Stream) {
                http2Stream.writeTimeout.enter();
                while (http2Stream.writeBytesTotal >= http2Stream.writeBytesMaximum && !this.finished && !this.closed) {
                    try {
                        synchronized (http2Stream) {
                            ErrorCode errorCode = http2Stream.errorCode;
                            if (errorCode != null) {
                                break;
                            } else {
                                http2Stream.waitForIo$okhttp();
                            }
                        }
                    } finally {
                        http2Stream.writeTimeout.exitAndThrowIfTimedOut();
                    }
                }
                http2Stream.writeTimeout.exitAndThrowIfTimedOut();
                http2Stream.checkOutNotClosed$okhttp();
                jMin = Math.min(http2Stream.writeBytesMaximum - http2Stream.writeBytesTotal, this.sendBuffer.size);
                http2Stream.writeBytesTotal += jMin;
                z2 = z && jMin == this.sendBuffer.size;
            }
            Http2Stream.this.writeTimeout.enter();
            try {
                Http2Stream http2Stream2 = Http2Stream.this;
                http2Stream2.connection.writeData(http2Stream2.id, z2, this.sendBuffer, jMin);
            } finally {
                http2Stream = Http2Stream.this;
            }
        }

        @Override // okio.Sink, java.io.Flushable
        public final void flush() {
            Http2Stream http2Stream = Http2Stream.this;
            byte[] bArr = Util.EMPTY_BYTE_ARRAY;
            synchronized (http2Stream) {
                http2Stream.checkOutNotClosed$okhttp();
            }
            while (this.sendBuffer.size > 0) {
                emitFrame(false);
                Http2Stream.this.connection.flush();
            }
        }

        @Override // okio.Sink
        public final Timeout timeout() {
            return Http2Stream.this.writeTimeout;
        }

        @Override // okio.Sink
        public final void write(Buffer buffer, long j) {
            byte[] bArr = Util.EMPTY_BYTE_ARRAY;
            Buffer buffer2 = this.sendBuffer;
            buffer2.write(buffer, j);
            while (buffer2.size >= 16384) {
                emitFrame(false);
            }
        }
    }

    public final class FramingSource implements Source {
        public boolean closed;
        public boolean finished;
        public final long maxByteCount;
        public final Buffer receiveBuffer = new Buffer();
        public final Buffer readBuffer = new Buffer();

        public FramingSource(long j, boolean z) {
            this.maxByteCount = j;
            this.finished = z;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            long j;
            Http2Stream http2Stream = Http2Stream.this;
            synchronized (http2Stream) {
                this.closed = true;
                Buffer buffer = this.readBuffer;
                j = buffer.size;
                buffer.skip(j);
                http2Stream.notifyAll();
            }
            if (j > 0) {
                updateConnectionFlowControl(j);
            }
            Http2Stream.this.cancelStreamIfNecessary$okhttp();
        }

        /* JADX WARN: Removed duplicated region for block: B:49:0x008b A[LOOP:0: B:7:0x000e->B:49:0x008b, LOOP_END] */
        /* JADX WARN: Removed duplicated region for block: B:77:0x008e A[SYNTHETIC] */
        @Override // okio.Source
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final long read(okio.Buffer r16, long r17) throws java.lang.Throwable {
            /*
                r15 = this;
                r1 = r15
                r2 = r17
                r4 = 0
                int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r0 < 0) goto Lb
                r0 = 1
                goto Lc
            Lb:
                r0 = 0
            Lc:
                if (r0 == 0) goto Laf
            Le:
                okhttp3.internal.http2.Http2Stream r8 = okhttp3.internal.http2.Http2Stream.this
                monitor-enter(r8)
                okio.SocketAsyncTimeout r0 = r8.readTimeout     // Catch: java.lang.Throwable -> Lac
                r0.enter()     // Catch: java.lang.Throwable -> Lac
                monitor-enter(r8)     // Catch: java.lang.Throwable -> L32
                okhttp3.internal.http2.ErrorCode r0 = r8.errorCode     // Catch: java.lang.Throwable -> La2
                monitor-exit(r8)     // Catch: java.lang.Throwable -> L32
                if (r0 == 0) goto L35
                boolean r0 = r1.finished     // Catch: java.lang.Throwable -> L32
                if (r0 != 0) goto L35
                java.io.IOException r0 = r8.errorException     // Catch: java.lang.Throwable -> L32
                if (r0 != 0) goto L36
                okhttp3.internal.http2.StreamResetException r0 = new okhttp3.internal.http2.StreamResetException     // Catch: java.lang.Throwable -> L32
                monitor-enter(r8)     // Catch: java.lang.Throwable -> L32
                okhttp3.internal.http2.ErrorCode r9 = r8.errorCode     // Catch: java.lang.Throwable -> L2e
                monitor-exit(r8)     // Catch: java.lang.Throwable -> L32
                r0.<init>(r9)     // Catch: java.lang.Throwable -> L32
                goto L36
            L2e:
                r0 = move-exception
                r2 = r0
                monitor-exit(r8)     // Catch: java.lang.Throwable -> L32
                throw r2     // Catch: java.lang.Throwable -> L32
            L32:
                r0 = move-exception
                goto La6
            L35:
                r0 = 0
            L36:
                boolean r9 = r1.closed     // Catch: java.lang.Throwable -> L32
                if (r9 != 0) goto L9a
                okio.Buffer r9 = r1.readBuffer     // Catch: java.lang.Throwable -> L32
                long r10 = r9.size     // Catch: java.lang.Throwable -> L32
                int r12 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
                r13 = -1
                if (r12 <= 0) goto L73
                long r10 = java.lang.Math.min(r2, r10)     // Catch: java.lang.Throwable -> L32
                r12 = r16
                long r9 = r9.read(r12, r10)     // Catch: java.lang.Throwable -> L32
                long r4 = r8.readBytesTotal     // Catch: java.lang.Throwable -> L32
                long r4 = r4 + r9
                r8.readBytesTotal = r4     // Catch: java.lang.Throwable -> L32
                long r6 = r8.readBytesAcknowledged     // Catch: java.lang.Throwable -> L32
                long r4 = r4 - r6
                if (r0 != 0) goto L82
                okhttp3.internal.http2.Http2Connection r6 = r8.connection     // Catch: java.lang.Throwable -> L32
                okhttp3.internal.http2.Settings r6 = r6.okHttpSettings     // Catch: java.lang.Throwable -> L32
                int r6 = r6.getInitialWindowSize()     // Catch: java.lang.Throwable -> L32
                int r6 = r6 / 2
                long r6 = (long) r6     // Catch: java.lang.Throwable -> L32
                int r6 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
                if (r6 < 0) goto L82
                okhttp3.internal.http2.Http2Connection r6 = r8.connection     // Catch: java.lang.Throwable -> L32
                int r7 = r8.id     // Catch: java.lang.Throwable -> L32
                r6.writeWindowUpdateLater$okhttp(r4, r7)     // Catch: java.lang.Throwable -> L32
                long r4 = r8.readBytesTotal     // Catch: java.lang.Throwable -> L32
                r8.readBytesAcknowledged = r4     // Catch: java.lang.Throwable -> L32
                goto L82
            L73:
                r12 = r16
                boolean r4 = r1.finished     // Catch: java.lang.Throwable -> L32
                if (r4 != 0) goto L81
                if (r0 != 0) goto L81
                r8.waitForIo$okhttp()     // Catch: java.lang.Throwable -> L32
                r9 = r13
                r4 = 1
                goto L83
            L81:
                r9 = r13
            L82:
                r4 = 0
            L83:
                okio.SocketAsyncTimeout r5 = r8.readTimeout     // Catch: java.lang.Throwable -> Lac
                r5.exitAndThrowIfTimedOut()     // Catch: java.lang.Throwable -> Lac
                monitor-exit(r8)
                if (r4 == 0) goto L8e
                r4 = 0
                goto Le
            L8e:
                int r2 = (r9 > r13 ? 1 : (r9 == r13 ? 0 : -1))
                if (r2 == 0) goto L96
                r15.updateConnectionFlowControl(r9)
                return r9
            L96:
                if (r0 != 0) goto L99
                return r13
            L99:
                throw r0
            L9a:
                java.io.IOException r0 = new java.io.IOException     // Catch: java.lang.Throwable -> L32
                java.lang.String r2 = "stream closed"
                r0.<init>(r2)     // Catch: java.lang.Throwable -> L32
                throw r0     // Catch: java.lang.Throwable -> L32
            La2:
                r0 = move-exception
                r2 = r0
                monitor-exit(r8)     // Catch: java.lang.Throwable -> L32
                throw r2     // Catch: java.lang.Throwable -> L32
            La6:
                okio.SocketAsyncTimeout r2 = r8.readTimeout     // Catch: java.lang.Throwable -> Lac
                r2.exitAndThrowIfTimedOut()     // Catch: java.lang.Throwable -> Lac
                throw r0     // Catch: java.lang.Throwable -> Lac
            Lac:
                r0 = move-exception
                monitor-exit(r8)
                throw r0
            Laf:
                java.lang.String r0 = "byteCount < 0: "
                java.lang.Long r2 = java.lang.Long.valueOf(r17)
                java.lang.String r0 = kotlin.UnsignedKt.stringPlus(r2, r0)
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r0 = r0.toString()
                r2.<init>(r0)
                throw r2
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Stream.FramingSource.read(okio.Buffer, long):long");
        }

        @Override // okio.Source
        public final Timeout timeout() {
            return Http2Stream.this.readTimeout;
        }

        public final void updateConnectionFlowControl(long j) {
            byte[] bArr = Util.EMPTY_BYTE_ARRAY;
            Http2Stream.this.connection.updateConnectionFlowControl$okhttp(j);
        }
    }

    public Http2Stream(int i, Http2Connection http2Connection, boolean z, boolean z2, Headers headers) {
        this.id = i;
        this.connection = http2Connection;
        this.writeBytesMaximum = http2Connection.peerSettings.getInitialWindowSize();
        ArrayDeque arrayDeque = new ArrayDeque();
        this.headersQueue = arrayDeque;
        this.source = new FramingSource(http2Connection.okHttpSettings.getInitialWindowSize(), z2);
        this.sink = new FramingSink(z);
        this.readTimeout = new SocketAsyncTimeout(this);
        this.writeTimeout = new SocketAsyncTimeout(this);
        if (headers == null) {
            if (!isLocallyInitiated()) {
                throw new IllegalStateException("remotely-initiated streams should have headers".toString());
            }
        } else {
            if (!(!isLocallyInitiated())) {
                throw new IllegalStateException("locally-initiated streams shouldn't have headers yet".toString());
            }
            arrayDeque.add(headers);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void cancelStreamIfNecessary$okhttp() {
        /*
            r2 = this;
            byte[] r0 = okhttp3.internal.Util.EMPTY_BYTE_ARRAY
            monitor-enter(r2)
            okhttp3.internal.http2.Http2Stream$FramingSource r0 = r2.source     // Catch: java.lang.Throwable -> L32
            boolean r1 = r0.finished     // Catch: java.lang.Throwable -> L32
            if (r1 != 0) goto L19
            boolean r0 = r0.closed     // Catch: java.lang.Throwable -> L32
            if (r0 == 0) goto L19
            okhttp3.internal.http2.Http2Stream$FramingSink r0 = r2.sink     // Catch: java.lang.Throwable -> L32
            boolean r1 = r0.finished     // Catch: java.lang.Throwable -> L32
            if (r1 != 0) goto L17
            boolean r0 = r0.closed     // Catch: java.lang.Throwable -> L32
            if (r0 == 0) goto L19
        L17:
            r0 = 1
            goto L1a
        L19:
            r0 = 0
        L1a:
            boolean r1 = r2.isOpen()     // Catch: java.lang.Throwable -> L32
            monitor-exit(r2)
            if (r0 == 0) goto L28
            okhttp3.internal.http2.ErrorCode r0 = okhttp3.internal.http2.ErrorCode.CANCEL
            r1 = 0
            r2.close(r0, r1)
            goto L31
        L28:
            if (r1 != 0) goto L31
            okhttp3.internal.http2.Http2Connection r0 = r2.connection
            int r1 = r2.id
            r0.removeStream$okhttp(r1)
        L31:
            return
        L32:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Stream.cancelStreamIfNecessary$okhttp():void");
    }

    public final void checkOutNotClosed$okhttp() throws IOException {
        FramingSink framingSink = this.sink;
        if (framingSink.closed) {
            throw new IOException("stream closed");
        }
        if (framingSink.finished) {
            throw new IOException("stream finished");
        }
        if (this.errorCode != null) {
            IOException iOException = this.errorException;
            if (iOException != null) {
                throw iOException;
            }
            throw new StreamResetException(this.errorCode);
        }
    }

    public final void close(ErrorCode errorCode, IOException iOException) {
        if (closeInternal(errorCode, iOException)) {
            this.connection.writer.rstStream(this.id, errorCode);
        }
    }

    public final boolean closeInternal(ErrorCode errorCode, IOException iOException) {
        ErrorCode errorCode2;
        byte[] bArr = Util.EMPTY_BYTE_ARRAY;
        synchronized (this) {
            synchronized (this) {
                errorCode2 = this.errorCode;
            }
        }
        if (errorCode2 != null) {
            return false;
        }
        if (this.source.finished && this.sink.finished) {
            return false;
        }
        this.errorCode = errorCode;
        this.errorException = iOException;
        notifyAll();
        this.connection.removeStream$okhttp(this.id);
        return true;
    }

    public final void closeLater(ErrorCode errorCode) {
        if (closeInternal(errorCode, null)) {
            this.connection.writeSynResetLater$okhttp(this.id, errorCode);
        }
    }

    public final FramingSink getSink() {
        synchronized (this) {
            if (!(this.hasResponseHeaders || isLocallyInitiated())) {
                throw new IllegalStateException("reply before requesting the sink".toString());
            }
        }
        return this.sink;
    }

    public final boolean isLocallyInitiated() {
        return this.connection.client == ((this.id & 1) == 1);
    }

    public final synchronized boolean isOpen() {
        if (this.errorCode != null) {
            return false;
        }
        FramingSource framingSource = this.source;
        if (framingSource.finished || framingSource.closed) {
            FramingSink framingSink = this.sink;
            if (framingSink.finished || framingSink.closed) {
                if (this.hasResponseHeaders) {
                    return false;
                }
            }
        }
        return true;
    }

    public final void receiveHeaders(Headers headers, boolean z) {
        boolean zIsOpen;
        byte[] bArr = Util.EMPTY_BYTE_ARRAY;
        synchronized (this) {
            if (this.hasResponseHeaders && z) {
                this.source.getClass();
            } else {
                this.hasResponseHeaders = true;
                this.headersQueue.add(headers);
            }
            if (z) {
                this.source.finished = true;
            }
            zIsOpen = isOpen();
            notifyAll();
        }
        if (zIsOpen) {
            return;
        }
        this.connection.removeStream$okhttp(this.id);
    }

    public final void waitForIo$okhttp() throws InterruptedIOException {
        try {
            wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }
}
