package okhttp3.internal.http1;

import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.util.concurrent.TimeUnit;
import kotlin.UnsignedKt;
import kotlin.text.StringsKt__StringsKt;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody$Companion$toRequestBody$2;
import okhttp3.Response;
import okhttp3.TlsVersion;
import okhttp3.internal.Util;
import okhttp3.internal.connection.RealConnection;
import okhttp3.internal.http.ExchangeCodec;
import okhttp3.internal.http.HttpHeaders;
import okhttp3.internal.http.StatusLine;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.DeflaterSink;
import okio.ForwardingTimeout;
import okio.Sink;
import okio.Source;
import okio.Timeout;

/* JADX INFO: loaded from: classes.dex */
public final class Http1ExchangeCodec implements ExchangeCodec {
    public final OkHttpClient client;
    public final RealConnection connection;
    public final HeadersReader headersReader;
    public final BufferedSink sink;
    public final BufferedSource source;
    public int state;

    public abstract class AbstractSource implements Source {
        public boolean closed;
        public final ForwardingTimeout timeout;

        public AbstractSource() {
            this.timeout = new ForwardingTimeout(Http1ExchangeCodec.this.source.timeout());
        }

        @Override // okio.Source
        public long read(Buffer buffer, long j) throws IOException {
            Http1ExchangeCodec http1ExchangeCodec = Http1ExchangeCodec.this;
            try {
                return http1ExchangeCodec.source.read(buffer, j);
            } catch (IOException e) {
                http1ExchangeCodec.connection.noNewExchanges$okhttp();
                responseBodyComplete();
                throw e;
            }
        }

        public final void responseBodyComplete() {
            Http1ExchangeCodec http1ExchangeCodec = Http1ExchangeCodec.this;
            int i = http1ExchangeCodec.state;
            if (i == 6) {
                return;
            }
            if (i != 5) {
                throw new IllegalStateException(UnsignedKt.stringPlus(Integer.valueOf(http1ExchangeCodec.state), "state: "));
            }
            ForwardingTimeout forwardingTimeout = this.timeout;
            Timeout timeout = forwardingTimeout.delegate;
            forwardingTimeout.delegate = Timeout.NONE;
            timeout.clearDeadline();
            timeout.clearTimeout();
            http1ExchangeCodec.state = 6;
        }

        @Override // okio.Source
        public final Timeout timeout() {
            return this.timeout;
        }
    }

    public final class ChunkedSink implements Sink {
        public boolean closed;
        public final ForwardingTimeout timeout;

        public ChunkedSink() {
            this.timeout = new ForwardingTimeout(Http1ExchangeCodec.this.sink.timeout());
        }

        @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public final synchronized void close() {
            if (this.closed) {
                return;
            }
            this.closed = true;
            Http1ExchangeCodec.this.sink.writeUtf8("0\r\n\r\n");
            Http1ExchangeCodec http1ExchangeCodec = Http1ExchangeCodec.this;
            ForwardingTimeout forwardingTimeout = this.timeout;
            http1ExchangeCodec.getClass();
            Timeout timeout = forwardingTimeout.delegate;
            forwardingTimeout.delegate = Timeout.NONE;
            timeout.clearDeadline();
            timeout.clearTimeout();
            Http1ExchangeCodec.this.state = 3;
        }

        @Override // okio.Sink, java.io.Flushable
        public final synchronized void flush() {
            if (this.closed) {
                return;
            }
            Http1ExchangeCodec.this.sink.flush();
        }

        @Override // okio.Sink
        public final Timeout timeout() {
            return this.timeout;
        }

        @Override // okio.Sink
        public final void write(Buffer buffer, long j) {
            if (!(!this.closed)) {
                throw new IllegalStateException("closed".toString());
            }
            if (j == 0) {
                return;
            }
            Http1ExchangeCodec http1ExchangeCodec = Http1ExchangeCodec.this;
            http1ExchangeCodec.sink.writeHexadecimalUnsignedLong(j);
            BufferedSink bufferedSink = http1ExchangeCodec.sink;
            bufferedSink.writeUtf8("\r\n");
            bufferedSink.write(buffer, j);
            bufferedSink.writeUtf8("\r\n");
        }
    }

