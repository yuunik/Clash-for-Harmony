package androidx.compose.ui.node;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.AnimationEndReason$EnumUnboxingLocalUtility;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.focus.FocusProperties$exit$1;
import androidx.compose.ui.layout.AlignmentLine;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.platform.AndroidComposeView$semanticsModifier$1;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import java.util.List;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import okhttp3.CertificatePinner$check$1;
import okhttp3.ConnectionPool;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class LayoutNodeLayoutDelegate {
    public int childrenAccessingCoordinatesDuringPlacement;
    public boolean coordinatesAccessedDuringPlacement;
    public final LayoutNode layoutNode;
    public boolean layoutPending;
    public boolean layoutPendingForAlignment;
    public boolean lookaheadLayoutPending;
    public boolean lookaheadLayoutPendingForAlignment;
    public boolean lookaheadMeasurePending;
    public LookaheadPassDelegate lookaheadPassDelegate;
    public boolean measurePending;
    public int layoutState = 5;
    public final MeasurePassDelegate measurePassDelegate = new MeasurePassDelegate();

    public final class LookaheadPassDelegate extends Placeable implements Measurable, AlignmentLinesOwner {
        public boolean duringAlignmentLinesQuery;
        public boolean isPreviouslyPlaced;
        public Constraints lookaheadConstraints;
        public Object parentData;
        public boolean placedOnce;
        public long lastPosition = IntOffset.Zero;
        public boolean isPlaced = true;
        public final LookaheadAlignmentLines alignmentLines = new LookaheadAlignmentLines(this, 0);
        public final MutableVector _childMeasurables = new MutableVector(new Measurable[16]);
        public boolean childMeasurablesDirty = true;
        public boolean parentDataDirty = true;

        public LookaheadPassDelegate() {
            this.parentData = LayoutNodeLayoutDelegate.this.measurePassDelegate.parentData;
        }

        @Override // androidx.compose.ui.node.AlignmentLinesOwner
        public final void forEachChildAlignmentLinesOwner(Function1 function1) {
            List children$ui_release = LayoutNodeLayoutDelegate.this.layoutNode.getChildren$ui_release();
            int size = children$ui_release.size();
            for (int i = 0; i < size; i++) {
                function1.invoke(((LayoutNode) children$ui_release.get(i)).layoutDelegate.lookaheadPassDelegate);
            }
        }

        @Override // androidx.compose.ui.layout.Measured
        public final int get(AlignmentLine alignmentLine) {
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = LayoutNodeLayoutDelegate.this;
            LayoutNode parent$ui_release = layoutNodeLayoutDelegate.layoutNode.getParent$ui_release();
            int i = parent$ui_release != null ? parent$ui_release.layoutDelegate.layoutState : 0;
            LookaheadAlignmentLines lookaheadAlignmentLines = this.alignmentLines;
            if (i == 2) {
                lookaheadAlignmentLines.usedDuringParentMeasurement = true;
            } else {
                LayoutNode parent$ui_release2 = layoutNodeLayoutDelegate.layoutNode.getParent$ui_release();
                if ((parent$ui_release2 != null ? parent$ui_release2.layoutDelegate.layoutState : 0) == 4) {
                    lookaheadAlignmentLines.usedDuringParentLayout = true;
                }
            }
            this.duringAlignmentLinesQuery = true;
            int i2 = layoutNodeLayoutDelegate.getOuterCoordinator().lookaheadDelegate.get(alignmentLine);
            this.duringAlignmentLinesQuery = false;
            return i2;
        }

        @Override // androidx.compose.ui.node.AlignmentLinesOwner
        public final LookaheadAlignmentLines getAlignmentLines() {
            return this.alignmentLines;
        }

        @Override // androidx.compose.ui.node.AlignmentLinesOwner
        public final InnerNodeCoordinator getInnerCoordinator() {
            return LayoutNodeLayoutDelegate.this.layoutNode.nodes.innerCoordinator;
        }

        @Override // androidx.compose.ui.layout.Placeable
        public final int getMeasuredHeight() {
            return LayoutNodeLayoutDelegate.this.getOuterCoordinator().lookaheadDelegate.getMeasuredHeight();
        }

        @Override // androidx.compose.ui.layout.Placeable
        public final int getMeasuredWidth() {
            return LayoutNodeLayoutDelegate.this.getOuterCoordinator().lookaheadDelegate.getMeasuredWidth();
        }

        @Override // androidx.compose.ui.node.AlignmentLinesOwner
        public final AlignmentLinesOwner getParentAlignmentLinesOwner() {
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate;
            LayoutNode parent$ui_release = LayoutNodeLayoutDelegate.this.layoutNode.getParent$ui_release();
            if (parent$ui_release == null || (layoutNodeLayoutDelegate = parent$ui_release.layoutDelegate) == null) {
                return null;
            }
            return layoutNodeLayoutDelegate.lookaheadPassDelegate;
        }

        @Override // androidx.compose.ui.layout.Measured, androidx.compose.ui.layout.IntrinsicMeasurable
        public final Object getParentData() {
            return this.parentData;
        }

        @Override // androidx.compose.ui.node.AlignmentLinesOwner
        public final boolean isPlaced() {
            return this.isPlaced;
        }

        @Override // androidx.compose.ui.node.AlignmentLinesOwner
        public final void layoutChildren() {
            MutableVector mutableVector;
            int i;
            LookaheadAlignmentLines lookaheadAlignmentLines = this.alignmentLines;
            lookaheadAlignmentLines.recalculateQueryOwner();
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = LayoutNodeLayoutDelegate.this;
            boolean z = layoutNodeLayoutDelegate.lookaheadLayoutPending;
            LayoutNode layoutNode = layoutNodeLayoutDelegate.layoutNode;
            if (z && (i = (mutableVector = layoutNode.get_children$ui_release()).size) > 0) {
                Object[] objArr = mutableVector.content;
                int i2 = 0;
                do {
                    LayoutNode layoutNode2 = (LayoutNode) objArr[i2];
                    LayoutNodeLayoutDelegate layoutNodeLayoutDelegate2 = layoutNode2.layoutDelegate;
                    if (layoutNodeLayoutDelegate2.lookaheadMeasurePending && layoutNode2.measuredByParentInLookahead == 1 && layoutNodeLayoutDelegate2.lookaheadPassDelegate.m359remeasureBRTryo0(this.lookaheadConstraints.value)) {
                        layoutNode.requestLookaheadRemeasure$ui_release(false);
                    }
                    i2++;
                } while (i2 < i);
            }
            LookaheadDelegate lookaheadDelegate = getInnerCoordinator().lookaheadDelegate;
            if (layoutNodeLayoutDelegate.lookaheadLayoutPendingForAlignment || (!this.duringAlignmentLinesQuery && !lookaheadDelegate.isPlacingForAlignment && layoutNodeLayoutDelegate.lookaheadLayoutPending)) {
                layoutNodeLayoutDelegate.lookaheadLayoutPending = false;
                int i3 = layoutNodeLayoutDelegate.layoutState;
                layoutNodeLayoutDelegate.layoutState = 4;
                OwnerSnapshotObserver snapshotObserver = Sui.requireOwner(layoutNode).getSnapshotObserver();
                CertificatePinner$check$1 certificatePinner$check$1 = new CertificatePinner$check$1(this, layoutNodeLayoutDelegate, lookaheadDelegate, 7);
                snapshotObserver.getClass();
                snapshotObserver.observeReads$ui_release(layoutNode, layoutNode.mLookaheadScope != null ? snapshotObserver.onCommitAffectingLookaheadLayout : snapshotObserver.onCommitAffectingLayout, certificatePinner$check$1);
                layoutNodeLayoutDelegate.layoutState = i3;
                if (layoutNodeLayoutDelegate.coordinatesAccessedDuringPlacement && lookaheadDelegate.isPlacingForAlignment) {
                    requestLayout();
                }
                layoutNodeLayoutDelegate.lookaheadLayoutPendingForAlignment = false;
            }
            if (lookaheadAlignmentLines.usedDuringParentLayout) {
                lookaheadAlignmentLines.previousUsedDuringParentLayout = true;
            }
            if (lookaheadAlignmentLines.dirty && lookaheadAlignmentLines.getRequired$ui_release()) {
                lookaheadAlignmentLines.recalculate();
            }
        }

        public final void markSubtreeNotPlaced() {
            int i = 0;
            this.isPlaced = false;
            MutableVector mutableVector = LayoutNodeLayoutDelegate.this.layoutNode.get_children$ui_release();
            int i2 = mutableVector.size;
            if (i2 > 0) {
                Object[] objArr = mutableVector.content;
                do {
                    ((LayoutNode) objArr[i]).layoutDelegate.lookaheadPassDelegate.markSubtreeNotPlaced();
                    i++;
                } while (i < i2);
            }
        }

        @Override // androidx.compose.ui.layout.IntrinsicMeasurable
        public final int maxIntrinsicHeight(int i) {
            onIntrinsicsQueried();
            return LayoutNodeLayoutDelegate.this.getOuterCoordinator().lookaheadDelegate.maxIntrinsicHeight(i);
        }

        @Override // androidx.compose.ui.layout.IntrinsicMeasurable
        public final int maxIntrinsicWidth(int i) {
            onIntrinsicsQueried();
            return LayoutNodeLayoutDelegate.this.getOuterCoordinator().lookaheadDelegate.maxIntrinsicWidth(i);
        }

        @Override // androidx.compose.ui.layout.Measurable
        /* JADX INFO: renamed from: measure-BRTryo0 */
        public final Placeable mo333measureBRTryo0(long j) {
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = LayoutNodeLayoutDelegate.this;
            LayoutNode layoutNode = layoutNodeLayoutDelegate.layoutNode;
            LayoutNode parent$ui_release = layoutNode.getParent$ui_release();
            if (parent$ui_release != null) {
                int i = 1;
                boolean z = layoutNode.measuredByParentInLookahead == 3 || layoutNode.canMultiMeasure;
                LayoutNodeLayoutDelegate layoutNodeLayoutDelegate2 = parent$ui_release.layoutDelegate;
                if (!z) {
                    throw new IllegalStateException(("measure() may not be called multiple times on the same Measurable. Current state " + _BOUNDARY$$ExternalSyntheticOutline0.stringValueOf$1(layoutNode.measuredByParentInLookahead) + ". Parent state " + _BOUNDARY$$ExternalSyntheticOutline0.stringValueOf(layoutNodeLayoutDelegate2.layoutState) + '.').toString());
                }
                int iOrdinal = AnimationEndReason$EnumUnboxingLocalUtility.ordinal(layoutNodeLayoutDelegate2.layoutState);
                if (iOrdinal != 0 && iOrdinal != 1) {
                    i = 2;
                    if (iOrdinal != 2 && iOrdinal != 3) {
                        throw new IllegalStateException("Measurable could be only measured from the parent's measure or layout block. Parents state is ".concat(_BOUNDARY$$ExternalSyntheticOutline0.stringValueOf(layoutNodeLayoutDelegate2.layoutState)));
                    }
                }
                layoutNode.measuredByParentInLookahead = i;
            } else {
                layoutNode.measuredByParentInLookahead = 3;
            }
            LayoutNode layoutNode2 = layoutNodeLayoutDelegate.layoutNode;
            if (layoutNode2.intrinsicsUsageByParent == 3) {
                layoutNode2.clearSubtreeIntrinsicsUsage$ui_release();
            }
            m359remeasureBRTryo0(j);
            return this;
        }

        @Override // androidx.compose.ui.layout.IntrinsicMeasurable
        public final int minIntrinsicHeight(int i) {
            onIntrinsicsQueried();
            return LayoutNodeLayoutDelegate.this.getOuterCoordinator().lookaheadDelegate.minIntrinsicHeight(i);
        }

        @Override // androidx.compose.ui.layout.IntrinsicMeasurable
        public final int minIntrinsicWidth(int i) {
            onIntrinsicsQueried();
            return LayoutNodeLayoutDelegate.this.getOuterCoordinator().lookaheadDelegate.minIntrinsicWidth(i);
        }

        public final void notifyChildrenUsingCoordinatesWhilePlacing() {
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = LayoutNodeLayoutDelegate.this;
            if (layoutNodeLayoutDelegate.childrenAccessingCoordinatesDuringPlacement > 0) {
                List children$ui_release = layoutNodeLayoutDelegate.layoutNode.getChildren$ui_release();
                int size = children$ui_release.size();
                for (int i = 0; i < size; i++) {
                    LayoutNode layoutNode = (LayoutNode) children$ui_release.get(i);
                    LayoutNodeLayoutDelegate layoutNodeLayoutDelegate2 = layoutNode.layoutDelegate;
                    if (layoutNodeLayoutDelegate2.coordinatesAccessedDuringPlacement && !layoutNodeLayoutDelegate2.layoutPending) {
                        layoutNode.requestLookaheadRelayout$ui_release(false);
                    }
                    LookaheadPassDelegate lookaheadPassDelegate = layoutNodeLayoutDelegate2.lookaheadPassDelegate;
                    if (lookaheadPassDelegate != null) {
                        lookaheadPassDelegate.notifyChildrenUsingCoordinatesWhilePlacing();
                    }
                }
            }
        }

        public final void onIntrinsicsQueried() {
            int i;
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = LayoutNodeLayoutDelegate.this;
            layoutNodeLayoutDelegate.layoutNode.requestLookaheadRemeasure$ui_release(false);
            LayoutNode layoutNode = layoutNodeLayoutDelegate.layoutNode;
            LayoutNode parent$ui_release = layoutNode.getParent$ui_release();
            if (parent$ui_release == null || layoutNode.intrinsicsUsageByParent != 3) {
                return;
            }
            int iOrdinal = AnimationEndReason$EnumUnboxingLocalUtility.ordinal(parent$ui_release.layoutDelegate.layoutState);
            if (iOrdinal != 0) {
                i = 2;
                if (iOrdinal != 2) {
                    i = parent$ui_release.intrinsicsUsageByParent;
                }
            } else {
                i = 1;
            }
            layoutNode.intrinsicsUsageByParent = i;
        }

        @Override // androidx.compose.ui.layout.Placeable
        /* JADX INFO: renamed from: placeAt-f8xVGno */
        public final void mo334placeAtf8xVGno(long j, float f, Function1 function1) {
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = LayoutNodeLayoutDelegate.this;
            layoutNodeLayoutDelegate.layoutState = 4;
            int i = 1;
            this.placedOnce = true;
            if (!IntOffset.m463equalsimpl0(j, this.lastPosition)) {
                notifyChildrenUsingCoordinatesWhilePlacing();
            }
            this.alignmentLines.usedByModifierLayout = false;
            LayoutNode layoutNode = layoutNodeLayoutDelegate.layoutNode;
            Owner ownerRequireOwner = Sui.requireOwner(layoutNode);
            if (layoutNodeLayoutDelegate.coordinatesAccessedDuringPlacement) {
                layoutNodeLayoutDelegate.coordinatesAccessedDuringPlacement = false;
                layoutNodeLayoutDelegate.setChildrenAccessingCoordinatesDuringPlacement(layoutNodeLayoutDelegate.childrenAccessingCoordinatesDuringPlacement - 1);
            }
            OwnerSnapshotObserver snapshotObserver = ownerRequireOwner.getSnapshotObserver();
            LayoutNodeLayoutDelegate$performMeasure$2 layoutNodeLayoutDelegate$performMeasure$2 = new LayoutNodeLayoutDelegate$performMeasure$2(layoutNodeLayoutDelegate, j, i);
            snapshotObserver.getClass();
            snapshotObserver.observeReads$ui_release(layoutNode, layoutNode.mLookaheadScope != null ? snapshotObserver.onCommitAffectingLayoutModifierInLookahead : snapshotObserver.onCommitAffectingLayoutModifier, layoutNodeLayoutDelegate$performMeasure$2);
            this.lastPosition = j;
            layoutNodeLayoutDelegate.layoutState = 5;
        }

        /* JADX INFO: renamed from: remeasure-BRTryo0, reason: not valid java name */
        public final boolean m359remeasureBRTryo0(long j) {
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = LayoutNodeLayoutDelegate.this;
            LayoutNode parent$ui_release = layoutNodeLayoutDelegate.layoutNode.getParent$ui_release();
            LayoutNode layoutNode = layoutNodeLayoutDelegate.layoutNode;
            layoutNode.canMultiMeasure = layoutNode.canMultiMeasure || (parent$ui_release != null && parent$ui_release.canMultiMeasure);
            if (!layoutNode.layoutDelegate.lookaheadMeasurePending) {
                Constraints constraints = this.lookaheadConstraints;
                if (constraints == null ? false : Constraints.m445equalsimpl0(constraints.value, j)) {
                    return false;
                }
            }
            this.lookaheadConstraints = new Constraints(j);
            this.alignmentLines.usedByModifierMeasurement = false;
            forEachChildAlignmentLinesOwner(FocusProperties$exit$1.INSTANCE$27);
            LookaheadDelegate lookaheadDelegate = layoutNodeLayoutDelegate.getOuterCoordinator().lookaheadDelegate;
            if (!(lookaheadDelegate != null)) {
                throw new IllegalStateException("Lookahead result from lookaheadRemeasure cannot be null".toString());
            }
            long jIntSize = UnsignedKt.IntSize(lookaheadDelegate.width, lookaheadDelegate.height);
            layoutNodeLayoutDelegate.layoutState = 2;
            layoutNodeLayoutDelegate.lookaheadMeasurePending = false;
            OwnerSnapshotObserver snapshotObserver = Sui.requireOwner(layoutNode).getSnapshotObserver();
            LayoutNodeLayoutDelegate$performMeasure$2 layoutNodeLayoutDelegate$performMeasure$2 = new LayoutNodeLayoutDelegate$performMeasure$2(layoutNodeLayoutDelegate, j, 2);
            snapshotObserver.getClass();
            snapshotObserver.observeReads$ui_release(layoutNode, layoutNode.mLookaheadScope != null ? snapshotObserver.onCommitAffectingLookaheadMeasure : snapshotObserver.onCommitAffectingMeasure, layoutNodeLayoutDelegate$performMeasure$2);
            layoutNodeLayoutDelegate.lookaheadLayoutPending = true;
            layoutNodeLayoutDelegate.lookaheadLayoutPendingForAlignment = true;
            if (LayoutNodeLayoutDelegate.isOutMostLookaheadRoot(layoutNode)) {
                layoutNodeLayoutDelegate.layoutPending = true;
                layoutNodeLayoutDelegate.layoutPendingForAlignment = true;
            } else {
                layoutNodeLayoutDelegate.measurePending = true;
            }
            layoutNodeLayoutDelegate.layoutState = 5;
            m343setMeasuredSizeozmzZPI(UnsignedKt.IntSize(lookaheadDelegate.width, lookaheadDelegate.height));
            return (((int) (jIntSize >> 32)) == lookaheadDelegate.width && IntSize.m468getHeightimpl(jIntSize) == lookaheadDelegate.height) ? false : true;
        }

        @Override // androidx.compose.ui.node.AlignmentLinesOwner
        public final void requestLayout() {
            LayoutNodeLayoutDelegate.this.layoutNode.requestLookaheadRelayout$ui_release(false);
        }

        @Override // androidx.compose.ui.node.AlignmentLinesOwner
        public final void requestMeasure() {
            LayoutNodeLayoutDelegate.this.layoutNode.requestLookaheadRemeasure$ui_release(false);
        }

        public final void requestSubtreeForLookahead() {
            MutableVector mutableVector = LayoutNodeLayoutDelegate.this.layoutNode.get_children$ui_release();
            int i = mutableVector.size;
            if (i > 0) {
                Object[] objArr = mutableVector.content;
                int i2 = 0;
                do {
                    LayoutNode layoutNode = (LayoutNode) objArr[i2];
                    layoutNode.getClass();
                    LayoutNode.rescheduleRemeasureOrRelayout$ui_release(layoutNode);
                    layoutNode.layoutDelegate.lookaheadPassDelegate.requestSubtreeForLookahead();
                    i2++;
                } while (i2 < i);
            }
        }
    }

    public final class MeasurePassDelegate extends Placeable implements Measurable, AlignmentLinesOwner {
        public boolean duringAlignmentLinesQuery;
        public Function1 lastLayerBlock;
        public float lastZIndex;
        public boolean measuredOnce;
        public Object parentData;
        public boolean placedOnce;
        public long lastPosition = IntOffset.Zero;
        public boolean parentDataDirty = true;
        public final LookaheadAlignmentLines alignmentLines = new LookaheadAlignmentLines(this, 1);
        public final MutableVector _childMeasurables = new MutableVector(new Measurable[16]);
        public boolean childMeasurablesDirty = true;

        public MeasurePassDelegate() {
        }

        @Override // androidx.compose.ui.node.AlignmentLinesOwner
        public final void forEachChildAlignmentLinesOwner(Function1 function1) {
            List children$ui_release = LayoutNodeLayoutDelegate.this.layoutNode.getChildren$ui_release();
            int size = children$ui_release.size();
            for (int i = 0; i < size; i++) {
                function1.invoke(((LayoutNode) children$ui_release.get(i)).layoutDelegate.measurePassDelegate);
            }
        }

        @Override // androidx.compose.ui.layout.Measured
        public final int get(AlignmentLine alignmentLine) {
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = LayoutNodeLayoutDelegate.this;
            LayoutNode parent$ui_release = layoutNodeLayoutDelegate.layoutNode.getParent$ui_release();
            int i = parent$ui_release != null ? parent$ui_release.layoutDelegate.layoutState : 0;
            LookaheadAlignmentLines lookaheadAlignmentLines = this.alignmentLines;
            if (i == 1) {
                lookaheadAlignmentLines.usedDuringParentMeasurement = true;
            } else {
                LayoutNode parent$ui_release2 = layoutNodeLayoutDelegate.layoutNode.getParent$ui_release();
                if ((parent$ui_release2 != null ? parent$ui_release2.layoutDelegate.layoutState : 0) == 3) {
                    lookaheadAlignmentLines.usedDuringParentLayout = true;
                }
            }
            this.duringAlignmentLinesQuery = true;
            int i2 = layoutNodeLayoutDelegate.getOuterCoordinator().get(alignmentLine);
            this.duringAlignmentLinesQuery = false;
            return i2;
        }

        @Override // androidx.compose.ui.node.AlignmentLinesOwner
        public final LookaheadAlignmentLines getAlignmentLines() {
            return this.alignmentLines;
        }

        @Override // androidx.compose.ui.node.AlignmentLinesOwner
        public final InnerNodeCoordinator getInnerCoordinator() {
            return LayoutNodeLayoutDelegate.this.layoutNode.nodes.innerCoordinator;
        }

        @Override // androidx.compose.ui.layout.Placeable
        public final int getMeasuredHeight() {
            return LayoutNodeLayoutDelegate.this.getOuterCoordinator().getMeasuredHeight();
        }

        @Override // androidx.compose.ui.layout.Placeable
        public final int getMeasuredWidth() {
            return LayoutNodeLayoutDelegate.this.getOuterCoordinator().getMeasuredWidth();
        }

        @Override // androidx.compose.ui.node.AlignmentLinesOwner
        public final AlignmentLinesOwner getParentAlignmentLinesOwner() {
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate;
            LayoutNode parent$ui_release = LayoutNodeLayoutDelegate.this.layoutNode.getParent$ui_release();
            if (parent$ui_release == null || (layoutNodeLayoutDelegate = parent$ui_release.layoutDelegate) == null) {
                return null;
            }
            return layoutNodeLayoutDelegate.measurePassDelegate;
        }

        @Override // androidx.compose.ui.layout.Measured, androidx.compose.ui.layout.IntrinsicMeasurable
        public final Object getParentData() {
            return this.parentData;
        }

        @Override // androidx.compose.ui.node.AlignmentLinesOwner
        public final boolean isPlaced() {
            return LayoutNodeLayoutDelegate.this.layoutNode.isPlaced;
        }

        @Override // androidx.compose.ui.node.AlignmentLinesOwner
        public final void layoutChildren() {
            MutableVector mutableVector;
            int i;
            LookaheadAlignmentLines lookaheadAlignmentLines = this.alignmentLines;
            lookaheadAlignmentLines.recalculateQueryOwner();
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = LayoutNodeLayoutDelegate.this;
            boolean z = layoutNodeLayoutDelegate.layoutPending;
            LayoutNode layoutNode = layoutNodeLayoutDelegate.layoutNode;
            if (z && (i = (mutableVector = layoutNode.get_children$ui_release()).size) > 0) {
                Object[] objArr = mutableVector.content;
                int i2 = 0;
                do {
                    LayoutNode layoutNode2 = (LayoutNode) objArr[i2];
                    LayoutNodeLayoutDelegate layoutNodeLayoutDelegate2 = layoutNode2.layoutDelegate;
                    if (layoutNodeLayoutDelegate2.measurePending && layoutNode2.measuredByParent == 1) {
                        MeasurePassDelegate measurePassDelegate = layoutNodeLayoutDelegate2.measurePassDelegate;
                        if (layoutNode2.m354remeasure_Sx5XlM$ui_release(measurePassDelegate.measuredOnce ? new Constraints(measurePassDelegate.measurementConstraints) : null)) {
                            layoutNode.requestRemeasure$ui_release(false);
                        }
                    }
                    i2++;
                } while (i2 < i);
            }
            if (layoutNodeLayoutDelegate.layoutPendingForAlignment || (!this.duringAlignmentLinesQuery && !getInnerCoordinator().isPlacingForAlignment && layoutNodeLayoutDelegate.layoutPending)) {
                layoutNodeLayoutDelegate.layoutPending = false;
                int i3 = layoutNodeLayoutDelegate.layoutState;
                layoutNodeLayoutDelegate.layoutState = 3;
                OwnerSnapshotObserver snapshotObserver = Sui.requireOwner(layoutNode).getSnapshotObserver();
                snapshotObserver.observeReads$ui_release(layoutNode, snapshotObserver.onCommitAffectingLayout, new CertificatePinner$check$1(layoutNodeLayoutDelegate, this, layoutNode, 8));
                layoutNodeLayoutDelegate.layoutState = i3;
                if (getInnerCoordinator().isPlacingForAlignment && layoutNodeLayoutDelegate.coordinatesAccessedDuringPlacement) {
                    requestLayout();
                }
                layoutNodeLayoutDelegate.layoutPendingForAlignment = false;
            }
            if (lookaheadAlignmentLines.usedDuringParentLayout) {
                lookaheadAlignmentLines.previousUsedDuringParentLayout = true;
            }
            if (lookaheadAlignmentLines.dirty && lookaheadAlignmentLines.getRequired$ui_release()) {
                lookaheadAlignmentLines.recalculate();
            }
        }

        @Override // androidx.compose.ui.layout.IntrinsicMeasurable
        public final int maxIntrinsicHeight(int i) {
            onIntrinsicsQueried();
            return LayoutNodeLayoutDelegate.this.getOuterCoordinator().maxIntrinsicHeight(i);
        }

        @Override // androidx.compose.ui.layout.IntrinsicMeasurable
        public final int maxIntrinsicWidth(int i) {
            onIntrinsicsQueried();
            return LayoutNodeLayoutDelegate.this.getOuterCoordinator().maxIntrinsicWidth(i);
        }

        @Override // androidx.compose.ui.layout.Measurable
        /* JADX INFO: renamed from: measure-BRTryo0 */
        public final Placeable mo333measureBRTryo0(long j) {
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = LayoutNodeLayoutDelegate.this;
            LayoutNode layoutNode = layoutNodeLayoutDelegate.layoutNode;
            if (layoutNode.intrinsicsUsageByParent == 3) {
                layoutNode.clearSubtreeIntrinsicsUsage$ui_release();
            }
            LayoutNode layoutNode2 = layoutNodeLayoutDelegate.layoutNode;
            int i = 1;
            if (LayoutNodeLayoutDelegate.isOutMostLookaheadRoot(layoutNode2)) {
                this.measuredOnce = true;
                m344setMeasurementConstraintsBRTryo0(j);
                layoutNode2.measuredByParentInLookahead = 3;
                layoutNodeLayoutDelegate.lookaheadPassDelegate.mo333measureBRTryo0(j);
            }
            LayoutNode parent$ui_release = layoutNode2.getParent$ui_release();
            if (parent$ui_release != null) {
                boolean z = layoutNode2.measuredByParent == 3 || layoutNode2.canMultiMeasure;
                LayoutNodeLayoutDelegate layoutNodeLayoutDelegate2 = parent$ui_release.layoutDelegate;
                if (!z) {
                    throw new IllegalStateException(("measure() may not be called multiple times on the same Measurable. Current state " + _BOUNDARY$$ExternalSyntheticOutline0.stringValueOf$1(layoutNode2.measuredByParent) + ". Parent state " + _BOUNDARY$$ExternalSyntheticOutline0.stringValueOf(layoutNodeLayoutDelegate2.layoutState) + '.').toString());
                }
                int iOrdinal = AnimationEndReason$EnumUnboxingLocalUtility.ordinal(layoutNodeLayoutDelegate2.layoutState);
                if (iOrdinal != 0) {
                    i = 2;
                    if (iOrdinal != 2) {
                        throw new IllegalStateException("Measurable could be only measured from the parent's measure or layout block. Parents state is ".concat(_BOUNDARY$$ExternalSyntheticOutline0.stringValueOf(layoutNodeLayoutDelegate2.layoutState)));
                    }
                }
                layoutNode2.measuredByParent = i;
            } else {
                layoutNode2.measuredByParent = 3;
            }
            m361remeasureBRTryo0(j);
            return this;
        }

        @Override // androidx.compose.ui.layout.IntrinsicMeasurable
        public final int minIntrinsicHeight(int i) {
            onIntrinsicsQueried();
            return LayoutNodeLayoutDelegate.this.getOuterCoordinator().minIntrinsicHeight(i);
        }

        @Override // androidx.compose.ui.layout.IntrinsicMeasurable
        public final int minIntrinsicWidth(int i) {
            onIntrinsicsQueried();
            return LayoutNodeLayoutDelegate.this.getOuterCoordinator().minIntrinsicWidth(i);
        }

        public final void notifyChildrenUsingCoordinatesWhilePlacing() {
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = LayoutNodeLayoutDelegate.this;
            if (layoutNodeLayoutDelegate.childrenAccessingCoordinatesDuringPlacement > 0) {
                List children$ui_release = layoutNodeLayoutDelegate.layoutNode.getChildren$ui_release();
                int size = children$ui_release.size();
                for (int i = 0; i < size; i++) {
                    LayoutNode layoutNode = (LayoutNode) children$ui_release.get(i);
                    LayoutNodeLayoutDelegate layoutNodeLayoutDelegate2 = layoutNode.layoutDelegate;
                    if (layoutNodeLayoutDelegate2.coordinatesAccessedDuringPlacement && !layoutNodeLayoutDelegate2.layoutPending) {
                        layoutNode.requestRelayout$ui_release(false);
                    }
                    layoutNodeLayoutDelegate2.measurePassDelegate.notifyChildrenUsingCoordinatesWhilePlacing();
                }
            }
        }

        public final void onIntrinsicsQueried() {
            int i;
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = LayoutNodeLayoutDelegate.this;
            layoutNodeLayoutDelegate.layoutNode.requestRemeasure$ui_release(false);
            LayoutNode layoutNode = layoutNodeLayoutDelegate.layoutNode;
            LayoutNode parent$ui_release = layoutNode.getParent$ui_release();
            if (parent$ui_release == null || layoutNode.intrinsicsUsageByParent != 3) {
                return;
            }
            int iOrdinal = AnimationEndReason$EnumUnboxingLocalUtility.ordinal(parent$ui_release.layoutDelegate.layoutState);
            if (iOrdinal != 0) {
                i = 2;
                if (iOrdinal != 2) {
                    i = parent$ui_release.intrinsicsUsageByParent;
                }
            } else {
                i = 1;
            }
            layoutNode.intrinsicsUsageByParent = i;
        }

        @Override // androidx.compose.ui.layout.Placeable
        /* JADX INFO: renamed from: placeAt-f8xVGno */
        public final void mo334placeAtf8xVGno(long j, float f, Function1 function1) {
            if (!IntOffset.m463equalsimpl0(j, this.lastPosition)) {
                notifyChildrenUsingCoordinatesWhilePlacing();
            }
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = LayoutNodeLayoutDelegate.this;
            if (LayoutNodeLayoutDelegate.isOutMostLookaheadRoot(layoutNodeLayoutDelegate.layoutNode)) {
                Placeable.PlacementScope.place$default(Placeable.PlacementScope.Companion, layoutNodeLayoutDelegate.lookaheadPassDelegate, (int) (j >> 32), IntOffset.m464getYimpl(j));
            }
            layoutNodeLayoutDelegate.layoutState = 3;
            m360placeOuterCoordinatorf8xVGno(j, f, function1);
            layoutNodeLayoutDelegate.layoutState = 5;
        }

        /* JADX INFO: renamed from: placeOuterCoordinator-f8xVGno, reason: not valid java name */
        public final void m360placeOuterCoordinatorf8xVGno(final long j, final float f, final Function1 function1) {
            this.lastPosition = j;
            this.lastZIndex = f;
            this.lastLayerBlock = function1;
            this.placedOnce = true;
            this.alignmentLines.usedByModifierLayout = false;
            final LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = LayoutNodeLayoutDelegate.this;
            if (layoutNodeLayoutDelegate.coordinatesAccessedDuringPlacement) {
                layoutNodeLayoutDelegate.coordinatesAccessedDuringPlacement = false;
                layoutNodeLayoutDelegate.setChildrenAccessingCoordinatesDuringPlacement(layoutNodeLayoutDelegate.childrenAccessingCoordinatesDuringPlacement - 1);
            }
            OwnerSnapshotObserver snapshotObserver = Sui.requireOwner(layoutNodeLayoutDelegate.layoutNode).getSnapshotObserver();
            snapshotObserver.observeReads$ui_release(layoutNodeLayoutDelegate.layoutNode, snapshotObserver.onCommitAffectingLayoutModifier, new Function0() { // from class: androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate$placeOuterCoordinator$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    NodeCoordinator outerCoordinator = layoutNodeLayoutDelegate.getOuterCoordinator();
                    long j2 = j;
                    float f2 = f;
                    Function1 function12 = function1;
                    if (function12 == null) {
                        Placeable.PlacementScope.m345place70tqf50(outerCoordinator, j2, f2);
                    } else {
                        Placeable.PlacementScope.m348placeWithLayeraW9wM(outerCoordinator, j2, f2, function12);
                    }
                    return Unit.INSTANCE;
                }
            });
        }

        /* JADX INFO: renamed from: remeasure-BRTryo0, reason: not valid java name */
        public final boolean m361remeasureBRTryo0(long j) {
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = LayoutNodeLayoutDelegate.this;
            Owner ownerRequireOwner = Sui.requireOwner(layoutNodeLayoutDelegate.layoutNode);
            LayoutNode layoutNode = layoutNodeLayoutDelegate.layoutNode;
            LayoutNode parent$ui_release = layoutNode.getParent$ui_release();
            boolean z = true;
            int i = 0;
            layoutNode.canMultiMeasure = layoutNode.canMultiMeasure || (parent$ui_release != null && parent$ui_release.canMultiMeasure);
            if (!layoutNode.layoutDelegate.measurePending && Constraints.m445equalsimpl0(this.measurementConstraints, j)) {
                ((AndroidComposeView) ownerRequireOwner).measureAndLayoutDelegate.forceMeasureTheSubtree(layoutNode);
                layoutNode.resetSubtreeIntrinsicsUsage$ui_release();
                return false;
            }
            this.alignmentLines.usedByModifierMeasurement = false;
            forEachChildAlignmentLinesOwner(AndroidComposeView$semanticsModifier$1.INSTANCE$3);
            this.measuredOnce = true;
            long j2 = layoutNodeLayoutDelegate.getOuterCoordinator().measuredSize;
            m344setMeasurementConstraintsBRTryo0(j);
            if (!(layoutNodeLayoutDelegate.layoutState == 5)) {
                throw new IllegalStateException("layout state is not idle before measure starts".toString());
            }
            layoutNodeLayoutDelegate.layoutState = 1;
            layoutNodeLayoutDelegate.measurePending = false;
            OwnerSnapshotObserver snapshotObserver = Sui.requireOwner(layoutNode).getSnapshotObserver();
            snapshotObserver.observeReads$ui_release(layoutNode, snapshotObserver.onCommitAffectingMeasure, new LayoutNodeLayoutDelegate$performMeasure$2(layoutNodeLayoutDelegate, j, i));
            if (layoutNodeLayoutDelegate.layoutState == 1) {
                layoutNodeLayoutDelegate.layoutPending = true;
                layoutNodeLayoutDelegate.layoutPendingForAlignment = true;
                layoutNodeLayoutDelegate.layoutState = 5;
            }
            if (IntSize.m467equalsimpl0(layoutNodeLayoutDelegate.getOuterCoordinator().measuredSize, j2) && layoutNodeLayoutDelegate.getOuterCoordinator().width == this.width && layoutNodeLayoutDelegate.getOuterCoordinator().height == this.height) {
                z = false;
            }
            m343setMeasuredSizeozmzZPI(UnsignedKt.IntSize(layoutNodeLayoutDelegate.getOuterCoordinator().width, layoutNodeLayoutDelegate.getOuterCoordinator().height));
            return z;
        }

        @Override // androidx.compose.ui.node.AlignmentLinesOwner
        public final void requestLayout() {
            LayoutNodeLayoutDelegate.this.layoutNode.requestRelayout$ui_release(false);
        }

        @Override // androidx.compose.ui.node.AlignmentLinesOwner
        public final void requestMeasure() {
            LayoutNodeLayoutDelegate.this.layoutNode.requestRemeasure$ui_release(false);
        }
    }

    public LayoutNodeLayoutDelegate(LayoutNode layoutNode) {
        this.layoutNode = layoutNode;
    }

    public static boolean isOutMostLookaheadRoot(LayoutNode layoutNode) {
        ConnectionPool connectionPool = layoutNode.mLookaheadScope;
        return UnsignedKt.areEqual(connectionPool != null ? (LayoutNode) connectionPool.delegate : null, layoutNode);
    }

    public final NodeCoordinator getOuterCoordinator() {
        return this.layoutNode.nodes.outerCoordinator;
    }

    public final void setChildrenAccessingCoordinatesDuringPlacement(int i) {
        int i2 = this.childrenAccessingCoordinatesDuringPlacement;
        this.childrenAccessingCoordinatesDuringPlacement = i;
        if ((i2 == 0) != (i == 0)) {
            LayoutNode parent$ui_release = this.layoutNode.getParent$ui_release();
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = parent$ui_release != null ? parent$ui_release.layoutDelegate : null;
            if (layoutNodeLayoutDelegate != null) {
                layoutNodeLayoutDelegate.setChildrenAccessingCoordinatesDuringPlacement(i == 0 ? layoutNodeLayoutDelegate.childrenAccessingCoordinatesDuringPlacement - 1 : layoutNodeLayoutDelegate.childrenAccessingCoordinatesDuringPlacement + 1);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void updateParentData() {
        /*
            r7 = this;
            androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate r0 = r7.measurePassDelegate
            boolean r1 = r0.parentDataDirty
            r2 = 1
            r3 = 0
            if (r1 != 0) goto La
            r1 = r3
            goto L27
        La:
            r0.parentDataDirty = r3
            java.lang.Object r1 = r0.parentData
            androidx.compose.ui.node.LayoutNodeLayoutDelegate r4 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.this
            androidx.compose.ui.node.NodeCoordinator r5 = r4.getOuterCoordinator()
            java.lang.Object r5 = r5.getParentData()
            boolean r1 = kotlin.UnsignedKt.areEqual(r1, r5)
            r1 = r1 ^ r2
            androidx.compose.ui.node.NodeCoordinator r4 = r4.getOuterCoordinator()
            java.lang.Object r4 = r4.getParentData()
            r0.parentData = r4
        L27:
            androidx.compose.ui.node.LayoutNode r0 = r7.layoutNode
            if (r1 == 0) goto L34
            androidx.compose.ui.node.LayoutNode r1 = r0.getParent$ui_release()
            if (r1 == 0) goto L34
            r1.requestRemeasure$ui_release(r3)
        L34:
            androidx.compose.ui.node.LayoutNodeLayoutDelegate$LookaheadPassDelegate r1 = r7.lookaheadPassDelegate
            if (r1 == 0) goto L62
            boolean r4 = r1.parentDataDirty
            if (r4 != 0) goto L3e
            r4 = r3
            goto L5f
        L3e:
            r1.parentDataDirty = r3
            java.lang.Object r4 = r1.parentData
            androidx.compose.ui.node.LayoutNodeLayoutDelegate r5 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.this
            androidx.compose.ui.node.NodeCoordinator r6 = r5.getOuterCoordinator()
            androidx.compose.ui.node.LookaheadDelegate r6 = r6.lookaheadDelegate
            java.lang.Object r6 = r6.getParentData()
            boolean r4 = kotlin.UnsignedKt.areEqual(r4, r6)
            r4 = r4 ^ r2
            androidx.compose.ui.node.NodeCoordinator r5 = r5.getOuterCoordinator()
            androidx.compose.ui.node.LookaheadDelegate r5 = r5.lookaheadDelegate
            java.lang.Object r5 = r5.getParentData()
            r1.parentData = r5
        L5f:
            if (r4 != r2) goto L62
            goto L63
        L62:
            r2 = r3
        L63:
            if (r2 == 0) goto L7a
            boolean r1 = isOutMostLookaheadRoot(r0)
            androidx.compose.ui.node.LayoutNode r0 = r0.getParent$ui_release()
            if (r1 == 0) goto L75
            if (r0 == 0) goto L7a
            r0.requestRemeasure$ui_release(r3)
            goto L7a
        L75:
            if (r0 == 0) goto L7a
            r0.requestLookaheadRemeasure$ui_release(r3)
        L7a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.node.LayoutNodeLayoutDelegate.updateParentData():void");
    }
}
