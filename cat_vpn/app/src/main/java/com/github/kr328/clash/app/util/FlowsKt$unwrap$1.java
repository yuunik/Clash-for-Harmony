package com.github.kr328.clash.app.util;

import com.github.kr328.clash.app.pref.Property;
import com.github.kr328.clash.app.pref.StoreProvider;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: loaded from: classes.dex */
public final class FlowsKt$unwrap$1 implements StateFlow {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object $unwrap;
    public final /* synthetic */ Object $upstream;

    public /* synthetic */ FlowsKt$unwrap$1(Object obj, int i, Object obj2) {
        this.$r8$classId = i;
        this.$unwrap = obj;
        this.$upstream = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0068  */
    @Override // kotlinx.coroutines.flow.Flow
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object collect(kotlinx.coroutines.flow.FlowCollector r13, kotlin.coroutines.Continuation r14) {
        /*
            r12 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r12.$r8$classId
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            java.lang.Object r3 = r12.$unwrap
            java.lang.Object r4 = r12.$upstream
            r5 = 1
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            switch(r1) {
                case 0: goto L11;
                default: goto L10;
            }
        L10:
            goto L57
        L11:
            boolean r1 = r14 instanceof com.github.kr328.clash.app.util.FlowsKt$unwrap$1$collect$1
            if (r1 == 0) goto L22
            r1 = r14
            com.github.kr328.clash.app.util.FlowsKt$unwrap$1$collect$1 r1 = (com.github.kr328.clash.app.util.FlowsKt$unwrap$1$collect$1) r1
            int r7 = r1.label
            r8 = r7 & r6
            if (r8 == 0) goto L22
            int r7 = r7 - r6
            r1.label = r7
            goto L27
        L22:
            com.github.kr328.clash.app.util.FlowsKt$unwrap$1$collect$1 r1 = new com.github.kr328.clash.app.util.FlowsKt$unwrap$1$collect$1
            r1.<init>(r12, r14)
        L27:
            java.lang.Object r14 = r1.result
            int r6 = r1.label
            if (r6 == 0) goto L39
            if (r6 == r5) goto L35
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            r13.<init>(r2)
            throw r13
        L35:
            kotlin.ResultKt.throwOnFailure(r14)
            goto L4f
        L39:
            kotlin.ResultKt.throwOnFailure(r14)
            kotlinx.coroutines.flow.StateFlow r4 = (kotlinx.coroutines.flow.StateFlow) r4
            com.github.kr328.clash.app.util.FlowsKt$unwrap$1$collect$2 r14 = new com.github.kr328.clash.app.util.FlowsKt$unwrap$1$collect$2
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            r2 = 0
            r14.<init>(r3, r13, r2)
            r1.label = r5
            java.lang.Object r13 = kotlin.ResultKt.collectLatest(r4, r14, r1)
            if (r13 != r0) goto L4f
            return r0
        L4f:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "Unreachable"
            r13.<init>(r14)
            throw r13
        L57:
            boolean r1 = r14 instanceof com.github.kr328.clash.app.pref.Property$asStateFlow$1$collect$1
            if (r1 == 0) goto L68
            r1 = r14
            com.github.kr328.clash.app.pref.Property$asStateFlow$1$collect$1 r1 = (com.github.kr328.clash.app.pref.Property$asStateFlow$1$collect$1) r1
            int r7 = r1.label
            r8 = r7 & r6
            if (r8 == 0) goto L68
            int r7 = r7 - r6
            r1.label = r7
            goto L6d
        L68:
            com.github.kr328.clash.app.pref.Property$asStateFlow$1$collect$1 r1 = new com.github.kr328.clash.app.pref.Property$asStateFlow$1$collect$1
            r1.<init>(r12, r14)
        L6d:
            java.lang.Object r14 = r1.result
            int r6 = r1.label
            if (r6 == 0) goto L7f
            if (r6 == r5) goto L7b
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            r13.<init>(r2)
            throw r13
        L7b:
            kotlin.ResultKt.throwOnFailure(r14)
            goto L9a
        L7f:
            kotlin.ResultKt.throwOnFailure(r14)
            com.github.kr328.clash.app.pref.Property$asStateFlow$1$collect$2 r14 = new com.github.kr328.clash.app.pref.Property$asStateFlow$1$collect$2
            r9 = r4
            com.github.kr328.clash.app.pref.StoreProvider r9 = (com.github.kr328.clash.app.pref.StoreProvider) r9
            r10 = r3
            com.github.kr328.clash.app.pref.Property r10 = (com.github.kr328.clash.app.pref.Property) r10
            r11 = 0
            r6 = r14
            r7 = r13
            r8 = r12
            r6.<init>(r7, r8, r9, r10, r11)
            r1.label = r5
            java.lang.Object r13 = kotlin.UnsignedKt.coroutineScope(r14, r1)
            if (r13 != r0) goto L9a
            return r0
        L9a:
            androidx.startup.StartupException r13 = new androidx.startup.StartupException
            r13.<init>()
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.app.util.FlowsKt$unwrap$1.collect(kotlinx.coroutines.flow.FlowCollector, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // kotlinx.coroutines.flow.StateFlow
    public final Object getValue() {
        int i = this.$r8$classId;
        Object obj = this.$upstream;
        Object obj2 = this.$unwrap;
        switch (i) {
            case 0:
                return ((StateFlow) ((Function1) obj2).invoke(((StateFlow) obj).getValue())).getValue();
            default:
                return ((Property) obj2).get((StoreProvider) obj);
        }
    }
}
