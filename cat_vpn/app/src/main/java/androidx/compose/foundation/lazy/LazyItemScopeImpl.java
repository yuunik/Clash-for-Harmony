package androidx.compose.foundation.lazy;

import androidx.compose.animation.core.SpringSpec;
import androidx.compose.animation.core.VisibilityThresholdsKt;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.IntOffset;
import java.util.Map;
import kotlin.ResultKt;
import okio.Okio;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class LazyItemScopeImpl {
    public final ParcelableSnapshotMutableState maxWidthState = _UtilKt.mutableStateOf$default(Integer.MAX_VALUE);
    public final ParcelableSnapshotMutableState maxHeightState = _UtilKt.mutableStateOf$default(Integer.MAX_VALUE);

    public static Modifier animateItemPlacement$default(LazyItemScopeImpl lazyItemScopeImpl) {
        int i = IntOffset.$r8$clinit;
        Map map = VisibilityThresholdsKt.visibilityThresholdMap;
        SpringSpec springSpecSpring$default = Okio.spring$default(400.0f, new IntOffset(ResultKt.IntOffset(1, 1)), 1);
        lazyItemScopeImpl.getClass();
        return new AnimateItemPlacementModifier(springSpecSpring$default);
    }
}
