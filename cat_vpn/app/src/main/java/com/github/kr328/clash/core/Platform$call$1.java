package com.github.kr328.clash.core;

import com.google.flatbuffers.FlatBufferBuilder;
import kotlin.UnsignedKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
public final class Platform$call$1 extends ContinuationImpl {
    public FlatBufferBuilder L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ UnsignedKt this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Platform$call$1(UnsignedKt unsignedKt, Continuation continuation) {
        super(continuation);
        this.this$0 = unsignedKt;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return UnsignedKt.call$suspendImpl(this.this$0, 0, null, null, this);
    }
}
