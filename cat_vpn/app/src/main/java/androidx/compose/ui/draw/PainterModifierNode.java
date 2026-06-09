package androidx.compose.ui.draw;

import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.DrawModifierNode;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.unit.Constraints;
import kotlin.collections.EmptyMap;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public final class PainterModifierNode extends Modifier.Node implements LayoutModifierNode, DrawModifierNode {
    public Alignment alignment;
    public float alpha;
    public ColorFilter colorFilter;
    public ContentScale contentScale;
    public Painter painter;
    public boolean sizeToIntrinsics;

    public PainterModifierNode(Painter painter, boolean z, Alignment alignment, ContentScale contentScale, float f, ColorFilter colorFilter) {
        this.painter = painter;
        this.sizeToIntrinsics = z;
        this.alignment = alignment;
        this.contentScale = contentScale;
        this.alpha = f;
        this.colorFilter = colorFilter;
    }

    /* JADX INFO: renamed from: hasSpecifiedAndFiniteHeight-uvyYCjk, reason: not valid java name */
    public static boolean m181hasSpecifiedAndFiniteHeightuvyYCjk(long j) {
        if (Size.m211equalsimpl0(j, Size.Unspecified)) {
            return false;
        }
        float fM212getHeightimpl = Size.m212getHeightimpl(j);
        return !Float.isInfinite(fM212getHeightimpl) && !Float.isNaN(fM212getHeightimpl);
    }

    /* JADX INFO: renamed from: hasSpecifiedAndFiniteWidth-uvyYCjk, reason: not valid java name */
    public static boolean m182hasSpecifiedAndFiniteWidthuvyYCjk(long j) {
        if (Size.m211equalsimpl0(j, Size.Unspecified)) {
            return false;
        }
        float fM214getWidthimpl = Size.m214getWidthimpl(j);
        return !Float.isInfinite(fM214getWidthimpl) && !Float.isNaN(fM214getWidthimpl);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x006f  */
    @Override // androidx.compose.ui.node.DrawModifierNode
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void draw(androidx.compose.ui.graphics.drawscope.ContentDrawScope r18) {
        /*
            Method dump skipped, instruction units count: 338
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.draw.PainterModifierNode.draw(androidx.compose.ui.graphics.drawscope.ContentDrawScope):void");
    }

    public final boolean getUseIntrinsicSize() {
        if (!this.sizeToIntrinsics) {
            return false;
        }
        long jMo322getIntrinsicSizeNHjbRc = this.painter.mo322getIntrinsicSizeNHjbRc();
        int i = Size.$r8$clinit;
        return (jMo322getIntrinsicSizeNHjbRc > Size.Unspecified ? 1 : (jMo322getIntrinsicSizeNHjbRc == Size.Unspecified ? 0 : -1)) != 0;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int maxIntrinsicHeight(MeasureScope measureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        if (!getUseIntrinsicSize()) {
            return intrinsicMeasurable.maxIntrinsicHeight(i);
        }
        long jM184modifyConstraintsZezNO4M = m184modifyConstraintsZezNO4M(Utf8.Constraints$default(i, 0, 13));
        return Math.max(Constraints.m452getMinHeightimpl(jM184modifyConstraintsZezNO4M), intrinsicMeasurable.maxIntrinsicHeight(i));
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int maxIntrinsicWidth(MeasureScope measureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        if (!getUseIntrinsicSize()) {
            return intrinsicMeasurable.maxIntrinsicWidth(i);
        }
        long jM184modifyConstraintsZezNO4M = m184modifyConstraintsZezNO4M(Utf8.Constraints$default(0, i, 7));
        return Math.max(Constraints.m453getMinWidthimpl(jM184modifyConstraintsZezNO4M), intrinsicMeasurable.maxIntrinsicWidth(i));
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: measure-3p2s80s, reason: not valid java name */
    public final MeasureResult mo183measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        Placeable placeableMo333measureBRTryo0 = measurable.mo333measureBRTryo0(m184modifyConstraintsZezNO4M(j));
        return measureScope.layout(placeableMo333measureBRTryo0.width, placeableMo333measureBRTryo0.height, EmptyMap.INSTANCE, new PainterModifierNode$measure$1(placeableMo333measureBRTryo0, 0));
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int minIntrinsicHeight(MeasureScope measureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        if (!getUseIntrinsicSize()) {
            return intrinsicMeasurable.minIntrinsicHeight(i);
        }
        long jM184modifyConstraintsZezNO4M = m184modifyConstraintsZezNO4M(Utf8.Constraints$default(i, 0, 13));
        return Math.max(Constraints.m452getMinHeightimpl(jM184modifyConstraintsZezNO4M), intrinsicMeasurable.minIntrinsicHeight(i));
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int minIntrinsicWidth(MeasureScope measureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        if (!getUseIntrinsicSize()) {
            return intrinsicMeasurable.minIntrinsicWidth(i);
        }
        long jM184modifyConstraintsZezNO4M = m184modifyConstraintsZezNO4M(Utf8.Constraints$default(0, i, 7));
        return Math.max(Constraints.m453getMinWidthimpl(jM184modifyConstraintsZezNO4M), intrinsicMeasurable.minIntrinsicWidth(i));
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00d8  */
    /* JADX INFO: renamed from: modifyConstraints-ZezNO4M, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long m184modifyConstraintsZezNO4M(long r10) {
        /*
            Method dump skipped, instruction units count: 254
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.draw.PainterModifierNode.m184modifyConstraintsZezNO4M(long):long");
    }

    public final String toString() {
        return "PainterModifier(painter=" + this.painter + ", sizeToIntrinsics=" + this.sizeToIntrinsics + ", alignment=" + this.alignment + ", alpha=" + this.alpha + ", colorFilter=" + this.colorFilter + ')';
    }
}
