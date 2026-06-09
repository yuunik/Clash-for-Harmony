package com.github.kr328.clash.app.util;

import androidx.compose.runtime.ProduceStateScope;
import androidx.compose.runtime.ProduceStateScopeImpl;
import androidx.lifecycle.LifecycleOwner;
import androidx.startup.StartupException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import okio.Utf8;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class LifecycleImplKt$collectAsStateOnVisible$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ CoroutineContext $context;
    public final /* synthetic */ LifecycleOwner $lifecycleOwner;
    public final /* synthetic */ Flow $this_collectAsStateOnVisible;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX INFO: renamed from: com.github.kr328.clash.app.util.LifecycleImplKt$collectAsStateOnVisible$1$1, reason: invalid class name */
    public final class AnonymousClass1 extends SuspendLambda implements Function2 {
        public final /* synthetic */ ProduceStateScope $$this$produceState;
        public final /* synthetic */ CoroutineContext $context;
        public final /* synthetic */ Flow $this_collectAsStateOnVisible;
        public int label;

        /* JADX INFO: renamed from: com.github.kr328.clash.app.util.LifecycleImplKt$collectAsStateOnVisible$1$1$1, reason: invalid class name and collision with other inner class name */
        public final class C00221 extends SuspendLambda implements Function2 {
            public final /* synthetic */ ProduceStateScope $$this$produceState;
            public final /* synthetic */ Flow $this_collectAsStateOnVisible;
            public int label;

            /* JADX INFO: renamed from: com.github.kr328.clash.app.util.LifecycleImplKt$collectAsStateOnVisible$1$1$1$1, reason: invalid class name and collision with other inner class name */
            public final class C00231 extends SuspendLambda implements Function2 {
                public final /* synthetic */ ProduceStateScope $$this$produceState;
                public /* synthetic */ Object L$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C00231(ProduceStateScope produceStateScope, Continuation continuation) {
                    super(2, continuation);
                    this.$$this$produceState = produceStateScope;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    C00231 c00231 = new C00231(this.$$this$produceState, continuation);
                    c00231.L$0 = obj;
                    return c00231;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    C00231 c00231 = (C00231) create(obj, (Continuation) obj2);
                    Unit unit = Unit.INSTANCE;
                    c00231.invokeSuspend(unit);
                    return unit;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    ResultKt.throwOnFailure(obj);
                    ((ProduceStateScopeImpl) this.$$this$produceState).setValue(this.L$0);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00221(Flow flow, ProduceStateScope produceStateScope, Continuation continuation) {
                super(2, continuation);
                this.$this_collectAsStateOnVisible = flow;
                this.$$this$produceState = produceStateScope;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C00221(this.$this_collectAsStateOnVisible, this.$$this$produceState, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C00221) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    C00231 c00231 = new C00231(this.$$this$produceState, null);
                    this.label = 1;
                    if (ResultKt.collectLatest(this.$this_collectAsStateOnVisible, c00231, this) == coroutineSingletons) {
                        return coroutineSingletons;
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
        public AnonymousClass1(CoroutineContext coroutineContext, ProduceStateScope produceStateScope, Flow flow, Continuation continuation) {
            super(2, continuation);
            this.$context = coroutineContext;
            this.$$this$produceState = produceStateScope;
            this.$this_collectAsStateOnVisible = flow;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$context, this.$$this$produceState, this.$this_collectAsStateOnVisible, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            ProduceStateScope produceStateScope = this.$$this$produceState;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                C00221 c00221 = new C00221(this.$this_collectAsStateOnVisible, produceStateScope, null);
                this.label = 1;
                if (Sui.withContext(this.$context, c00221, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    throw new StartupException();
                }
                ResultKt.throwOnFailure(obj);
            }
            AnonymousClass2 anonymousClass2 = new Function0() { // from class: com.github.kr328.clash.app.util.LifecycleImplKt.collectAsStateOnVisible.1.1.2
                @Override // kotlin.jvm.functions.Function0
                public final /* bridge */ /* synthetic */ Object invoke() {
                    return Unit.INSTANCE;
                }
            };
            this.label = 2;
            ((ProduceStateScopeImpl) produceStateScope).awaitDispose(anonymousClass2, this);
            return coroutineSingletons;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LifecycleImplKt$collectAsStateOnVisible$1(LifecycleOwner lifecycleOwner, CoroutineContext coroutineContext, Flow flow, Continuation continuation) {
        super(2, continuation);
        this.$lifecycleOwner = lifecycleOwner;
        this.$context = coroutineContext;
        this.$this_collectAsStateOnVisible = flow;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        LifecycleImplKt$collectAsStateOnVisible$1 lifecycleImplKt$collectAsStateOnVisible$1 = new LifecycleImplKt$collectAsStateOnVisible$1(this.$lifecycleOwner, this.$context, this.$this_collectAsStateOnVisible, continuation);
        lifecycleImplKt$collectAsStateOnVisible$1.L$0 = obj;
        return lifecycleImplKt$collectAsStateOnVisible$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LifecycleImplKt$collectAsStateOnVisible$1) create((ProduceStateScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$context, (ProduceStateScope) this.L$0, this.$this_collectAsStateOnVisible, null);
            this.label = 1;
            if (Utf8.repeatOnLifecycle(this.$lifecycleOwner, anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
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
