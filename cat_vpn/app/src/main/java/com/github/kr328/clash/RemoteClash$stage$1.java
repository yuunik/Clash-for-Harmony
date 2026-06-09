package com.github.kr328.clash;

import android.net.Uri;
import com.github.kr328.clash.app.core.CoreManager;
import java.util.LinkedHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class RemoteClash$stage$1 extends SuspendLambda implements Function2 {
    public /* synthetic */ Object L$0;
    public final /* synthetic */ RemoteClash this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemoteClash$stage$1(RemoteClash remoteClash, Continuation continuation) {
        super(2, continuation);
        this.this$0 = remoteClash;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        RemoteClash$stage$1 remoteClash$stage$1 = new RemoteClash$stage$1(this.this$0, continuation);
        remoteClash$stage$1.L$0 = obj;
        return remoteClash$stage$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RemoteClash$stage$1) create((Uri) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ResultKt.throwOnFailure(obj);
        LinkedHashMap linkedHashMapExtractSingleLine = Sui.extractSingleLine(this.this$0.providerClient.query((Uri) this.L$0, null, null, null, null));
        String str = (String) linkedHashMapExtractSingleLine.get("stage");
        switch (str.hashCode()) {
            case -1079530081:
                if (str.equals("Running")) {
                    return CoreManager.Stage.Running.INSTANCE;
                }
                break;
            case -235759507:
                if (str.equals("Initializing")) {
                    return CoreManager.Stage.Initializing.INSTANCE;
                }
                break;
            case 2125956:
                str.equals("Dead");
                break;
            case 2096857181:
                if (str.equals("Failed")) {
                    return new CoreManager.Stage.Failed(CoreManager.Stage.Failed.Reason.valueOf((String) linkedHashMapExtractSingleLine.get("reason")), (String) linkedHashMapExtractSingleLine.get("message"));
                }
                break;
        }
        return CoreManager.Stage.Dead.INSTANCE;
    }
}
