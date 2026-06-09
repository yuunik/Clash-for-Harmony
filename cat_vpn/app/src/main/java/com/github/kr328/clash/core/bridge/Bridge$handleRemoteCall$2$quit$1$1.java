package com.github.kr328.clash.core.bridge;

import com.github.kr328.clash.core.bridge.Message;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.JobSupport;

/* JADX INFO: loaded from: classes.dex */
public final class Bridge$handleRemoteCall$2$quit$1$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Deferred $job;
    public /* synthetic */ Object L$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Bridge$handleRemoteCall$2$quit$1$1(Deferred deferred, Continuation continuation) {
        super(2, continuation);
        this.$job = deferred;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        Bridge$handleRemoteCall$2$quit$1$1 bridge$handleRemoteCall$2$quit$1$1 = new Bridge$handleRemoteCall$2$quit$1$1(this.$job, continuation);
        bridge$handleRemoteCall$2$quit$1$1.L$0 = obj;
        return bridge$handleRemoteCall$2$quit$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((Bridge$handleRemoteCall$2$quit$1$1) create((Message) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ResultKt.throwOnFailure(obj);
        Message message = (Message) this.L$0;
        if (message.type == Message.Type.Cancel) {
            ((JobSupport) this.$job).cancel(null);
            return Boolean.FALSE;
        }
        throw new IllegalStateException("Unexpected " + message.type);
    }
}
