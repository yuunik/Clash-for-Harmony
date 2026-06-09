package com.github.kr328.clash.app.util;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.StartedLazily;

/* JADX INFO: loaded from: classes.dex */
public final class APIKt$subscribe$1$invokeSuspend$$inlined$filter$1$2$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ StartedLazily.AnonymousClass1.C00251 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public APIKt$subscribe$1$invokeSuspend$$inlined$filter$1$2$1(StartedLazily.AnonymousClass1.C00251 c00251, Continuation continuation) {
        super(continuation);
        this.this$0 = c00251;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit((Object) null, this);
    }
}
