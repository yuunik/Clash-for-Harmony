package com.github.kr328.clash.app.main.overview;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class ComponentsKt$FilledBlock$2 extends Lambda implements Function2 {
    public final /* synthetic */ int $$changed;
    public final /* synthetic */ int $$default;
    public final /* synthetic */ Function2 $content;
    public final /* synthetic */ float $horizontalPadding;
    public final /* synthetic */ Modifier $modifier;
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ float $verticalPadding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ComponentsKt$FilledBlock$2(Modifier modifier, float f, float f2, Function2 function2, int i, int i2, int i3) {
        super(2);
        this.$r8$classId = i3;
        this.$modifier = modifier;
        this.$horizontalPadding = f;
        this.$verticalPadding = f2;
        this.$content = function2;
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
            default:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
        }
        return unit;
    }

    public final void invoke(Composer composer, int i) {
        int i2 = this.$r8$classId;
        int i3 = this.$$changed;
        switch (i2) {
            case 0:
                _UtilKt.m647FilledBlockdjqsMU(this.$modifier, this.$horizontalPadding, this.$verticalPadding, this.$content, composer, _UtilKt.updateChangedFlags(i3 | 1), this.$$default);
                break;
            default:
                _UtilKt.m650OutlineBlockdjqsMU(this.$modifier, this.$horizontalPadding, this.$verticalPadding, this.$content, composer, _UtilKt.updateChangedFlags(i3 | 1), this.$$default);
                break;
        }
    }
}
