package com.github.kr328.clash.util;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt__LimitKt$dropWhile$1$1;

/* JADX INFO: loaded from: classes.dex */
public final class ContentsKt$subscribe$$inlined$map$1 implements Flow {
    public final /* synthetic */ Function2 $fetcher$inlined;
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Flow $this_unsafeTransform$inlined;

    /* JADX INFO: renamed from: com.github.kr328.clash.util.ContentsKt$subscribe$$inlined$map$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public final /* synthetic */ Function2 $fetcher$inlined;
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ FlowCollector $this_unsafeFlow;

        /* JADX INFO: renamed from: com.github.kr328.clash.util.ContentsKt$subscribe$$inlined$map$1$2$1, reason: invalid class name */
        public final class AnonymousClass1 extends ContinuationImpl {
            public FlowCollector L$0;
            public int label;
            public /* synthetic */ Object result;

            public AnonymousClass1(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return AnonymousClass2.this.emit(null, this);
            }
        }

        public /* synthetic */ AnonymousClass2(FlowCollector flowCollector, Function2 function2, int i) {
            this.$r8$classId = i;
            this.$this_unsafeFlow = flowCollector;
            this.$fetcher$inlined = function2;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x0072  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object emit(java.lang.Object r13, kotlin.coroutines.Continuation r14) {
            /*
                r12 = this;
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r2 = r12.$r8$classId
                java.lang.String r3 = "call to 'resume' before 'invoke' with coroutine"
                r4 = 0
                kotlin.jvm.functions.Function2 r5 = r12.$fetcher$inlined
                kotlinx.coroutines.flow.FlowCollector r6 = r12.$this_unsafeFlow
                r7 = 1
                r8 = 2
                r9 = -2147483648(0xffffffff80000000, float:-0.0)
                switch(r2) {
                    case 0: goto L15;
                    default: goto L14;
                }
            L14:
                goto L61
            L15:
                boolean r2 = r14 instanceof com.github.kr328.clash.util.ContentsKt$subscribe$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r2 == 0) goto L26
                r2 = r14
                com.github.kr328.clash.util.ContentsKt$subscribe$$inlined$map$1$2$1 r2 = (com.github.kr328.clash.util.ContentsKt$subscribe$$inlined$map$1.AnonymousClass2.AnonymousClass1) r2
                int r10 = r2.label
                r11 = r10 & r9
                if (r11 == 0) goto L26
                int r10 = r10 - r9
                r2.label = r10
                goto L2b
            L26:
                com.github.kr328.clash.util.ContentsKt$subscribe$$inlined$map$1$2$1 r2 = new com.github.kr328.clash.util.ContentsKt$subscribe$$inlined$map$1$2$1
                r2.<init>(r14)
            L2b:
                java.lang.Object r14 = r2.result
                int r9 = r2.label
                if (r9 == 0) goto L45
                if (r9 == r7) goto L3f
                if (r9 != r8) goto L39
                kotlin.ResultKt.throwOnFailure(r14)
                goto L60
            L39:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                r13.<init>(r3)
                throw r13
            L3f:
                kotlinx.coroutines.flow.FlowCollector r6 = r2.L$0
                kotlin.ResultKt.throwOnFailure(r14)
                goto L55
            L45:
                kotlin.ResultKt.throwOnFailure(r14)
                android.net.Uri r13 = (android.net.Uri) r13
                r2.L$0 = r6
                r2.label = r7
                java.lang.Object r14 = r5.invoke(r13, r2)
                if (r14 != r1) goto L55
                goto L5f
            L55:
                r2.L$0 = r4
                r2.label = r8
                java.lang.Object r13 = r6.emit(r14, r2)
                if (r13 != r1) goto L60
            L5f:
                r0 = r1
            L60:
                return r0
            L61:
                boolean r2 = r14 instanceof kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2$1
                if (r2 == 0) goto L72
                r2 = r14
                kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2$1 r2 = (kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2$1) r2
                int r10 = r2.label
                r11 = r10 & r9
                if (r11 == 0) goto L72
                int r10 = r10 - r9
                r2.label = r10
                goto L77
            L72:
                kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2$1 r2 = new kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2$1
                r2.<init>(r12, r14)
            L77:
                java.lang.Object r14 = r2.result
                int r9 = r2.label
                if (r9 == 0) goto L93
                if (r9 == r7) goto L8b
                if (r9 != r8) goto L85
                kotlin.ResultKt.throwOnFailure(r14)
                goto Lb0
            L85:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                r13.<init>(r3)
                throw r13
            L8b:
                kotlinx.coroutines.flow.FlowCollector r6 = r2.L$1
                java.lang.Object r13 = r2.L$0
                kotlin.ResultKt.throwOnFailure(r14)
                goto La3
            L93:
                kotlin.ResultKt.throwOnFailure(r14)
                r2.L$0 = r13
                r2.L$1 = r6
                r2.label = r7
                java.lang.Object r14 = r5.invoke(r13, r2)
                if (r14 != r1) goto La3
                goto Laf
            La3:
                r2.L$0 = r4
                r2.L$1 = r4
                r2.label = r8
                java.lang.Object r13 = r6.emit(r13, r2)
                if (r13 != r1) goto Lb0
            Laf:
                r0 = r1
            Lb0:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.util.ContentsKt$subscribe$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public /* synthetic */ ContentsKt$subscribe$$inlined$map$1(Flow flow, Function2 function2, int i) {
        this.$r8$classId = i;
        this.$this_unsafeTransform$inlined = flow;
        this.$fetcher$inlined = function2;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        Unit unit = Unit.INSTANCE;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.$r8$classId;
        Flow flow = this.$this_unsafeTransform$inlined;
        Function2 function2 = this.$fetcher$inlined;
        switch (i) {
            case 0:
                Object objCollect = flow.collect(new AnonymousClass2(flowCollector, function2, 0), continuation);
                return objCollect == coroutineSingletons ? objCollect : unit;
            case 1:
                Object objCollect2 = flow.collect(new FlowKt__LimitKt$dropWhile$1$1(new Ref$BooleanRef(), flowCollector, function2), continuation);
                return objCollect2 == coroutineSingletons ? objCollect2 : unit;
            default:
                Object objCollect3 = flow.collect(new AnonymousClass2(flowCollector, function2, 1), continuation);
                return objCollect3 == coroutineSingletons ? objCollect3 : unit;
        }
    }
}
