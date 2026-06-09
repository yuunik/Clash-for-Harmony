package com.github.kr328.clash.app.main.profiles.editor;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.ui.ActualKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.node.NodeCoordinator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class BasicKt$BasicPage$1 extends Lambda implements Function2 {
    public final /* synthetic */ int $$dirty;
    public final /* synthetic */ Function1 $action;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ BasicKt$BasicPage$1(int i, int i2, Function1 function1) {
        super(2);
        this.$r8$classId = i2;
        this.$action = function1;
        this.$$dirty = i;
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
        Function1 function1 = this.$action;
        switch (i2) {
            case 0:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl = (ComposerImpl) composer;
                    if (composerImpl.getSkipping()) {
                        composerImpl.skipToGroupEnd();
                    }
                }
                ComposerImpl composerImpl2 = (ComposerImpl) composer;
                composerImpl2.startReplaceableGroup(1157296644);
                boolean zChanged = composerImpl2.changed(function1);
                Object objNextSlot = composerImpl2.nextSlot();
                if (zChanged || objNextSlot == Alignment.Companion.Empty) {
                    objNextSlot = new NodeCoordinator.C00361(1, function1);
                    composerImpl2.updateValue(objNextSlot);
                }
                composerImpl2.end(false);
                ActualKt.OutlinedButton((Function0) objNextSlot, null, false, null, null, null, null, null, null, ComposableSingletons$BasicKt.f77lambda2, composerImpl2, 805306368, 510);
                break;
            default:
                ResultKt.access$ListenerStatus(function1, composer, _UtilKt.updateChangedFlags(this.$$dirty | 1));
                break;
        }
    }
}
