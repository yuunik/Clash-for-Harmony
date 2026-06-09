package com.github.kr328.clash.core;

import com.github.kr328.clash.core.bridge.Bridge;
import com.github.kr328.clash.core.bridge.Channel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class UseKt$useCore$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Function2 $block;
    public final /* synthetic */ Channel $channel;
    public final /* synthetic */ UnsignedKt $platform;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UseKt$useCore$2(Channel channel, UnsignedKt unsignedKt, Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.$channel = channel;
        this.$platform = unsignedKt;
        this.$block = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        UseKt$useCore$2 useKt$useCore$2 = new UseKt$useCore$2(this.$channel, this.$platform, this.$block, continuation);
        useKt$useCore$2.L$0 = obj;
        return useKt$useCore$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((UseKt$useCore$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        AutoCloseable autoCloseable;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            autoCloseable = (AutoCloseable) this.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                Sui.closeFinally(autoCloseable, null);
                return Unit.INSTANCE;
            } catch (Throwable th) {
                th = th;
                try {
                    throw th;
                } catch (Throwable th2) {
                    Sui.closeFinally(autoCloseable, th);
                    throw th2;
                }
            }
        }
        ResultKt.throwOnFailure(obj);
        Bridge bridge = new Bridge((CoroutineScope) this.L$0, this.$channel, this.$platform);
        Function2 function2 = this.$block;
        try {
            CoreAPI coreAPI = new CoreAPI(bridge);
            this.L$0 = bridge;
            this.label = 1;
            if (function2.invoke(coreAPI, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            autoCloseable = bridge;
            Sui.closeFinally(autoCloseable, null);
            return Unit.INSTANCE;
        } catch (Throwable th3) {
            th = th3;
            autoCloseable = bridge;
            throw th;
        }
    }
}
