package okhttp3.internal.http;

import androidx.compose.ui.input.pointer.util.Vector;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocketFactory;
import kotlin.ResultKt;
import kotlin.UnsignedKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.EmptyList;
import okhttp3.Address;
import okhttp3.Authenticator;
import okhttp3.CertificatePinner;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody$Companion$toRequestBody$2;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.Route;
import okhttp3.internal.Util;
import okhttp3.internal.connection.Exchange;
import okhttp3.internal.connection.ExchangeFinder;
import okhttp3.internal.connection.RealCall;
import okhttp3.internal.connection.RealConnection;
import okhttp3.internal.connection.RealConnectionPool;
import okhttp3.internal.connection.RouteException;
import okhttp3.internal.connection.RouteSelector;
import okhttp3.internal.http2.ConnectionShutdownException;

/* JADX INFO: loaded from: classes.dex */
public final class RetryAndFollowUpInterceptor implements Interceptor {
    public final OkHttpClient client;

    public RetryAndFollowUpInterceptor(OkHttpClient okHttpClient) {
        this.client = okHttpClient;
    }

    public static int retryAfter(Response response, int i) {
        String str = response.headers.get("Retry-After");
        if (str == null) {
            str = null;
        }
        if (str == null) {
            return i;
        }
        if (Pattern.compile("\\d+").matcher(str).matches()) {
            return Integer.valueOf(str).intValue();
        }
        return Integer.MAX_VALUE;
    }

