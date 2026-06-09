package androidx.compose.foundation;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.runtime.RecomposeScopeImpl$end$1$2;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.LayoutModifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import kotlin.UnsignedKt;
import kotlin.collections.EmptyMap;
import okio.Okio;

/* JADX INFO: loaded from: classes.dex */
public final class ScrollingLayoutModifier implements LayoutModifier {
    public final boolean isReversed;
    public final boolean isVertical;
    public final ScrollState scrollerState;

    public ScrollingLayoutModifier(ScrollState scrollState, boolean z, boolean z2) {
        this.scrollerState = scrollState;
        this.isReversed = z;
        this.isVertical = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScrollingLayoutModifier)) {
            return false;
        }
        ScrollingLayoutModifier scrollingLayoutModifier = (ScrollingLayoutModifier) obj;
        return UnsignedKt.areEqual(this.scrollerState, scrollingLayoutModifier.scrollerState) && this.isReversed == scrollingLayoutModifier.isReversed && this.isVertical == scrollingLayoutModifier.isVertical;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    public final int hashCode() {
        int iHashCode = this.scrollerState.hashCode() * 31;
        boolean z = this.isReversed;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        int i = (iHashCode + r2) * 31;
        boolean z2 = this.isVertical;
        return i + (z2 ? 1 : z2);
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    public final int maxIntrinsicHeight(MeasureScope measureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return this.isVertical ? intrinsicMeasurable.maxIntrinsicHeight(i) : intrinsicMeasurable.maxIntrinsicHeight(Integer.MAX_VALUE);
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    public final int maxIntrinsicWidth(MeasureScope measureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return this.isVertical ? intrinsicMeasurable.maxIntrinsicWidth(Integer.MAX_VALUE) : intrinsicMeasurable.maxIntrinsicWidth(i);
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo3measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        boolean z = this.isVertical;
        Okio.m610checkScrollableContainerConstraintsK40F9xA(j, z ? Orientation.Vertical : Orientation.Horizontal);
        Placeable placeableMo333measureBRTryo0 = measurable.mo333measureBRTryo0(Constraints.m444copyZbe2FdA$default(j, 0, z ? Constraints.m451getMaxWidthimpl(j) : Integer.MAX_VALUE, 0, z ? Integer.MAX_VALUE : Constraints.m450getMaxHeightimpl(j), 5));
        int i = placeableMo333measureBRTryo0.width;
        int iM451getMaxWidthimpl = Constraints.m451getMaxWidthimpl(j);
        if (i > iM451getMaxWidthimpl) {
            i = iM451getMaxWidthimpl;
        }
        int i2 = placeableMo333measureBRTryo0.height;
        int iM450getMaxHeightimpl = Constraints.m450getMaxHeightimpl(j);
        if (i2 > iM450getMaxHeightimpl) {
            i2 = iM450getMaxHeightimpl;
        }
        int i3 = placeableMo333measureBRTryo0.height - i2;
        int i4 = placeableMo333measureBRTryo0.width - i;
        if (!z) {
            i3 = i4;
        }
        ScrollState scrollState = this.scrollerState;
        scrollState._maxValueState.setValue(Integer.valueOf(i3));
        if (scrollState.getValue() > i3) {
            scrollState.value$delegate.setValue(Integer.valueOf(i3));
        }
        scrollState.viewportSize$delegate.setValue(Integer.valueOf(z ? i2 : i));
        return measureScope.layout(i, i2, EmptyMap.INSTANCE, new RecomposeScopeImpl$end$1$2(this, i3, placeableMo333measureBRTryo0, 1));
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    public final int minIntrinsicHeight(MeasureScope measureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return this.isVertical ? intrinsicMeasurable.minIntrinsicHeight(i) : intrinsicMeasurable.minIntrinsicHeight(Integer.MAX_VALUE);
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    public final int minIntrinsicWidth(MeasureScope measureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return this.isVertical ? intrinsicMeasurable.minIntrinsicWidth(Integer.MAX_VALUE) : intrinsicMeasurable.minIntrinsicWidth(i);
    }

    public final String toString() {
        return "ScrollingLayoutModifier(scrollerState=" + this.scrollerState + ", isReversed=" + this.isReversed + ", isVertical=" + this.isVertical + ')';
    }
}
