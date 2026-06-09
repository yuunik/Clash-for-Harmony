package com.github.kr328.clash.app.api;

import com.github.kr328.clash.app.api.client.Http;
import com.github.kr328.clash.app.api.client.JsonKt;
import com.github.kr328.clash.app.api.client.RequestBuilder;
import com.github.kr328.clash.app.api.client.Types;
import java.io.Closeable;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.ResultKt;
import kotlin.UInt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeReference;
import kotlin.reflect.KTypeProjection;
import kotlin.text.Charsets;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.serialization.internal.HashMapSerializer;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.JsonImpl;
import okhttp3.MediaType;
import okhttp3.RequestBody$Companion$toRequestBody$2;
import okhttp3.ResponseBody;
import okhttp3.internal.Util;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class Network$patchHosts$$inlined$request$default$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Object $body;
    public final /* synthetic */ Function1 $builder;
    public final /* synthetic */ RequestBuilder.Method $method;
    public final /* synthetic */ String $path;
    public int label;
    public final /* synthetic */ Http this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Network$patchHosts$$inlined$request$default$1(Object obj, Http http, String str, RequestBuilder.Method method, Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.$body = obj;
        this.this$0 = http;
        this.$path = str;
        this.$method = method;
        this.$builder = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new Network$patchHosts$$inlined$request$default$1(this.$body, this.this$0, this.$path, this.$method, this.$builder, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((Network$patchHosts$$inlined$request$default$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        RequestBody$Companion$toRequestBody$2 requestBody$Companion$toRequestBody$2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            int i2 = KTypeProjection.$r8$clinit;
            KTypeProjection kTypeProjection = new KTypeProjection(1, Reflection.typeOf(String.class));
            KTypeProjection kTypeProjection2 = new KTypeProjection(1, Reflection.typeOf(String.class));
            ClassReference orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Map.class);
            List listAsList = Arrays.asList(kTypeProjection, kTypeProjection2);
            Reflection.factory.getClass();
            boolean zAreEqual = UnsignedKt.areEqual(new TypeReference(orCreateKotlinClass, listAsList), Reflection.typeOf(byte[].class));
            Object obj2 = this.$body;
            if (zAreEqual) {
                byte[] bArr = (byte[]) obj2;
                int length = bArr.length;
                Util.checkOffsetAndCount(bArr.length, 0, length);
                requestBody$Companion$toRequestBody$2 = new RequestBody$Companion$toRequestBody$2(length, 0, null, bArr);
            } else {
                JsonImpl jsonImpl = JsonKt.AppJson;
                jsonImpl.getClass();
                StringSerializer stringSerializer = StringSerializer.INSTANCE;
                String strEncodeToString = jsonImpl.encodeToString(new HashMapSerializer(stringSerializer, stringSerializer, 1), obj2);
                MediaType mediaType = Types.Json;
                Charset charset = Charsets.UTF_8;
                if (mediaType != null) {
                    Pattern pattern = MediaType.TYPE_SUBTYPE;
                    Charset charset2 = mediaType.charset(null);
                    if (charset2 == null) {
                        mediaType = UInt.Companion.parse(mediaType + "; charset=utf-8");
                    } else {
                        charset = charset2;
                    }
                }
                byte[] bytes = strEncodeToString.getBytes(charset);
                int length2 = bytes.length;
                Util.checkOffsetAndCount(bytes.length, 0, length2);
                requestBody$Companion$toRequestBody$2 = new RequestBody$Companion$toRequestBody$2(length2, 0, mediaType, bytes);
            }
            Http http = this.this$0;
            String str = this.$path;
            RequestBuilder.Method method = this.$method;
            Function1 function1 = this.$builder;
            this.label = 1;
            obj = http.request(str, requestBody$Companion$toRequestBody$2, method, function1, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Closeable closeable = (Closeable) obj;
        try {
            Unit unit = (Unit) _UtilKt.decode((ResponseBody) closeable, Reflection.typeOf(Unit.class));
            UnsignedKt.closeFinally(closeable, null);
            return unit;
        } finally {
        }
    }
}
