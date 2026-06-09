package androidx.compose.animation.core;

/* JADX INFO: loaded from: classes.dex */
public final class AnimationResult {
    public final int endReason;
    public final AnimationState endState;

    public AnimationResult(AnimationState animationState, int i) {
        this.endState = animationState;
        this.endReason = i;
    }

    public final String toString() {
        return "AnimationResult(endReason=" + AnimationEndReason$EnumUnboxingLocalUtility.stringValueOf(this.endReason) + ", endState=" + this.endState + ')';
    }
}
