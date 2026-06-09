package com.github.kr328.clash.core;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
public final class AndroidPlatform$queryConnectionOwner$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ CoreState $conn;
    public final /* synthetic */ AndroidPlatform this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidPlatform$queryConnectionOwner$2(AndroidPlatform androidPlatform, CoreState coreState, Continuation continuation) {
        super(2, continuation);
        this.$conn = coreState;
        this.this$0 = androidPlatform;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AndroidPlatform$queryConnectionOwner$2(this.this$0, this.$conn, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AndroidPlatform$queryConnectionOwner$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x0166  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) throws java.net.UnknownHostException {
        /*
            Method dump skipped, instruction units count: 608
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.core.AndroidPlatform$queryConnectionOwner$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
