package com.github.kr328.clash.app.api;

import com.github.kr328.clash.app.api.client.Http;
import com.github.kr328.clash.app.api.client.RequestBuilder;
import java.io.Closeable;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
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
import kotlinx.coroutines.CoroutineScope;
import okhttp3.ResponseBody;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class Network$getHosts$$inlined$request$default$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Function1 $builder;
    public final /* synthetic */ RequestBuilder.Method $method;
    public final /* synthetic */ String $path;
    public int label;
    public final /* synthetic */ Http this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Network$getHosts$$inlined$request$default$1(Http http, String str, RequestBuilder.Method method, Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.this$0 = http;
        this.$path = str;
        this.$method = method;
        this.$builder = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new Network$getHosts$$inlined$request$default$1(this.this$0, this.$path, this.$method, this.$builder, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((Network$getHosts$$inlined$request$default$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Http http = this.this$0;
            String str = this.$path;
            RequestBuilder.Method method = this.$method;
            Function1 function1 = this.$builder;
            this.label = 1;
            obj = http.request(str, null, method, function1, this);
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
            int i2 = KTypeProjection.$r8$clinit;
            KTypeProjection kTypeProjection = new KTypeProjection(1, Reflection.typeOf(String.class));
            KTypeProjection kTypeProjection2 = new KTypeProjection(1, Reflection.typeOf(String.class));
            ClassReference orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Map.class);
            List listAsList = Arrays.asList(kTypeProjection, kTypeProjection2);
            Reflection.factory.getClass();
            Map map = (Map) _UtilKt.decode((ResponseBody) closeable, new TypeReference(orCreateKotlinClass, listAsList));
            UnsignedKt.closeFinally(closeable, null);
            return map;
        } finally {
        }
    }
}
