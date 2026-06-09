package androidx.compose.ui.node;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class LookaheadAlignmentLines extends AlignmentLines {
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LookaheadAlignmentLines(AlignmentLinesOwner alignmentLinesOwner, int i) {
        super(alignmentLinesOwner);
        this.$r8$classId = i;
        if (i != 1) {
        } else {
            super(alignmentLinesOwner);
        }
    }

    @Override // androidx.compose.ui.node.AlignmentLines
    public final Map getAlignmentLinesMap(NodeCoordinator nodeCoordinator) {
        switch (this.$r8$classId) {
            case 0:
                return nodeCoordinator.lookaheadDelegate.getMeasureResult$ui_release().getAlignmentLines();
            default:
                return nodeCoordinator.getMeasureResult$ui_release().getAlignmentLines();
        }
    }
}
