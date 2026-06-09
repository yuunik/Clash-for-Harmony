package androidx.compose.material3;

import androidx.compose.material3.SnackbarHostState;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import kotlin.UnsignedKt;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes.dex */
public final class FadeInFadeOutAnimationItem {
    public final Object key;
    public final Function3 transition;

    public FadeInFadeOutAnimationItem(SnackbarHostState.SnackbarDataImpl snackbarDataImpl, ComposableLambdaImpl composableLambdaImpl) {
        this.key = snackbarDataImpl;
        this.transition = composableLambdaImpl;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FadeInFadeOutAnimationItem)) {
            return false;
        }
        FadeInFadeOutAnimationItem fadeInFadeOutAnimationItem = (FadeInFadeOutAnimationItem) obj;
        return UnsignedKt.areEqual(this.key, fadeInFadeOutAnimationItem.key) && UnsignedKt.areEqual(this.transition, fadeInFadeOutAnimationItem.transition);
    }

    public final int hashCode() {
        Object obj = this.key;
        return this.transition.hashCode() + ((obj == null ? 0 : obj.hashCode()) * 31);
    }

    public final String toString() {
        return "FadeInFadeOutAnimationItem(key=" + this.key + ", transition=" + this.transition + ')';
    }
}
