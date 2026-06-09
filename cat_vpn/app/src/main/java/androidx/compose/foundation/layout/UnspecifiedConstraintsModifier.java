package androidx.compose.foundation.layout;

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
public final class UnspecifiedConstraintsModifier extends Utf8 implements LayoutModifier {
    public final float minHeight;
    public final float minWidth;

    public UnspecifiedConstraintsModifier(float f, float f2) {
        this.minWidth = f;
        this.minHeight = f2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof UnspecifiedConstraintsModifier)) {
            return false;
        }
        UnspecifiedConstraintsModifier unspecifiedConstraintsModifier = (UnspecifiedConstraintsModifier) obj;
        return Dp.m455equalsimpl0(this.minWidth, unspecifiedConstraintsModifier.minWidth) && Dp.m455equalsimpl0(this.minHeight, unspecifiedConstraintsModifier.minHeight);
    }

    public final int hashCode() {
        int i = Dp.$r8$clinit;
        return Float.hashCode(this.minHeight) + (Float.hashCode(this.minWidth) * 31);
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    public final int maxIntrinsicHeight(MeasureScope measureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        int iMaxIntrinsicHeight = intrinsicMeasurable.maxIntrinsicHeight(i);
        float f = this.minHeight;
        int iMo30roundToPx0680j_4 = !Dp.m455equalsimpl0(f, Float.NaN) ? measureScope.mo30roundToPx0680j_4(f) : 0;
        return iMaxIntrinsicHeight < iMo30roundToPx0680j_4 ? iMo30roundToPx0680j_4 : iMaxIntrinsicHeight;
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    public final int maxIntrinsicWidth(MeasureScope measureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        int iMaxIntrinsicWidth = intrinsicMeasurable.maxIntrinsicWidth(i);
        float f = this.minWidth;
        int iMo30roundToPx0680j_4 = !Dp.m455equalsimpl0(f, Float.NaN) ? measureScope.mo30roundToPx0680j_4(f) : 0;
        return iMaxIntrinsicWidth < iMo30roundToPx0680j_4 ? iMo30roundToPx0680j_4 : iMaxIntrinsicWidth;
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo3measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        int iM453getMinWidthimpl;
        float f = this.minWidth;
        int iM452getMinHeightimpl = 0;
        if (Dp.m455equalsimpl0(f, Float.NaN) || Constraints.m453getMinWidthimpl(j) != 0) {
            iM453getMinWidthimpl = Constraints.m453getMinWidthimpl(j);
        } else {
            iM453getMinWidthimpl = measureScope.mo30roundToPx0680j_4(f);
            int iM451getMaxWidthimpl = Constraints.m451getMaxWidthimpl(j);
            if (iM453getMinWidthimpl > iM451getMaxWidthimpl) {
                iM453getMinWidthimpl = iM451getMaxWidthimpl;
            }
            if (iM453getMinWidthimpl < 0) {
                iM453getMinWidthimpl = 0;
            }
        }
        int iM451getMaxWidthimpl2 = Constraints.m451getMaxWidthimpl(j);
        float f2 = this.minHeight;
        if (Dp.m455equalsimpl0(f2, Float.NaN) || Constraints.m452getMinHeightimpl(j) != 0) {
            iM452getMinHeightimpl = Constraints.m452getMinHeightimpl(j);
        } else {
            int iMo30roundToPx0680j_4 = measureScope.mo30roundToPx0680j_4(f2);
            int iM450getMaxHeightimpl = Constraints.m450getMaxHeightimpl(j);
            if (iMo30roundToPx0680j_4 > iM450getMaxHeightimpl) {
                iMo30roundToPx0680j_4 = iM450getMaxHeightimpl;
            }
            if (iMo30roundToPx0680j_4 >= 0) {
                iM452getMinHeightimpl = iMo30roundToPx0680j_4;
            }
        }
        Placeable placeableMo333measureBRTryo0 = measurable.mo333measureBRTryo0(Utf8.Constraints(iM453getMinWidthimpl, iM451getMaxWidthimpl2, iM452getMinHeightimpl, Constraints.m450getMaxHeightimpl(j)));
        return measureScope.layout(placeableMo333measureBRTryo0.width, placeableMo333measureBRTryo0.height, EmptyMap.INSTANCE, new PainterModifierNode$measure$1(placeableMo333measureBRTryo0, 6));
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    public final int minIntrinsicHeight(MeasureScope measureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        int iMinIntrinsicHeight = intrinsicMeasurable.minIntrinsicHeight(i);
        float f = this.minHeight;
        int iMo30roundToPx0680j_4 = !Dp.m455equalsimpl0(f, Float.NaN) ? measureScope.mo30roundToPx0680j_4(f) : 0;
        return iMinIntrinsicHeight < iMo30roundToPx0680j_4 ? iMo30roundToPx0680j_4 : iMinIntrinsicHeight;
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    public final int minIntrinsicWidth(MeasureScope measureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        int iMinIntrinsicWidth = intrinsicMeasurable.minIntrinsicWidth(i);
        float f = this.minWidth;
        int iMo30roundToPx0680j_4 = !Dp.m455equalsimpl0(f, Float.NaN) ? measureScope.mo30roundToPx0680j_4(f) : 0;
        return iMinIntrinsicWidth < iMo30roundToPx0680j_4 ? iMo30roundToPx0680j_4 : iMinIntrinsicWidth;
    }
}
