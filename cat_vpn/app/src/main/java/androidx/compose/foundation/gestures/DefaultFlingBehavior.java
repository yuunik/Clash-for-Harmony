package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.DecayAnimationSpecImpl;
import androidx.compose.ui.MotionDurationScale;

/* JADX INFO: loaded from: classes.dex */
public final class DefaultFlingBehavior {
    public final DecayAnimationSpecImpl flingDecay;
    public final MotionDurationScale motionDurationScale;

    public DefaultFlingBehavior(DecayAnimationSpecImpl decayAnimationSpecImpl) {
        ScrollableKt$DefaultScrollMotionDurationScale$1 scrollableKt$DefaultScrollMotionDurationScale$1 = ScrollableKt.DefaultScrollMotionDurationScale;
        this.flingDecay = decayAnimationSpecImpl;
        this.motionDurationScale = scrollableKt$DefaultScrollMotionDurationScale$1;
    }
}
