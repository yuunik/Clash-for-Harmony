package com.github.kr328.clash.app.component;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class WarningKt$Warning$2 extends Lambda implements Function2 {
    public final /* synthetic */ int $$changed;
    public final /* synthetic */ int $$default;
    public final /* synthetic */ Modifier $modifier;
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Function2 $text;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ WarningKt$Warning$2(Modifier modifier, Function2 function2, int i, int i2, int i3) {
        super(2);
        this.$r8$classId = i3;
        this.$modifier = modifier;
        this.$text = function2;
        this.$$changed = i;
        this.$$default = i2;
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
            default:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
        }
        return unit;
    }

    public final void invoke(Composer composer, int i) {
        int i2 = this.$r8$classId;
        Function2 function2 = this.$text;
        Modifier modifier = this.$modifier;
        int i3 = this.$$default;
        int i4 = this.$$changed;
        switch (i2) {
            case 0:
                ResultKt.Warning(modifier, function2, composer, _UtilKt.updateChangedFlags(i4 | 1), i3);
                break;
            case 1:
                ResultKt.SimpleLayout(modifier, function2, composer, _UtilKt.updateChangedFlags(i4 | 1), i3);
                break;
            default:
                LayoutKt.SubcomposeLayout(modifier, function2, composer, _UtilKt.updateChangedFlags(i4 | 1), i3);
                break;
        }
    }
}
