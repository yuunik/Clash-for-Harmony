package okhttp3.internal.cache;

import java.util.ArrayList;
import java.util.Arrays;
import kotlin.UInt;
import kotlin.text.StringsKt__StringsKt;
import okhttp3.CacheControl;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.TlsVersion;
import okhttp3.internal.Util;
import okhttp3.internal.connection.RealCall;
import okhttp3.internal.http.RealInterceptorChain;

/* JADX INFO: loaded from: classes.dex */
public final class CacheInterceptor implements Interceptor {
    public static final /* synthetic */ int $r8$clinit = 0;

    static {
        new TlsVersion.Companion(1, 0);
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(RealInterceptorChain realInterceptorChain) {
        Headers headers;
        System.currentTimeMillis();
        Request request = realInterceptorChain.request;
        CacheStrategy cacheStrategy = new CacheStrategy(request, null);
        if (request != null) {
            CacheControl cacheControl = (CacheControl) request.lazyCacheControl;
            if (cacheControl == null) {
                int i = CacheControl.$r8$clinit;
                cacheControl = UInt.Companion.parse((Headers) request.headers);
                request.lazyCacheControl = cacheControl;
            }
            if (cacheControl.onlyIfCached) {
                cacheStrategy = new CacheStrategy(null, null);
            }
        }
        boolean z = realInterceptorChain.call instanceof RealCall;
        Request request2 = cacheStrategy.networkRequest;
        Response response = cacheStrategy.cacheResponse;
        if (request2 == null && response == null) {
            Response.Builder builder = new Response.Builder();
            builder.request = request;
            builder.protocol = Protocol.HTTP_1_1;
            builder.code = 504;
            builder.message = "Unsatisfiable Request (only-if-cached)";
            builder.body = Util.EMPTY_RESPONSE;
            builder.sentRequestAtMillis = -1L;
            builder.receivedResponseAtMillis = System.currentTimeMillis();
            return builder.build();
        }
        if (request2 == null) {
            Response.Builder builder2 = new Response.Builder(response);
            Response responseAccess$stripBody = TlsVersion.Companion.access$stripBody(response);
            Response.Builder.checkSupportResponse("cacheResponse", responseAccess$stripBody);
            builder2.cacheResponse = responseAccess$stripBody;
            return builder2.build();
        }
        Response responseProceed = realInterceptorChain.proceed(request2);
        if (response != null) {
            if (responseProceed.code == 304) {
                Response.Builder builder3 = new Response.Builder(response);
                ArrayList arrayList = new ArrayList(20);
                Headers headers2 = response.headers;
                int length = headers2.namesAndValues.length / 2;
                int i2 = 0;
                while (true) {
                    headers = responseProceed.headers;
                    if (i2 >= length) {
                        break;
                    }
                    int i3 = i2 + 1;
                    String strName = headers2.name(i2);
                    String strValue = headers2.value(i2);
                    if (!StringsKt__StringsKt.equals("Warning", strName) || !strValue.startsWith("1")) {
                        if ((StringsKt__StringsKt.equals("Content-Length", strName) || StringsKt__StringsKt.equals("Content-Encoding", strName) || StringsKt__StringsKt.equals("Content-Type", strName)) || !TlsVersion.Companion.isEndToEnd(strName) || headers.get(strName) == null) {
                            arrayList.add(strName);
                            arrayList.add(StringsKt__StringsKt.trim(strValue).toString());
                        }
                    }
                    i2 = i3;
                }
                int length2 = headers.namesAndValues.length / 2;
                int i4 = 0;
                while (i4 < length2) {
                    int i5 = i4 + 1;
                    String strName2 = headers.name(i4);
                    if (!(StringsKt__StringsKt.equals("Content-Length", strName2) || StringsKt__StringsKt.equals("Content-Encoding", strName2) || StringsKt__StringsKt.equals("Content-Type", strName2)) && TlsVersion.Companion.isEndToEnd(strName2)) {
                        String strValue2 = headers.value(i4);
                        arrayList.add(strName2);
                        arrayList.add(StringsKt__StringsKt.trim(strValue2).toString());
                    }
                    i4 = i5;
                }
                Object[] array = arrayList.toArray(new String[0]);
                if (array == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                }
                Headers.Builder builder4 = new Headers.Builder();
                builder4.namesAndValues.addAll(Arrays.asList((String[]) array));
                builder3.headers = builder4;
                builder3.sentRequestAtMillis = responseProceed.sentRequestAtMillis;
                builder3.receivedResponseAtMillis = responseProceed.receivedResponseAtMillis;
                Response responseAccess$stripBody2 = TlsVersion.Companion.access$stripBody(response);
                Response.Builder.checkSupportResponse("cacheResponse", responseAccess$stripBody2);
                builder3.cacheResponse = responseAccess$stripBody2;
                Response responseAccess$stripBody3 = TlsVersion.Companion.access$stripBody(responseProceed);
                Response.Builder.checkSupportResponse("networkResponse", responseAccess$stripBody3);
                builder3.networkResponse = responseAccess$stripBody3;
                builder3.build();
                responseProceed.body.close();
                throw null;
            }
            ResponseBody responseBody = response.body;
            if (responseBody != null) {
                Util.closeQuietly(responseBody);
            }
        }
        Response.Builder builder5 = new Response.Builder(responseProceed);
        Response responseAccess$stripBody4 = TlsVersion.Companion.access$stripBody(response);
        Response.Builder.checkSupportResponse("cacheResponse", responseAccess$stripBody4);
        builder5.cacheResponse = responseAccess$stripBody4;
        Response responseAccess$stripBody5 = TlsVersion.Companion.access$stripBody(responseProceed);
        Response.Builder.checkSupportResponse("networkResponse", responseAccess$stripBody5);
        builder5.networkResponse = responseAccess$stripBody5;
        return builder5.build();
    }
}
