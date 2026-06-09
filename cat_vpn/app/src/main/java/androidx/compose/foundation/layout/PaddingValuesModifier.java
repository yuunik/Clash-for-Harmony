package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.LayoutModifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.UnsignedKt;
import kotlin.collections.EmptyMap;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public final class PaddingValuesModifier extends Utf8 implements LayoutModifier {
    public final PaddingValuesImpl paddingValues;

    public PaddingValuesModifier(PaddingValuesImpl paddingValuesImpl) {
        this.paddingValues = paddingValuesImpl;
    }

    public final boolean equals(Object obj) {
        PaddingValuesModifier paddingValuesModifier = obj instanceof PaddingValuesModifier ? (PaddingValuesModifier) obj : null;
        if (paddingValuesModifier == null) {
            return false;
        }
        return UnsignedKt.areEqual(this.paddingValues, paddingValuesModifier.paddingValues);
    }

    public final int hashCode() {
        return this.paddingValues.hashCode();
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo3measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        LayoutDirection layoutDirection = measureScope.getLayoutDirection();
        PaddingValuesImpl paddingValuesImpl = this.paddingValues;
        boolean z = false;
        float f = 0;
        int iCompare = Float.compare(paddingValuesImpl.m53calculateLeftPaddingu2uoSUM(layoutDirection), f);
        float f2 = paddingValuesImpl.bottom;
        float f3 = paddingValuesImpl.top;
        if (iCompare >= 0 && Float.compare(f3, f) >= 0 && Float.compare(paddingValuesImpl.m54calculateRightPaddingu2uoSUM(measureScope.getLayoutDirection()), f) >= 0 && Float.compare(f2, f) >= 0) {
            z = true;
        }
        if (!z) {
            throw new IllegalArgumentException("Padding must be non-negative".toString());
        }
        int iMo30roundToPx0680j_4 = measureScope.mo30roundToPx0680j_4(paddingValuesImpl.m54calculateRightPaddingu2uoSUM(measureScope.getLayoutDirection())) + measureScope.mo30roundToPx0680j_4(paddingValuesImpl.m53calculateLeftPaddingu2uoSUM(measureScope.getLayoutDirection()));
        int iMo30roundToPx0680j_42 = measureScope.mo30roundToPx0680j_4(f2) + measureScope.mo30roundToPx0680j_4(f3);
        Placeable placeableMo333measureBRTryo0 = measurable.mo333measureBRTryo0(Utf8.m640offsetNN6EwU(-iMo30roundToPx0680j_4, -iMo30roundToPx0680j_42, j));
        return measureScope.layout(Utf8.m633constrainWidthK40F9xA(j, placeableMo333measureBRTryo0.width + iMo30roundToPx0680j_4), Utf8.m632constrainHeightK40F9xA(j, placeableMo333measureBRTryo0.height + iMo30roundToPx0680j_42), EmptyMap.INSTANCE, new PaddingModifier$measure$1(placeableMo333measureBRTryo0, measureScope, this));
    }
}
