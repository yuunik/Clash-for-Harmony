package androidx.compose.foundation.layout;

import androidx.compose.animation.core.AnimationEndReason$EnumUnboxingLocalUtility;
import androidx.compose.foundation.ClickableKt$clickable$4$gesture$1$1;
import androidx.compose.ui.ComposedModifierKt$materialize$result$1;
import androidx.compose.ui.layout.LayoutModifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public final class WrapContentModifier extends Utf8 implements LayoutModifier {
    public final Object align;
    public final Function2 alignmentCallback;
    public final int direction;
    public final boolean unbounded;

    public WrapContentModifier(int i, boolean z, ComposedModifierKt$materialize$result$1 composedModifierKt$materialize$result$1, Object obj, ClickableKt$clickable$4$gesture$1$1.AnonymousClass2 anonymousClass2) {
        this.direction = i;
        this.unbounded = z;
        this.alignmentCallback = composedModifierKt$materialize$result$1;
        this.align = obj;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof WrapContentModifier)) {
            return false;
        }
        WrapContentModifier wrapContentModifier = (WrapContentModifier) obj;
        return this.direction == wrapContentModifier.direction && this.unbounded == wrapContentModifier.unbounded && UnsignedKt.areEqual(this.align, wrapContentModifier.align);
    }

    public final int hashCode() {
        return this.align.hashCode() + ((Boolean.hashCode(this.unbounded) + (AnimationEndReason$EnumUnboxingLocalUtility.ordinal(this.direction) * 31)) * 31);
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo3measure3p2s80s(final MeasureScope measureScope, Measurable measurable, long j) {
        int i = this.direction;
        int iM453getMinWidthimpl = i != 1 ? 0 : Constraints.m453getMinWidthimpl(j);
        int iM452getMinHeightimpl = i == 2 ? Constraints.m452getMinHeightimpl(j) : 0;
        boolean z = this.unbounded;
        final Placeable placeableMo333measureBRTryo0 = measurable.mo333measureBRTryo0(Utf8.Constraints(iM453getMinWidthimpl, (i == 1 || !z) ? Constraints.m451getMaxWidthimpl(j) : Integer.MAX_VALUE, iM452getMinHeightimpl, (i == 2 || !z) ? Constraints.m450getMaxHeightimpl(j) : Integer.MAX_VALUE));
        final int iCoerceIn = Utf8.coerceIn(placeableMo333measureBRTryo0.width, Constraints.m453getMinWidthimpl(j), Constraints.m451getMaxWidthimpl(j));
        final int iCoerceIn2 = Utf8.coerceIn(placeableMo333measureBRTryo0.height, Constraints.m452getMinHeightimpl(j), Constraints.m450getMaxHeightimpl(j));
        return measureScope.layout(iCoerceIn, iCoerceIn2, EmptyMap.INSTANCE, new Function1() { // from class: androidx.compose.foundation.layout.WrapContentModifier$measure$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Function2 function2 = this.this$0.alignmentCallback;
                Placeable placeable = placeableMo333measureBRTryo0;
                Placeable.PlacementScope.m346place70tqf50$default((Placeable.PlacementScope) obj, placeable, ((IntOffset) function2.invoke(new IntSize(UnsignedKt.IntSize(iCoerceIn - placeable.width, iCoerceIn2 - placeable.height)), measureScope.getLayoutDirection())).packedValue);
                return Unit.INSTANCE;
            }
        });
    }
}
