package androidx.compose.ui.graphics;

import androidx.compose.runtime.Latch$await$2$2;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutModifierNode;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class BlockGraphicsLayerModifier extends Modifier.Node implements LayoutModifierNode {
    public Function1 layerBlock;

    public BlockGraphicsLayerModifier(Function1 function1) {
        this.layerBlock = function1;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo183measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        Placeable placeableMo333measureBRTryo0 = measurable.mo333measureBRTryo0(j);
        return measureScope.layout(placeableMo333measureBRTryo0.width, placeableMo333measureBRTryo0.height, EmptyMap.INSTANCE, new Latch$await$2$2(placeableMo333measureBRTryo0, 22, this));
    }

    public final String toString() {
        return "BlockGraphicsLayerModifier(block=" + this.layerBlock + ')';
    }
}
