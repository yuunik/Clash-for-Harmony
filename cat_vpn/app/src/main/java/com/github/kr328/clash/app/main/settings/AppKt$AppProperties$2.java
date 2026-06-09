package com.github.kr328.clash.app.main.settings;

import androidx.compose.runtime.Composer;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import okio.Okio;
import okio.Utf8;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class AppKt$AppProperties$2 extends Lambda implements Function2 {
    public final /* synthetic */ int $$changed;
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ ViewModel $vm;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ AppKt$AppProperties$2(ViewModel viewModel, int i, int i2) {
        super(2);
        this.$r8$classId = i2;
        this.$vm = viewModel;
        this.$$changed = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        Unit unit = Unit.INSTANCE;
        switch (this.$r8$classId) {
            case 0:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            case 1:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            case 2:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            case 3:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            case 4:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            case 5:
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
        ViewModel viewModel = this.$vm;
        int i3 = this.$$changed;
        switch (i2) {
            case 0:
                ResultKt.AppProperties(viewModel, composer, _UtilKt.updateChangedFlags(i3 | 1));
                break;
            case 1:
                _UtilKt.InboundsProperties(viewModel, composer, _UtilKt.updateChangedFlags(i3 | 1));
                break;
            case 2:
                ResultKt.Launching(viewModel, composer, _UtilKt.updateChangedFlags(i3 | 1));
                break;
            case 3:
                ResultKt.access$RunAsManagerPage(viewModel, composer, _UtilKt.updateChangedFlags(i3 | 1));
                break;
            case 4:
                ResultKt.access$ShizukuManagePager(viewModel, composer, _UtilKt.updateChangedFlags(i3 | 1));
                break;
            case 5:
                Okio.NetworkProperties(viewModel, composer, _UtilKt.updateChangedFlags(i3 | 1));
                break;
            default:
                Utf8.ProfileProperties(viewModel, composer, _UtilKt.updateChangedFlags(i3 | 1));
                break;
        }
    }
}
