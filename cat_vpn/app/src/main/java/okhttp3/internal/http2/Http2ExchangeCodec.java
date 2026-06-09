package okhttp3.internal.http2;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.UnsignedKt;
import kotlin.text.StringsKt__StringsKt;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.RequestBody$Companion$toRequestBody$2;
import okhttp3.Response;
import okhttp3.TlsVersion;
import okhttp3.internal.Util;
import okhttp3.internal.connection.RealConnection;
import okhttp3.internal.http.ExchangeCodec;
import okhttp3.internal.http.HttpHeaders;
import okhttp3.internal.http.RealInterceptorChain;
import okhttp3.internal.http.StatusLine;
import okio.ByteString;
import okio.Sink;
import okio.SocketAsyncTimeout;
import okio.Source;

/* JADX INFO: loaded from: classes.dex */
public final class Http2ExchangeCodec implements ExchangeCodec {
    public static final List HTTP_2_SKIPPED_REQUEST_HEADERS = Util.immutableListOf("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority");
    public static final List HTTP_2_SKIPPED_RESPONSE_HEADERS = Util.immutableListOf("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade");
    public volatile boolean canceled;
    public final RealInterceptorChain chain;
    public final RealConnection connection;
    public final Http2Connection http2Connection;
    public final Protocol protocol;
    public volatile Http2Stream stream;

