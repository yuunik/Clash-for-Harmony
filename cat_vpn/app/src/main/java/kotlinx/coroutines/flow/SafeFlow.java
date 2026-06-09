package kotlinx.coroutines.flow;

import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final class SafeFlow implements Flow {
    public final /* synthetic */ int $r8$classId;
    public final Object block;

    public /* synthetic */ SafeFlow(int i, Object obj) {
        this.$r8$classId = i;
        this.block = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0047  */
    @Override // kotlinx.coroutines.flow.Flow
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object collect(kotlinx.coroutines.flow.FlowCollector r10, kotlin.coroutines.Continuation r11) throws java.lang.Throwable {
        /*
            r9 = this;
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r9.$r8$classId
            r3 = 1
            java.lang.Object r4 = r9.block
            switch(r2) {
                case 0: goto L34;
                case 1: goto L1e;
                case 2: goto Le;
                default: goto Lc;
            }
        Lc:
            goto L8d
        Le:
            kotlinx.coroutines.flow.Flow r4 = (kotlinx.coroutines.flow.Flow) r4
            com.github.kr328.clash.ShizukuService$coreJob$1$1 r2 = new com.github.kr328.clash.ShizukuService$coreJob$1$1
            r3 = 2
            r2.<init>(r3, r10)
            java.lang.Object r10 = r4.collect(r2, r11)
            if (r10 != r1) goto L1d
            r0 = r10
        L1d:
            return r0
        L1e:
            kotlinx.coroutines.flow.Flow[] r4 = (kotlinx.coroutines.flow.Flow[]) r4
            com.github.kr328.clash.app.AppKt$App$1$1 r2 = new com.github.kr328.clash.app.AppKt$App$1$1
            r5 = 6
            r2.<init>(r5, r4)
            com.github.kr328.clash.app.main.overview.ViewModel$appStatus$1 r5 = new com.github.kr328.clash.app.main.overview.ViewModel$appStatus$1
            r6 = 0
            r5.<init>(r3, r6)
            java.lang.Object r10 = kotlin.ResultKt.combineInternal(r11, r2, r5, r10, r4)
            if (r10 != r1) goto L33
            r0 = r10
        L33:
            return r0
        L34:
            boolean r2 = r11 instanceof kotlinx.coroutines.flow.AbstractFlow$collect$1
            if (r2 == 0) goto L47
            r2 = r11
            kotlinx.coroutines.flow.AbstractFlow$collect$1 r2 = (kotlinx.coroutines.flow.AbstractFlow$collect$1) r2
            int r5 = r2.label
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L47
            int r5 = r5 - r6
            r2.label = r5
            goto L4c
        L47:
            kotlinx.coroutines.flow.AbstractFlow$collect$1 r2 = new kotlinx.coroutines.flow.AbstractFlow$collect$1
            r2.<init>(r9, r11)
        L4c:
            java.lang.Object r11 = r2.result
            int r5 = r2.label
            if (r5 == 0) goto L64
            if (r5 != r3) goto L5c
            kotlinx.coroutines.flow.internal.SafeCollector r10 = r2.L$0
            kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Throwable -> L5a
            goto L81
        L5a:
            r11 = move-exception
            goto L89
        L5c:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L64:
            kotlin.ResultKt.throwOnFailure(r11)
            kotlinx.coroutines.flow.internal.SafeCollector r11 = new kotlinx.coroutines.flow.internal.SafeCollector
            kotlin.coroutines.CoroutineContext r5 = r2._context
            r11.<init>(r10, r5)
            r2.L$0 = r11     // Catch: java.lang.Throwable -> L85
            r2.label = r3     // Catch: java.lang.Throwable -> L85
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4     // Catch: java.lang.Throwable -> L85
            java.lang.Object r10 = r4.invoke(r11, r2)     // Catch: java.lang.Throwable -> L85
            if (r10 != r1) goto L7b
            goto L7c
        L7b:
            r10 = r0
        L7c:
            if (r10 != r1) goto L80
            r0 = r1
            goto L84
        L80:
            r10 = r11
        L81:
            r10.releaseIntercepted()
        L84:
            return r0
        L85:
            r10 = move-exception
            r8 = r11
            r11 = r10
            r10 = r8
        L89:
            r10.releaseIntercepted()
            throw r11
        L8d:
            java.lang.Object r10 = r10.emit(r4, r11)
            if (r10 != r1) goto L94
            r0 = r10
        L94:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.SafeFlow.collect(kotlinx.coroutines.flow.FlowCollector, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public SafeFlow(Function2 function2) {
        this.$r8$classId = 0;
        this.block = function2;
    }
}
