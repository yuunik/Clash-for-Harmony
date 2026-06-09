package androidx.compose.animation;

import androidx.compose.animation.core.Transition;
import androidx.compose.foundation.MagnifierKt$magnifier$4;
import androidx.compose.material3.OutlinedTextFieldKt$outlineCutout$1;
import androidx.compose.runtime.State;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.IntOffset;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class SlideModifier extends LayoutModifierWithPassThroughIntrinsics {
    public final Transition.DeferredAnimation lazyAnimation;
    public final State slideIn;
    public final State slideOut;
    public final MagnifierKt$magnifier$4.AnonymousClass3 transitionSpec = new MagnifierKt$magnifier$4.AnonymousClass3(3, this);

    public SlideModifier(Transition.DeferredAnimation deferredAnimation, State state, State state2) {
        this.lazyAnimation = deferredAnimation;
        this.slideIn = state;
        this.slideOut = state2;
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo3measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        final Placeable placeableMo333measureBRTryo0 = measurable.mo333measureBRTryo0(j);
        final long jIntSize = UnsignedKt.IntSize(placeableMo333measureBRTryo0.width, placeableMo333measureBRTryo0.height);
        return measureScope.layout(placeableMo333measureBRTryo0.width, placeableMo333measureBRTryo0.height, EmptyMap.INSTANCE, new Function1() { // from class: androidx.compose.animation.SlideModifier$measure$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                SlideModifier slideModifier = this.this$0;
                Placeable.PlacementScope.m349placeWithLayeraW9wM$default((Placeable.PlacementScope) obj, placeableMo333measureBRTryo0, ((IntOffset) slideModifier.lazyAnimation.animate(slideModifier.transitionSpec, new OutlinedTextFieldKt$outlineCutout$1(slideModifier, jIntSize, 1)).getValue()).packedValue);
                return Unit.INSTANCE;
            }
        });
    }
}