    public final Request followUpRequest(Response response, Exchange exchange) throws ProtocolException {
        HttpUrl.Builder builder;
        Authenticator authenticator;
        RealConnection realConnection;
        RequestBody$Companion$toRequestBody$2 requestBody$Companion$toRequestBody$2 = null;
        Route route = (exchange == null || (realConnection = exchange.connection) == null) ? null : realConnection.route;
        int i = response.code;
        String str = (String) response.request.method;
        if (i != 307 && i != 308) {
            if (i == 401) {
                authenticator = this.client.authenticator;
            } else {
                if (i == 421) {
                    if (exchange == null || !(!UnsignedKt.areEqual(exchange.finder.address.url.host, exchange.connection.route.address.url.host))) {
                        return null;
                    }
                    RealConnection realConnection2 = exchange.connection;
                    synchronized (realConnection2) {
                        realConnection2.noCoalescedConnections = true;
                    }
                    return response.request;
                }
                if (i == 503) {
                    Response response2 = response.priorResponse;
                    if ((response2 == null || response2.code != 503) && retryAfter(response, Integer.MAX_VALUE) == 0) {
                        return response.request;
                    }
                    return null;
                }
                if (i != 407) {
                    if (i == 408) {
                        if (!this.client.retryOnConnectionFailure) {
                            return null;
                        }
                        Response response3 = response.priorResponse;
                        if ((response3 == null || response3.code != 408) && retryAfter(response, 0) <= 0) {
                            return response.request;
                        }
                        return null;
                    }
                    switch (i) {
                        case 300:
                        case 301:
                        case 302:
                        case 303:
                            break;
                        default:
                            return null;
                    }
                } else {
                    if (route.proxy.type() != Proxy.Type.HTTP) {
                        throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                    }
                    authenticator = this.client.proxyAuthenticator;
                }
            }
            authenticator.getClass();
            return null;
        }
        OkHttpClient okHttpClient = this.client;
        if (!okHttpClient.followRedirects) {
            return null;
        }
        String str2 = response.headers.get("Location");
        if (str2 == null) {
            str2 = null;
        }
        if (str2 == null) {
            return null;
        }
        Request request = response.request;
        HttpUrl httpUrl = (HttpUrl) request.url;
        httpUrl.getClass();
        try {
            builder = new HttpUrl.Builder();
            builder.parse$okhttp(httpUrl, str2);
        } catch (IllegalArgumentException unused) {
            builder = null;
        }
        HttpUrl httpUrlBuild = builder == null ? null : builder.build();
        if (httpUrlBuild == null) {
            return null;
        }
        if (!UnsignedKt.areEqual(httpUrlBuild.scheme, ((HttpUrl) request.url).scheme) && !okHttpClient.followSslRedirects) {
            return null;
        }
        Request.Builder builder2 = new Request.Builder(request);
        if (ResultKt.permitsRequestBody(str)) {
            boolean zAreEqual = UnsignedKt.areEqual(str, "PROPFIND");
            int i2 = response.code;
            boolean z = zAreEqual || i2 == 308 || i2 == 307;
            if ((true ^ UnsignedKt.areEqual(str, "PROPFIND")) && i2 != 308 && i2 != 307) {
                str = "GET";
            } else if (z) {
                requestBody$Companion$toRequestBody$2 = (RequestBody$Companion$toRequestBody$2) request.body;
            }
            builder2.method(str, requestBody$Companion$toRequestBody$2);
            if (!z) {
                builder2.removeHeader("Transfer-Encoding");
                builder2.removeHeader("Content-Length");
                builder2.removeHeader("Content-Type");
            }
        }
        if (!Util.canReuseConnectionFor((HttpUrl) request.url, httpUrlBuild)) {
            builder2.removeHeader("Authorization");
        }
        builder2.url = httpUrlBuild;
        return builder2.build();
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(RealInterceptorChain realInterceptorChain) throws Throwable {
        List list;
        int i;
        Exchange exchange;
        SSLSocketFactory sSLSocketFactory;
        HostnameVerifier hostnameVerifier;
        CertificatePinner certificatePinner;
        Request request = realInterceptorChain.request;
        RealCall realCall = realInterceptorChain.call;
        boolean z = true;
        List listPlus = EmptyList.INSTANCE;
        int i2 = 0;
        Response response = null;
        Request requestFollowUpRequest = request;
        boolean z2 = true;
        while (true) {
            if (!(realCall.interceptorScopedExchange == null ? z : false)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            synchronized (realCall) {
                if (!(realCall.responseBodyOpen ^ z)) {
                    throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()".toString());
                }
                if (!(realCall.requestBodyOpen ^ z)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
            }
            if (z2) {
                RealConnectionPool realConnectionPool = realCall.connectionPool;
                HttpUrl httpUrl = (HttpUrl) requestFollowUpRequest.url;
                boolean z3 = httpUrl.isHttps;
                OkHttpClient okHttpClient = realCall.client;
                if (z3) {
                    SSLSocketFactory sSLSocketFactory2 = okHttpClient.sslSocketFactoryOrNull;
                    if (sSLSocketFactory2 == null) {
                        throw new IllegalStateException("CLEARTEXT-only client");
                    }
                    HostnameVerifier hostnameVerifier2 = okHttpClient.hostnameVerifier;
                    certificatePinner = okHttpClient.certificatePinner;
                    sSLSocketFactory = sSLSocketFactory2;
                    hostnameVerifier = hostnameVerifier2;
                } else {
                    sSLSocketFactory = null;
                    hostnameVerifier = null;
                    certificatePinner = null;
                }
                list = listPlus;
                i = i2;
                realCall.exchangeFinder = new ExchangeFinder(realConnectionPool, new Address(httpUrl.host, httpUrl.port, okHttpClient.dns, okHttpClient.socketFactory, sSLSocketFactory, hostnameVerifier, certificatePinner, okHttpClient.proxyAuthenticator, okHttpClient.proxy, okHttpClient.protocols, okHttpClient.connectionSpecs, okHttpClient.proxySelector), realCall, realCall.eventListener);
            } else {
                list = listPlus;
                i = i2;
            }
            try {
                if (realCall.canceled) {
                    throw new IOException("Canceled");
                }
                try {
                    Response responseProceed = realInterceptorChain.proceed(requestFollowUpRequest);
                    if (response != null) {
                        Response.Builder builder = new Response.Builder(responseProceed);
                        Response.Builder builder2 = new Response.Builder(response);
                        builder2.body = null;
                        Response responseBuild = builder2.build();
                        if (!(responseBuild.body == null)) {
                            throw new IllegalArgumentException("priorResponse.body != null".toString());
                        }
                        builder.priorResponse = responseBuild;
                        responseProceed = builder.build();
                    }
                    response = responseProceed;
                    exchange = realCall.interceptorScopedExchange;
                } catch (IOException e) {
                    if (!recover(e, realCall, requestFollowUpRequest, !(e instanceof ConnectionShutdownException))) {
                        Util.withSuppressed(e, list);
                        throw e;
                    }
                    listPlus = CollectionsKt___CollectionsKt.plus(list, e);
                    realCall.exitNetworkInterceptorExchange$okhttp(true);
                    z = true;
                    i2 = i;
                    z2 = false;
                } catch (RouteException e2) {
                    List list2 = list;
                    if (!recover(e2.lastConnectException, realCall, requestFollowUpRequest, false)) {
                        IOException iOException = e2.firstConnectException;
                        Util.withSuppressed(iOException, list2);
                        throw iOException;
                    }
                    ArrayList arrayListPlus = CollectionsKt___CollectionsKt.plus(list2, e2.firstConnectException);
                    realCall.exitNetworkInterceptorExchange$okhttp(true);
                    z = true;
                    i2 = i;
                    listPlus = arrayListPlus;
                    z2 = false;
                }
                try {
                    requestFollowUpRequest = followUpRequest(response, exchange);
                    if (requestFollowUpRequest == null) {
                        if (exchange != null && exchange.isDuplex) {
                            if (!(!realCall.timeoutEarlyExit)) {
                                throw new IllegalStateException("Check failed.".toString());
                            }
                            realCall.timeoutEarlyExit = true;
                            realCall.timeout.exit();
                        }
                        realCall.exitNetworkInterceptorExchange$okhttp(false);
                        return response;
                    }
                    ResponseBody responseBody = response.body;
                    if (responseBody != null) {
                        Util.closeQuietly(responseBody);
                    }
                    i2 = i + 1;
                    if (i2 > 20) {
                        throw new ProtocolException(UnsignedKt.stringPlus(Integer.valueOf(i2), "Too many follow-up requests: "));
                    }
                    realCall.exitNetworkInterceptorExchange$okhttp(true);
                    listPlus = list;
                    z2 = true;
                    z = true;
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
            realCall.exitNetworkInterceptorExchange$okhttp(true);
            throw th;
        }
    }

    public final boolean recover(IOException iOException, RealCall realCall, Request request, boolean z) {
        boolean zHasNext;
        RouteSelector routeSelector;
        RealConnection realConnection;
        if (!this.client.retryOnConnectionFailure) {
            return false;
        }
        if (z && (iOException instanceof FileNotFoundException)) {
            return false;
        }
        if (!(!(iOException instanceof ProtocolException) && (!(iOException instanceof InterruptedIOException) ? ((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException) : !((iOException instanceof SocketTimeoutException) && !z)))) {
            return false;
        }
        ExchangeFinder exchangeFinder = realCall.exchangeFinder;
        int i = exchangeFinder.refusedStreamCount;
        if (i == 0 && exchangeFinder.connectionShutdownCount == 0 && exchangeFinder.otherFailureCount == 0) {
            zHasNext = false;
        } else if (exchangeFinder.nextRouteToTry != null) {
            zHasNext = true;
        } else {
            Route route = null;
            if (i <= 1 && exchangeFinder.connectionShutdownCount <= 1 && exchangeFinder.otherFailureCount <= 0 && (realConnection = exchangeFinder.call.connection) != null) {
                synchronized (realConnection) {
                    if (realConnection.routeFailureCount == 0 && Util.canReuseConnectionFor(realConnection.route.address.url, exchangeFinder.address.url)) {
                        route = realConnection.route;
                    }
                }
            }
            if (route != null) {
                exchangeFinder.nextRouteToTry = route;
            } else {
                Vector vector = exchangeFinder.routeSelection;
                if (!(vector != null && vector.hasNext()) && (routeSelector = exchangeFinder.routeSelector) != null) {
                    zHasNext = routeSelector.hasNext();
                }
            }
            zHasNext = true;
        }
        return zHasNext;
    }
}
