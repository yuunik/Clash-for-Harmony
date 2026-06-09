package com.github.kr328.clash.app.main.proxy.vm;

import com.github.kr328.clash.app.api.Events;
import com.github.kr328.clash.app.main.proxy.vm.DataViewModel;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
public final class DataViewModel$2$1$1$emit$1 extends ContinuationImpl {
    public DataViewModel.AnonymousClass2.AnonymousClass1.C00211 L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ DataViewModel.AnonymousClass2.AnonymousClass1.C00211 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataViewModel$2$1$1$emit$1(DataViewModel.AnonymousClass2.AnonymousClass1.C00211 c00211, Continuation continuation) {
        super(continuation);
        this.this$0 = c00211;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit((Events.Event) null, (Continuation) this);
    }
}
