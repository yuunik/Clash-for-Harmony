package com.github.kr328.clash.app.api.client;

import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import com.github.kr328.clash.RemoteClash$newClient$1;
import com.github.kr328.clash.misc.Logger;
import com.github.kr328.clash.misc.Logger$log$builder$1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLSocketFactory;
import kotlin.UInt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody$Companion$toRequestBody$2;
import okhttp3.Response;
import okhttp3.internal.Util;
import okhttp3.internal.http.RealInterceptorChain;

/* JADX INFO: loaded from: classes.dex */
public final class Client {
    public final OkHttpClient okHttp;

    public Client(RemoteClash$newClient$1 remoteClash$newClient$1, final String str) {
        Interceptor interceptor = new Interceptor() { // from class: com.github.kr328.clash.app.api.client.Client$interceptor$1
            @Override // okhttp3.Interceptor
            public final Response intercept(RealInterceptorChain realInterceptorChain) {
                Request request = realInterceptorChain.request;
                request.getClass();
                new LinkedHashMap();
                HttpUrl httpUrl = (HttpUrl) request.url;
                String str2 = (String) request.method;
                RequestBody$Companion$toRequestBody$2 requestBody$Companion$toRequestBody$2 = (RequestBody$Companion$toRequestBody$2) request.body;
                LinkedHashMap linkedHashMap = ((Map) request.tags).isEmpty() ? new LinkedHashMap() : new LinkedHashMap((Map) request.tags);
                Headers.Builder builderNewBuilder = ((Headers) request.headers).newBuilder();
                String str3 = "Bearer " + str;
                UInt.Companion.checkName("Authorization");
                UInt.Companion.checkValue(str3, "Authorization");
                ArrayList arrayList = builderNewBuilder.namesAndValues;
                arrayList.add("Authorization");
                arrayList.add(StringsKt__StringsKt.trim(str3).toString());
                if (httpUrl == null) {
                    throw new IllegalStateException("url == null".toString());
                }
                Headers headersBuild = builderNewBuilder.build();
                byte[] bArr = Util.EMPTY_BYTE_ARRAY;
                return realInterceptorChain.proceed(new Request(httpUrl, str2, headersBuild, requestBody$Companion$toRequestBody$2, linkedHashMap.isEmpty() ? EmptyMap.INSTANCE : Collections.unmodifiableMap(new LinkedHashMap(linkedHashMap))));
            }
        };
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        if (!(!(remoteClash$newClient$1 instanceof SSLSocketFactory))) {
            throw new IllegalArgumentException("socketFactory instanceof SSLSocketFactory".toString());
        }
        if (!UnsignedKt.areEqual(remoteClash$newClient$1, builder.socketFactory)) {
            builder.routeDatabase = null;
        }
        builder.socketFactory = remoteClash$newClient$1;
        builder.interceptors.add(interceptor);
        builder.followRedirects = true;
        TimeUnit timeUnit = TimeUnit.HOURS;
        builder.readTimeout = Util.checkDuration(timeUnit);
        builder.writeTimeout = Util.checkDuration(timeUnit);
        builder.retryOnConnectionFailure = false;
        this.okHttp = new OkHttpClient(builder);
        Logger.debug$default("Client", "Initialized", null, new AnonymousClass1(str, 0), 4);
    }

    /* JADX INFO: renamed from: com.github.kr328.clash.app.api.client.Client$1, reason: invalid class name */
    public final class AnonymousClass1 extends Lambda implements Function1 {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ String $token;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass1(String str, int i) {
            super(1);
            this.$r8$classId = i;
            this.$token = str;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Unit unit = Unit.INSTANCE;
            String str = this.$token;
            int i = this.$r8$classId;
            switch (i) {
                case 0:
                    invoke((Logger$log$builder$1) obj);
                    break;
                case 1:
                    SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj;
                    switch (i) {
                        case 1:
                            KProperty[] kPropertyArr = SemanticsPropertiesKt.$$delegatedProperties;
                            ((SemanticsConfiguration) semanticsPropertyReceiver).set(SemanticsProperties.ContentDescription, Collections.singletonList(str));
                            SemanticsPropertiesKt.m416setRolekuIjeqM(semanticsPropertyReceiver, 5);
                            break;
                        default:
                            KProperty[] kPropertyArr2 = SemanticsPropertiesKt.$$delegatedProperties;
                            ((SemanticsConfiguration) semanticsPropertyReceiver).set(SemanticsProperties.ContentDescription, Collections.singletonList(str));
                            break;
                    }
                    break;
                case 2:
                    SemanticsPropertyReceiver semanticsPropertyReceiver2 = (SemanticsPropertyReceiver) obj;
                    switch (i) {
                        case 1:
                            KProperty[] kPropertyArr3 = SemanticsPropertiesKt.$$delegatedProperties;
                            ((SemanticsConfiguration) semanticsPropertyReceiver2).set(SemanticsProperties.ContentDescription, Collections.singletonList(str));
                            SemanticsPropertiesKt.m416setRolekuIjeqM(semanticsPropertyReceiver2, 5);
                            break;
                        default:
                            KProperty[] kPropertyArr4 = SemanticsPropertiesKt.$$delegatedProperties;
                            ((SemanticsConfiguration) semanticsPropertyReceiver2).set(SemanticsProperties.ContentDescription, Collections.singletonList(str));
                            break;
                    }
                    break;
                case 3:
                    invoke((Logger$log$builder$1) obj);
                    break;
                case 4:
                    invoke((Logger$log$builder$1) obj);
                    break;
                case 5:
                    invoke((Logger$log$builder$1) obj);
                    break;
                case 6:
                    invoke((Logger$log$builder$1) obj);
                    break;
                case 7:
                    invoke((Logger$log$builder$1) obj);
                    break;
                case 8:
                    invoke((Logger$log$builder$1) obj);
                    break;
                case 9:
                    invoke((Logger$log$builder$1) obj);
                    break;
                default:
                    break;
            }
            return unit;
        }

        public final void invoke(Logger$log$builder$1 logger$log$builder$1) {
            int i = this.$r8$classId;
            String str = this.$token;
            switch (i) {
                case 0:
                    logger$log$builder$1.value(str.substring(str.length() / 2) + StringsKt__StringsKt.repeat("*", str.length() / 2), "token");
                    break;
                case 1:
                case 2:
                default:
                    logger$log$builder$1.value(str, "text");
                    break;
                case 3:
                    logger$log$builder$1.value(str, "token");
                    break;
                case 4:
                    logger$log$builder$1.value(str, "value");
                    break;
                case 5:
                    logger$log$builder$1.value(str, "packageName");
                    break;
                case 6:
                    logger$log$builder$1.value(str, "packageName");
                    break;
                case 7:
                    logger$log$builder$1.value(str, "path");
                    break;
                case 8:
                    logger$log$builder$1.value(str, "path");
                    break;
            }
        }
    }
}
