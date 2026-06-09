package com.github.kr328.clash;

import android.net.Uri;
import com.github.kr328.clash.app.api.client.Client;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class RemoteClash$client$1 extends SuspendLambda implements Function2 {
    public /* synthetic */ Object L$0;
    public final /* synthetic */ RemoteClash this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemoteClash$client$1(RemoteClash remoteClash, Continuation continuation) {
        super(2, continuation);
        this.this$0 = remoteClash;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        RemoteClash$client$1 remoteClash$client$1 = new RemoteClash$client$1(this.this$0, continuation);
        remoteClash$client$1.L$0 = obj;
        return remoteClash$client$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RemoteClash$client$1) create((Uri) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ResultKt.throwOnFailure(obj);
        Uri uri = (Uri) this.L$0;
        RemoteClash remoteClash = this.this$0;
        return new Client(new RemoteClash$newClient$1(remoteClash), (String) Sui.extractSingleLine(remoteClash.providerClient.query(uri, null, null, null, null)).get("appToken"));
    }
}
