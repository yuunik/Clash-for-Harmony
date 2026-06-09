package androidx.compose.ui.node;

import androidx.compose.foundation.MagnifierKt$magnifier$4;
import androidx.compose.ui.ActualKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.layout.AlignmentLine;
import androidx.compose.ui.layout.AlignmentLineKt;
import androidx.compose.ui.layout.HorizontalAlignmentLine;
import androidx.compose.ui.unit.IntOffset;
import java.util.HashMap;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.UnsignedKt;
import kotlin.collections.MapsKt___MapsJvmKt;

/* JADX INFO: loaded from: classes.dex */
public abstract class AlignmentLines {
    public final AlignmentLinesOwner alignmentLinesOwner;
    public boolean previousUsedDuringParentLayout;
    public AlignmentLinesOwner queryOwner;
    public boolean usedByModifierLayout;
    public boolean usedByModifierMeasurement;
    public boolean usedDuringParentLayout;
    public boolean usedDuringParentMeasurement;
    public boolean dirty = true;
    public final HashMap alignmentLineMap = new HashMap();

    public AlignmentLines(AlignmentLinesOwner alignmentLinesOwner) {
        this.alignmentLinesOwner = alignmentLinesOwner;
    }

    public static final void access$addAlignmentLine(AlignmentLines alignmentLines, AlignmentLine alignmentLine, int i, NodeCoordinator nodeCoordinator) {
        int i2;
        alignmentLines.getClass();
        while (true) {
            float f = i;
            long jOffset = ActualKt.Offset(f, f);
            do {
                i2 = ((LookaheadAlignmentLines) alignmentLines).$r8$classId;
                switch (i2) {
                    case 0:
                        long j = nodeCoordinator.lookaheadDelegate.position;
                        jOffset = Offset.m206plusMKHz9U(ActualKt.Offset((int) (j >> 32), IntOffset.m464getYimpl(j)), jOffset);
                        break;
                    default:
                        jOffset = nodeCoordinator.m377toParentPositionMKHz9U(jOffset);
                        break;
                }
                nodeCoordinator = nodeCoordinator.wrappedBy;
                if (UnsignedKt.areEqual(nodeCoordinator, alignmentLines.alignmentLinesOwner.getInnerCoordinator())) {
                    int iRoundToInt = ResultKt.roundToInt(alignmentLine instanceof HorizontalAlignmentLine ? Offset.m204getYimpl(jOffset) : Offset.m203getXimpl(jOffset));
                    HashMap map = alignmentLines.alignmentLineMap;
                    if (map.containsKey(alignmentLine)) {
                        int iIntValue = ((Number) MapsKt___MapsJvmKt.getValue(alignmentLine, map)).intValue();
                        HorizontalAlignmentLine horizontalAlignmentLine = AlignmentLineKt.FirstBaseline;
                        iRoundToInt = ((Number) alignmentLine.merger.invoke(Integer.valueOf(iIntValue), Integer.valueOf(iRoundToInt))).intValue();
                    }
                    map.put(alignmentLine, Integer.valueOf(iRoundToInt));
                    return;
                }
            } while (!alignmentLines.getAlignmentLinesMap(nodeCoordinator).containsKey(alignmentLine));
            switch (i2) {
                case 0:
                    i = nodeCoordinator.lookaheadDelegate.get(alignmentLine);
                    break;
                default:
                    i = nodeCoordinator.get(alignmentLine);
                    break;
            }
        }
    }

    public abstract Map getAlignmentLinesMap(NodeCoordinator nodeCoordinator);

    public final boolean getQueried$ui_release() {
        return this.usedDuringParentMeasurement || this.previousUsedDuringParentLayout || this.usedByModifierMeasurement || this.usedByModifierLayout;
    }

    public final boolean getRequired$ui_release() {
        recalculateQueryOwner();
        return this.queryOwner != null;
    }

    public final void onAlignmentsChanged() {
        this.dirty = true;
        AlignmentLinesOwner alignmentLinesOwner = this.alignmentLinesOwner;
        AlignmentLinesOwner parentAlignmentLinesOwner = alignmentLinesOwner.getParentAlignmentLinesOwner();
        if (parentAlignmentLinesOwner == null) {
            return;
        }
        if (this.usedDuringParentMeasurement) {
            parentAlignmentLinesOwner.requestMeasure();
        } else if (this.previousUsedDuringParentLayout || this.usedDuringParentLayout) {
            parentAlignmentLinesOwner.requestLayout();
        }
        if (this.usedByModifierMeasurement) {
            alignmentLinesOwner.requestMeasure();
        }
        if (this.usedByModifierLayout) {
            parentAlignmentLinesOwner.requestLayout();
        }
        parentAlignmentLinesOwner.getAlignmentLines().onAlignmentsChanged();
    }

    public final void recalculate() {
        HashMap map = this.alignmentLineMap;
        map.clear();
        MagnifierKt$magnifier$4.AnonymousClass3 anonymousClass3 = new MagnifierKt$magnifier$4.AnonymousClass3(29, this);
        AlignmentLinesOwner alignmentLinesOwner = this.alignmentLinesOwner;
        alignmentLinesOwner.forEachChildAlignmentLinesOwner(anonymousClass3);
        map.putAll(getAlignmentLinesMap(alignmentLinesOwner.getInnerCoordinator()));
        this.dirty = false;
    }

    public final void recalculateQueryOwner() {
        LookaheadAlignmentLines alignmentLines;
        LookaheadAlignmentLines alignmentLines2;
        boolean queried$ui_release = getQueried$ui_release();
        AlignmentLinesOwner alignmentLinesOwner = this.alignmentLinesOwner;
        if (!queried$ui_release) {
            AlignmentLinesOwner parentAlignmentLinesOwner = alignmentLinesOwner.getParentAlignmentLinesOwner();
            if (parentAlignmentLinesOwner == null) {
                return;
            }
            alignmentLinesOwner = parentAlignmentLinesOwner.getAlignmentLines().queryOwner;
            if (alignmentLinesOwner == null || !alignmentLinesOwner.getAlignmentLines().getQueried$ui_release()) {
                AlignmentLinesOwner alignmentLinesOwner2 = this.queryOwner;
                if (alignmentLinesOwner2 == null || alignmentLinesOwner2.getAlignmentLines().getQueried$ui_release()) {
                    return;
                }
                AlignmentLinesOwner parentAlignmentLinesOwner2 = alignmentLinesOwner2.getParentAlignmentLinesOwner();
                if (parentAlignmentLinesOwner2 != null && (alignmentLines2 = parentAlignmentLinesOwner2.getAlignmentLines()) != null) {
                    alignmentLines2.recalculateQueryOwner();
                }
                AlignmentLinesOwner parentAlignmentLinesOwner3 = alignmentLinesOwner2.getParentAlignmentLinesOwner();
                alignmentLinesOwner = (parentAlignmentLinesOwner3 == null || (alignmentLines = parentAlignmentLinesOwner3.getAlignmentLines()) == null) ? null : alignmentLines.queryOwner;
            }
        }
        this.queryOwner = alignmentLinesOwner;
    }
}
