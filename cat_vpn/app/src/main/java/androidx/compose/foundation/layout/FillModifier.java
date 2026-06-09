package androidx.compose.foundation.layout;

import androidx.compose.animation.core.AnimationEndReason$EnumUnboxingLocalUtility;
import androidx.compose.material3.SwitchKt$SwitchImpl$1$1$1;
import androidx.compose.ui.draw.PainterModifierNode$measure$1;
import androidx.compose.ui.layout.LayoutModifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import kotlin.ResultKt;
import kotlin.collections.EmptyMap;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public final class FillModifier extends Utf8 implements LayoutModifier {
    public final int direction;
    public final float fraction;

    public FillModifier(int i, float f, SwitchKt$SwitchImpl$1$1$1 switchKt$SwitchImpl$1$1$1) {
        this.direction = i;
        this.fraction = f;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof FillModifier)) {
            return false;
        }
        FillModifier fillModifier = (FillModifier) obj;
        if (this.direction == fillModifier.direction) {
            return (this.fraction > fillModifier.fraction ? 1 : (this.fraction == fillModifier.fraction ? 0 : -1)) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.fraction) + (AnimationEndReason$EnumUnboxingLocalUtility.ordinal(this.direction) * 31);
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo3measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        int iM453getMinWidthimpl;
        int iM451getMaxWidthimpl;
        int iM450getMaxHeightimpl;
        int iCoerceIn;
        boolean zM447getHasBoundedWidthimpl = Constraints.m447getHasBoundedWidthimpl(j);
        float f = this.fraction;
        int i = this.direction;
        if (!zM447getHasBoundedWidthimpl || i == 1) {
            iM453getMinWidthimpl = Constraints.m453getMinWidthimpl(j);
            iM451getMaxWidthimpl = Constraints.m451getMaxWidthimpl(j);
        } else {
            iM453getMinWidthimpl = Utf8.coerceIn(ResultKt.roundToInt(Constraints.m451getMaxWidthimpl(j) * f), Constraints.m453getMinWidthimpl(j), Constraints.m451getMaxWidthimpl(j));
            iM451getMaxWidthimpl = iM453getMinWidthimpl;
        }
        if (!Constraints.m446getHasBoundedHeightimpl(j) || i == 2) {
            int iM452getMinHeightimpl = Constraints.m452getMinHeightimpl(j);
            iM450getMaxHeightimpl = Constraints.m450getMaxHeightimpl(j);
            iCoerceIn = iM452getMinHeightimpl;
        } else {
            iCoerceIn = Utf8.coerceIn(ResultKt.roundToInt(Constraints.m450getMaxHeightimpl(j) * f), Constraints.m452getMinHeightimpl(j), Constraints.m450getMaxHeightimpl(j));
            iM450getMaxHeightimpl = iCoerceIn;
        }
        Placeable placeableMo333measureBRTryo0 = measurable.mo333measureBRTryo0(Utf8.Constraints(iM453getMinWidthimpl, iM451getMaxWidthimpl, iCoerceIn, iM450getMaxHeightimpl));
        return measureScope.layout(placeableMo333measureBRTryo0.width, placeableMo333measureBRTryo0.height, EmptyMap.INSTANCE, new PainterModifierNode$measure$1(placeableMo333measureBRTryo0, 3));
    }
}
