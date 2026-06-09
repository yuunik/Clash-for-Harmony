package com.github.kr328.clash.app.main.settings;

import com.github.kr328.clash.app.pref.ColorMode;
import com.github.kr328.clash.app.pref.PropertiesKt;
import com.github.kr328.clash.app.pref.StoreProvider;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt___MapsJvmKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class AppKt$AppProperties$1$2$1 extends Lambda implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ ViewModel $vm;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ AppKt$AppProperties$1$2$1(ViewModel viewModel, int i) {
        super(1);
        this.$r8$classId = i;
        this.$vm = viewModel;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Unit unit = Unit.INSTANCE;
        int i = this.$r8$classId;
        ViewModel viewModel = this.$vm;
        switch (i) {
            case 0:
                StoreProvider storeProvider = viewModel.context.store;
                PropertiesKt.PropColorMode.put(storeProvider, (ColorMode) obj);
                break;
            default:
                Map map = MapsKt___MapsJvmKt.toMap((List) obj);
                viewModel.getClass();
                Sui.launch$default(viewModel, null, 0, new ViewModel$setHosts$1(viewModel, map, null), 3);
                break;
        }
        return unit;
    }
}