    public final class ChunkedSource extends AbstractSource {
        public long bytesRemainingInChunk;
        public boolean hasMoreChunks;
        public final HttpUrl url;

        public ChunkedSource(HttpUrl httpUrl) {
            super();
            this.url = httpUrl;
            this.bytesRemainingInChunk = -1L;
            this.hasMoreChunks = true;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            boolean zSkipAll;
            if (this.closed) {
                return;
            }
            if (this.hasMoreChunks) {
                try {
                    zSkipAll = Util.skipAll(this, 100, TimeUnit.MILLISECONDS);
                } catch (IOException unused) {
                    zSkipAll = false;
                }
                if (!zSkipAll) {
                    Http1ExchangeCodec.this.connection.noNewExchanges$okhttp();
                    responseBodyComplete();
                }
            }
            this.closed = true;
        }

        @Override // okhttp3.internal.http1.Http1ExchangeCodec.AbstractSource, okio.Source
        public final long read(Buffer buffer, long j) throws IOException {
            boolean z = true;
            if (!(j >= 0)) {
                throw new IllegalArgumentException(UnsignedKt.stringPlus(Long.valueOf(j), "byteCount < 0: ").toString());
            }
            if (!(!this.closed)) {
                throw new IllegalStateException("closed".toString());
            }
            if (!this.hasMoreChunks) {
                return -1L;
            }
            long j2 = this.bytesRemainingInChunk;
            Http1ExchangeCodec http1ExchangeCodec = Http1ExchangeCodec.this;
            if (j2 == 0 || j2 == -1) {
                if (j2 != -1) {
                    http1ExchangeCodec.source.readUtf8LineStrict();
                }
                try {
                    this.bytesRemainingInChunk = http1ExchangeCodec.source.readHexadecimalUnsignedLong();
                    String string = StringsKt__StringsKt.trim(http1ExchangeCodec.source.readUtf8LineStrict()).toString();
                    if (this.bytesRemainingInChunk >= 0) {
                        if (string.length() <= 0) {
                            z = false;
                        }
                        if (!z || string.startsWith(";")) {
                            if (this.bytesRemainingInChunk == 0) {
                                this.hasMoreChunks = false;
                                HttpHeaders.receiveHeaders(http1ExchangeCodec.client.cookieJar, this.url, http1ExchangeCodec.headersReader.readHeaders());
                                responseBodyComplete();
                            }
                            if (!this.hasMoreChunks) {
                                return -1L;
                            }
                        }
                    }
                    throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.bytesRemainingInChunk + string + '\"');
                } catch (NumberFormatException e) {
                    throw new ProtocolException(e.getMessage());
                }
            }
            long j3 = super.read(buffer, Math.min(j, this.bytesRemainingInChunk));
            if (j3 != -1) {
                this.bytesRemainingInChunk -= j3;
                return j3;
            }
            http1ExchangeCodec.connection.noNewExchanges$okhttp();
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            responseBodyComplete();
            throw protocolException;
        }
    }

    public final class FixedLengthSource extends AbstractSource {
        public long bytesRemaining;

        public FixedLengthSource(long j) {
            super();
            this.bytesRemaining = j;
            if (j == 0) {
                responseBodyComplete();
            }
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            boolean zSkipAll;
            if (this.closed) {
                return;
            }
            if (this.bytesRemaining != 0) {
                try {
                    zSkipAll = Util.skipAll(this, 100, TimeUnit.MILLISECONDS);
                } catch (IOException unused) {
                    zSkipAll = false;
                }
                if (!zSkipAll) {
                    Http1ExchangeCodec.this.connection.noNewExchanges$okhttp();
                    responseBodyComplete();
                }
            }
            this.closed = true;
        }

        @Override // okhttp3.internal.http1.Http1ExchangeCodec.AbstractSource, okio.Source
        public final long read(Buffer buffer, long j) throws IOException {
            if (!(j >= 0)) {
                throw new IllegalArgumentException(UnsignedKt.stringPlus(Long.valueOf(j), "byteCount < 0: ").toString());
            }
            if (!(!this.closed)) {
                throw new IllegalStateException("closed".toString());
            }
            long j2 = this.bytesRemaining;
            if (j2 == 0) {
                return -1L;
            }
            long j3 = super.read(buffer, Math.min(j2, j));
            if (j3 == -1) {
                Http1ExchangeCodec.this.connection.noNewExchanges$okhttp();
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                responseBodyComplete();
                throw protocolException;
            }
            long j4 = this.bytesRemaining - j3;
            this.bytesRemaining = j4;
            if (j4 == 0) {
                responseBodyComplete();
            }
            return j3;
        }
    }

    public final class UnknownLengthSource extends AbstractSource {
        public boolean inputExhausted;

        public UnknownLengthSource(Http1ExchangeCodec http1ExchangeCodec) {
            super();
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            if (this.closed) {
                return;
            }
            if (!this.inputExhausted) {
                responseBodyComplete();
            }
            this.closed = true;
        }

        @Override // okhttp3.internal.http1.Http1ExchangeCodec.AbstractSource, okio.Source
        public final long read(Buffer buffer, long j) throws IOException {
            if (!(j >= 0)) {
                throw new IllegalArgumentException(UnsignedKt.stringPlus(Long.valueOf(j), "byteCount < 0: ").toString());
            }
            if (!(!this.closed)) {
                throw new IllegalStateException("closed".toString());
            }
            if (this.inputExhausted) {
                return -1L;
            }
            long j2 = super.read(buffer, j);
            if (j2 != -1) {
                return j2;
            }
            this.inputExhausted = true;
            responseBodyComplete();
            return -1L;
        }
    }

    public Http1ExchangeCodec(OkHttpClient okHttpClient, RealConnection realConnection, BufferedSource bufferedSource, BufferedSink bufferedSink) {
        this.client = okHttpClient;
        this.connection = realConnection;
        this.source = bufferedSource;
        this.sink = bufferedSink;
        this.headersReader = new HeadersReader(bufferedSource);
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final void cancel() {
        Socket socket = this.connection.rawSocket;
        if (socket == null) {
            return;
        }
        Util.closeQuietly(socket);
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final Sink createRequestBody(Request request, long j) {
        RequestBody$Companion$toRequestBody$2 requestBody$Companion$toRequestBody$2 = (RequestBody$Companion$toRequestBody$2) request.body;
        if (requestBody$Companion$toRequestBody$2 != null) {
            requestBody$Companion$toRequestBody$2.getClass();
        }
        if (StringsKt__StringsKt.equals("chunked", request.header("Transfer-Encoding"))) {
            int i = this.state;
            if (!(i == 1)) {
                throw new IllegalStateException(UnsignedKt.stringPlus(Integer.valueOf(i), "state: ").toString());
            }
            this.state = 2;
            return new ChunkedSink();
        }
        if (j == -1) {
            throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
        }
        int i2 = this.state;
        if (!(i2 == 1)) {
            throw new IllegalStateException(UnsignedKt.stringPlus(Integer.valueOf(i2), "state: ").toString());
        }
        this.state = 2;
        return new DeflaterSink(this);
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final void finishRequest() {
        this.sink.flush();
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final void flushRequest() {
        this.sink.flush();
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final RealConnection getConnection() {
        return this.connection;
    }

    public final FixedLengthSource newFixedLengthSource(long j) {
        int i = this.state;
        if (!(i == 4)) {
            throw new IllegalStateException(UnsignedKt.stringPlus(Integer.valueOf(i), "state: ").toString());
        }
        this.state = 5;
        return new FixedLengthSource(j);
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final Source openResponseBodySource(Response response) {
        if (!HttpHeaders.promisesBody(response)) {
            return newFixedLengthSource(0L);
        }
        String str = response.headers.get("Transfer-Encoding");
        if (str == null) {
            str = null;
        }
        if (StringsKt__StringsKt.equals("chunked", str)) {
            HttpUrl httpUrl = (HttpUrl) response.request.url;
            int i = this.state;
            if (!(i == 4)) {
                throw new IllegalStateException(UnsignedKt.stringPlus(Integer.valueOf(i), "state: ").toString());
            }
            this.state = 5;
            return new ChunkedSource(httpUrl);
        }
        long jHeadersContentLength = Util.headersContentLength(response);
        if (jHeadersContentLength != -1) {
            return newFixedLengthSource(jHeadersContentLength);
        }
        int i2 = this.state;
        if (!(i2 == 4)) {
            throw new IllegalStateException(UnsignedKt.stringPlus(Integer.valueOf(i2), "state: ").toString());
        }
        this.state = 5;
        this.connection.noNewExchanges$okhttp();
        return new UnknownLengthSource(this);
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final Response.Builder readResponseHeaders(boolean z) {
        HeadersReader headersReader = this.headersReader;
        int i = this.state;
        boolean z2 = false;
        if (!(i == 1 || i == 2 || i == 3)) {
            throw new IllegalStateException(UnsignedKt.stringPlus(Integer.valueOf(i), "state: ").toString());
        }
        try {
            String utf8LineStrict = headersReader.source.readUtf8LineStrict(headersReader.headerLimit);
            headersReader.headerLimit -= (long) utf8LineStrict.length();
            StatusLine statusLine = TlsVersion.Companion.parse(utf8LineStrict);
            int i2 = statusLine.code;
            Response.Builder builder = new Response.Builder();
            builder.protocol = statusLine.protocol;
            builder.code = i2;
            builder.message = statusLine.message;
            builder.headers = headersReader.readHeaders().newBuilder();
            if (z && i2 == 100) {
                return null;
            }
            if (i2 != 100) {
                if (102 <= i2 && i2 < 200) {
                    z2 = true;
                }
                if (!z2) {
                    this.state = 4;
                    return builder;
                }
            }
            this.state = 3;
            return builder;
        } catch (EOFException e) {
            throw new IOException(UnsignedKt.stringPlus(this.connection.route.address.url.redact(), "unexpected end of stream on "), e);
        }
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final long reportedContentLength(Response response) {
        if (!HttpHeaders.promisesBody(response)) {
            return 0L;
        }
        String str = response.headers.get("Transfer-Encoding");
        if (str == null) {
            str = null;
        }
        if (StringsKt__StringsKt.equals("chunked", str)) {
            return -1L;
        }
        return Util.headersContentLength(response);
    }

    public final void writeRequest(Headers headers, String str) {
        int i = this.state;
        if (!(i == 0)) {
            throw new IllegalStateException(UnsignedKt.stringPlus(Integer.valueOf(i), "state: ").toString());
        }
        BufferedSink bufferedSink = this.sink;
        bufferedSink.writeUtf8(str).writeUtf8("\r\n");
        int length = headers.namesAndValues.length / 2;
        for (int i2 = 0; i2 < length; i2++) {
            bufferedSink.writeUtf8(headers.name(i2)).writeUtf8(": ").writeUtf8(headers.value(i2)).writeUtf8("\r\n");
        }
        bufferedSink.writeUtf8("\r\n");
        this.state = 1;
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final void writeRequestHeaders(Request request) {
        Proxy.Type type = this.connection.route.proxy.type();
        StringBuilder sb = new StringBuilder();
        sb.append((String) request.method);
        sb.append(' ');
        Object obj = request.url;
        if (!((HttpUrl) obj).isHttps && type == Proxy.Type.HTTP) {
            sb.append((HttpUrl) obj);
        } else {
            HttpUrl httpUrl = (HttpUrl) obj;
            String strEncodedPath = httpUrl.encodedPath();
            String strEncodedQuery = httpUrl.encodedQuery();
            if (strEncodedQuery != null) {
                strEncodedPath = strEncodedPath + '?' + ((Object) strEncodedQuery);
            }
            sb.append(strEncodedPath);
        }
        sb.append(" HTTP/1.1");
        writeRequest((Headers) request.headers, sb.toString());
    }
}
