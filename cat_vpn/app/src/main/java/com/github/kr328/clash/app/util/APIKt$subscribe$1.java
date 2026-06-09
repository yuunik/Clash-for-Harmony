package com.github.kr328.clash.app.util;

import com.github.kr328.clash.app.api.API;
import com.github.kr328.clash.app.api.Events;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: loaded from: classes.dex */
public final class APIKt$subscribe$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Function1 $fetcher;
    public final /* synthetic */ Function1 $filter;
    public final /* synthetic */ API $this_subscribe;
    public /* synthetic */ Object L$0;
    public ProducerScope L$1;
    public int label;

    /* JADX INFO: renamed from: com.github.kr328.clash.app.util.APIKt$subscribe$1$2, reason: invalid class name */
    public final class AnonymousClass2 extends SuspendLambda implements Function2 {
        public final /* synthetic */ ProducerScope $$this$callbackFlow;
        public final /* synthetic */ Function1 $fetcher;
        public ProducerScope L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(ProducerScope producerScope, Function1 function1, Continuation continuation) {
            super(2, continuation);
            this.$$this$callbackFlow = producerScope;
            this.$fetcher = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$$this$callbackFlow, this.$fetcher, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((Events.Event) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                producerScope = this.$$this$callbackFlow;
                this.L$0 = producerScope;
                this.label = 1;
                obj = this.$fetcher.invoke(this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                producerScope = this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            this.L$0 = null;
            this.label = 2;
            if (((ProducerCoroutine) producerScope).send(obj, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public APIKt$subscribe$1(Function1 function1, API api, Function1 function12, Continuation continuation) {
        super(2, continuation);
        this.$fetcher = function1;
        this.$this_subscribe = api;
        this.$filter = function12;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        APIKt$subscribe$1 aPIKt$subscribe$1 = new APIKt$subscribe$1(this.$fetcher, this.$this_subscribe, this.$filter, continuation);
        aPIKt$subscribe$1.L$0 = obj;
        return aPIKt$subscribe$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((APIKt$subscribe$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0074 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r8.label
            kotlin.jvm.functions.Function1 r2 = r8.$fetcher
            r3 = 2
            r4 = 1
            r5 = 0
            r6 = 3
            if (r1 == 0) goto L33
            if (r1 == r4) goto L26
            if (r1 == r3) goto L1e
            if (r1 != r6) goto L16
            kotlin.ResultKt.throwOnFailure(r9)
            goto L75
        L16:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L1e:
            java.lang.Object r1 = r8.L$0
            kotlinx.coroutines.channels.ProducerScope r1 = (kotlinx.coroutines.channels.ProducerScope) r1
            kotlin.ResultKt.throwOnFailure(r9)
            goto L58
        L26:
            kotlinx.coroutines.channels.ProducerScope r1 = r8.L$1
            java.lang.Object r4 = r8.L$0
            kotlinx.coroutines.channels.ProducerScope r4 = (kotlinx.coroutines.channels.ProducerScope) r4
            kotlin.ResultKt.throwOnFailure(r9)
            r7 = r4
            r4 = r1
            r1 = r7
            goto L49
        L33:
            kotlin.ResultKt.throwOnFailure(r9)
            java.lang.Object r9 = r8.L$0
            r1 = r9
            kotlinx.coroutines.channels.ProducerScope r1 = (kotlinx.coroutines.channels.ProducerScope) r1
            r8.L$0 = r1
            r8.L$1 = r1
            r8.label = r4
            java.lang.Object r9 = r2.invoke(r8)
            if (r9 != r0) goto L48
            return r0
        L48:
            r4 = r1
        L49:
            r8.L$0 = r1
            r8.L$1 = r5
            r8.label = r3
            kotlinx.coroutines.channels.ProducerCoroutine r4 = (kotlinx.coroutines.channels.ProducerCoroutine) r4
            java.lang.Object r9 = r4.send(r9, r8)
            if (r9 != r0) goto L58
            return r0
        L58:
            com.github.kr328.clash.app.api.API r9 = r8.$this_subscribe
            com.github.kr328.clash.app.api.Events r9 = r9.events
            kotlinx.coroutines.flow.ReadonlySharedFlow r9 = r9.events
            com.github.kr328.clash.app.shell.AutoStartState$special$$inlined$map$1 r3 = new com.github.kr328.clash.app.shell.AutoStartState$special$$inlined$map$1
            kotlin.jvm.functions.Function1 r4 = r8.$filter
            r3.<init>(r9, r6, r4)
            com.github.kr328.clash.app.util.APIKt$subscribe$1$2 r9 = new com.github.kr328.clash.app.util.APIKt$subscribe$1$2
            r9.<init>(r1, r2, r5)
            r8.L$0 = r5
            r8.label = r6
            java.lang.Object r9 = kotlin.ResultKt.collectLatest(r3, r9, r8)
            if (r9 != r0) goto L75
            return r0
        L75:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.app.util.APIKt$subscribe$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
