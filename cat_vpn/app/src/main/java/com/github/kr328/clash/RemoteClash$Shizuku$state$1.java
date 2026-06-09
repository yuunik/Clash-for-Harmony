package com.github.kr328.clash;

import android.net.Uri;
import com.github.kr328.clash.compat.ShizukuState;
import java.util.LinkedHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class RemoteClash$Shizuku$state$1 extends SuspendLambda implements Function2 {
    public /* synthetic */ Object L$0;
    public final /* synthetic */ RemoteClash this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemoteClash$Shizuku$state$1(RemoteClash remoteClash, Continuation continuation) {
        super(2, continuation);
        this.this$0 = remoteClash;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        RemoteClash$Shizuku$state$1 remoteClash$Shizuku$state$1 = new RemoteClash$Shizuku$state$1(this.this$0, continuation);
        remoteClash$Shizuku$state$1.L$0 = obj;
        return remoteClash$Shizuku$state$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RemoteClash$Shizuku$state$1) create((Uri) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ResultKt.throwOnFailure(obj);
        LinkedHashMap linkedHashMapExtractSingleLine = Sui.extractSingleLine(this.this$0.providerClient.query((Uri) this.L$0, null, null, null, null));
        return new ShizukuState(UnsignedKt.areEqual(linkedHashMapExtractSingleLine.get("isRunning"), "true"), UnsignedKt.areEqual(linkedHashMapExtractSingleLine.get("isSupported"), "true"), UnsignedKt.areEqual(linkedHashMapExtractSingleLine.get("isRoot"), "true"), UnsignedKt.areEqual(linkedHashMapExtractSingleLine.get("isGranted"), "true"));
    }
}
