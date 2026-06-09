package com.github.kr328.clash.app.main.profiles;

import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import java.util.List;
import java.util.UUID;
import kotlin.Function;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class ListKt$ProfilesList$2 extends Lambda implements Function2 {
    public final /* synthetic */ int $$changed;
    public final /* synthetic */ Object $activeId;
    public final /* synthetic */ int $grids;
    public final /* synthetic */ float $itemHeight;
    public final /* synthetic */ Object $onClick;
    public final /* synthetic */ Object $onMenuClick;
    public final /* synthetic */ Function $onNewClick;
    public final /* synthetic */ Object $profiles;
    public final /* synthetic */ int $r8$classId = 1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ListKt$ProfilesList$2(Modifier modifier, float f, PaddingValuesImpl paddingValuesImpl, Function2 function2, Function2 function22, Function3 function3, int i, int i2) {
        super(2);
        this.$onClick = modifier;
        this.$itemHeight = f;
        this.$onMenuClick = paddingValuesImpl;
        this.$onNewClick = function2;
        this.$profiles = function22;
        this.$activeId = function3;
        this.$grids = i;
        this.$$changed = i2;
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
    public ListKt$ProfilesList$2(Function1 function1, Function1 function12, Function0 function0, List list, UUID uuid, float f, int i, int i2) {
        super(2);
        this.$onClick = function1;
        this.$onMenuClick = function12;
        this.$onNewClick = function0;
        this.$profiles = list;
        this.$activeId = uuid;
        this.$itemHeight = f;
        this.$grids = i;
        this.$$changed = i2;
    }

    public final void invoke(Composer composer, int i) {
        int i2 = this.$r8$classId;
        Object obj = this.$activeId;
        Object obj2 = this.$profiles;
        Function function = this.$onNewClick;
        Object obj3 = this.$onMenuClick;
        Object obj4 = this.$onClick;
        switch (i2) {
            case 0:
                ListKt.m523access$ProfilesListHYR8e34((Function1) obj4, (Function1) obj3, (Function0) function, (List) obj2, (UUID) obj, this.$itemHeight, this.$grids, composer, _UtilKt.updateChangedFlags(this.$$changed | 1));
                break;
            default:
                _UtilKt.m649MeasuredLayoutHintsRfXq3Jk((Modifier) obj4, this.$itemHeight, (PaddingValuesImpl) obj3, (Function2) function, (Function2) obj2, (Function3) obj, composer, _UtilKt.updateChangedFlags(this.$grids | 1), this.$$changed);
                break;
        }
    }
}
