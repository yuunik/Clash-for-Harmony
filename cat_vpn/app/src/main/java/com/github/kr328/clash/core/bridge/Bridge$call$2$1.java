package com.github.kr328.clash.core.bridge;

import com.github.kr328.clash.core.bridge.Message;
import java.nio.ByteBuffer;
import java.util.concurrent.TimeUnit;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
public final class Bridge$call$2$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ int $method;
    public final /* synthetic */ Dispatcher$Receiver $receiver;
    public int label;
    public final /* synthetic */ Bridge this$0;

    /* JADX INFO: renamed from: com.github.kr328.clash.core.bridge.Bridge$call$2$1$1, reason: invalid class name */
    public final class AnonymousClass1 extends SuspendLambda implements Function2 {
        public final /* synthetic */ int $method;
        public final /* synthetic */ Dispatcher$Receiver $receiver;
        public int label;
        public final /* synthetic */ Bridge this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Bridge bridge, Dispatcher$Receiver dispatcher$Receiver, int i, Continuation continuation) {
            super(2, continuation);
            this.this$0 = bridge;
            this.$receiver = dispatcher$Receiver;
            this.$method = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.this$0, this.$receiver, this.$method, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Transport transport = this.this$0.transport;
                Message message = new Message(Message.Type.Cancel, this.$receiver.callId, this.$method, null, ByteBuffer.allocate(0));
                this.label = 1;
                if (transport.writeMessage(message, this) == coroutineSingletons) {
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
    public Bridge$call$2$1(Bridge bridge, Dispatcher$Receiver dispatcher$Receiver, int i, Continuation continuation) {
        super(2, continuation);
        this.this$0 = bridge;
        this.$receiver = dispatcher$Receiver;
        this.$method = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new Bridge$call$2$1(this.this$0, this.$receiver, this.$method, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((Bridge$call$2$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            long millis = TimeUnit.SECONDS.toMillis(10L);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$receiver, this.$method, null);
            this.label = 1;
            obj = ResultKt.withTimeoutOrNull(millis, anonymousClass1, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
