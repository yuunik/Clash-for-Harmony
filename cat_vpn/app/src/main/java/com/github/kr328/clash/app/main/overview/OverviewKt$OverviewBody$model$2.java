package com.github.kr328.clash.app.main.overview;

import com.github.kr328.clash.app.vm.ViewModelContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class OverviewKt$OverviewBody$model$2 extends FunctionReferenceImpl implements Function1 {
    public static final OverviewKt$OverviewBody$model$2 INSTANCE = new OverviewKt$OverviewBody$model$2();

    public OverviewKt$OverviewBody$model$2() {
        super(1, ViewModel.class, "<init>", "<init>(Lcom/github/kr328/clash/app/vm/ViewModelContext;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return new ViewModel((ViewModelContext) obj);
    }
}
