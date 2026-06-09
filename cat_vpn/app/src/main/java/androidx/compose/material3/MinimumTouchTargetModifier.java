package androidx.compose.material3;

import androidx.compose.ui.layout.LayoutModifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.DpSize;
import kotlin.collections.EmptyMap;

/* JADX INFO: loaded from: classes.dex */
public final class MinimumTouchTargetModifier implements LayoutModifier {
    public final long size;

    public MinimumTouchTargetModifier(long j) {
        this.size = j;
    }

    public final boolean equals(Object obj) {
        MinimumTouchTargetModifier minimumTouchTargetModifier = obj instanceof MinimumTouchTargetModifier ? (MinimumTouchTargetModifier) obj : null;
        if (minimumTouchTargetModifier == null) {
            return false;
        }
        int i = DpSize.$r8$clinit;
        return this.size == minimumTouchTargetModifier.size;
    }

    public final int hashCode() {
        int i = DpSize.$r8$clinit;
        return Long.hashCode(this.size);
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo3measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        Placeable placeableMo333measureBRTryo0 = measurable.mo333measureBRTryo0(j);
        int i = placeableMo333measureBRTryo0.width;
        long j2 = this.size;
        int iMax = Math.max(i, measureScope.mo30roundToPx0680j_4(DpSize.m460getWidthD9Ej5fM(j2)));
        int iMax2 = Math.max(placeableMo333measureBRTryo0.height, measureScope.mo30roundToPx0680j_4(DpSize.m459getHeightD9Ej5fM(j2)));
        return measureScope.layout(iMax, iMax2, EmptyMap.INSTANCE, new MinimumTouchTargetModifier$measure$1(iMax, placeableMo333measureBRTryo0, iMax2));
    }
}
