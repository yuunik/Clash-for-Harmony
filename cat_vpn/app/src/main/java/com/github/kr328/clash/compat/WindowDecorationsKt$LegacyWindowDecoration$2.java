package com.github.kr328.clash.compat;

import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.runtime.Composer;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class WindowDecorationsKt$LegacyWindowDecoration$2 extends Lambda implements Function2 {
    public final /* synthetic */ int $$changed;
    public final /* synthetic */ Object $content;
    public final /* synthetic */ boolean $isDark;
    public final /* synthetic */ int $r8$classId = 1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WindowDecorationsKt$LegacyWindowDecoration$2(TextFieldSelectionManager textFieldSelectionManager, boolean z, int i) {
        super(2);
        this.$content = textFieldSelectionManager;
        this.$isDark = z;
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
    public WindowDecorationsKt$LegacyWindowDecoration$2(boolean z, Function2 function2, int i) {
        super(2);
        this.$isDark = z;
        this.$content = function2;
        this.$$changed = i;
    }

    public final void invoke(Composer composer, int i) {
        int i2 = this.$r8$classId;
        boolean z = this.$isDark;
        int i3 = this.$$changed;
        Object obj = this.$content;
        switch (i2) {
            case 0:
                ResultKt.LegacyWindowDecoration(z, (Function2) obj, composer, _UtilKt.updateChangedFlags(i3 | 1));
                break;
            default:
                _UtilKt.access$SelectionToolbarAndHandles((TextFieldSelectionManager) obj, z, composer, _UtilKt.updateChangedFlags(i3 | 1));
                break;
        }
    }
}
