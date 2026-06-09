package androidx.compose.ui.layout;

import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LookaheadCapablePlaceable;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public interface MeasureScope extends Density {
    LayoutDirection getLayoutDirection();

    /* JADX WARN: Type inference failed for: r6v0, types: [androidx.compose.ui.layout.MeasureScope$layout$1] */
    default AnonymousClass1 layout(int i, int i2, Map map, Function1 function1) {
        return new MeasureResult(i, i2, map, this, function1) { // from class: androidx.compose.ui.layout.MeasureScope.layout.1
            public final /* synthetic */ Function1 $placementBlock;
            public final /* synthetic */ int $width;
            public final Map alignmentLines;
            public final int height;
            public final /* synthetic */ MeasureScope this$0;
            public final int width;

            {
                this.$width = i;
                this.this$0 = this;
                this.$placementBlock = function1;
                this.width = i;
                this.height = i2;
                this.alignmentLines = map;
            }

            @Override // androidx.compose.ui.layout.MeasureResult
            public final Map getAlignmentLines() {
                return this.alignmentLines;
            }

            @Override // androidx.compose.ui.layout.MeasureResult
            public final int getHeight() {
                return this.height;
            }

            @Override // androidx.compose.ui.layout.MeasureResult
            public final int getWidth() {
                return this.width;
            }

            @Override // androidx.compose.ui.layout.MeasureResult
            public final void placeChildren() {
                Placeable.PlacementScope.Companion companion = Placeable.PlacementScope.Companion;
                MeasureScope measureScope = this.this$0;
                LayoutDirection layoutDirection = measureScope.getLayoutDirection();
                LookaheadCapablePlaceable lookaheadCapablePlaceable = measureScope instanceof LookaheadCapablePlaceable ? (LookaheadCapablePlaceable) measureScope : null;
                int i3 = Placeable.PlacementScope.parentWidth;
                LayoutDirection layoutDirection2 = Placeable.PlacementScope.parentLayoutDirection;
                Placeable.PlacementScope.parentWidth = this.$width;
                Placeable.PlacementScope.parentLayoutDirection = layoutDirection;
                boolean zAccess$configureForPlacingForAlignment = Placeable.PlacementScope.Companion.access$configureForPlacingForAlignment(lookaheadCapablePlaceable);
                this.$placementBlock.invoke(companion);
                if (lookaheadCapablePlaceable != null) {
                    lookaheadCapablePlaceable.isPlacingForAlignment = zAccess$configureForPlacingForAlignment;
                }
                Placeable.PlacementScope.parentWidth = i3;
                Placeable.PlacementScope.parentLayoutDirection = layoutDirection2;
            }
        };
    }
}
