package com.github.kr328.clash.app.main.proxy;

import androidx.compose.runtime.Composer;
import com.github.kr328.clash.app.main.proxy.layout.LayoutHints;
import com.github.kr328.clash.app.main.proxy.layout.ProxyListLayoutState;
import com.github.kr328.clash.app.main.proxy.vm.UIViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import okio.Okio;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class ProxyKt$GroupList$2 extends Lambda implements Function2 {
    public final /* synthetic */ int $$changed;
    public final /* synthetic */ LayoutHints $hints;
    public final /* synthetic */ UIViewModel $model;
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ ProxyListLayoutState $state;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ProxyKt$GroupList$2(UIViewModel uIViewModel, ProxyListLayoutState proxyListLayoutState, LayoutHints layoutHints, int i, int i2) {
        super(2);
        this.$r8$classId = i2;
        this.$model = uIViewModel;
        this.$state = proxyListLayoutState;
        this.$hints = layoutHints;
        this.$$changed = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        Unit unit = Unit.INSTANCE;
        switch (this.$r8$classId) {
            case 0:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            default:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
        }
        return unit;
    }

    public final void invoke(Composer composer, int i) {
        int i2 = this.$r8$classId;
        LayoutHints layoutHints = this.$hints;
        ProxyListLayoutState proxyListLayoutState = this.$state;
        UIViewModel uIViewModel = this.$model;
        int i3 = this.$$changed;
        switch (i2) {
            case 0:
                Okio.access$GroupList(uIViewModel, proxyListLayoutState, layoutHints, composer, _UtilKt.updateChangedFlags(i3 | 1));
                break;
            default:
                Okio.access$ProxyList(uIViewModel, proxyListLayoutState, layoutHints, composer, _UtilKt.updateChangedFlags(i3 | 1));
                break;
        }
    }
}
