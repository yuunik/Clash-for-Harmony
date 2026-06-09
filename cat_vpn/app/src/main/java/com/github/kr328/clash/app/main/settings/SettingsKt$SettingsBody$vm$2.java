package com.github.kr328.clash.app.main.settings;

import com.github.kr328.clash.app.vm.ViewModelContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SettingsKt$SettingsBody$vm$2 extends FunctionReferenceImpl implements Function1 {
    public static final SettingsKt$SettingsBody$vm$2 INSTANCE = new SettingsKt$SettingsBody$vm$2();

    public SettingsKt$SettingsBody$vm$2() {
        super(1, ViewModel.class, "<init>", "<init>(Lcom/github/kr328/clash/app/vm/ViewModelContext;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return new ViewModel((ViewModelContext) obj);
    }
}
