package com.github.kr328.clash.app.component;

import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.ui.ActualKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.vector.VectorGroup;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class LayoutKt$SubpageLayout$1$2$1 extends Lambda implements Function2 {
    public final /* synthetic */ int $$changed;
    public final /* synthetic */ int $$dirty;
    public final /* synthetic */ Object $content;
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object $this_Box;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LayoutKt$SubpageLayout$1$2$1(Modifier modifier, Function3 function3, int i, int i2) {
        super(2);
        this.$r8$classId = 3;
        this.$this_Box = modifier;
        this.$content = function3;
        this.$$changed = i;
        this.$$dirty = i2;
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
            default:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
        }
        return unit;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LayoutKt$SubpageLayout$1$2$1(Object obj, Object obj2, int i, int i2, int i3) {
        super(2);
        this.$r8$classId = i3;
        this.$content = obj;
        this.$this_Box = obj2;
        this.$$changed = i;
        this.$$dirty = i2;
    }

    public final void invoke(Composer composer, int i) {
        int i2 = this.$r8$classId;
        int i3 = this.$$dirty;
        int i4 = this.$$changed;
        Object obj = this.$this_Box;
        Object obj2 = this.$content;
        switch (i2) {
            case 0:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl = (ComposerImpl) composer;
                    if (composerImpl.getSkipping()) {
                        composerImpl.skipToGroupEnd();
                    }
                }
                ((Function3) obj2).invoke((BoxScope) obj, composer, Integer.valueOf((i4 & 14) | ((i3 >> 9) & 112)));
                break;
            case 1:
                ResultKt.RenderVectorGroup((VectorGroup) obj2, (Map) obj, composer, _UtilKt.updateChangedFlags(i4 | 1), i3);
                break;
            case 2:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl2 = (ComposerImpl) composer;
                    if (composerImpl2.getSkipping()) {
                        composerImpl2.skipToGroupEnd();
                    }
                }
                ((Function3) obj2).invoke((RowScope) obj, composer, Integer.valueOf((i4 & 14) | ((i3 >> 9) & 112)));
                break;
            default:
                ActualKt.Screen((Modifier) obj, (Function3) obj2, composer, _UtilKt.updateChangedFlags(i4 | 1), i3);
                break;
        }
    }
}
