package androidx.compose.foundation.layout;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.LayoutModifier;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.IntSize;
import kotlin.ResultKt;
import kotlin.UnsignedKt;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public final class AspectRatioModifier extends Utf8 implements LayoutModifier {
    public final float aspectRatio = 2.0f;
    public final boolean matchHeightConstraintsFirst;

    public AspectRatioModifier(boolean z) {
        this.matchHeightConstraintsFirst = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        AspectRatioModifier aspectRatioModifier = obj instanceof AspectRatioModifier ? (AspectRatioModifier) obj : null;
        if (aspectRatioModifier == null) {
            return false;
        }
        if (this.aspectRatio == aspectRatioModifier.aspectRatio) {
            if (this.matchHeightConstraintsFirst == ((AspectRatioModifier) obj).matchHeightConstraintsFirst) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.matchHeightConstraintsFirst) + (Float.hashCode(this.aspectRatio) * 31);
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    public final int maxIntrinsicHeight(MeasureScope measureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return i != Integer.MAX_VALUE ? ResultKt.roundToInt(i / this.aspectRatio) : intrinsicMeasurable.maxIntrinsicHeight(i);
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    public final int maxIntrinsicWidth(MeasureScope measureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return i != Integer.MAX_VALUE ? ResultKt.roundToInt(i * this.aspectRatio) : intrinsicMeasurable.maxIntrinsicWidth(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00bf  */
    @Override // androidx.compose.ui.layout.LayoutModifier
    /* JADX INFO: renamed from: measure-3p2s80s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final androidx.compose.ui.layout.MeasureResult mo3measure3p2s80s(androidx.compose.ui.layout.MeasureScope r8, androidx.compose.ui.layout.Measurable r9, long r10) {
        /*
            Method dump skipped, instruction units count: 232
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.layout.AspectRatioModifier.mo3measure3p2s80s(androidx.compose.ui.layout.MeasureScope, androidx.compose.ui.layout.Measurable, long):androidx.compose.ui.layout.MeasureResult");
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    public final int minIntrinsicHeight(MeasureScope measureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return i != Integer.MAX_VALUE ? ResultKt.roundToInt(i / this.aspectRatio) : intrinsicMeasurable.minIntrinsicHeight(i);
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    public final int minIntrinsicWidth(MeasureScope measureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return i != Integer.MAX_VALUE ? ResultKt.roundToInt(i * this.aspectRatio) : intrinsicMeasurable.minIntrinsicWidth(i);
    }

    public final String toString() {
        return _BOUNDARY$$ExternalSyntheticOutline0.m(new StringBuilder("AspectRatioModifier(aspectRatio="), this.aspectRatio, ')');
    }

    /* JADX INFO: renamed from: tryMaxHeight-JN-0ABg, reason: not valid java name */
    public final long m47tryMaxHeightJN0ABg(long j, boolean z) {
        int iRoundToInt;
        int iM450getMaxHeightimpl = Constraints.m450getMaxHeightimpl(j);
        if (iM450getMaxHeightimpl != Integer.MAX_VALUE && (iRoundToInt = ResultKt.roundToInt(iM450getMaxHeightimpl * this.aspectRatio)) > 0) {
            long jIntSize = UnsignedKt.IntSize(iRoundToInt, iM450getMaxHeightimpl);
            if (!z || Utf8.m638isSatisfiedBy4WqzIAM(j, jIntSize)) {
                return jIntSize;
            }
        }
        int i = IntSize.$r8$clinit;
        return 0L;
    }

    /* JADX INFO: renamed from: tryMaxWidth-JN-0ABg, reason: not valid java name */
    public final long m48tryMaxWidthJN0ABg(long j, boolean z) {
        int iRoundToInt;
        int iM451getMaxWidthimpl = Constraints.m451getMaxWidthimpl(j);
        if (iM451getMaxWidthimpl != Integer.MAX_VALUE && (iRoundToInt = ResultKt.roundToInt(iM451getMaxWidthimpl / this.aspectRatio)) > 0) {
            long jIntSize = UnsignedKt.IntSize(iM451getMaxWidthimpl, iRoundToInt);
            if (!z || Utf8.m638isSatisfiedBy4WqzIAM(j, jIntSize)) {
                return jIntSize;
            }
        }
        int i = IntSize.$r8$clinit;
        return 0L;
    }

    /* JADX INFO: renamed from: tryMinHeight-JN-0ABg, reason: not valid java name */
    public final long m49tryMinHeightJN0ABg(long j, boolean z) {
        int iM452getMinHeightimpl = Constraints.m452getMinHeightimpl(j);
        int iRoundToInt = ResultKt.roundToInt(iM452getMinHeightimpl * this.aspectRatio);
        if (iRoundToInt > 0) {
            long jIntSize = UnsignedKt.IntSize(iRoundToInt, iM452getMinHeightimpl);
            if (!z || Utf8.m638isSatisfiedBy4WqzIAM(j, jIntSize)) {
                return jIntSize;
            }
        }
        int i = IntSize.$r8$clinit;
        return 0L;
    }

    /* JADX INFO: renamed from: tryMinWidth-JN-0ABg, reason: not valid java name */
    public final long m50tryMinWidthJN0ABg(long j, boolean z) {
        int iM453getMinWidthimpl = Constraints.m453getMinWidthimpl(j);
        int iRoundToInt = ResultKt.roundToInt(iM453getMinWidthimpl / this.aspectRatio);
        if (iRoundToInt > 0) {
            long jIntSize = UnsignedKt.IntSize(iM453getMinWidthimpl, iRoundToInt);
            if (!z || Utf8.m638isSatisfiedBy4WqzIAM(j, jIntSize)) {
                return jIntSize;
            }
        }
        int i = IntSize.$r8$clinit;
        return 0L;
    }
}
