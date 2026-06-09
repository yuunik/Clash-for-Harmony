package androidx.compose.ui.node;

import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.AndroidPaint;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.layout.AlignmentLine;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutNodeLayoutDelegate;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function1;
import okhttp3.ConnectionPool;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class InnerNodeCoordinator extends NodeCoordinator {
    public static final AndroidPaint innerBoundsPaint;
    public final NodeChainKt$SentinelHead$1 tail;

    public final class LookaheadDelegateImpl extends LookaheadDelegate {
        public final /* synthetic */ int $r8$classId = 0;
        public final /* synthetic */ NodeCoordinator this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LookaheadDelegateImpl(InnerNodeCoordinator innerNodeCoordinator, ConnectionPool connectionPool) {
            super(innerNodeCoordinator, connectionPool);
            this.this$0 = innerNodeCoordinator;
        }

        @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
        public final int calculateAlignmentLine(AlignmentLine alignmentLine) {
            LinkedHashMap linkedHashMap = this.cachedAlignmentLinesMap;
            switch (this.$r8$classId) {
                case 0:
                    LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate = this.coordinator.layoutNode.layoutDelegate.lookaheadPassDelegate;
                    boolean z = lookaheadPassDelegate.duringAlignmentLinesQuery;
                    LookaheadAlignmentLines lookaheadAlignmentLines = lookaheadPassDelegate.alignmentLines;
                    if (!z) {
                        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = LayoutNodeLayoutDelegate.this;
                        if (layoutNodeLayoutDelegate.layoutState == 2) {
                            lookaheadAlignmentLines.usedByModifierMeasurement = true;
                            if (lookaheadAlignmentLines.dirty) {
                                layoutNodeLayoutDelegate.lookaheadLayoutPending = true;
                                layoutNodeLayoutDelegate.lookaheadLayoutPendingForAlignment = true;
                            }
                        } else {
                            lookaheadAlignmentLines.usedByModifierLayout = true;
                        }
                    }
                    LookaheadDelegate lookaheadDelegate = lookaheadPassDelegate.getInnerCoordinator().lookaheadDelegate;
                    if (lookaheadDelegate != null) {
                        lookaheadDelegate.isPlacingForAlignment = true;
                    }
                    lookaheadPassDelegate.layoutChildren();
                    LookaheadDelegate lookaheadDelegate2 = lookaheadPassDelegate.getInnerCoordinator().lookaheadDelegate;
                    if (lookaheadDelegate2 != null) {
                        lookaheadDelegate2.isPlacingForAlignment = false;
                    }
                    Integer num = (Integer) lookaheadAlignmentLines.alignmentLineMap.get(alignmentLine);
                    int iIntValue = num != null ? num.intValue() : Integer.MIN_VALUE;
                    linkedHashMap.put(alignmentLine, Integer.valueOf(iIntValue));
                    return iIntValue;
                default:
                    int iAccess$calculateAlignmentAndPlaceChildAsNeeded = Sui.access$calculateAlignmentAndPlaceChildAsNeeded(this, alignmentLine);
                    linkedHashMap.put(alignmentLine, Integer.valueOf(iAccess$calculateAlignmentAndPlaceChildAsNeeded));
                    return iAccess$calculateAlignmentAndPlaceChildAsNeeded;
            }
        }

        @Override // androidx.compose.ui.node.LookaheadDelegate, androidx.compose.ui.layout.IntrinsicMeasurable
        public final int maxIntrinsicHeight(int i) {
            switch (this.$r8$classId) {
                case 0:
                    IntrinsicsPolicy intrinsicsPolicy = this.coordinator.layoutNode.intrinsicsPolicy;
                    MeasurePolicy measurePolicyMeasurePolicyFromState = intrinsicsPolicy.measurePolicyFromState();
                    LayoutNode layoutNode = intrinsicsPolicy.layoutNode;
                    return measurePolicyMeasurePolicyFromState.maxIntrinsicHeight(layoutNode.nodes.outerCoordinator, layoutNode.getChildLookaheadMeasurables$ui_release(), i);
                default:
                    LayoutModifierNodeCoordinator layoutModifierNodeCoordinator = (LayoutModifierNodeCoordinator) this.this$0;
                    return layoutModifierNodeCoordinator.layoutModifierNode.maxIntrinsicHeight(this, layoutModifierNodeCoordinator.wrapped.lookaheadDelegate, i);
            }
        }

        @Override // androidx.compose.ui.node.LookaheadDelegate, androidx.compose.ui.layout.IntrinsicMeasurable
        public final int maxIntrinsicWidth(int i) {
            switch (this.$r8$classId) {
                case 0:
                    IntrinsicsPolicy intrinsicsPolicy = this.coordinator.layoutNode.intrinsicsPolicy;
                    MeasurePolicy measurePolicyMeasurePolicyFromState = intrinsicsPolicy.measurePolicyFromState();
                    LayoutNode layoutNode = intrinsicsPolicy.layoutNode;
                    return measurePolicyMeasurePolicyFromState.maxIntrinsicWidth(layoutNode.nodes.outerCoordinator, layoutNode.getChildLookaheadMeasurables$ui_release(), i);
                default:
                    LayoutModifierNodeCoordinator layoutModifierNodeCoordinator = (LayoutModifierNodeCoordinator) this.this$0;
                    return layoutModifierNodeCoordinator.layoutModifierNode.maxIntrinsicWidth(this, layoutModifierNodeCoordinator.wrapped.lookaheadDelegate, i);
            }
        }

        @Override // androidx.compose.ui.layout.Measurable
        /* JADX INFO: renamed from: measure-BRTryo0 */
        public final Placeable mo333measureBRTryo0(long j) {
            switch (this.$r8$classId) {
                case 0:
                    m344setMeasurementConstraintsBRTryo0(j);
                    NodeCoordinator nodeCoordinator = this.coordinator;
                    MutableVector mutableVector = nodeCoordinator.layoutNode.get_children$ui_release();
                    int i = mutableVector.size;
                    if (i > 0) {
                        Object[] objArr = mutableVector.content;
                        int i2 = 0;
                        do {
                            ((LayoutNode) objArr[i2]).measuredByParentInLookahead = 3;
                            i2++;
                        } while (i2 < i);
                    }
                    LayoutNode layoutNode = nodeCoordinator.layoutNode;
                    LookaheadDelegate.access$set_measureResult(this, layoutNode.measurePolicy.mo2measure3p2s80s(this, layoutNode.getChildLookaheadMeasurables$ui_release(), j));
                    break;
                default:
                    LayoutModifierNodeCoordinator layoutModifierNodeCoordinator = (LayoutModifierNodeCoordinator) this.this$0;
                    m344setMeasurementConstraintsBRTryo0(j);
                    LookaheadDelegate.access$set_measureResult(this, layoutModifierNodeCoordinator.layoutModifierNode.mo183measure3p2s80s(this, layoutModifierNodeCoordinator.wrapped.lookaheadDelegate, j));
                    break;
            }
            return this;
        }

        @Override // androidx.compose.ui.node.LookaheadDelegate, androidx.compose.ui.layout.IntrinsicMeasurable
        public final int minIntrinsicHeight(int i) {
            switch (this.$r8$classId) {
                case 0:
                    IntrinsicsPolicy intrinsicsPolicy = this.coordinator.layoutNode.intrinsicsPolicy;
                    MeasurePolicy measurePolicyMeasurePolicyFromState = intrinsicsPolicy.measurePolicyFromState();
                    LayoutNode layoutNode = intrinsicsPolicy.layoutNode;
                    return measurePolicyMeasurePolicyFromState.minIntrinsicHeight(layoutNode.nodes.outerCoordinator, layoutNode.getChildLookaheadMeasurables$ui_release(), i);
                default:
                    LayoutModifierNodeCoordinator layoutModifierNodeCoordinator = (LayoutModifierNodeCoordinator) this.this$0;
                    return layoutModifierNodeCoordinator.layoutModifierNode.minIntrinsicHeight(this, layoutModifierNodeCoordinator.wrapped.lookaheadDelegate, i);
            }
        }

        @Override // androidx.compose.ui.node.LookaheadDelegate, androidx.compose.ui.layout.IntrinsicMeasurable
        public final int minIntrinsicWidth(int i) {
            switch (this.$r8$classId) {
                case 0:
                    IntrinsicsPolicy intrinsicsPolicy = this.coordinator.layoutNode.intrinsicsPolicy;
                    MeasurePolicy measurePolicyMeasurePolicyFromState = intrinsicsPolicy.measurePolicyFromState();
                    LayoutNode layoutNode = intrinsicsPolicy.layoutNode;
                    return measurePolicyMeasurePolicyFromState.minIntrinsicWidth(layoutNode.nodes.outerCoordinator, layoutNode.getChildLookaheadMeasurables$ui_release(), i);
                default:
                    LayoutModifierNodeCoordinator layoutModifierNodeCoordinator = (LayoutModifierNodeCoordinator) this.this$0;
                    return layoutModifierNodeCoordinator.layoutModifierNode.minIntrinsicWidth(this, layoutModifierNodeCoordinator.wrapped.lookaheadDelegate, i);
            }
        }

        @Override // androidx.compose.ui.node.LookaheadDelegate
        public final void placeChildren() {
            switch (this.$r8$classId) {
                case 0:
                    NodeCoordinator nodeCoordinator = this.coordinator;
                    LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate = nodeCoordinator.layoutNode.layoutDelegate.lookaheadPassDelegate;
                    if (!lookaheadPassDelegate.isPlaced) {
                        lookaheadPassDelegate.isPlaced = true;
                        if (!lookaheadPassDelegate.isPreviouslyPlaced) {
                            lookaheadPassDelegate.requestSubtreeForLookahead();
                        }
                    }
                    nodeCoordinator.layoutNode.layoutDelegate.lookaheadPassDelegate.layoutChildren();
                    break;
                default:
                    super.placeChildren();
                    break;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LookaheadDelegateImpl(LayoutModifierNodeCoordinator layoutModifierNodeCoordinator, ConnectionPool connectionPool) {
            super(layoutModifierNodeCoordinator, connectionPool);
            this.this$0 = layoutModifierNodeCoordinator;
        }
    }

    static {
        AndroidPaint androidPaintPaint = Matrix.Paint();
        int i = Color.$r8$clinit;
        androidPaintPaint.m229setColor8_81llA(Color.Red);
        androidPaintPaint.setStrokeWidth(1.0f);
        androidPaintPaint.m233setStylek9PVt8s(1);
        innerBoundsPaint = androidPaintPaint;
    }

    public InnerNodeCoordinator(LayoutNode layoutNode) {
        super(layoutNode);
        NodeChainKt$SentinelHead$1 nodeChainKt$SentinelHead$1 = new NodeChainKt$SentinelHead$1(1);
        this.tail = nodeChainKt$SentinelHead$1;
        nodeChainKt$SentinelHead$1.coordinator = this;
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    public final int calculateAlignmentLine(AlignmentLine alignmentLine) {
        LookaheadDelegate lookaheadDelegate = this.lookaheadDelegate;
        if (lookaheadDelegate != null) {
            return lookaheadDelegate.calculateAlignmentLine(alignmentLine);
        }
        LayoutNodeLayoutDelegate.MeasurePassDelegate measurePassDelegate = (LayoutNodeLayoutDelegate.MeasurePassDelegate) getAlignmentLinesOwner();
        boolean z = measurePassDelegate.duringAlignmentLinesQuery;
        LookaheadAlignmentLines lookaheadAlignmentLines = measurePassDelegate.alignmentLines;
        if (!z) {
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = LayoutNodeLayoutDelegate.this;
            if (layoutNodeLayoutDelegate.layoutState == 1) {
                lookaheadAlignmentLines.usedByModifierMeasurement = true;
                if (lookaheadAlignmentLines.dirty) {
                    layoutNodeLayoutDelegate.layoutPending = true;
                    layoutNodeLayoutDelegate.layoutPendingForAlignment = true;
                }
            } else {
                lookaheadAlignmentLines.usedByModifierLayout = true;
            }
        }
        measurePassDelegate.getInnerCoordinator().isPlacingForAlignment = true;
        measurePassDelegate.layoutChildren();
        measurePassDelegate.getInnerCoordinator().isPlacingForAlignment = false;
        Integer num = (Integer) lookaheadAlignmentLines.alignmentLineMap.get(alignmentLine);
        if (num != null) {
            return num.intValue();
        }
        return Integer.MIN_VALUE;
    }

    @Override // androidx.compose.ui.node.NodeCoordinator
    public final LookaheadDelegate createLookaheadDelegate(ConnectionPool connectionPool) {
        return new LookaheadDelegateImpl(this, connectionPool);
    }

    @Override // androidx.compose.ui.node.NodeCoordinator
    public final Modifier.Node getTail() {
        return this.tail;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0057  */
    @Override // androidx.compose.ui.node.NodeCoordinator
    /* JADX INFO: renamed from: hitTestChild-YqVAtuI, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void mo352hitTestChildYqVAtuI(androidx.compose.ui.node.NodeCoordinator.HitTestSource r20, long r21, androidx.compose.ui.node.HitTestResult r23, boolean r24, boolean r25) {
        /*
            Method dump skipped, instruction units count: 304
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.node.InnerNodeCoordinator.mo352hitTestChildYqVAtuI(androidx.compose.ui.node.NodeCoordinator$HitTestSource, long, androidx.compose.ui.node.HitTestResult, boolean, boolean):void");
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasurable
    public final int maxIntrinsicHeight(int i) {
        IntrinsicsPolicy intrinsicsPolicy = this.layoutNode.intrinsicsPolicy;
        MeasurePolicy measurePolicyMeasurePolicyFromState = intrinsicsPolicy.measurePolicyFromState();
        LayoutNode layoutNode = intrinsicsPolicy.layoutNode;
        return measurePolicyMeasurePolicyFromState.maxIntrinsicHeight(layoutNode.nodes.outerCoordinator, layoutNode.getChildMeasurables$ui_release(), i);
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasurable
    public final int maxIntrinsicWidth(int i) {
        IntrinsicsPolicy intrinsicsPolicy = this.layoutNode.intrinsicsPolicy;
        MeasurePolicy measurePolicyMeasurePolicyFromState = intrinsicsPolicy.measurePolicyFromState();
        LayoutNode layoutNode = intrinsicsPolicy.layoutNode;
        return measurePolicyMeasurePolicyFromState.maxIntrinsicWidth(layoutNode.nodes.outerCoordinator, layoutNode.getChildMeasurables$ui_release(), i);
    }

    @Override // androidx.compose.ui.layout.Measurable
    /* JADX INFO: renamed from: measure-BRTryo0 */
    public final Placeable mo333measureBRTryo0(long j) {
        m344setMeasurementConstraintsBRTryo0(j);
        LayoutNode layoutNode = this.layoutNode;
        MutableVector mutableVector = layoutNode.get_children$ui_release();
        int i = mutableVector.size;
        if (i > 0) {
            Object[] objArr = mutableVector.content;
            int i2 = 0;
            do {
                ((LayoutNode) objArr[i2]).measuredByParent = 3;
                i2++;
            } while (i2 < i);
        }
        setMeasureResult$ui_release(layoutNode.measurePolicy.mo2measure3p2s80s(this, layoutNode.getChildMeasurables$ui_release(), j));
        onMeasured();
        return this;
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasurable
    public final int minIntrinsicHeight(int i) {
        IntrinsicsPolicy intrinsicsPolicy = this.layoutNode.intrinsicsPolicy;
        MeasurePolicy measurePolicyMeasurePolicyFromState = intrinsicsPolicy.measurePolicyFromState();
        LayoutNode layoutNode = intrinsicsPolicy.layoutNode;
        return measurePolicyMeasurePolicyFromState.minIntrinsicHeight(layoutNode.nodes.outerCoordinator, layoutNode.getChildMeasurables$ui_release(), i);
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasurable
    public final int minIntrinsicWidth(int i) {
        IntrinsicsPolicy intrinsicsPolicy = this.layoutNode.intrinsicsPolicy;
        MeasurePolicy measurePolicyMeasurePolicyFromState = intrinsicsPolicy.measurePolicyFromState();
        LayoutNode layoutNode = intrinsicsPolicy.layoutNode;
        return measurePolicyMeasurePolicyFromState.minIntrinsicWidth(layoutNode.nodes.outerCoordinator, layoutNode.getChildMeasurables$ui_release(), i);
    }

    @Override // androidx.compose.ui.node.NodeCoordinator
    public final void performDraw(Canvas canvas) {
        LayoutNode layoutNode = this.layoutNode;
        Owner ownerRequireOwner = Sui.requireOwner(layoutNode);
        MutableVector zSortedChildren = layoutNode.getZSortedChildren();
        int i = zSortedChildren.size;
        if (i > 0) {
            Object[] objArr = zSortedChildren.content;
            int i2 = 0;
            do {
                LayoutNode layoutNode2 = (LayoutNode) objArr[i2];
                if (layoutNode2.isPlaced) {
                    layoutNode2.draw$ui_release(canvas);
                }
                i2++;
            } while (i2 < i);
        }
        if (ownerRequireOwner.getShowLayoutBounds()) {
            drawBorder(canvas, innerBoundsPaint);
        }
    }

    @Override // androidx.compose.ui.node.NodeCoordinator, androidx.compose.ui.layout.Placeable
    /* JADX INFO: renamed from: placeAt-f8xVGno */
    public final void mo334placeAtf8xVGno(long j, float f, Function1 function1) {
        super.mo334placeAtf8xVGno(j, f, function1);
        if (this.isShallowPlacing) {
            return;
        }
        onPlaced$1();
        LayoutNode layoutNode = this.layoutNode;
        LayoutNode parent$ui_release = layoutNode.getParent$ui_release();
        NodeChain nodeChain = layoutNode.nodes;
        InnerNodeCoordinator innerNodeCoordinator = nodeChain.innerCoordinator;
        float f2 = innerNodeCoordinator.zIndex;
        NodeCoordinator nodeCoordinator = nodeChain.outerCoordinator;
        while (nodeCoordinator != innerNodeCoordinator) {
            LayoutModifierNodeCoordinator layoutModifierNodeCoordinator = (LayoutModifierNodeCoordinator) nodeCoordinator;
            f2 += layoutModifierNodeCoordinator.zIndex;
            nodeCoordinator = layoutModifierNodeCoordinator.wrapped;
        }
        if (!(f2 == layoutNode.zIndex)) {
            layoutNode.zIndex = f2;
            if (parent$ui_release != null) {
                parent$ui_release.onZSortedChildrenInvalidated$ui_release();
            }
            if (parent$ui_release != null) {
                parent$ui_release.invalidateLayer$ui_release();
            }
        }
        if (!layoutNode.isPlaced) {
            if (parent$ui_release != null) {
                parent$ui_release.invalidateLayer$ui_release();
            }
            layoutNode.markNodeAndSubtreeAsPlaced();
        }
        if (parent$ui_release == null) {
            layoutNode.placeOrder = 0;
        } else if (!layoutNode.relayoutWithoutParentInProgress && parent$ui_release.layoutDelegate.layoutState == 3) {
            if (!(layoutNode.placeOrder == Integer.MAX_VALUE)) {
                throw new IllegalStateException("Place was called on a node which was placed already".toString());
            }
            int i = parent$ui_release.nextChildPlaceOrder;
            layoutNode.placeOrder = i;
            parent$ui_release.nextChildPlaceOrder = i + 1;
        }
        layoutNode.layoutDelegate.measurePassDelegate.layoutChildren();
    }
}
