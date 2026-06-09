package com.github.kr328.clash.app.pref;

import com.github.kr328.clash.app.util.FlowsKt$unwrap$1;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
public final class Property$asStateFlow$1$collect$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ FlowsKt$unwrap$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Property$asStateFlow$1$collect$1(FlowsKt$unwrap$1 flowsKt$unwrap$1, Continuation continuation) {
        super(continuation);
        this.this$0 = flowsKt$unwrap$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.collect(null, this);
    }
}
