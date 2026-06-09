package com.github.kr328.clash.app.api;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
public final class Sessions$getProviders$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ General this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Sessions$getProviders$1(General general, Continuation continuation) {
        super(continuation);
        this.this$0 = general;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getProviders(null, this);
    }
}
