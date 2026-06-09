package com.github.kr328.clash.app.api;

import android.net.Uri;
import com.github.kr328.clash.VpnService$createTun$1$1;
import com.github.kr328.clash.app.api.client.RequestBuilder;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.Dispatchers;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class ProxyProviders {
    public final API api;

    /* JADX INFO: renamed from: com.github.kr328.clash.app.api.ProxyProviders$getAll$1, reason: invalid class name */
    public final class AnonymousClass1 extends ContinuationImpl {
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ProxyProviders.this.getAll(this);
        }
    }

    public ProxyProviders(API api) {
        this.api = api;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object getAll(kotlin.coroutines.Continuation r11) {
        /*
            r10 = this;
            boolean r0 = r11 instanceof com.github.kr328.clash.app.api.ProxyProviders.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r11
            com.github.kr328.clash.app.api.ProxyProviders$getAll$1 r0 = (com.github.kr328.clash.app.api.ProxyProviders.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.github.kr328.clash.app.api.ProxyProviders$getAll$1 r0 = new com.github.kr328.clash.app.api.ProxyProviders$getAll$1
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            kotlin.ResultKt.throwOnFailure(r11)
            goto L4e
        L27:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L2f:
            kotlin.ResultKt.throwOnFailure(r11)
            com.github.kr328.clash.app.api.API r11 = r10.api
            com.github.kr328.clash.app.api.client.Http r5 = r11.http
            java.lang.String r6 = "/providers/proxies"
            com.github.kr328.clash.app.api.client.RequestBuilder$Method r7 = com.github.kr328.clash.app.api.client.RequestBuilder.Method.GET
            com.github.kr328.clash.VpnService$createTun$1$1 r8 = com.github.kr328.clash.VpnService$createTun$1$1.INSTANCE$9
            kotlinx.coroutines.scheduling.DefaultIoScheduler r11 = kotlinx.coroutines.Dispatchers.IO
            com.github.kr328.clash.app.api.ProxyProviders$getAll$$inlined$request$default$1 r2 = new com.github.kr328.clash.app.api.ProxyProviders$getAll$$inlined$request$default$1
            r9 = 0
            r4 = r2
            r4.<init>(r5, r6, r7, r8, r9)
            r0.label = r3
            java.lang.Object r11 = rikka.sui.Sui.withContext(r11, r2, r0)
            if (r11 != r1) goto L4e
            return r1
        L4e:
            com.github.kr328.clash.app.api.Providers$Provider$All r11 = (com.github.kr328.clash.app.api.Providers$Provider.All) r11
            java.util.Map r11 = r11.providers
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.app.api.ProxyProviders.getAll(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object test(String str, String str2, Continuation continuation) throws Throwable {
        Object objWithContext = Sui.withContext(Dispatchers.IO, new ProxyProviders$test$$inlined$request$default$2(this.api.http, "/providers/proxies/" + Uri.encode(str) + "/" + Uri.encode(str2) + "/healthcheck", RequestBuilder.Method.GET, VpnService$createTun$1$1.INSTANCE$9, null), continuation);
        return objWithContext == CoroutineSingletons.COROUTINE_SUSPENDED ? objWithContext : Unit.INSTANCE;
    }

    public final Object test(String str, Continuation continuation) throws Throwable {
        Object objWithContext = Sui.withContext(Dispatchers.IO, new ProxyProviders$test$$inlined$request$default$1(this.api.http, "/providers/proxies/" + Uri.encode(str) + "/healthcheck", RequestBuilder.Method.GET, VpnService$createTun$1$1.INSTANCE$9, null), continuation);
        return objWithContext == CoroutineSingletons.COROUTINE_SUSPENDED ? objWithContext : Unit.INSTANCE;
    }
}
