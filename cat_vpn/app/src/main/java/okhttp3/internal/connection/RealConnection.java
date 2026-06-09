package okhttp3.internal.connection;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ConnectException;
import java.net.InetSocketAddress;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.net.UnknownServiceException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import kotlin.UInt;
import kotlin.UnsignedKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import okhttp3.Address;
import okhttp3.CertificatePinner;
import okhttp3.CertificatePinner$check$1;
import okhttp3.CipherSuite;
import okhttp3.ConnectionPool;
import okhttp3.ConnectionSpec;
import okhttp3.Handshake;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.Route;
import okhttp3.internal.Util;
import okhttp3.internal.concurrent.TaskQueue$execute$1;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.http.ExchangeCodec;
import okhttp3.internal.http.RealInterceptorChain;
import okhttp3.internal.http1.Http1ExchangeCodec;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.http2.Http2Connection;
import okhttp3.internal.http2.Http2ExchangeCodec;
import okhttp3.internal.http2.Http2Stream;
import okhttp3.internal.http2.Http2Writer;
import okhttp3.internal.http2.Settings;
import okhttp3.internal.platform.Platform;
import okhttp3.internal.tls.OkHostnameVerifier;
import okio.ByteString;
import okio.InputStreamSource;
import okio.Okio__JvmOkioKt;
import okio.Options;
import okio.OutputStreamSink;
import okio.RealBufferedSink;
import okio.RealBufferedSource;
import okio.SocketAsyncTimeout;
import okio.Timeout;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public final class RealConnection extends Http2Connection.Listener {
    public Handshake handshake;
    public Http2Connection http2Connection;
    public boolean noCoalescedConnections;
    public boolean noNewExchanges;
    public Protocol protocol;
    public Socket rawSocket;
    public int refusedStreamCount;
    public final Route route;
    public int routeFailureCount;
    public RealBufferedSink sink;
    public Socket socket;
    public RealBufferedSource source;
    public int successCount;
    public int allocationLimit = 1;
    public final ArrayList calls = new ArrayList();
    public long idleAtNs = Long.MAX_VALUE;

    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Proxy.Type.values().length];
            iArr[Proxy.Type.DIRECT.ordinal()] = 1;
            iArr[Proxy.Type.HTTP.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public RealConnection(Route route) {
        this.route = route;
    }

    public static void connectFailed$okhttp(OkHttpClient okHttpClient, Route route, IOException iOException) {
        if (route.proxy.type() != Proxy.Type.DIRECT) {
            Address address = route.address;
            address.proxySelector.connectFailed(address.url.uri(), route.proxy.address(), iOException);
        }
        ConnectionPool connectionPool = okHttpClient.routeDatabase;
        synchronized (connectionPool) {
            ((Set) connectionPool.delegate).add(route);
        }
    }

    public final void connect(int i, int i2, int i3, int i4, boolean z, RealCall realCall, UInt.Companion companion) throws Throwable {
        Route route;
        boolean z2 = false;
        if (!(this.protocol == null)) {
            throw new IllegalStateException("already connected".toString());
        }
        Address address = this.route.address;
        List list = address.connectionSpecs;
        ConnectionSpecSelector connectionSpecSelector = new ConnectionSpecSelector(list);
        if (address.sslSocketFactory == null) {
            if (!list.contains(ConnectionSpec.CLEARTEXT)) {
                throw new RouteException(new UnknownServiceException("CLEARTEXT communication not enabled for client"));
            }
            String str = this.route.address.url.host;
            Platform platform = Platform.platform;
            if (!Platform.platform.isCleartextTrafficPermitted(str)) {
                throw new RouteException(new UnknownServiceException("CLEARTEXT communication to " + str + " not permitted by network security policy"));
            }
        } else if (address.protocols.contains(Protocol.H2_PRIOR_KNOWLEDGE)) {
            throw new RouteException(new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"));
        }
        RouteException routeException = null;
        do {
            try {
                Route route2 = this.route;
                if (route2.address.sslSocketFactory != null && route2.proxy.type() == Proxy.Type.HTTP) {
                    connectTunnel(i, i2, i3, companion);
                    if (this.rawSocket == null) {
                    }
                    route = this.route;
                    if (route.address.sslSocketFactory != null && route.proxy.type() == Proxy.Type.HTTP) {
                        z2 = true;
                    }
                    if (!z2 && this.rawSocket == null) {
                        throw new RouteException(new ProtocolException("Too many tunnel connections attempted: 21"));
                    }
                    this.idleAtNs = System.nanoTime();
                    return;
                }
                connectSocket(i, i2, companion);
                establishProtocol(connectionSpecSelector, i4, companion);
                InetSocketAddress inetSocketAddress = this.route.socketAddress;
                route = this.route;
                if (route.address.sslSocketFactory != null) {
                    z2 = true;
                }
                if (!z2) {
                }
                this.idleAtNs = System.nanoTime();
                return;
            } catch (IOException e) {
                Socket socket = this.socket;
                if (socket != null) {
                    Util.closeQuietly(socket);
                }
                Socket socket2 = this.rawSocket;
                if (socket2 != null) {
                    Util.closeQuietly(socket2);
                }
                this.socket = null;
                this.rawSocket = null;
                this.source = null;
                this.sink = null;
                this.handshake = null;
                this.protocol = null;
                this.http2Connection = null;
                this.allocationLimit = 1;
                InetSocketAddress inetSocketAddress2 = this.route.socketAddress;
                if (routeException == null) {
                    routeException = new RouteException(e);
                } else {
                    UnsignedKt.addSuppressed(routeException.firstConnectException, e);
                    routeException.lastConnectException = e;
                }
                if (!z) {
                    throw routeException;
                }
                connectionSpecSelector.isFallback = true;
            }
        } while ((!connectionSpecSelector.isFallbackPossible || (e instanceof ProtocolException) || (e instanceof InterruptedIOException) || ((e instanceof SSLHandshakeException) && (e.getCause() instanceof CertificateException)) || (e instanceof SSLPeerUnverifiedException) || !(e instanceof SSLException)) ? false : true);
        throw routeException;
    }

    public final void connectSocket(int i, int i2, UInt.Companion companion) throws IOException {
        Route route = this.route;
        Proxy proxy = route.proxy;
        Address address = route.address;
        Proxy.Type type = proxy.type();
        int i3 = type == null ? -1 : WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
        Socket socketCreateSocket = (i3 == 1 || i3 == 2) ? address.socketFactory.createSocket() : new Socket(proxy);
        this.rawSocket = socketCreateSocket;
        InetSocketAddress inetSocketAddress = this.route.socketAddress;
        companion.getClass();
        socketCreateSocket.setSoTimeout(i2);
        try {
            Platform platform = Platform.platform;
            Platform.platform.connectSocket(socketCreateSocket, this.route.socketAddress, i);
            try {
                Logger logger = Okio__JvmOkioKt.logger;
                SocketAsyncTimeout socketAsyncTimeout = new SocketAsyncTimeout(socketCreateSocket);
                this.source = new RealBufferedSource(new InputStreamSource(socketAsyncTimeout, new InputStreamSource(socketCreateSocket.getInputStream(), socketAsyncTimeout)));
                SocketAsyncTimeout socketAsyncTimeout2 = new SocketAsyncTimeout(socketCreateSocket);
                this.sink = new RealBufferedSink(new OutputStreamSink(socketAsyncTimeout2, new OutputStreamSink(socketCreateSocket.getOutputStream(), socketAsyncTimeout2)));
            } catch (NullPointerException e) {
                if (UnsignedKt.areEqual(e.getMessage(), "throw with null exception")) {
                    throw new IOException(e);
                }
            }
        } catch (ConnectException e2) {
            ConnectException connectException = new ConnectException(UnsignedKt.stringPlus(this.route.socketAddress, "Failed to connect to "));
            connectException.initCause(e2);
            throw connectException;
        }
    }

    public final void connectTunnel(int i, int i2, int i3, UInt.Companion companion) throws IOException {
        Request.Builder builder = new Request.Builder();
        Route route = this.route;
        builder.url = route.address.url;
        builder.method("CONNECT", null);
        Address address = route.address;
        builder.headers.set("Host", Util.toHostHeader(address.url, true));
        builder.headers.set("Proxy-Connection", "Keep-Alive");
        builder.headers.set("User-Agent", "okhttp/4.11.0");
        Request requestBuild = builder.build();
        Response.Builder builder2 = new Response.Builder();
        builder2.request = requestBuild;
        builder2.protocol = Protocol.HTTP_1_1;
        builder2.code = 407;
        builder2.message = "Preemptive Authenticate";
        builder2.body = Util.EMPTY_RESPONSE;
        builder2.sentRequestAtMillis = -1L;
        builder2.receivedResponseAtMillis = -1L;
        builder2.headers.set("Proxy-Authenticate", "OkHttp-Preemptive");
        builder2.build();
        address.proxyAuthenticator.getClass();
        HttpUrl httpUrl = (HttpUrl) requestBuild.url;
        connectSocket(i, i2, companion);
        String str = "CONNECT " + Util.toHostHeader(httpUrl, true) + " HTTP/1.1";
        RealBufferedSource realBufferedSource = this.source;
        RealBufferedSink realBufferedSink = this.sink;
        Http1ExchangeCodec http1ExchangeCodec = new Http1ExchangeCodec(null, this, realBufferedSource, realBufferedSink);
        Timeout timeout = realBufferedSource.timeout();
        long j = i2;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        timeout.timeout(j, timeUnit);
        realBufferedSink.timeout().timeout(i3, timeUnit);
        http1ExchangeCodec.writeRequest((Headers) requestBuild.headers, str);
        http1ExchangeCodec.finishRequest();
        Response.Builder responseHeaders = http1ExchangeCodec.readResponseHeaders(false);
        responseHeaders.request = requestBuild;
        Response responseBuild = responseHeaders.build();
        long jHeadersContentLength = Util.headersContentLength(responseBuild);
        if (jHeadersContentLength != -1) {
            Http1ExchangeCodec.FixedLengthSource fixedLengthSourceNewFixedLengthSource = http1ExchangeCodec.newFixedLengthSource(jHeadersContentLength);
            Util.skipAll(fixedLengthSourceNewFixedLengthSource, Integer.MAX_VALUE, timeUnit);
            fixedLengthSourceNewFixedLengthSource.close();
        }
        int i4 = responseBuild.code;
        if (i4 != 200) {
            if (i4 != 407) {
                throw new IOException(UnsignedKt.stringPlus(Integer.valueOf(i4), "Unexpected response code for CONNECT: "));
            }
            address.proxyAuthenticator.getClass();
            throw new IOException("Failed to authenticate with proxy");
        }
        if (!realBufferedSource.bufferField.exhausted() || !realBufferedSink.bufferField.exhausted()) {
            throw new IOException("TLS tunnel buffered too many bytes!");
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void establishProtocol(ConnectionSpecSelector connectionSpecSelector, int i, UInt.Companion companion) throws Throwable {
        Address address = this.route.address;
        SSLSocketFactory sSLSocketFactory = address.sslSocketFactory;
        Protocol protocolM560get = Protocol.HTTP_1_1;
        if (sSLSocketFactory == null) {
            List list = address.protocols;
            Protocol protocol = Protocol.H2_PRIOR_KNOWLEDGE;
            if (!list.contains(protocol)) {
                this.socket = this.rawSocket;
                this.protocol = protocolM560get;
                return;
            } else {
                this.socket = this.rawSocket;
                this.protocol = protocol;
                startHttp2(i);
                return;
            }
        }
        companion.getClass();
        Address address2 = this.route.address;
        SSLSocketFactory sSLSocketFactory2 = address2.sslSocketFactory;
        SSLSocket sSLSocket = null;
        String selectedProtocol = null;
        try {
            Socket socket = this.rawSocket;
            HttpUrl httpUrl = address2.url;
            Socket socketCreateSocket = sSLSocketFactory2.createSocket(socket, httpUrl.host, httpUrl.port, true);
            if (socketCreateSocket == null) {
                throw new NullPointerException("null cannot be cast to non-null type javax.net.ssl.SSLSocket");
            }
            SSLSocket sSLSocket2 = (SSLSocket) socketCreateSocket;
            try {
                ConnectionSpec connectionSpecConfigureSecureSocket = connectionSpecSelector.configureSecureSocket(sSLSocket2);
                if (connectionSpecConfigureSecureSocket.supportsTlsExtensions) {
                    Platform platform = Platform.platform;
                    Platform.platform.configureTlsExtensions(sSLSocket2, address2.url.host, address2.protocols);
                }
                sSLSocket2.startHandshake();
                SSLSession session = sSLSocket2.getSession();
                Handshake handshake = UInt.Companion.get(session);
                if (!address2.hostnameVerifier.verify(address2.url.host, session)) {
                    List listPeerCertificates = handshake.peerCertificates();
                    if (!(!listPeerCertificates.isEmpty())) {
                        throw new SSLPeerUnverifiedException("Hostname " + address2.url.host + " not verified (no certificates)");
                    }
                    X509Certificate x509Certificate = (X509Certificate) listPeerCertificates.get(0);
                    StringBuilder sb = new StringBuilder("\n              |Hostname ");
                    sb.append(address2.url.host);
                    sb.append(" not verified:\n              |    certificate: ");
                    CertificatePinner certificatePinner = CertificatePinner.DEFAULT;
                    if (!(x509Certificate instanceof X509Certificate)) {
                        throw new IllegalArgumentException("Certificate pinning requires X509 certificates".toString());
                    }
                    ByteString byteString = ByteString.EMPTY;
                    sb.append(UnsignedKt.stringPlus(Options.Companion.of$default(x509Certificate.getPublicKey().getEncoded()).digest$okio("SHA-256").base64(), "sha256/"));
                    sb.append("\n              |    DN: ");
                    sb.append((Object) x509Certificate.getSubjectDN().getName());
                    sb.append("\n              |    subjectAltNames: ");
                    sb.append(CollectionsKt___CollectionsKt.plus((Collection) OkHostnameVerifier.getSubjectAltNames(x509Certificate, 2), (Collection) OkHostnameVerifier.getSubjectAltNames(x509Certificate, 7)));
                    sb.append("\n              ");
                    throw new SSLPeerUnverifiedException(Utf8.trimMargin$default(sb.toString()));
                }
                CertificatePinner certificatePinner2 = address2.certificatePinner;
                this.handshake = new Handshake(handshake.tlsVersion, handshake.cipherSuite, handshake.localCertificates, new CertificatePinner$check$1(certificatePinner2, handshake, address2, 16));
                String str = address2.url.host;
                Iterator it = certificatePinner2.pins.iterator();
                if (it.hasNext()) {
                    _BOUNDARY$$ExternalSyntheticOutline0.m(it.next());
                    throw null;
                }
                if (connectionSpecConfigureSecureSocket.supportsTlsExtensions) {
                    Platform platform2 = Platform.platform;
                    selectedProtocol = Platform.platform.getSelectedProtocol(sSLSocket2);
                }
                this.socket = sSLSocket2;
                Logger logger = Okio__JvmOkioKt.logger;
                SocketAsyncTimeout socketAsyncTimeout = new SocketAsyncTimeout(sSLSocket2);
                this.source = new RealBufferedSource(new InputStreamSource(socketAsyncTimeout, new InputStreamSource(sSLSocket2.getInputStream(), socketAsyncTimeout)));
                SocketAsyncTimeout socketAsyncTimeout2 = new SocketAsyncTimeout(sSLSocket2);
                this.sink = new RealBufferedSink(new OutputStreamSink(socketAsyncTimeout2, new OutputStreamSink(sSLSocket2.getOutputStream(), socketAsyncTimeout2)));
                if (selectedProtocol != null) {
                    protocolM560get = UInt.Companion.m560get(selectedProtocol);
                }
                this.protocol = protocolM560get;
                Platform platform3 = Platform.platform;
                Platform.platform.afterHandshake(sSLSocket2);
                if (this.protocol == Protocol.HTTP_2) {
                    startHttp2(i);
                }
            } catch (Throwable th) {
                th = th;
                sSLSocket = sSLSocket2;
                if (sSLSocket != null) {
                    Platform platform4 = Platform.platform;
                    Platform.platform.afterHandshake(sSLSocket);
                }
                if (sSLSocket != null) {
                    Util.closeQuietly((Socket) sSLSocket);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00be A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00bf A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean isEligible$okhttp(okhttp3.Address r9, java.util.List r10) {
        /*
            Method dump skipped, instruction units count: 221
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.RealConnection.isEligible$okhttp(okhttp3.Address, java.util.List):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x003d, code lost:
    
        if (r0 >= r2.degradedPongDeadlineNs) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean isHealthy(boolean r10) {
        /*
            r9 = this;
            byte[] r0 = okhttp3.internal.Util.EMPTY_BYTE_ARRAY
            long r0 = java.lang.System.nanoTime()
            java.net.Socket r2 = r9.rawSocket
            java.net.Socket r3 = r9.socket
            okio.RealBufferedSource r4 = r9.source
            boolean r2 = r2.isClosed()
            r5 = 0
            if (r2 != 0) goto L73
            boolean r2 = r3.isClosed()
            if (r2 != 0) goto L73
            boolean r2 = r3.isInputShutdown()
            if (r2 != 0) goto L73
            boolean r2 = r3.isOutputShutdown()
            if (r2 == 0) goto L26
            goto L73
        L26:
            okhttp3.internal.http2.Http2Connection r2 = r9.http2Connection
            r6 = 1
            if (r2 == 0) goto L47
            monitor-enter(r2)
            boolean r10 = r2.isShutdown     // Catch: java.lang.Throwable -> L44
            if (r10 == 0) goto L31
            goto L3f
        L31:
            long r3 = r2.degradedPongsReceived     // Catch: java.lang.Throwable -> L44
            long r7 = r2.degradedPingsSent     // Catch: java.lang.Throwable -> L44
            int r10 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r10 >= 0) goto L41
            long r3 = r2.degradedPongDeadlineNs     // Catch: java.lang.Throwable -> L44
            int r10 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r10 < 0) goto L41
        L3f:
            monitor-exit(r2)
            goto L43
        L41:
            monitor-exit(r2)
            r5 = r6
        L43:
            return r5
        L44:
            r10 = move-exception
            monitor-exit(r2)
            throw r10
        L47:
            monitor-enter(r9)
            long r7 = r9.idleAtNs     // Catch: java.lang.Throwable -> L70
            long r0 = r0 - r7
            monitor-exit(r9)
            r7 = 10000000000(0x2540be400, double:4.9406564584E-314)
            int r0 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r0 < 0) goto L6f
            if (r10 == 0) goto L6f
            int r10 = r3.getSoTimeout()     // Catch: java.net.SocketTimeoutException -> L6d java.io.IOException -> L6e
            r3.setSoTimeout(r6)     // Catch: java.lang.Throwable -> L68
            boolean r0 = r4.exhausted()     // Catch: java.lang.Throwable -> L68
            r0 = r0 ^ r6
            r3.setSoTimeout(r10)     // Catch: java.net.SocketTimeoutException -> L6d java.io.IOException -> L6e
            r5 = r0
            goto L6e
        L68:
            r0 = move-exception
            r3.setSoTimeout(r10)     // Catch: java.net.SocketTimeoutException -> L6d java.io.IOException -> L6e
            throw r0     // Catch: java.net.SocketTimeoutException -> L6d java.io.IOException -> L6e
        L6d:
            r5 = r6
        L6e:
            return r5
        L6f:
            return r6
        L70:
            r10 = move-exception
            monitor-exit(r9)
            throw r10
        L73:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.RealConnection.isHealthy(boolean):boolean");
    }

    public final ExchangeCodec newCodec$okhttp(OkHttpClient okHttpClient, RealInterceptorChain realInterceptorChain) throws SocketException {
        Socket socket = this.socket;
        RealBufferedSource realBufferedSource = this.source;
        RealBufferedSink realBufferedSink = this.sink;
        Http2Connection http2Connection = this.http2Connection;
        if (http2Connection != null) {
            return new Http2ExchangeCodec(okHttpClient, this, realInterceptorChain, http2Connection);
        }
        int i = realInterceptorChain.readTimeoutMillis;
        socket.setSoTimeout(i);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        realBufferedSource.timeout().timeout(i, timeUnit);
        realBufferedSink.timeout().timeout(realInterceptorChain.writeTimeoutMillis, timeUnit);
        return new Http1ExchangeCodec(okHttpClient, this, realBufferedSource, realBufferedSink);
    }

    public final synchronized void noNewExchanges$okhttp() {
        this.noNewExchanges = true;
    }

    @Override // okhttp3.internal.http2.Http2Connection.Listener
    public final synchronized void onSettings(Settings settings) {
        this.allocationLimit = (settings.set & 16) != 0 ? settings.values[4] : Integer.MAX_VALUE;
    }

    @Override // okhttp3.internal.http2.Http2Connection.Listener
    public final void onStream(Http2Stream http2Stream) {
        http2Stream.close(ErrorCode.REFUSED_STREAM, null);
    }

    public final void startHttp2(int i) throws SocketException {
        Socket socket = this.socket;
        RealBufferedSource realBufferedSource = this.source;
        RealBufferedSink realBufferedSink = this.sink;
        int i2 = 0;
        socket.setSoTimeout(0);
        TaskRunner taskRunner = TaskRunner.INSTANCE;
        Http2Connection.Builder builder = new Http2Connection.Builder(taskRunner);
        String str = this.route.address.url.host;
        builder.socket = socket;
        builder.connectionName = Util.okHttpName + ' ' + str;
        builder.source = realBufferedSource;
        builder.sink = realBufferedSink;
        builder.listener = this;
        builder.pingIntervalMillis = i;
        Http2Connection http2Connection = new Http2Connection(builder);
        this.http2Connection = http2Connection;
        Settings settings = Http2Connection.DEFAULT_SETTINGS;
        this.allocationLimit = (settings.set & 16) != 0 ? settings.values[4] : Integer.MAX_VALUE;
        Http2Writer http2Writer = http2Connection.writer;
        synchronized (http2Writer) {
            if (http2Writer.closed) {
                throw new IOException("closed");
            }
            if (http2Writer.client) {
                Logger logger = Http2Writer.logger;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(Util.format(UnsignedKt.stringPlus(Http2.CONNECTION_PREFACE.hex(), ">> CONNECTION "), new Object[0]));
                }
                http2Writer.sink.write(Http2.CONNECTION_PREFACE);
                http2Writer.sink.flush();
            }
        }
        Http2Writer http2Writer2 = http2Connection.writer;
        Settings settings2 = http2Connection.okHttpSettings;
        synchronized (http2Writer2) {
            if (http2Writer2.closed) {
                throw new IOException("closed");
            }
            http2Writer2.frameHeader(0, Integer.bitCount(settings2.set) * 6, 4, 0);
            int i3 = 0;
            while (i3 < 10) {
                int i4 = i3 + 1;
                boolean z = true;
                if (((1 << i3) & settings2.set) == 0) {
                    z = false;
                }
                if (z) {
                    http2Writer2.sink.writeShort(i3 != 4 ? i3 != 7 ? i3 : 4 : 3);
                    http2Writer2.sink.writeInt(settings2.values[i3]);
                }
                i3 = i4;
            }
            http2Writer2.sink.flush();
        }
        if (http2Connection.okHttpSettings.getInitialWindowSize() != 65535) {
            http2Connection.writer.windowUpdate(r0 - 65535, 0);
        }
        taskRunner.newQueue().schedule(new TaskQueue$execute$1(i2, http2Connection.readerRunnable, http2Connection.connectionName), 0L);
    }

    public final String toString() {
        CipherSuite cipherSuite;
        StringBuilder sb = new StringBuilder("Connection{");
        Route route = this.route;
        sb.append(route.address.url.host);
        sb.append(':');
        sb.append(route.address.url.port);
        sb.append(", proxy=");
        sb.append(route.proxy);
        sb.append(" hostAddress=");
        sb.append(route.socketAddress);
        sb.append(" cipherSuite=");
        Handshake handshake = this.handshake;
        Object obj = "none";
        if (handshake != null && (cipherSuite = handshake.cipherSuite) != null) {
            obj = cipherSuite;
        }
        sb.append(obj);
        sb.append(" protocol=");
        sb.append(this.protocol);
        sb.append('}');
        return sb.toString();
    }
}
