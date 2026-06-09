package androidx.compose.material3;

import androidx.compose.animation.EnterExitState;
import androidx.compose.animation.Slide;
import androidx.compose.animation.SlideModifier;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.startup.StartupException;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class OutlinedTextFieldKt$outlineCutout$1 extends Lambda implements Function1 {
    public final /* synthetic */ long $labelSize;
    public final /* synthetic */ Object $paddingValues;
    public final /* synthetic */ int $r8$classId;

    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LayoutDirection.values().length];
            iArr[1] = 1;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ OutlinedTextFieldKt$outlineCutout$1(long j, PaddingValuesImpl paddingValuesImpl) {
        super(1);
        this.$r8$classId = 0;
        this.$labelSize = j;
        this.$paddingValues = paddingValuesImpl;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Function1 function1;
        Function1 function12;
        Unit unit = Unit.INSTANCE;
        int i = this.$r8$classId;
        long j = this.$labelSize;
        Object obj2 = this.$paddingValues;
        switch (i) {
            case 0:
                ContentDrawScope contentDrawScope = (ContentDrawScope) obj;
                float fM214getWidthimpl = Size.m214getWidthimpl(j);
                if (fM214getWidthimpl > 0.0f) {
                    LayoutNodeDrawScope layoutNodeDrawScope = (LayoutNodeDrawScope) contentDrawScope;
                    float fMo36toPx0680j_4 = layoutNodeDrawScope.mo36toPx0680j_4(OutlinedTextFieldKt.OutlinedTextFieldInnerPadding);
                    float fMo36toPx0680j_42 = layoutNodeDrawScope.mo36toPx0680j_4(((PaddingValuesImpl) obj2).m53calculateLeftPaddingu2uoSUM(layoutNodeDrawScope.getLayoutDirection())) - fMo36toPx0680j_4;
                    float f = 2;
                    float fM214getWidthimpl2 = (fMo36toPx0680j_4 * f) + fM214getWidthimpl + fMo36toPx0680j_42;
                    LayoutDirection layoutDirection = layoutNodeDrawScope.getLayoutDirection();
                    int[] iArr = WhenMappings.$EnumSwitchMapping$0;
                    float fM214getWidthimpl3 = iArr[layoutDirection.ordinal()] == 1 ? Size.m214getWidthimpl(layoutNodeDrawScope.mo321getSizeNHjbRc()) - fM214getWidthimpl2 : fMo36toPx0680j_42 < 0.0f ? 0.0f : fMo36toPx0680j_42;
                    if (iArr[layoutNodeDrawScope.getLayoutDirection().ordinal()] == 1) {
                        fM214getWidthimpl2 = Size.m214getWidthimpl(layoutNodeDrawScope.mo321getSizeNHjbRc()) - (fMo36toPx0680j_42 >= 0.0f ? fMo36toPx0680j_42 : 0.0f);
                    }
                    float fM212getHeightimpl = Size.m212getHeightimpl(j);
                    float f2 = (-fM212getHeightimpl) / f;
                    float f3 = fM212getHeightimpl / f;
                    CanvasDrawScope$drawContext$1 canvasDrawScope$drawContext$1 = layoutNodeDrawScope.canvasDrawScope.drawContext;
                    long jM304getSizeNHjbRc = canvasDrawScope$drawContext$1.m304getSizeNHjbRc();
                    canvasDrawScope$drawContext$1.getCanvas().save();
                    canvasDrawScope$drawContext$1.transform.m306clipRectN_I0leg(fM214getWidthimpl3, f2, fM214getWidthimpl2, f3, 0);
                    layoutNodeDrawScope.drawContent();
                    canvasDrawScope$drawContext$1.getCanvas().restore();
                    canvasDrawScope$drawContext$1.m305setSizeuvyYCjk(jM304getSizeNHjbRc);
                } else {
                    ((LayoutNodeDrawScope) contentDrawScope).drawContent();
                }
                return unit;
            case 1:
                EnterExitState enterExitState = (EnterExitState) obj;
                SlideModifier slideModifier = (SlideModifier) obj2;
                Slide slide = (Slide) slideModifier.slideIn.getValue();
                long j2 = (slide == null || (function12 = slide.slideOffset) == null) ? IntOffset.Zero : ((IntOffset) function12.invoke(new IntSize(j))).packedValue;
                Slide slide2 = (Slide) slideModifier.slideOut.getValue();
                long j3 = (slide2 == null || (function1 = slide2.slideOffset) == null) ? IntOffset.Zero : ((IntOffset) function1.invoke(new IntSize(j))).packedValue;
                int iOrdinal = enterExitState.ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal == 1) {
                        j2 = IntOffset.Zero;
                    } else {
                        if (iOrdinal != 2) {
                            throw new StartupException();
                        }
                        j2 = j3;
                    }
                }
                return new IntOffset(j2);
            default:
                Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
                Iterator it = ((List) obj2).iterator();
                while (it.hasNext()) {
                    Placeable.PlacementScope.m346place70tqf50$default(placementScope, (Placeable) it.next(), j);
                }
                return unit;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ OutlinedTextFieldKt$outlineCutout$1(Object obj, long j, int i) {
        super(1);
        this.$r8$classId = i;
        this.$paddingValues = obj;
        this.$labelSize = j;
    }
}
