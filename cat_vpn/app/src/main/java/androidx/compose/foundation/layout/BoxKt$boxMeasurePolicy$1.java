package androidx.compose.foundation.layout;

import androidx.compose.foundation.MagnifierKt$magnifier$1;
import androidx.compose.material3.CheckboxKt$CheckboxImpl$1$1;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: loaded from: classes.dex */
public final class BoxKt$boxMeasurePolicy$1 implements MeasurePolicy {
    public final /* synthetic */ Alignment $alignment;
    public final /* synthetic */ boolean $propagateMinConstraints;

    public BoxKt$boxMeasurePolicy$1(Alignment alignment, boolean z) {
        this.$propagateMinConstraints = z;
        this.$alignment = alignment;
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo2measure3p2s80s(final MeasureScope measureScope, List list, long j) {
        boolean zIsEmpty = list.isEmpty();
        EmptyMap emptyMap = EmptyMap.INSTANCE;
        if (zIsEmpty) {
            return measureScope.layout(Constraints.m453getMinWidthimpl(j), Constraints.m452getMinHeightimpl(j), emptyMap, MagnifierKt$magnifier$1.INSTANCE$12);
        }
        long jM444copyZbe2FdA$default = this.$propagateMinConstraints ? j : Constraints.m444copyZbe2FdA$default(j, 0, 0, 0, 0, 10);
        if (list.size() == 1) {
            final Measurable measurable = (Measurable) list.get(0);
            BoxKt.getBoxChildData(measurable);
            final Placeable placeableMo333measureBRTryo0 = measurable.mo333measureBRTryo0(jM444copyZbe2FdA$default);
            final int iMax = Math.max(Constraints.m453getMinWidthimpl(j), placeableMo333measureBRTryo0.width);
            final int iMax2 = Math.max(Constraints.m452getMinHeightimpl(j), placeableMo333measureBRTryo0.height);
            final Alignment alignment = this.$alignment;
            return measureScope.layout(iMax, iMax2, emptyMap, new Function1() { // from class: androidx.compose.foundation.layout.BoxKt$boxMeasurePolicy$1$measure$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    BoxKt.access$placeInBox((Placeable.PlacementScope) obj, placeableMo333measureBRTryo0, measurable, measureScope.getLayoutDirection(), iMax, iMax2, alignment);
                    return Unit.INSTANCE;
                }
            });
        }
        Placeable[] placeableArr = new Placeable[list.size()];
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        ref$IntRef.element = Constraints.m453getMinWidthimpl(j);
        Ref$IntRef ref$IntRef2 = new Ref$IntRef();
        ref$IntRef2.element = Constraints.m452getMinHeightimpl(j);
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Measurable measurable2 = (Measurable) list.get(i);
            BoxKt.getBoxChildData(measurable2);
            Placeable placeableMo333measureBRTryo02 = measurable2.mo333measureBRTryo0(jM444copyZbe2FdA$default);
            placeableArr[i] = placeableMo333measureBRTryo02;
            ref$IntRef.element = Math.max(ref$IntRef.element, placeableMo333measureBRTryo02.width);
            ref$IntRef2.element = Math.max(ref$IntRef2.element, placeableMo333measureBRTryo02.height);
        }
        return measureScope.layout(ref$IntRef.element, ref$IntRef2.element, emptyMap, new CheckboxKt$CheckboxImpl$1$1(placeableArr, list, measureScope, ref$IntRef, ref$IntRef2, this.$alignment, 1));
    }
}
