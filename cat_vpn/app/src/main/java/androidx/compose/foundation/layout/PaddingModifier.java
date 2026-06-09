package androidx.compose.foundation.layout;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import androidx.compose.ui.layout.LayoutModifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Dp;
import kotlin.collections.EmptyMap;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public final class PaddingModifier extends Utf8 implements LayoutModifier {
    public final float bottom;
    public final float end;
    public final float start;
    public final float top;

    public PaddingModifier(float f, float f2, float f3, float f4) {
        this.start = f;
        this.top = f2;
        this.end = f3;
        this.bottom = f4;
        if (!((f >= 0.0f || Dp.m455equalsimpl0(f, Float.NaN)) && (f2 >= 0.0f || Dp.m455equalsimpl0(f2, Float.NaN)) && ((f3 >= 0.0f || Dp.m455equalsimpl0(f3, Float.NaN)) && (f4 >= 0.0f || Dp.m455equalsimpl0(f4, Float.NaN))))) {
            throw new IllegalArgumentException("Padding must be non-negative".toString());
        }
    }

    public final boolean equals(Object obj) {
        PaddingModifier paddingModifier = obj instanceof PaddingModifier ? (PaddingModifier) obj : null;
        return paddingModifier != null && Dp.m455equalsimpl0(this.start, paddingModifier.start) && Dp.m455equalsimpl0(this.top, paddingModifier.top) && Dp.m455equalsimpl0(this.end, paddingModifier.end) && Dp.m455equalsimpl0(this.bottom, paddingModifier.bottom);
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + _BOUNDARY$$ExternalSyntheticOutline0.m(this.bottom, _BOUNDARY$$ExternalSyntheticOutline0.m(this.end, _BOUNDARY$$ExternalSyntheticOutline0.m(this.top, Float.hashCode(this.start) * 31, 31), 31), 31);
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo3measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        int iMo30roundToPx0680j_4 = measureScope.mo30roundToPx0680j_4(this.end) + measureScope.mo30roundToPx0680j_4(this.start);
        int iMo30roundToPx0680j_42 = measureScope.mo30roundToPx0680j_4(this.bottom) + measureScope.mo30roundToPx0680j_4(this.top);
        Placeable placeableMo333measureBRTryo0 = measurable.mo333measureBRTryo0(Utf8.m640offsetNN6EwU(-iMo30roundToPx0680j_4, -iMo30roundToPx0680j_42, j));
        return measureScope.layout(Utf8.m633constrainWidthK40F9xA(j, placeableMo333measureBRTryo0.width + iMo30roundToPx0680j_4), Utf8.m632constrainHeightK40F9xA(j, placeableMo333measureBRTryo0.height + iMo30roundToPx0680j_42), EmptyMap.INSTANCE, new PaddingModifier$measure$1(this, placeableMo333measureBRTryo0, measureScope, 0));
    }
}
