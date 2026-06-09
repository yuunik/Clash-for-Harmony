package com.github.kr328.clash.app.main;

import com.github.kr328.clash.app.main.proxy.vm.DataViewModel;
import com.github.kr328.clash.app.vm.ViewModelContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MainPageKt$MainPage$2$1$proxyData$2 extends FunctionReferenceImpl implements Function1 {
    public static final MainPageKt$MainPage$2$1$proxyData$2 INSTANCE = new MainPageKt$MainPage$2$1$proxyData$2();

    public MainPageKt$MainPage$2$1$proxyData$2() {
        super(1, DataViewModel.class, "<init>", "<init>(Lcom/github/kr328/clash/app/vm/ViewModelContext;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return new DataViewModel((ViewModelContext) obj);
    }
}
