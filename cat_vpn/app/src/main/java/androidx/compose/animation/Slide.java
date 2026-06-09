package androidx.compose.animation;

import androidx.compose.animation.core.FiniteAnimationSpec;
import kotlin.UnsignedKt;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.internal.ExceptionsConstructorKt$safeCtor$1;

/* JADX INFO: loaded from: classes.dex */
public final class Slide {
    public final FiniteAnimationSpec animationSpec;
    public final Function1 slideOffset;

    public Slide(FiniteAnimationSpec finiteAnimationSpec, ExceptionsConstructorKt$safeCtor$1 exceptionsConstructorKt$safeCtor$1) {
        this.slideOffset = exceptionsConstructorKt$safeCtor$1;
        this.animationSpec = finiteAnimationSpec;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Slide)) {
            return false;
        }
        Slide slide = (Slide) obj;
        return UnsignedKt.areEqual(this.slideOffset, slide.slideOffset) && UnsignedKt.areEqual(this.animationSpec, slide.animationSpec);
    }

    public final int hashCode() {
        return this.animationSpec.hashCode() + (this.slideOffset.hashCode() * 31);
    }

    public final String toString() {
        return "Slide(slideOffset=" + this.slideOffset + ", animationSpec=" + this.animationSpec + ')';
    }
}
