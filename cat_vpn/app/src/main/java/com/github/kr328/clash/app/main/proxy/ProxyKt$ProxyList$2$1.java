package com.github.kr328.clash.app.main.proxy;

import com.github.kr328.clash.app.main.proxy.vm.DataViewModel;
import com.github.kr328.clash.app.main.proxy.vm.UIViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class ProxyKt$ProxyList$2$1 extends Lambda implements Function0 {
    public final /* synthetic */ DataViewModel.Group $it;
    public final /* synthetic */ UIViewModel $model;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ProxyKt$ProxyList$2$1(UIViewModel uIViewModel, DataViewModel.Group group, int i) {
        super(0);
        this.$r8$classId = i;
        this.$model = uIViewModel;
        this.$it = group;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* bridge */ /* synthetic */ Object invoke() {
        Unit unit = Unit.INSTANCE;
        switch (this.$r8$classId) {
            case 0:
                m529invoke();
                break;
            case 1:
                m529invoke();
                break;
            case 2:
                m529invoke();
                break;
            default:
                m529invoke();
                break;
        }
        return unit;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m529invoke() {
        int i = this.$r8$classId;
        DataViewModel.Group group = this.$it;
        UIViewModel uIViewModel = this.$model;
        switch (i) {
            case 0:
                uIViewModel.setVisible(group, !uIViewModel.isVisible(group));
                break;
            case 1:
                uIViewModel.urlTest(group);
                break;
            case 2:
                uIViewModel.setVisible(group, !uIViewModel.isVisible(group));
                break;
            default:
                uIViewModel.urlTest(group);
                break;
        }
    }
}
