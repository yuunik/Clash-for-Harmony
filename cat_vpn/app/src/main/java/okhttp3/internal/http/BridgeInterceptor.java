package okhttp3.internal.http;

import kotlin.text.StringsKt__StringsKt;
import okhttp3.CookieJar;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody$Companion$toRequestBody$2;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.Util;
import okio.GzipSource;
import okio.RealBufferedSource;

/* JADX INFO: loaded from: classes.dex */
public final class BridgeInterceptor implements Interceptor {
    public final CookieJar cookieJar;

    public BridgeInterceptor(CookieJar cookieJar) {
        this.cookieJar = cookieJar;
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(RealInterceptorChain realInterceptorChain) {
        ResponseBody responseBody;
        Request request = realInterceptorChain.request;
        request.getClass();
        Request.Builder builder = new Request.Builder(request);
        RequestBody$Companion$toRequestBody$2 requestBody$Companion$toRequestBody$2 = (RequestBody$Companion$toRequestBody$2) request.body;
        if (requestBody$Companion$toRequestBody$2 != null) {
            MediaType mediaType = requestBody$Companion$toRequestBody$2.$contentType;
            if (mediaType != null) {
                builder.header("Content-Type", mediaType.mediaType);
            }
            long j = requestBody$Companion$toRequestBody$2.$byteCount;
            if (j != -1) {
                builder.header("Content-Length", String.valueOf(j));
                builder.removeHeader("Transfer-Encoding");
            } else {
                builder.header("Transfer-Encoding", "chunked");
                builder.removeHeader("Content-Length");
            }
        }
        String strHeader = request.header("Host");
        boolean z = false;
        Object obj = request.url;
        if (strHeader == null) {
            builder.header("Host", Util.toHostHeader((HttpUrl) obj, false));
        }
        if (request.header("Connection") == null) {
            builder.header("Connection", "Keep-Alive");
        }
        if (request.header("Accept-Encoding") == null && request.header("Range") == null) {
            builder.header("Accept-Encoding", "gzip");
            z = true;
        }
        CookieJar cookieJar = this.cookieJar;
        cookieJar.getClass();
        if (request.header("User-Agent") == null) {
            builder.header("User-Agent", "okhttp/4.11.0");
        }
        Response responseProceed = realInterceptorChain.proceed(builder.build());
        Headers headers = responseProceed.headers;
        HttpHeaders.receiveHeaders(cookieJar, (HttpUrl) obj, headers);
        Response.Builder builder2 = new Response.Builder(responseProceed);
        builder2.request = request;
        if (z) {
            String str = headers.get("Content-Encoding");
            if (str == null) {
                str = null;
            }
            if (StringsKt__StringsKt.equals("gzip", str) && HttpHeaders.promisesBody(responseProceed) && (responseBody = responseProceed.body) != null) {
                GzipSource gzipSource = new GzipSource(((RealResponseBody) responseBody).source);
                Headers.Builder builderNewBuilder = headers.newBuilder();
                builderNewBuilder.removeAll("Content-Encoding");
                builderNewBuilder.removeAll("Content-Length");
                builder2.headers = builderNewBuilder.build().newBuilder();
                String str2 = headers.get("Content-Type");
                builder2.body = new RealResponseBody(str2 != null ? str2 : null, -1L, new RealBufferedSource(gzipSource));
            }
        }
        return builder2.build();
    }
}
