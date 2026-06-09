package com.github.kr328.clash.app.main.proxy;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.github.kr328.clash.app.api.Sessions$ProviderDescriptor;
import com.github.kr328.clash.app.main.proxy.layout.LayoutHints;
import com.github.kr328.clash.app.main.proxy.layout.ProxyListLayoutState;
import com.github.kr328.clash.app.main.proxy.vm.UIViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import okio.Okio;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class ProxyKt$GroupListLayout$2 extends Lambda implements Function2 {
    public final /* synthetic */ int $$changed;
    public final /* synthetic */ Function2 $content;
    public final /* synthetic */ Object $hints;
    public final /* synthetic */ Object $model;
    public final /* synthetic */ int $r8$classId = 0;
    public final /* synthetic */ Function1 $setVisible;
    public final /* synthetic */ Object $state;
    public final /* synthetic */ boolean $visible;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProxyKt$GroupListLayout$2(UIViewModel uIViewModel, boolean z, Function1 function1, ProxyListLayoutState proxyListLayoutState, LayoutHints layoutHints, Function2 function2, int i) {
        super(2);
        this.$model = uIViewModel;
        this.$visible = z;
        this.$setVisible = function1;
        this.$state = proxyListLayoutState;
        this.$hints = layoutHints;
        this.$content = function2;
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProxyKt$GroupListLayout$2(Function2 function2, Function2 function22, Function1 function1, Sessions$ProviderDescriptor sessions$ProviderDescriptor, Modifier modifier, boolean z, int i) {
        super(2);
        this.$content = function2;
        this.$model = function22;
        this.$setVisible = function1;
        this.$state = sessions$ProviderDescriptor;
        this.$hints = modifier;
        this.$visible = z;
        this.$$changed = i;
    }

    public final void invoke(Composer composer, int i) {
        int i2 = this.$r8$classId;
        int i3 = this.$$changed;
        Object obj = this.$hints;
        Object obj2 = this.$state;
        Object obj3 = this.$model;
        switch (i2) {
            case 0:
                Okio.access$GroupListLayout((UIViewModel) obj3, this.$visible, this.$setVisible, (ProxyListLayoutState) obj2, (LayoutHints) obj, this.$content, composer, _UtilKt.updateChangedFlags(i3 | 1));
                break;
            default:
                Okio.access$ProviderController(this.$content, (Function2) obj3, this.$setVisible, (Sessions$ProviderDescriptor) obj2, (Modifier) obj, this.$visible, composer, _UtilKt.updateChangedFlags(i3 | 1));
                break;
        }
    }
}
