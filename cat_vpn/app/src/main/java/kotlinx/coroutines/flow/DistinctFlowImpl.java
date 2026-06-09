package kotlinx.coroutines.flow;

import androidx.compose.ui.ActualKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.internal.UndispatchedContextCollector$emitRef$1;
import kotlinx.serialization.json.JsonObject;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public final class DistinctFlowImpl implements Flow {
    public final Function2 areEquivalent;
    public final Function1 keySelector;
    public final Flow upstream;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.DistinctFlowImpl$collect$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public final Object $collector;
        public final Object $previousKey;
        public final /* synthetic */ int $r8$classId = 1;
        public final Object this$0;

        public AnonymousClass2(Ref$ObjectRef ref$ObjectRef, CoroutineScope coroutineScope, CompletableDeferred completableDeferred) {
            this.$previousKey = ref$ObjectRef;
            this.this$0 = coroutineScope;
            this.$collector = completableDeferred;
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0052  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object emit(java.lang.Object r10, kotlin.coroutines.Continuation r11) {
            /*
                r9 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                kotlin.Unit r1 = kotlin.Unit.INSTANCE
                int r2 = r9.$r8$classId
                java.lang.Object r3 = r9.$collector
                java.lang.Object r4 = r9.$previousKey
                java.lang.Object r5 = r9.this$0
                switch(r2) {
                    case 0: goto L3f;
                    case 1: goto L11;
                    default: goto Lf;
                }
            Lf:
                goto L9c
            L11:
                kotlin.jvm.internal.Ref$ObjectRef r4 = (kotlin.jvm.internal.Ref$ObjectRef) r4
                java.lang.Object r11 = r4.element
                kotlinx.coroutines.flow.MutableStateFlow r11 = (kotlinx.coroutines.flow.MutableStateFlow) r11
                if (r11 == 0) goto L20
                kotlinx.coroutines.flow.StateFlowImpl r11 = (kotlinx.coroutines.flow.StateFlowImpl) r11
                r11.setValue(r10)
                r11 = r1
                goto L21
            L20:
                r11 = 0
            L21:
                if (r11 != 0) goto L3e
                kotlinx.coroutines.CoroutineScope r5 = (kotlinx.coroutines.CoroutineScope) r5
                kotlinx.coroutines.CompletableDeferred r3 = (kotlinx.coroutines.CompletableDeferred) r3
                kotlinx.coroutines.flow.StateFlowImpl r10 = androidx.compose.ui.ActualKt.MutableStateFlow(r10)
                kotlinx.coroutines.flow.ReadonlyStateFlow r11 = new kotlinx.coroutines.flow.ReadonlyStateFlow
                kotlin.coroutines.CoroutineContext r0 = r5.getCoroutineContext()
                rikka.sui.Sui.getJob(r0)
                r11.<init>(r10)
                kotlinx.coroutines.CompletableDeferredImpl r3 = (kotlinx.coroutines.CompletableDeferredImpl) r3
                r3.makeCompleting$kotlinx_coroutines_core(r11)
                r4.element = r10
            L3e:
                return r1
            L3f:
                boolean r2 = r11 instanceof kotlinx.coroutines.flow.DistinctFlowImpl$collect$2$emit$1
                if (r2 == 0) goto L52
                r2 = r11
                kotlinx.coroutines.flow.DistinctFlowImpl$collect$2$emit$1 r2 = (kotlinx.coroutines.flow.DistinctFlowImpl$collect$2$emit$1) r2
                int r6 = r2.label
                r7 = -2147483648(0xffffffff80000000, float:-0.0)
                r8 = r6 & r7
                if (r8 == 0) goto L52
                int r6 = r6 - r7
                r2.label = r6
                goto L57
            L52:
                kotlinx.coroutines.flow.DistinctFlowImpl$collect$2$emit$1 r2 = new kotlinx.coroutines.flow.DistinctFlowImpl$collect$2$emit$1
                r2.<init>(r9, r11)
            L57:
                java.lang.Object r11 = r2.result
                int r6 = r2.label
                r7 = 1
                if (r6 == 0) goto L6c
                if (r6 != r7) goto L64
                kotlin.ResultKt.throwOnFailure(r11)
                goto L9a
            L64:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L6c:
                kotlin.ResultKt.throwOnFailure(r11)
                kotlinx.coroutines.flow.DistinctFlowImpl r5 = (kotlinx.coroutines.flow.DistinctFlowImpl) r5
                kotlin.jvm.functions.Function1 r11 = r5.keySelector
                java.lang.Object r11 = r11.invoke(r10)
                kotlin.jvm.internal.Ref$ObjectRef r4 = (kotlin.jvm.internal.Ref$ObjectRef) r4
                java.lang.Object r6 = r4.element
                kotlinx.coroutines.internal.Symbol r8 = okio.Utf8.NULL
                if (r6 == r8) goto L8d
                kotlin.jvm.functions.Function2 r5 = r5.areEquivalent
                java.lang.Object r5 = r5.invoke(r6, r11)
                java.lang.Boolean r5 = (java.lang.Boolean) r5
                boolean r5 = r5.booleanValue()
                if (r5 != 0) goto L9a
            L8d:
                r4.element = r11
                kotlinx.coroutines.flow.FlowCollector r3 = (kotlinx.coroutines.flow.FlowCollector) r3
                r2.label = r7
                java.lang.Object r10 = r3.emit(r10, r2)
                if (r10 != r0) goto L9a
                goto L9b
            L9a:
                r0 = r1
            L9b:
                return r0
            L9c:
                kotlin.coroutines.CoroutineContext r5 = (kotlin.coroutines.CoroutineContext) r5
                kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
                java.lang.Object r2 = androidx.compose.ui.ActualKt.updateThreadContext(r5, r4)
                kotlinx.coroutines.flow.internal.StackFrameContinuation r4 = new kotlinx.coroutines.flow.internal.StackFrameContinuation     // Catch: java.lang.Throwable -> Lb8
                r4.<init>(r11, r5)     // Catch: java.lang.Throwable -> Lb8
                r11 = 2
                okio.Utf8.beforeCheckcastToFunctionOfArity(r11, r3)     // Catch: java.lang.Throwable -> Lb8
                java.lang.Object r10 = r3.invoke(r10, r4)     // Catch: java.lang.Throwable -> Lb8
                androidx.compose.ui.ActualKt.restoreThreadContext(r5, r2)
                if (r10 != r0) goto Lb7
                r1 = r10
            Lb7:
                return r1
            Lb8:
                r10 = move-exception
                androidx.compose.ui.ActualKt.restoreThreadContext(r5, r2)
                throw r10
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.DistinctFlowImpl.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }

        public AnonymousClass2(DistinctFlowImpl distinctFlowImpl, Ref$ObjectRef ref$ObjectRef, FlowCollector flowCollector) {
            this.this$0 = distinctFlowImpl;
            this.$previousKey = ref$ObjectRef;
            this.$collector = flowCollector;
        }

        public AnonymousClass2(FlowCollector flowCollector, CoroutineContext coroutineContext) {
            this.this$0 = coroutineContext;
            this.$previousKey = ActualKt.threadContextElements(coroutineContext);
            this.$collector = new UndispatchedContextCollector$emitRef$1(flowCollector, null);
        }
    }

    public DistinctFlowImpl(Flow flow) {
        JsonObject.AnonymousClass1 anonymousClass1 = JsonObject.AnonymousClass1.INSTANCE$2;
        CoroutineContext.AnonymousClass1 anonymousClass12 = CoroutineContext.AnonymousClass1.INSTANCE$12;
        this.upstream = flow;
        this.keySelector = anonymousClass1;
        this.areEquivalent = anonymousClass12;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = Utf8.NULL;
        Object objCollect = this.upstream.collect(new AnonymousClass2(this, ref$ObjectRef, flowCollector), continuation);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.INSTANCE;
    }
}
