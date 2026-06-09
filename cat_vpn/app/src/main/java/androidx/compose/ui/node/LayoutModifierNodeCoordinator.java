package androidx.compose.ui.node;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.AndroidPaint;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.layout.AlignmentLine;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.InnerNodeCoordinator;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.UnsignedKt;
import kotlin.jvm.functions.Function1;
import okhttp3.ConnectionPool;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class LayoutModifierNodeCoordinator extends NodeCoordinator {
    public static final AndroidPaint modifierBoundsPaint;
    public LayoutModifierNode layoutModifierNode;
    public IntermediateLayoutModifierNode lookAheadTransientMeasureNode;

    public final class LookaheadDelegateForIntermediateLayoutModifier extends LookaheadDelegate {
        public final IntermediateLayoutModifierNode intermediateMeasureNode;

        public LookaheadDelegateForIntermediateLayoutModifier(ConnectionPool connectionPool, IntermediateLayoutModifierNode intermediateLayoutModifierNode) {
            super(LayoutModifierNodeCoordinator.this, connectionPool);
            this.intermediateMeasureNode = intermediateLayoutModifierNode;
        }

        @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
        public final int calculateAlignmentLine(AlignmentLine alignmentLine) {
            int iAccess$calculateAlignmentAndPlaceChildAsNeeded = Sui.access$calculateAlignmentAndPlaceChildAsNeeded(this, alignmentLine);
            this.cachedAlignmentLinesMap.put(alignmentLine, Integer.valueOf(iAccess$calculateAlignmentAndPlaceChildAsNeeded));
            return iAccess$calculateAlignmentAndPlaceChildAsNeeded;
        }

        @Override // androidx.compose.ui.layout.Measurable
        /* JADX INFO: renamed from: measure-BRTryo0 */
        public final Placeable mo333measureBRTryo0(long j) {
            m344setMeasurementConstraintsBRTryo0(j);
            LookaheadDelegate lookaheadDelegate = LayoutModifierNodeCoordinator.this.wrapped.lookaheadDelegate;
            lookaheadDelegate.mo333measureBRTryo0(j);
            UnsignedKt.IntSize(lookaheadDelegate.getMeasureResult$ui_release().getWidth(), lookaheadDelegate.getMeasureResult$ui_release().getHeight());
            _BOUNDARY$$ExternalSyntheticOutline0.m(((BackwardsCompatNode) this.intermediateMeasureNode).element);
            throw null;
        }
    }

    static {
        AndroidPaint androidPaintPaint = Matrix.Paint();
        int i = Color.$r8$clinit;
        androidPaintPaint.m229setColor8_81llA(Color.Blue);
        androidPaintPaint.setStrokeWidth(1.0f);
        androidPaintPaint.m233setStylek9PVt8s(1);
        modifierBoundsPaint = androidPaintPaint;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LayoutModifierNodeCoordinator(LayoutNode layoutNode, LayoutModifierNode layoutModifierNode) {
        super(layoutNode);
        this.layoutModifierNode = layoutModifierNode;
        this.lookAheadTransientMeasureNode = (((((Modifier.Node) layoutModifierNode).node.kindSet & 512) != 0) && (layoutModifierNode instanceof IntermediateLayoutModifierNode)) ? (IntermediateLayoutModifierNode) layoutModifierNode : null;
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    public final int calculateAlignmentLine(AlignmentLine alignmentLine) {
        LookaheadDelegate lookaheadDelegate = this.lookaheadDelegate;
        if (lookaheadDelegate == null) {
            return Sui.access$calculateAlignmentAndPlaceChildAsNeeded(this, alignmentLine);
        }
        Integer num = (Integer) lookaheadDelegate.cachedAlignmentLinesMap.get(alignmentLine);
        if (num != null) {
            return num.intValue();
        }
        return Integer.MIN_VALUE;
    }

    @Override // androidx.compose.ui.node.NodeCoordinator
    public final LookaheadDelegate createLookaheadDelegate(ConnectionPool connectionPool) {
        IntermediateLayoutModifierNode intermediateLayoutModifierNode = this.lookAheadTransientMeasureNode;
        return intermediateLayoutModifierNode != null ? new LookaheadDelegateForIntermediateLayoutModifier(connectionPool, intermediateLayoutModifierNode) : new InnerNodeCoordinator.LookaheadDelegateImpl(this, connectionPool);
    }

    @Override // androidx.compose.ui.node.NodeCoordinator
    public final Modifier.Node getTail() {
        return ((Modifier.Node) this.layoutModifierNode).node;
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasurable
    public final int maxIntrinsicHeight(int i) {
        return this.layoutModifierNode.maxIntrinsicHeight(this, this.wrapped, i);
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasurable
    public final int maxIntrinsicWidth(int i) {
        return this.layoutModifierNode.maxIntrinsicWidth(this, this.wrapped, i);
    }

    @Override // androidx.compose.ui.layout.Measurable
    /* JADX INFO: renamed from: measure-BRTryo0 */
    public final Placeable mo333measureBRTryo0(long j) {
        m344setMeasurementConstraintsBRTryo0(j);
        setMeasureResult$ui_release(this.layoutModifierNode.mo183measure3p2s80s(this, this.wrapped, j));
        OwnedLayer ownedLayer = this.layer;
        if (ownedLayer != null) {
            ownedLayer.mo384resizeozmzZPI(this.measuredSize);
        }
        onMeasured();
        return this;
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasurable
    public final int minIntrinsicHeight(int i) {
        return this.layoutModifierNode.minIntrinsicHeight(this, this.wrapped, i);
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasurable
    public final int minIntrinsicWidth(int i) {
        return this.layoutModifierNode.minIntrinsicWidth(this, this.wrapped, i);
    }

    @Override // androidx.compose.ui.node.NodeCoordinator
    public final void onLayoutModifierNodeChanged() {
        super.onLayoutModifierNodeChanged();
        Object obj = this.layoutModifierNode;
        if (!((((Modifier.Node) obj).node.kindSet & 512) != 0) || !(obj instanceof IntermediateLayoutModifierNode)) {
            this.lookAheadTransientMeasureNode = null;
            LookaheadDelegate lookaheadDelegate = this.lookaheadDelegate;
            if (lookaheadDelegate != null) {
                this.lookaheadDelegate = new InnerNodeCoordinator.LookaheadDelegateImpl(this, lookaheadDelegate.lookaheadScope);
                return;
            }
            return;
        }
        IntermediateLayoutModifierNode intermediateLayoutModifierNode = (IntermediateLayoutModifierNode) obj;
        this.lookAheadTransientMeasureNode = intermediateLayoutModifierNode;
        LookaheadDelegate lookaheadDelegate2 = this.lookaheadDelegate;
        if (lookaheadDelegate2 != null) {
            this.lookaheadDelegate = new LookaheadDelegateForIntermediateLayoutModifier(lookaheadDelegate2.lookaheadScope, intermediateLayoutModifierNode);
        }
    }

    @Override // androidx.compose.ui.node.NodeCoordinator
    public final void performDraw(Canvas canvas) {
        this.wrapped.draw(canvas);
        if (Sui.requireOwner(this.layoutNode).getShowLayoutBounds()) {
            drawBorder(canvas, modifierBoundsPaint);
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
        int i = (int) (this.measuredSize >> 32);
        LayoutDirection layoutDirection = this.layoutNode.layoutDirection;
        int i2 = Placeable.PlacementScope.parentWidth;
        LayoutDirection layoutDirection2 = Placeable.PlacementScope.parentLayoutDirection;
        Placeable.PlacementScope.parentWidth = i;
        Placeable.PlacementScope.parentLayoutDirection = layoutDirection;
        boolean zAccess$configureForPlacingForAlignment = Placeable.PlacementScope.Companion.access$configureForPlacingForAlignment(this);
        getMeasureResult$ui_release().placeChildren();
        this.isPlacingForAlignment = zAccess$configureForPlacingForAlignment;
        Placeable.PlacementScope.parentWidth = i2;
        Placeable.PlacementScope.parentLayoutDirection = layoutDirection2;
    }
}
