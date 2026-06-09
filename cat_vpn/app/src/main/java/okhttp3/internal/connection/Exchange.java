package okhttp3.internal.connection;

import java.io.IOException;
import java.net.ProtocolException;
import kotlin.UInt;
import okhttp3.Response;
import okhttp3.internal.http.ExchangeCodec;
import okhttp3.internal.http.RealResponseBody;
import okio.Buffer;
import okio.RealBufferedSource;
import okio.Sink;
import okio.Source;
import okio.Timeout;

/* JADX INFO: loaded from: classes.dex */
public final class Exchange {
    public final RealCall call;
    public final ExchangeCodec codec;
    public final RealConnection connection;
    public final UInt.Companion eventListener;
    public final ExchangeFinder finder;
    public boolean hasFailure;
    public boolean isDuplex;

    public final class RequestBodySink implements Sink {
        public long bytesReceived;
        public boolean closed;
        public boolean completed;
        public final long contentLength;
        public final Sink delegate;

        public RequestBodySink(Sink sink, long j) {
            this.delegate = sink;
            this.contentLength = j;
        }

        @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            if (this.closed) {
                return;
            }
            this.closed = true;
            long j = this.contentLength;
            if (j != -1 && this.bytesReceived != j) {
                throw new ProtocolException("unexpected end of stream");
            }
            try {
                close$okio$ForwardingSink();
                complete(null);
            } catch (IOException e) {
                throw complete(e);
            }
        }

        public final void close$okio$ForwardingSink() {
            this.delegate.close();
        }

        public final IOException complete(IOException iOException) {
            if (this.completed) {
                return iOException;
            }
            this.completed = true;
            return Exchange.this.bodyComplete(false, true, iOException);
        }

        @Override // okio.Sink, java.io.Flushable
        public final void flush() throws IOException {
            try {
                flush$okio$ForwardingSink();
            } catch (IOException e) {
                throw complete(e);
            }
        }

        public final void flush$okio$ForwardingSink() {
            this.delegate.flush();
        }

        @Override // okio.Sink
        public final Timeout timeout() {
            return this.delegate.timeout();
        }

        /* JADX INFO: renamed from: toString$okio$ForwardingSink, reason: merged with bridge method [inline-methods] */
        public final String toString() {
            return RequestBodySink.class.getSimpleName() + '(' + this.delegate + ')';
        }

