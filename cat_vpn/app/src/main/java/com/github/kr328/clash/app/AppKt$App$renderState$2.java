package com.github.kr328.clash.app;

import androidx.compose.runtime.ProduceStateScope;
import androidx.compose.runtime.ProduceStateScopeImpl;
import com.github.kr328.clash.RemoteClash;
import com.github.kr328.clash.app.core.CoreManager;
import java.util.concurrent.TimeUnit;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: loaded from: classes.dex */
public final class AppKt$App$renderState$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ CoreManager $core;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX INFO: renamed from: com.github.kr328.clash.app.AppKt$App$renderState$2$1, reason: invalid class name */
    public final class AnonymousClass1 extends SuspendLambda implements Function2 {
        public final /* synthetic */ ProduceStateScope $$this$produceState;
        public /* synthetic */ Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ProduceStateScope produceStateScope, Continuation continuation) {
            super(2, continuation);
            this.$$this$produceState = produceStateScope;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$$this$produceState, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoreManager.Stage) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProduceStateScope produceStateScope;
            ProduceStateScope produceStateScope2;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            boolean z = true;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                boolean z2 = ((CoreManager.Stage) this.L$0) instanceof CoreManager.Stage.Running;
                produceStateScope = this.$$this$produceState;
                if (z2) {
                    z = false;
                    ((ProduceStateScopeImpl) produceStateScope).setValue(Boolean.valueOf(z));
                    return Unit.INSTANCE;
                }
                long millis = TimeUnit.MILLISECONDS.toMillis(500L);
                this.L$0 = produceStateScope;
                this.label = 1;
                if (ResultKt.delay(millis, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                produceStateScope2 = produceStateScope;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                produceStateScope2 = (ProduceStateScope) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            produceStateScope = produceStateScope2;
            ((ProduceStateScopeImpl) produceStateScope).setValue(Boolean.valueOf(z));
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppKt$App$renderState$2(CoreManager coreManager, Continuation continuation) {
        super(2, continuation);
        this.$core = coreManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        AppKt$App$renderState$2 appKt$App$renderState$2 = new AppKt$App$renderState$2(this.$core, continuation);
        appKt$App$renderState$2.L$0 = obj;
        return appKt$App$renderState$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AppKt$App$renderState$2) create((ProduceStateScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ProduceStateScope produceStateScope = (ProduceStateScope) this.L$0;
            ReadonlyStateFlow readonlyStateFlow = ((RemoteClash) this.$core).stage;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(produceStateScope, null);
            this.label = 1;
            if (ResultKt.collectLatest(readonlyStateFlow, anonymousClass1, this) == coroutineSingletons) {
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
