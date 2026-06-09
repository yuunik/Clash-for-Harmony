package androidx.compose.ui.node;

import androidx.compose.ui.layout.Placeable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class LayoutNodeLayoutDelegate$performMeasure$2 extends Lambda implements Function0 {
    public final /* synthetic */ long $constraints;
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ LayoutNodeLayoutDelegate this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LayoutNodeLayoutDelegate$performMeasure$2(LayoutNodeLayoutDelegate layoutNodeLayoutDelegate, long j, int i) {
        super(0);
        this.$r8$classId = i;
        this.this$0 = layoutNodeLayoutDelegate;
        this.$constraints = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* bridge */ /* synthetic */ Object invoke() {
        Unit unit = Unit.INSTANCE;
        switch (this.$r8$classId) {
            case 0:
                m362invoke();
                break;
            case 1:
                m362invoke();
                break;
            default:
                m362invoke();
                break;
        }
        return unit;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m362invoke() {
        int i = this.$r8$classId;
        long j = this.$constraints;
        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = this.this$0;
        switch (i) {
            case 0:
                layoutNodeLayoutDelegate.getOuterCoordinator().mo333measureBRTryo0(j);
                break;
            case 1:
                Placeable.PlacementScope.m345place70tqf50(layoutNodeLayoutDelegate.getOuterCoordinator().lookaheadDelegate, j, 0.0f);
                break;
            default:
                layoutNodeLayoutDelegate.getOuterCoordinator().lookaheadDelegate.mo333measureBRTryo0(j);
                break;
        }
    }
}
