package com.github.kr328.clash.app.api.client;

import java.util.concurrent.TimeUnit;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.StandaloneCoroutine;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelResult;
import okhttp3.WebSocket;
import okhttp3.internal.ws.RealWebSocket;

/* JADX INFO: loaded from: classes.dex */
public final class WebSocket$openRaw$3 extends SuspendLambda implements Function2 {
    public final /* synthetic */ String $path;
    public final /* synthetic */ Function1 $reqBuilder;
    public final /* synthetic */ Function2 $session;
    public /* synthetic */ Object L$0;
    public RealWebSocket L$1;
    public StandaloneCoroutine L$2;
    public int label;
    public final /* synthetic */ Http this$0;

    /* JADX INFO: renamed from: com.github.kr328.clash.app.api.client.WebSocket$openRaw$3$4, reason: invalid class name */
    public final class AnonymousClass4 extends SuspendLambda implements Function2 {
        public final /* synthetic */ Channel $receiver;
        public final /* synthetic */ WebSocket $ws;
        public int label;

        /* JADX INFO: renamed from: com.github.kr328.clash.app.api.client.WebSocket$openRaw$3$4$1, reason: invalid class name */
        public final class AnonymousClass1 extends SuspendLambda implements Function2 {
            public final /* synthetic */ Channel $receiver;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(Channel channel, Continuation continuation) {
                super(2, continuation);
                this.$receiver = channel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.$receiver, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objMo578receiveCatchingJP2dKIU;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    objMo578receiveCatchingJP2dKIU = this.$receiver.mo578receiveCatchingJP2dKIU(this);
                    if (objMo578receiveCatchingJP2dKIU == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    objMo578receiveCatchingJP2dKIU = ((ChannelResult) obj).holder;
                }
                return new ChannelResult(objMo578receiveCatchingJP2dKIU);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(Continuation continuation, Channel channel, WebSocket webSocket) {
            super(2, continuation);
            this.$ws = webSocket;
            this.$receiver = channel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass4(continuation, this.$receiver, this.$ws);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                long millis = TimeUnit.SECONDS.toMillis(10L);
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$receiver, null);
                this.label = 1;
                if (ResultKt.withTimeoutOrNull(millis, anonymousClass1, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            ((RealWebSocket) this.$ws).call.cancel();
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebSocket$openRaw$3(Http http, String str, Function1 function1, Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.this$0 = http;
        this.$path = str;
        this.$reqBuilder = function1;
        this.$session = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        WebSocket$openRaw$3 webSocket$openRaw$3 = new WebSocket$openRaw$3(this.this$0, this.$path, this.$reqBuilder, this.$session, continuation);
        webSocket$openRaw$3.L$0 = obj;
        return webSocket$openRaw$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((WebSocket$openRaw$3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0211 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0240 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:83:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:? A[RETURN, SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r27) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 650
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.app.api.client.WebSocket$openRaw$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
