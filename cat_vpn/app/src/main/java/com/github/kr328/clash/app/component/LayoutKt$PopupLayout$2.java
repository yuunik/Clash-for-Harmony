package com.github.kr328.clash.app.component;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import okio.Okio;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class LayoutKt$PopupLayout$2 extends Lambda implements Function2 {
    public final /* synthetic */ int $$changed;
    public final /* synthetic */ int $$default;
    public final /* synthetic */ Function3 $content;
    public final /* synthetic */ Modifier $modifier;
    public final /* synthetic */ Function2 $negativeButton;
    public final /* synthetic */ Function2 $positiveButton;
    public final /* synthetic */ int $r8$classId = 0;
    public final /* synthetic */ Function2 $title;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LayoutKt$PopupLayout$2(Function2 function2, Modifier modifier, Function2 function22, Function2 function23, Function3 function3, int i, int i2) {
        super(2);
        this.$title = function2;
        this.$modifier = modifier;
        this.$positiveButton = function22;
        this.$negativeButton = function23;
        this.$content = function3;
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LayoutKt$PopupLayout$2(Function2 function2, Function2 function22, Function2 function23, Modifier modifier, Function3 function3, int i, int i2) {
        super(2);
        this.$title = function2;
        this.$positiveButton = function22;
        this.$negativeButton = function23;
        this.$modifier = modifier;
        this.$content = function3;
        this.$$changed = i;
        this.$$default = i2;
    }

    public final void invoke(Composer composer, int i) {
        int i2 = this.$r8$classId;
        int i3 = this.$$changed;
        switch (i2) {
            case 0:
                Function2 function2 = this.$title;
                Okio.PopupLayout(_UtilKt.updateChangedFlags(i3 | 1), this.$$default, composer, this.$modifier, function2, this.$positiveButton, this.$negativeButton, this.$content);
                break;
            default:
                Function2 function22 = this.$title;
                Function2 function23 = this.$positiveButton;
                Function2 function24 = this.$negativeButton;
                Okio.SubpageLayout(_UtilKt.updateChangedFlags(i3 | 1), this.$$default, composer, this.$modifier, function22, function23, function24, this.$content);
                break;
        }
    }
}
