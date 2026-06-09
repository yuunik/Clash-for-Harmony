package androidx.compose.foundation.lazy.grid;

import androidx.compose.animation.core.SpringSpec;
import androidx.compose.animation.core.VisibilityThresholdsKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.IntOffset;
import java.util.Map;
import kotlin.ResultKt;
import okio.Okio;

/* JADX INFO: loaded from: classes.dex */
public interface LazyGridItemScope {
    static Modifier animateItemPlacement$default(LazyGridItemScope lazyGridItemScope, Modifier modifier) {
        int i = IntOffset.$r8$clinit;
        Map map = VisibilityThresholdsKt.visibilityThresholdMap;
        SpringSpec springSpecSpring$default = Okio.spring$default(400.0f, new IntOffset(ResultKt.IntOffset(1, 1)), 1);
        ((LazyGridItemScopeImpl) lazyGridItemScope).getClass();
        return modifier.then(new AnimateItemPlacementModifier(springSpecSpring$default));
    }
}
