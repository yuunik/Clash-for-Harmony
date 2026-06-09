package com.github.kr328.clash.compat;

import com.github.kr328.clash.MainApp;
import com.github.kr328.clash.misc.Logger;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;
import okhttp3.CertificatePinner$check$1;
import rikka.shizuku.Shizuku;

/* JADX INFO: loaded from: classes.dex */
public final class ShizukuState$Companion$current$1 extends SuspendLambda implements Function2 {
    public /* synthetic */ Object L$0;
    public ShizukuState$Companion$current$1$$ExternalSyntheticLambda0 L$1;
    public ShizukuState$Companion$current$1$$ExternalSyntheticLambda1 L$2;
    public ShizukuState$Companion$current$1$$ExternalSyntheticLambda1 L$3;
    public int label;

    public ShizukuState$Companion$current$1(Continuation continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ShizukuState$Companion$current$1 shizukuState$Companion$current$1 = new ShizukuState$Companion$current$1(continuation);
        shizukuState$Companion$current$1.L$0 = obj;
        return shizukuState$Companion$current$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ShizukuState$Companion$current$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ShizukuState$Companion$current$1$$ExternalSyntheticLambda0 shizukuState$Companion$current$1$$ExternalSyntheticLambda0;
        ShizukuState$Companion$current$1$$ExternalSyntheticLambda1 shizukuState$Companion$current$1$$ExternalSyntheticLambda1;
        ShizukuState$Companion$current$1$$ExternalSyntheticLambda1 shizukuState$Companion$current$1$$ExternalSyntheticLambda12;
        ProducerScope producerScope;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ProducerScope producerScope2 = (ProducerScope) this.L$0;
            Logger.debug$default("Shizuku", "collecting state", null, null, 12);
            shizukuState$Companion$current$1$$ExternalSyntheticLambda0 = new ShizukuState$Companion$current$1$$ExternalSyntheticLambda0(producerScope2);
            ArrayList arrayList = Shizuku.RECEIVED_LISTENERS;
            synchronized (arrayList) {
                arrayList.add(new Shizuku.ListenerHolder(shizukuState$Companion$current$1$$ExternalSyntheticLambda0));
            }
            ShizukuState$Companion$current$1$$ExternalSyntheticLambda1 shizukuState$Companion$current$1$$ExternalSyntheticLambda13 = new ShizukuState$Companion$current$1$$ExternalSyntheticLambda1(producerScope2);
            synchronized (arrayList) {
                Shizuku.DEAD_LISTENERS.add(new Shizuku.ListenerHolder(shizukuState$Companion$current$1$$ExternalSyntheticLambda13));
            }
            ShizukuState$Companion$current$1$$ExternalSyntheticLambda1 shizukuState$Companion$current$1$$ExternalSyntheticLambda14 = new ShizukuState$Companion$current$1$$ExternalSyntheticLambda1(producerScope2);
            synchronized (arrayList) {
                Shizuku.PERMISSION_LISTENERS.add(new Shizuku.ListenerHolder(shizukuState$Companion$current$1$$ExternalSyntheticLambda14));
            }
            ShizukuState now = MainApp.Companion.getNow();
            this.L$0 = producerScope2;
            this.L$1 = shizukuState$Companion$current$1$$ExternalSyntheticLambda0;
            this.L$2 = shizukuState$Companion$current$1$$ExternalSyntheticLambda13;
            this.L$3 = shizukuState$Companion$current$1$$ExternalSyntheticLambda14;
            this.label = 1;
            ProducerCoroutine producerCoroutine = (ProducerCoroutine) producerScope2;
            if (producerCoroutine.send(now, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            shizukuState$Companion$current$1$$ExternalSyntheticLambda1 = shizukuState$Companion$current$1$$ExternalSyntheticLambda13;
            shizukuState$Companion$current$1$$ExternalSyntheticLambda12 = shizukuState$Companion$current$1$$ExternalSyntheticLambda14;
            producerScope = producerCoroutine;
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            shizukuState$Companion$current$1$$ExternalSyntheticLambda12 = this.L$3;
            shizukuState$Companion$current$1$$ExternalSyntheticLambda1 = this.L$2;
            shizukuState$Companion$current$1$$ExternalSyntheticLambda0 = this.L$1;
            producerScope = (ProducerScope) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        CertificatePinner$check$1 certificatePinner$check$1 = new CertificatePinner$check$1(shizukuState$Companion$current$1$$ExternalSyntheticLambda0, shizukuState$Companion$current$1$$ExternalSyntheticLambda1, shizukuState$Companion$current$1$$ExternalSyntheticLambda12, 15);
        this.L$0 = null;
        this.L$1 = null;
        this.L$2 = null;
        this.L$3 = null;
        this.label = 2;
        if (UnsignedKt.awaitClose(producerScope, certificatePinner$check$1, this) == coroutineSingletons) {
            return coroutineSingletons;
        }
        return Unit.INSTANCE;
    }
}
