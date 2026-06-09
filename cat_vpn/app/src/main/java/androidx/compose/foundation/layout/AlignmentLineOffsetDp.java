package androidx.compose.foundation.layout;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import androidx.compose.ui.layout.AlignmentLine;
import androidx.compose.ui.layout.HorizontalAlignmentLine;
import androidx.compose.ui.layout.LayoutModifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Dp;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function1;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public final class AlignmentLineOffsetDp extends Utf8 implements LayoutModifier {
    public final float after;
    public final AlignmentLine alignmentLine;
    public final float before;

    public AlignmentLineOffsetDp(HorizontalAlignmentLine horizontalAlignmentLine, float f, float f2) {
        this.alignmentLine = horizontalAlignmentLine;
        this.before = f;
        this.after = f2;
        if (!((f >= 0.0f || Dp.m455equalsimpl0(f, Float.NaN)) && (f2 >= 0.0f || Dp.m455equalsimpl0(f2, Float.NaN)))) {
            throw new IllegalArgumentException("Padding from alignment line must be a non-negative number".toString());
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        AlignmentLineOffsetDp alignmentLineOffsetDp = obj instanceof AlignmentLineOffsetDp ? (AlignmentLineOffsetDp) obj : null;
        if (alignmentLineOffsetDp == null) {
            return false;
        }
        return UnsignedKt.areEqual(this.alignmentLine, alignmentLineOffsetDp.alignmentLine) && Dp.m455equalsimpl0(this.before, alignmentLineOffsetDp.before) && Dp.m455equalsimpl0(this.after, alignmentLineOffsetDp.after);
    }

    public final int hashCode() {
        return Float.hashCode(this.after) + _BOUNDARY$$ExternalSyntheticOutline0.m(this.before, this.alignmentLine.hashCode() * 31, 31);
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo3measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        final AlignmentLine alignmentLine = this.alignmentLine;
        final float f = this.before;
        boolean z = alignmentLine instanceof HorizontalAlignmentLine;
        final Placeable placeableMo333measureBRTryo0 = measurable.mo333measureBRTryo0(z ? Constraints.m444copyZbe2FdA$default(j, 0, 0, 0, 0, 11) : Constraints.m444copyZbe2FdA$default(j, 0, 0, 0, 0, 14));
        int i = placeableMo333measureBRTryo0.get(alignmentLine);
        if (i == Integer.MIN_VALUE) {
            i = 0;
        }
        int i2 = z ? placeableMo333measureBRTryo0.height : placeableMo333measureBRTryo0.width;
        int iM450getMaxHeightimpl = (z ? Constraints.m450getMaxHeightimpl(j) : Constraints.m451getMaxWidthimpl(j)) - i2;
        final int iCoerceIn = Utf8.coerceIn((!Dp.m455equalsimpl0(f, Float.NaN) ? measureScope.mo30roundToPx0680j_4(f) : 0) - i, 0, iM450getMaxHeightimpl);
        float f2 = this.after;
        final int iCoerceIn2 = Utf8.coerceIn(((!Dp.m455equalsimpl0(f2, Float.NaN) ? measureScope.mo30roundToPx0680j_4(f2) : 0) - i2) + i, 0, iM450getMaxHeightimpl - iCoerceIn);
        final int iMax = z ? placeableMo333measureBRTryo0.width : Math.max(placeableMo333measureBRTryo0.width + iCoerceIn + iCoerceIn2, Constraints.m453getMinWidthimpl(j));
        final int iMax2 = z ? Math.max(placeableMo333measureBRTryo0.height + iCoerceIn + iCoerceIn2, Constraints.m452getMinHeightimpl(j)) : placeableMo333measureBRTryo0.height;
        return measureScope.layout(iMax, iMax2, EmptyMap.INSTANCE, new Function1() { // from class: androidx.compose.foundation.layout.AlignmentLineKt$alignmentLineOffsetMeasure$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
                boolean z2 = alignmentLine instanceof HorizontalAlignmentLine;
                int i3 = iCoerceIn;
                Placeable placeable = placeableMo333measureBRTryo0;
                int i4 = iCoerceIn2;
                int i5 = 0;
                float f3 = f;
                int i6 = z2 ? 0 : !Dp.m455equalsimpl0(f3, Float.NaN) ? i3 : (iMax - i4) - placeable.width;
                if (z2) {
                    if (Dp.m455equalsimpl0(f3, Float.NaN)) {
                        i3 = (iMax2 - i4) - placeable.height;
                    }
                    i5 = i3;
                }
                Placeable.PlacementScope.placeRelative$default(placementScope, placeable, i6, i5);
                return Unit.INSTANCE;
            }
        });
    }

    public final String toString() {
        return "AlignmentLineOffset(alignmentLine=" + this.alignmentLine + ", before=" + ((Object) Dp.m456toStringimpl(this.before)) + ", after=" + ((Object) Dp.m456toStringimpl(this.after)) + ')';
    }
}
