package androidx.compose.foundation.layout;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import androidx.compose.ui.draw.PainterModifierNode$measure$1;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.LayoutModifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Dp;
import kotlin.collections.EmptyMap;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public final class SizeModifier extends Utf8 implements LayoutModifier {
    public final boolean enforceIncoming;
    public final float maxHeight;
    public final float maxWidth;
    public final float minHeight;
    public final float minWidth;

    public SizeModifier(float f, float f2, float f3, float f4, int i) {
        this((i & 1) != 0 ? Float.NaN : f, (i & 2) != 0 ? Float.NaN : f2, (i & 4) != 0 ? Float.NaN : f3, (i & 8) != 0 ? Float.NaN : f4, true);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof SizeModifier)) {
            return false;
        }
        SizeModifier sizeModifier = (SizeModifier) obj;
        return Dp.m455equalsimpl0(this.minWidth, sizeModifier.minWidth) && Dp.m455equalsimpl0(this.minHeight, sizeModifier.minHeight) && Dp.m455equalsimpl0(this.maxWidth, sizeModifier.maxWidth) && Dp.m455equalsimpl0(this.maxHeight, sizeModifier.maxHeight) && this.enforceIncoming == sizeModifier.enforceIncoming;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005f  */
    /* JADX INFO: renamed from: getTargetConstraints-OenEA2s, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long m62getTargetConstraintsOenEA2s(androidx.compose.ui.unit.Density r8) {
        /*
            r7 = this;
            float r0 = r7.maxWidth
            r1 = 2143289344(0x7fc00000, float:NaN)
            boolean r2 = androidx.compose.ui.unit.Dp.m455equalsimpl0(r0, r1)
            r3 = 2147483647(0x7fffffff, float:NaN)
            r4 = 0
            if (r2 != 0) goto L27
            androidx.compose.ui.unit.Dp r2 = new androidx.compose.ui.unit.Dp
            r2.<init>(r0)
            float r0 = (float) r4
            androidx.compose.ui.unit.Dp r5 = new androidx.compose.ui.unit.Dp
            r5.<init>(r0)
            int r0 = r2.compareTo(r5)
            if (r0 >= 0) goto L20
            r2 = r5
        L20:
            float r0 = r2.value
            int r0 = r8.mo30roundToPx0680j_4(r0)
            goto L28
        L27:
            r0 = r3
        L28:
            float r2 = r7.maxHeight
            boolean r5 = androidx.compose.ui.unit.Dp.m455equalsimpl0(r2, r1)
            if (r5 != 0) goto L49
            androidx.compose.ui.unit.Dp r5 = new androidx.compose.ui.unit.Dp
            r5.<init>(r2)
            float r2 = (float) r4
            androidx.compose.ui.unit.Dp r6 = new androidx.compose.ui.unit.Dp
            r6.<init>(r2)
            int r2 = r5.compareTo(r6)
            if (r2 >= 0) goto L42
            r5 = r6
        L42:
            float r2 = r5.value
            int r2 = r8.mo30roundToPx0680j_4(r2)
            goto L4a
        L49:
            r2 = r3
        L4a:
            float r5 = r7.minWidth
            boolean r6 = androidx.compose.ui.unit.Dp.m455equalsimpl0(r5, r1)
            if (r6 != 0) goto L5f
            int r5 = r8.mo30roundToPx0680j_4(r5)
            if (r5 <= r0) goto L59
            r5 = r0
        L59:
            if (r5 >= 0) goto L5c
            r5 = r4
        L5c:
            if (r5 == r3) goto L5f
            goto L60
        L5f:
            r5 = r4
        L60:
            float r6 = r7.minHeight
            boolean r1 = androidx.compose.ui.unit.Dp.m455equalsimpl0(r6, r1)
            if (r1 != 0) goto L75
            int r8 = r8.mo30roundToPx0680j_4(r6)
            if (r8 <= r2) goto L6f
            r8 = r2
        L6f:
            if (r8 >= 0) goto L72
            r8 = r4
        L72:
            if (r8 == r3) goto L75
            r4 = r8
        L75:
            long r0 = okio.Utf8.Constraints(r5, r0, r4, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.layout.SizeModifier.m62getTargetConstraintsOenEA2s(androidx.compose.ui.unit.Density):long");
    }

    public final int hashCode() {
        return _BOUNDARY$$ExternalSyntheticOutline0.m(this.maxHeight, _BOUNDARY$$ExternalSyntheticOutline0.m(this.maxWidth, _BOUNDARY$$ExternalSyntheticOutline0.m(this.minHeight, Float.hashCode(this.minWidth) * 31, 31), 31), 31);
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    public final int maxIntrinsicHeight(MeasureScope measureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        long jM62getTargetConstraintsOenEA2s = m62getTargetConstraintsOenEA2s(measureScope);
        return Constraints.m448getHasFixedHeightimpl(jM62getTargetConstraintsOenEA2s) ? Constraints.m450getMaxHeightimpl(jM62getTargetConstraintsOenEA2s) : Utf8.m632constrainHeightK40F9xA(jM62getTargetConstraintsOenEA2s, intrinsicMeasurable.maxIntrinsicHeight(i));
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    public final int maxIntrinsicWidth(MeasureScope measureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        long jM62getTargetConstraintsOenEA2s = m62getTargetConstraintsOenEA2s(measureScope);
        return Constraints.m449getHasFixedWidthimpl(jM62getTargetConstraintsOenEA2s) ? Constraints.m451getMaxWidthimpl(jM62getTargetConstraintsOenEA2s) : Utf8.m633constrainWidthK40F9xA(jM62getTargetConstraintsOenEA2s, intrinsicMeasurable.maxIntrinsicWidth(i));
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo3measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        int iM453getMinWidthimpl;
        int iM451getMaxWidthimpl;
        int iM452getMinHeightimpl;
        int iM450getMaxHeightimpl;
        long jConstraints;
        long jM62getTargetConstraintsOenEA2s = m62getTargetConstraintsOenEA2s(measureScope);
        if (this.enforceIncoming) {
            jConstraints = Utf8.m631constrainN9IONVI(j, jM62getTargetConstraintsOenEA2s);
        } else {
            if (Dp.m455equalsimpl0(this.minWidth, Float.NaN)) {
                iM453getMinWidthimpl = Constraints.m453getMinWidthimpl(j);
                int iM451getMaxWidthimpl2 = Constraints.m451getMaxWidthimpl(jM62getTargetConstraintsOenEA2s);
                if (iM453getMinWidthimpl > iM451getMaxWidthimpl2) {
                    iM453getMinWidthimpl = iM451getMaxWidthimpl2;
                }
            } else {
                iM453getMinWidthimpl = Constraints.m453getMinWidthimpl(jM62getTargetConstraintsOenEA2s);
            }
            if (Dp.m455equalsimpl0(this.maxWidth, Float.NaN)) {
                iM451getMaxWidthimpl = Constraints.m451getMaxWidthimpl(j);
                int iM453getMinWidthimpl2 = Constraints.m453getMinWidthimpl(jM62getTargetConstraintsOenEA2s);
                if (iM451getMaxWidthimpl < iM453getMinWidthimpl2) {
                    iM451getMaxWidthimpl = iM453getMinWidthimpl2;
                }
            } else {
                iM451getMaxWidthimpl = Constraints.m451getMaxWidthimpl(jM62getTargetConstraintsOenEA2s);
            }
            if (Dp.m455equalsimpl0(this.minHeight, Float.NaN)) {
                iM452getMinHeightimpl = Constraints.m452getMinHeightimpl(j);
                int iM450getMaxHeightimpl2 = Constraints.m450getMaxHeightimpl(jM62getTargetConstraintsOenEA2s);
                if (iM452getMinHeightimpl > iM450getMaxHeightimpl2) {
                    iM452getMinHeightimpl = iM450getMaxHeightimpl2;
                }
            } else {
                iM452getMinHeightimpl = Constraints.m452getMinHeightimpl(jM62getTargetConstraintsOenEA2s);
            }
            if (Dp.m455equalsimpl0(this.maxHeight, Float.NaN)) {
                iM450getMaxHeightimpl = Constraints.m450getMaxHeightimpl(j);
                int iM452getMinHeightimpl2 = Constraints.m452getMinHeightimpl(jM62getTargetConstraintsOenEA2s);
                if (iM450getMaxHeightimpl < iM452getMinHeightimpl2) {
                    iM450getMaxHeightimpl = iM452getMinHeightimpl2;
                }
            } else {
                iM450getMaxHeightimpl = Constraints.m450getMaxHeightimpl(jM62getTargetConstraintsOenEA2s);
            }
            jConstraints = Utf8.Constraints(iM453getMinWidthimpl, iM451getMaxWidthimpl, iM452getMinHeightimpl, iM450getMaxHeightimpl);
        }
        Placeable placeableMo333measureBRTryo0 = measurable.mo333measureBRTryo0(jConstraints);
        return measureScope.layout(placeableMo333measureBRTryo0.width, placeableMo333measureBRTryo0.height, EmptyMap.INSTANCE, new PainterModifierNode$measure$1(placeableMo333measureBRTryo0, 5));
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    public final int minIntrinsicHeight(MeasureScope measureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        long jM62getTargetConstraintsOenEA2s = m62getTargetConstraintsOenEA2s(measureScope);
        return Constraints.m448getHasFixedHeightimpl(jM62getTargetConstraintsOenEA2s) ? Constraints.m450getMaxHeightimpl(jM62getTargetConstraintsOenEA2s) : Utf8.m632constrainHeightK40F9xA(jM62getTargetConstraintsOenEA2s, intrinsicMeasurable.minIntrinsicHeight(i));
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    public final int minIntrinsicWidth(MeasureScope measureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        long jM62getTargetConstraintsOenEA2s = m62getTargetConstraintsOenEA2s(measureScope);
        return Constraints.m449getHasFixedWidthimpl(jM62getTargetConstraintsOenEA2s) ? Constraints.m451getMaxWidthimpl(jM62getTargetConstraintsOenEA2s) : Utf8.m633constrainWidthK40F9xA(jM62getTargetConstraintsOenEA2s, intrinsicMeasurable.minIntrinsicWidth(i));
    }

    public SizeModifier(float f, float f2, float f3, float f4, boolean z) {
        this.minWidth = f;
        this.minHeight = f2;
        this.maxWidth = f3;
        this.maxHeight = f4;
        this.enforceIncoming = z;
    }
}
