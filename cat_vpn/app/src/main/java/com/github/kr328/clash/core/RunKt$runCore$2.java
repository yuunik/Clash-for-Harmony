package com.github.kr328.clash.core;

import com.github.kr328.clash.core.AndroidProcess;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProducerScope;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class RunKt$runCore$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ AndroidPlatform $this_runCore;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RunKt$runCore$2(AndroidPlatform androidPlatform, Continuation continuation) {
        super(2, continuation);
        this.$this_runCore = androidPlatform;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        RunKt$runCore$2 runKt$runCore$2 = new RunKt$runCore$2(this.$this_runCore, continuation);
        runKt$runCore$2.L$0 = obj;
        return runKt$runCore$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RunKt$runCore$2) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        AutoCloseable autoCloseable;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        Unit unit = Unit.INSTANCE;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            autoCloseable = (AutoCloseable) this.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                Sui.closeFinally(autoCloseable, null);
                return unit;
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
        ProducerScope producerScope = (ProducerScope) this.L$0;
        AndroidProcess.Companion companion = AndroidProcess.Companion;
        AndroidPlatform androidPlatform = this.$this_runCore;
        AndroidProcess androidProcessStart = companion.start(androidPlatform.context);
        try {
            AndroidChannel androidChannel = androidProcessStart.channel;
            RunKt$runCore$2$1$1 runKt$runCore$2$1$1 = new RunKt$runCore$2$1$1(androidPlatform, producerScope, androidProcessStart, null);
            this.L$0 = androidProcessStart;
            this.label = 1;
            Object objCoroutineScope = UnsignedKt.coroutineScope(new UseKt$useCore$2(androidChannel, androidPlatform, runKt$runCore$2$1$1, null), this);
            if (objCoroutineScope != coroutineSingletons) {
                objCoroutineScope = unit;
            }
            if (objCoroutineScope == coroutineSingletons) {
                return coroutineSingletons;
            }
            autoCloseable = androidProcessStart;
            Sui.closeFinally(autoCloseable, null);
            return unit;
        } catch (Throwable th3) {
            th = th3;
            autoCloseable = androidProcessStart;
            throw th;
        }
    }
}