        @Override // okio.Sink
        public final void write(Buffer buffer, long j) throws IOException {
            if (!(!this.closed)) {
                throw new IllegalStateException("closed".toString());
            }
            long j2 = this.contentLength;
            if (j2 == -1 || this.bytesReceived + j <= j2) {
                try {
                    this.delegate.write(buffer, j);
                    this.bytesReceived += j;
                    return;
                } catch (IOException e) {
                    throw complete(e);
                }
            }
            throw new ProtocolException("expected " + j2 + " bytes but received " + (this.bytesReceived + j));
        }
    }

    public final class ResponseBodySource implements Source {
        public long bytesReceived;
        public boolean closed;
        public boolean completed;
        public final long contentLength;
        public final Source delegate;
        public boolean invokeStartEvent = true;

        public ResponseBodySource(Source source, long j) {
            this.delegate = source;
            this.contentLength = j;
            if (j == 0) {
                complete(null);
            }
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            if (this.closed) {
                return;
            }
            this.closed = true;
            try {
                close$okio$ForwardingSource();
                complete(null);
            } catch (IOException e) {
                throw complete(e);
            }
        }

        public final void close$okio$ForwardingSource() throws IOException {
            this.delegate.close();
        }

        public final IOException complete(IOException iOException) {
            if (this.completed) {
                return iOException;
            }
            this.completed = true;
            Exchange exchange = Exchange.this;
            if (iOException == null && this.invokeStartEvent) {
                this.invokeStartEvent = false;
                exchange.eventListener.getClass();
            }
            return exchange.bodyComplete(true, false, iOException);
        }

        @Override // okio.Source
        public final long read(Buffer buffer, long j) throws IOException {
            if (!(!this.closed)) {
                throw new IllegalStateException("closed".toString());
            }
            try {
                long j2 = this.delegate.read(buffer, j);
                if (this.invokeStartEvent) {
                    this.invokeStartEvent = false;
                    Exchange exchange = Exchange.this;
                    UInt.Companion companion = exchange.eventListener;
                    RealCall realCall = exchange.call;
                    companion.getClass();
                }
                if (j2 == -1) {
                    complete(null);
                    return -1L;
                }
                long j3 = this.bytesReceived + j2;
                long j4 = this.contentLength;
                if (j4 == -1 || j3 <= j4) {
                    this.bytesReceived = j3;
                    if (j3 == j4) {
                        complete(null);
                    }
                    return j2;
                }
                throw new ProtocolException("expected " + j4 + " bytes but received " + j3);
            } catch (IOException e) {
                throw complete(e);
            }
        }

        @Override // okio.Source
        public final Timeout timeout() {
            return this.delegate.timeout();
        }

        /* JADX INFO: renamed from: toString$okio$ForwardingSource, reason: merged with bridge method [inline-methods] */
        public final String toString() {
            return ResponseBodySource.class.getSimpleName() + '(' + this.delegate + ')';
        }
    }

    public Exchange(RealCall realCall, UInt.Companion companion, ExchangeFinder exchangeFinder, ExchangeCodec exchangeCodec) {
        this.call = realCall;
        this.eventListener = companion;
        this.finder = exchangeFinder;
        this.codec = exchangeCodec;
        this.connection = exchangeCodec.getConnection();
    }

    public final IOException bodyComplete(boolean z, boolean z2, IOException iOException) {
        if (iOException != null) {
            trackFailure(iOException);
        }
        UInt.Companion companion = this.eventListener;
        if (z2) {
            companion.getClass();
        }
        if (z) {
            companion.getClass();
        }
        return this.call.messageDone$okhttp(this, z2, z, iOException);
    }

    public final RealResponseBody openResponseBody(Response response) throws IOException {
        ExchangeCodec exchangeCodec = this.codec;
        try {
            String str = response.headers.get("Content-Type");
            if (str == null) {
                str = null;
            }
            long jReportedContentLength = exchangeCodec.reportedContentLength(response);
            return new RealResponseBody(str, jReportedContentLength, new RealBufferedSource(new ResponseBodySource(exchangeCodec.openResponseBodySource(response), jReportedContentLength)));
        } catch (IOException e) {
            this.eventListener.getClass();
            trackFailure(e);
            throw e;
        }
    }

    public final Response.Builder readResponseHeaders(boolean z) throws IOException {
        try {
            Response.Builder responseHeaders = this.codec.readResponseHeaders(z);
            if (responseHeaders != null) {
                responseHeaders.exchange = this;
            }
            return responseHeaders;
        } catch (IOException e) {
            this.eventListener.getClass();
            trackFailure(e);
            throw e;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0023, code lost:
    
        if (r6 > 1) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void trackFailure(java.io.IOException r6) {
        /*
            r5 = this;
            r0 = 1
            r5.hasFailure = r0
            okhttp3.internal.connection.ExchangeFinder r1 = r5.finder
            r1.trackFailure(r6)
            okhttp3.internal.http.ExchangeCodec r1 = r5.codec
            okhttp3.internal.connection.RealConnection r1 = r1.getConnection()
            okhttp3.internal.connection.RealCall r2 = r5.call
            monitor-enter(r1)
            boolean r3 = r6 instanceof okhttp3.internal.http2.StreamResetException     // Catch: java.lang.Throwable -> L56
            if (r3 == 0) goto L35
            r3 = r6
            okhttp3.internal.http2.StreamResetException r3 = (okhttp3.internal.http2.StreamResetException) r3     // Catch: java.lang.Throwable -> L56
            okhttp3.internal.http2.ErrorCode r3 = r3.errorCode     // Catch: java.lang.Throwable -> L56
            okhttp3.internal.http2.ErrorCode r4 = okhttp3.internal.http2.ErrorCode.REFUSED_STREAM     // Catch: java.lang.Throwable -> L56
            if (r3 != r4) goto L28
            int r6 = r1.refusedStreamCount     // Catch: java.lang.Throwable -> L56
            int r6 = r6 + r0
            r1.refusedStreamCount = r6     // Catch: java.lang.Throwable -> L56
            if (r6 <= r0) goto L54
        L25:
            r1.noNewExchanges = r0     // Catch: java.lang.Throwable -> L56
            goto L4f
        L28:
            okhttp3.internal.http2.StreamResetException r6 = (okhttp3.internal.http2.StreamResetException) r6     // Catch: java.lang.Throwable -> L56
            okhttp3.internal.http2.ErrorCode r6 = r6.errorCode     // Catch: java.lang.Throwable -> L56
            okhttp3.internal.http2.ErrorCode r3 = okhttp3.internal.http2.ErrorCode.CANCEL     // Catch: java.lang.Throwable -> L56
            if (r6 != r3) goto L25
            boolean r6 = r2.canceled     // Catch: java.lang.Throwable -> L56
            if (r6 == 0) goto L25
            goto L54
        L35:
            okhttp3.internal.http2.Http2Connection r3 = r1.http2Connection     // Catch: java.lang.Throwable -> L56
            if (r3 == 0) goto L3b
            r3 = r0
            goto L3c
        L3b:
            r3 = 0
        L3c:
            if (r3 == 0) goto L42
            boolean r3 = r6 instanceof okhttp3.internal.http2.ConnectionShutdownException     // Catch: java.lang.Throwable -> L56
            if (r3 == 0) goto L54
        L42:
            r1.noNewExchanges = r0     // Catch: java.lang.Throwable -> L56
            int r3 = r1.successCount     // Catch: java.lang.Throwable -> L56
            if (r3 != 0) goto L54
            okhttp3.OkHttpClient r2 = r2.client     // Catch: java.lang.Throwable -> L56
            okhttp3.Route r3 = r1.route     // Catch: java.lang.Throwable -> L56
            okhttp3.internal.connection.RealConnection.connectFailed$okhttp(r2, r3, r6)     // Catch: java.lang.Throwable -> L56
        L4f:
            int r6 = r1.routeFailureCount     // Catch: java.lang.Throwable -> L56
            int r6 = r6 + r0
            r1.routeFailureCount = r6     // Catch: java.lang.Throwable -> L56
        L54:
            monitor-exit(r1)
            return
        L56:
            r6 = move-exception
            monitor-exit(r1)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.Exchange.trackFailure(java.io.IOException):void");
    }
}