    public Http2ExchangeCodec(OkHttpClient okHttpClient, RealConnection realConnection, RealInterceptorChain realInterceptorChain, Http2Connection http2Connection) {
        this.connection = realConnection;
        this.chain = realInterceptorChain;
        this.http2Connection = http2Connection;
        Protocol protocol = Protocol.H2_PRIOR_KNOWLEDGE;
        this.protocol = okHttpClient.protocols.contains(protocol) ? protocol : Protocol.HTTP_2;
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final void cancel() {
        this.canceled = true;
        Http2Stream http2Stream = this.stream;
        if (http2Stream == null) {
            return;
        }
        http2Stream.closeLater(ErrorCode.CANCEL);
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final Sink createRequestBody(Request request, long j) {
        return this.stream.getSink();
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final void finishRequest() {
        this.stream.getSink().close();
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final void flushRequest() {
        this.http2Connection.flush();
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final RealConnection getConnection() {
        return this.connection;
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final Source openResponseBodySource(Response response) {
        return this.stream.source;
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final Response.Builder readResponseHeaders(boolean z) throws IOException {
        Headers headers;
        Http2Stream http2Stream = this.stream;
        if (http2Stream == null) {
            throw new IOException("stream wasn't created");
        }
        synchronized (http2Stream) {
            http2Stream.readTimeout.enter();
            while (http2Stream.headersQueue.isEmpty() && http2Stream.errorCode == null) {
                try {
                    http2Stream.waitForIo$okhttp();
                } catch (Throwable th) {
                    http2Stream.readTimeout.exitAndThrowIfTimedOut();
                    throw th;
                }
            }
            http2Stream.readTimeout.exitAndThrowIfTimedOut();
            if (!(!http2Stream.headersQueue.isEmpty())) {
                IOException iOException = http2Stream.errorException;
                if (iOException == null) {
                    throw new StreamResetException(http2Stream.errorCode);
                }
                throw iOException;
            }
            headers = (Headers) http2Stream.headersQueue.removeFirst();
        }
        Protocol protocol = this.protocol;
        ArrayList arrayList = new ArrayList(20);
        int length = headers.namesAndValues.length / 2;
        StatusLine statusLine = null;
        int i = 0;
        while (i < length) {
            int i2 = i + 1;
            String strName = headers.name(i);
            String strValue = headers.value(i);
            if (UnsignedKt.areEqual(strName, ":status")) {
                statusLine = TlsVersion.Companion.parse(UnsignedKt.stringPlus(strValue, "HTTP/1.1 "));
            } else if (!HTTP_2_SKIPPED_RESPONSE_HEADERS.contains(strName)) {
                arrayList.add(strName);
                arrayList.add(StringsKt__StringsKt.trim(strValue).toString());
            }
            i = i2;
        }
        if (statusLine == null) {
            throw new ProtocolException("Expected ':status' header not present");
        }
        Response.Builder builder = new Response.Builder();
        builder.protocol = protocol;
        builder.code = statusLine.code;
        builder.message = statusLine.message;
        Object[] array = arrayList.toArray(new String[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }
        Headers.Builder builder2 = new Headers.Builder();
        builder2.namesAndValues.addAll(Arrays.asList((String[]) array));
        builder.headers = builder2;
        if (z && builder.code == 100) {
            return null;
        }
        return builder;
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final long reportedContentLength(Response response) {
        if (HttpHeaders.promisesBody(response)) {
            return Util.headersContentLength(response);
        }
        return 0L;
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final void writeRequestHeaders(Request request) throws IOException {
        int i;
        Http2Stream http2Stream;
        boolean z;
        if (this.stream != null) {
            return;
        }
        boolean z2 = ((RequestBody$Companion$toRequestBody$2) request.body) != null;
        Headers headers = (Headers) request.headers;
        ArrayList arrayList = new ArrayList((headers.namesAndValues.length / 2) + 4);
        arrayList.add(new Header(Header.TARGET_METHOD, (String) request.method));
        ByteString byteString = Header.TARGET_PATH;
        HttpUrl httpUrl = (HttpUrl) request.url;
        String strEncodedPath = httpUrl.encodedPath();
        String strEncodedQuery = httpUrl.encodedQuery();
        if (strEncodedQuery != null) {
            strEncodedPath = strEncodedPath + '?' + ((Object) strEncodedQuery);
        }
        arrayList.add(new Header(byteString, strEncodedPath));
        String strHeader = request.header("Host");
        if (strHeader != null) {
            arrayList.add(new Header(Header.TARGET_AUTHORITY, strHeader));
        }
        arrayList.add(new Header(Header.TARGET_SCHEME, httpUrl.scheme));
        int length = headers.namesAndValues.length / 2;
        int i2 = 0;
        while (i2 < length) {
            int i3 = i2 + 1;
            String lowerCase = headers.name(i2).toLowerCase(Locale.US);
            if (!HTTP_2_SKIPPED_REQUEST_HEADERS.contains(lowerCase) || (UnsignedKt.areEqual(lowerCase, "te") && UnsignedKt.areEqual(headers.value(i2), "trailers"))) {
                arrayList.add(new Header(lowerCase, headers.value(i2)));
            }
            i2 = i3;
        }
        Http2Connection http2Connection = this.http2Connection;
        boolean z3 = !z2;
        synchronized (http2Connection.writer) {
            synchronized (http2Connection) {
                if (http2Connection.nextStreamId > 1073741823) {
                    http2Connection.shutdown(ErrorCode.REFUSED_STREAM);
                }
                if (http2Connection.isShutdown) {
                    throw new ConnectionShutdownException();
                }
                i = http2Connection.nextStreamId;
                http2Connection.nextStreamId = i + 2;
                http2Stream = new Http2Stream(i, http2Connection, z3, false, null);
                z = !z2 || http2Connection.writeBytesTotal >= http2Connection.writeBytesMaximum || http2Stream.writeBytesTotal >= http2Stream.writeBytesMaximum;
                if (http2Stream.isOpen()) {
                    http2Connection.streams.put(Integer.valueOf(i), http2Stream);
                }
            }
            Http2Writer http2Writer = http2Connection.writer;
            synchronized (http2Writer) {
                if (http2Writer.closed) {
                    throw new IOException("closed");
                }
                http2Writer.hpackWriter.writeHeaders(arrayList);
                long j = http2Writer.hpackBuffer.size;
                long jMin = Math.min(http2Writer.maxFrameSize, j);
                int i4 = j == jMin ? 4 : 0;
                if (z3) {
                    i4 |= 1;
                }
                http2Writer.frameHeader(i, (int) jMin, 1, i4);
                http2Writer.sink.write(http2Writer.hpackBuffer, jMin);
                if (j > jMin) {
                    http2Writer.writeContinuationFrames(j - jMin, i);
                }
            }
        }
        if (z) {
            Http2Writer http2Writer2 = http2Connection.writer;
            synchronized (http2Writer2) {
                if (http2Writer2.closed) {
                    throw new IOException("closed");
                }
                http2Writer2.sink.flush();
            }
        }
        this.stream = http2Stream;
        if (this.canceled) {
            this.stream.closeLater(ErrorCode.CANCEL);
            throw new IOException("Canceled");
        }
        SocketAsyncTimeout socketAsyncTimeout = this.stream.readTimeout;
        long j2 = this.chain.readTimeoutMillis;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        socketAsyncTimeout.timeout(j2, timeUnit);
        this.stream.writeTimeout.timeout(this.chain.writeTimeoutMillis, timeUnit);
    }
}
