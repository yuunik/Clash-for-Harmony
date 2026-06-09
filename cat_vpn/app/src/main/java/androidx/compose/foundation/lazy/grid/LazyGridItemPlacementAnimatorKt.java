package androidx.compose.foundation.lazy.grid;

import androidx.compose.animation.core.SpringSpec;
import androidx.compose.animation.core.VisibilityThresholdsKt;
import androidx.compose.ui.unit.IntOffset;
import java.util.Map;
import kotlin.ResultKt;
import okio.Okio;

/* JADX INFO: loaded from: classes.dex */
public abstract class LazyGridItemPlacementAnimatorKt {
    public static final SpringSpec InterruptionSpec;

    static {
        int i = IntOffset.$r8$clinit;
        Map map = VisibilityThresholdsKt.visibilityThresholdMap;
        InterruptionSpec = Okio.spring$default(400.0f, new IntOffset(ResultKt.IntOffset(1, 1)), 1);
    }
}
