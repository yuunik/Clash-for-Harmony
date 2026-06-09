package kotlinx.coroutines.flow;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.internal.Symbol;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class FlowKt__ShareKt$launchSharing$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Object $initialValue;
    public final /* synthetic */ MutableSharedFlow $shared;
    public final /* synthetic */ SharingStarted $started;
    public final /* synthetic */ Flow $upstream;
    public int label;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$1, reason: invalid class name */
    public final class AnonymousClass1 extends SuspendLambda implements Function2 {
        public /* synthetic */ int I$0;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
            anonymousClass1.I$0 = ((Number) obj).intValue();
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create(Integer.valueOf(((Number) obj).intValue()), (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ResultKt.throwOnFailure(obj);
            return Boolean.valueOf(this.I$0 > 0);
        }
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$2, reason: invalid class name */
    public final class AnonymousClass2 extends SuspendLambda implements Function2 {
        public final /* synthetic */ Object $initialValue;
        public final /* synthetic */ MutableSharedFlow $shared;
        public final /* synthetic */ Flow $upstream;
        public /* synthetic */ Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Flow flow, MutableSharedFlow mutableSharedFlow, Object obj, Continuation continuation) {
            super(2, continuation);
            this.$upstream = flow;
            this.$shared = mutableSharedFlow;
            this.$initialValue = obj;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$upstream, this.$shared, this.$initialValue, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((SharingCommand) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                int iOrdinal = ((SharingCommand) this.L$0).ordinal();
                MutableSharedFlow mutableSharedFlow = this.$shared;
                if (iOrdinal == 0) {
                    this.label = 1;
                    if (this.$upstream.collect(mutableSharedFlow, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else if (iOrdinal == 2) {
                    Symbol symbol = Sui.NO_VALUE;
                    Object obj2 = this.$initialValue;
                    if (obj2 == symbol) {
                        mutableSharedFlow.resetReplayCache();
                    } else {
                        mutableSharedFlow.tryEmit(obj2);
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowKt__ShareKt$launchSharing$1(SharingStarted sharingStarted, Flow flow, MutableSharedFlow mutableSharedFlow, Object obj, Continuation continuation) {
        super(2, continuation);
        this.$started = sharingStarted;
        this.$upstream = flow;
        this.$shared = mutableSharedFlow;
        this.$initialValue = obj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new FlowKt__ShareKt$launchSharing$1(this.$started, this.$upstream, this.$shared, this.$initialValue, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FlowKt__ShareKt$launchSharing$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0066 A[RETURN] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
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
            kotlinx.coroutines.flow.Flow r2 = r8.$upstream
            kotlinx.coroutines.flow.MutableSharedFlow r3 = r8.$shared
            r4 = 4
            r5 = 3
            r6 = 2
            r7 = 1
            if (r1 == 0) goto L27
            if (r1 == r7) goto L23
            if (r1 == r6) goto L1f
            if (r1 == r5) goto L23
            if (r1 != r4) goto L17
            goto L23
        L17:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L1f:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L5e
        L23:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L94
        L27:
            kotlin.ResultKt.throwOnFailure(r9)
            kotlinx.coroutines.flow.StartedLazily r9 = kotlin.UInt.Companion.Eagerly
            kotlinx.coroutines.flow.SharingStarted r1 = r8.$started
            if (r1 != r9) goto L39
            r8.label = r7
            java.lang.Object r9 = r2.collect(r3, r8)
            if (r9 != r0) goto L94
            return r0
        L39:
            kotlinx.coroutines.flow.StartedLazily r9 = kotlin.UInt.Companion.Lazily
            r7 = 0
            if (r1 != r9) goto L6a
            r9 = r3
            kotlinx.coroutines.flow.internal.AbstractSharedFlow r9 = (kotlinx.coroutines.flow.internal.AbstractSharedFlow) r9
            monitor-enter(r9)
            kotlinx.coroutines.flow.internal.SubscriptionCountStateFlow r1 = r9._subscriptionCount     // Catch: java.lang.Throwable -> L67
            if (r1 != 0) goto L4f
            kotlinx.coroutines.flow.internal.SubscriptionCountStateFlow r1 = new kotlinx.coroutines.flow.internal.SubscriptionCountStateFlow     // Catch: java.lang.Throwable -> L67
            int r4 = r9.nCollectors     // Catch: java.lang.Throwable -> L67
            r1.<init>(r4)     // Catch: java.lang.Throwable -> L67
            r9._subscriptionCount = r1     // Catch: java.lang.Throwable -> L67
        L4f:
            monitor-exit(r9)
            kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$1 r9 = new kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$1
            r9.<init>(r7)
            r8.label = r6
            java.lang.Object r9 = kotlin.ResultKt.first(r1, r9, r8)
            if (r9 != r0) goto L5e
            return r0
        L5e:
            r8.label = r5
            java.lang.Object r9 = r2.collect(r3, r8)
            if (r9 != r0) goto L94
            return r0
        L67:
            r0 = move-exception
            monitor-exit(r9)
            throw r0
        L6a:
            r9 = r3
            kotlinx.coroutines.flow.internal.AbstractSharedFlow r9 = (kotlinx.coroutines.flow.internal.AbstractSharedFlow) r9
            monitor-enter(r9)
            kotlinx.coroutines.flow.internal.SubscriptionCountStateFlow r5 = r9._subscriptionCount     // Catch: java.lang.Throwable -> L97
            if (r5 != 0) goto L7b
            kotlinx.coroutines.flow.internal.SubscriptionCountStateFlow r5 = new kotlinx.coroutines.flow.internal.SubscriptionCountStateFlow     // Catch: java.lang.Throwable -> L97
            int r6 = r9.nCollectors     // Catch: java.lang.Throwable -> L97
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L97
            r9._subscriptionCount = r5     // Catch: java.lang.Throwable -> L97
        L7b:
            monitor-exit(r9)
            kotlinx.coroutines.flow.Flow r9 = r1.command(r5)
            kotlinx.coroutines.flow.Flow r9 = kotlin.ResultKt.distinctUntilChanged(r9)
            kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$2 r1 = new kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$2
            java.lang.Object r5 = r8.$initialValue
            r1.<init>(r2, r3, r5, r7)
            r8.label = r4
            java.lang.Object r9 = kotlin.ResultKt.collectLatest(r9, r1, r8)
            if (r9 != r0) goto L94
            return r0
        L94:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        L97:
            r0 = move-exception
            monitor-exit(r9)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
