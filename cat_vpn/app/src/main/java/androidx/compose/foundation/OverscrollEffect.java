package androidx.compose.foundation;

import androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$performFling$1;
import androidx.compose.runtime.RecomposeScopeImpl$end$1$2;
import androidx.compose.ui.Modifier;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes.dex */
public interface OverscrollEffect {
    /* JADX INFO: renamed from: applyToFling-BMRW4eQ */
    Object mo9applyToFlingBMRW4eQ(long j, ScrollingLogic$onDragStopped$performFling$1 scrollingLogic$onDragStopped$performFling$1, Continuation continuation);

    /* JADX INFO: renamed from: applyToScroll-Rhakbz0 */
    long mo10applyToScrollRhakbz0(long j, int i, RecomposeScopeImpl$end$1$2 recomposeScopeImpl$end$1$2);

    Modifier getEffectModifier();

    boolean isInProgress();
}
