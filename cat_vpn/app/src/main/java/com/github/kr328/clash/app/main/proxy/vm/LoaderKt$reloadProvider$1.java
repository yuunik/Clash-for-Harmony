package com.github.kr328.clash.app.main.proxy.vm;

import com.github.kr328.clash.app.main.proxy.vm.DataViewModel;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class LoaderKt$reloadProvider$1 extends ContinuationImpl {
    public DataViewModel.Provider L$0;
    public DataViewModel.Provider L$1;
    public int label;
    public /* synthetic */ Object result;

    public LoaderKt$reloadProvider$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return _UtilKt.reloadProvider(null, null, this);
    }
}
