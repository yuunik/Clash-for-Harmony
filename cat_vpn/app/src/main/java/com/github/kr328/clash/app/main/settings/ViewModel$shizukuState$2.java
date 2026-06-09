package com.github.kr328.clash.app.main.settings;

import com.github.kr328.clash.RemoteClash;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class ViewModel$shizukuState$2 extends Lambda implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ ViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ViewModel$shizukuState$2(ViewModel viewModel, int i) {
        super(0);
        this.$r8$classId = i;
        this.this$0 = viewModel;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return invoke();
            case 1:
                ViewModel viewModel = this.this$0;
                viewModel.getClass();
                Sui.launch$default(viewModel, null, 0, new ViewModel$requestShizukPermission$1(viewModel, null), 3);
                return Unit.INSTANCE;
            default:
                return invoke();
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public final ReadonlyStateFlow invoke() {
        int i = this.$r8$classId;
        ViewModel viewModel = this.this$0;
        switch (i) {
            case 0:
                return ((RemoteClash) viewModel.context.core).shizuku.state;
            default:
                ((RemoteClash) viewModel.context.core).getClass();
                throw new IllegalArgumentException("not implement");
        }
    }
}
