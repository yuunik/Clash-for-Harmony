package androidx.compose.foundation.layout;

import androidx.compose.foundation.MagnifierKt$magnifier$1;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.unit.Constraints;
import java.util.List;
import kotlin.collections.EmptyMap;

/* JADX INFO: loaded from: classes.dex */
public final class SpacerMeasurePolicy implements MeasurePolicy {
    public static final SpacerMeasurePolicy INSTANCE = new SpacerMeasurePolicy();

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo2measure3p2s80s(MeasureScope measureScope, List list, long j) {
        return measureScope.layout(Constraints.m449getHasFixedWidthimpl(j) ? Constraints.m451getMaxWidthimpl(j) : 0, Constraints.m448getHasFixedHeightimpl(j) ? Constraints.m450getMaxHeightimpl(j) : 0, EmptyMap.INSTANCE, MagnifierKt$magnifier$1.INSTANCE$13);
    }
}
