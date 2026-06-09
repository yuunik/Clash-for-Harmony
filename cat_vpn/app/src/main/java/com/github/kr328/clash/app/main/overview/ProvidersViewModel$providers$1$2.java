package com.github.kr328.clash.app.main.overview;

import java.util.Collection;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class ProvidersViewModel$providers$1$2 extends SuspendLambda implements Function1 {
    public Collection L$0;
    public int label;
    public final /* synthetic */ ProvidersViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProvidersViewModel$providers$1$2(ProvidersViewModel providersViewModel, Continuation continuation) {
        super(1, continuation);
        this.this$0 = providersViewModel;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return new ProvidersViewModel$providers$1$2(this.this$0, (Continuation) obj).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007d A[SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) throws java.lang.Throwable {
        /*
            r7 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r7.label
            com.github.kr328.clash.app.main.overview.ProvidersViewModel r2 = r7.this$0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L20
            if (r1 == r4) goto L1c
            if (r1 != r3) goto L14
            java.util.Collection r0 = r7.L$0
            kotlin.ResultKt.throwOnFailure(r8)
            goto L4b
        L14:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1c:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L32
        L20:
            kotlin.ResultKt.throwOnFailure(r8)
            com.github.kr328.clash.app.vm.ViewModelContext r8 = r2.context
            com.github.kr328.clash.app.api.API r8 = r8.api
            com.github.kr328.clash.app.api.ProxyProviders r8 = r8.proxyProviders
            r7.label = r4
            java.lang.Object r8 = r8.getAll(r7)
            if (r8 != r0) goto L32
            return r0
        L32:
            java.util.Map r8 = (java.util.Map) r8
            java.util.Collection r8 = r8.values()
            com.github.kr328.clash.app.vm.ViewModelContext r1 = r2.context
            com.github.kr328.clash.app.api.API r1 = r1.api
            com.github.kr328.clash.app.api.RuleProviders r1 = r1.ruleProviders
            r7.L$0 = r8
            r7.label = r3
            java.lang.Object r1 = r1.getAll(r7)
            if (r1 != r0) goto L49
            return r0
        L49:
            r0 = r8
            r8 = r1
        L4b:
            java.util.Map r8 = (java.util.Map) r8
            java.util.Collection r8 = r8.values()
            java.util.ArrayList r8 = kotlin.collections.CollectionsKt___CollectionsKt.plus(r8, r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r8 = r8.iterator()
        L5e:
            boolean r1 = r8.hasNext()
            r2 = 0
            if (r1 == 0) goto L7d
            java.lang.Object r1 = r8.next()
            r5 = r1
            com.github.kr328.clash.app.api.Providers$Provider r5 = (com.github.kr328.clash.app.api.Providers$Provider) r5
            com.github.kr328.clash.app.api.Vehicle$Type r5 = r5.vehicleType
            com.github.kr328.clash.app.api.Vehicle$Type r6 = com.github.kr328.clash.app.api.Vehicle$Type.HTTP
            if (r5 == r6) goto L76
            com.github.kr328.clash.app.api.Vehicle$Type r6 = com.github.kr328.clash.app.api.Vehicle$Type.File
            if (r5 != r6) goto L77
        L76:
            r2 = r4
        L77:
            if (r2 == 0) goto L5e
            r0.add(r1)
            goto L5e
        L7d:
            r8 = 3
            kotlin.jvm.functions.Function1[] r8 = new kotlin.jvm.functions.Function1[r8]
            com.github.kr328.clash.VpnService$createTun$1$1 r1 = com.github.kr328.clash.VpnService$createTun$1$1.INSTANCE$15
            r8[r2] = r1
            com.github.kr328.clash.VpnService$createTun$1$1 r1 = com.github.kr328.clash.VpnService$createTun$1$1.INSTANCE$16
            r8[r4] = r1
            com.github.kr328.clash.VpnService$createTun$1$1 r1 = com.github.kr328.clash.VpnService$createTun$1$1.INSTANCE$17
            r8[r3] = r1
            kotlin.comparisons.ComparisonsKt__ComparisonsKt$$ExternalSyntheticLambda0 r8 = kotlin.UnsignedKt.compareBy(r8)
            java.util.List r8 = kotlin.collections.CollectionsKt___CollectionsKt.sortedWith(r0, r8)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.app.main.overview.ProvidersViewModel$providers$1$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
