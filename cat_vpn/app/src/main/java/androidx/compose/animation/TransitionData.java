package androidx.compose.animation;

import kotlin.UnsignedKt;

/* JADX INFO: loaded from: classes.dex */
public final class TransitionData {
    public final ChangeSize changeSize;
    public final Fade fade;
    public final Slide slide;

    public TransitionData(Fade fade, Slide slide, ChangeSize changeSize) {
        this.fade = fade;
        this.slide = slide;
        this.changeSize = changeSize;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TransitionData)) {
            return false;
        }
        TransitionData transitionData = (TransitionData) obj;
        return UnsignedKt.areEqual(this.fade, transitionData.fade) && UnsignedKt.areEqual(this.slide, transitionData.slide) && UnsignedKt.areEqual(this.changeSize, transitionData.changeSize) && UnsignedKt.areEqual(null, null);
    }

    public final int hashCode() {
        Fade fade = this.fade;
        int iHashCode = (fade == null ? 0 : fade.hashCode()) * 31;
        Slide slide = this.slide;
        int iHashCode2 = (iHashCode + (slide == null ? 0 : slide.hashCode())) * 31;
        ChangeSize changeSize = this.changeSize;
        return ((iHashCode2 + (changeSize == null ? 0 : changeSize.hashCode())) * 31) + 0;
    }

    public final String toString() {
        return "TransitionData(fade=" + this.fade + ", slide=" + this.slide + ", changeSize=" + this.changeSize + ", scale=null)";
    }

    public /* synthetic */ TransitionData(Fade fade, Slide slide, ChangeSize changeSize, int i) {
        this((i & 1) != 0 ? null : fade, (i & 2) != 0 ? null : slide, (i & 4) != 0 ? null : changeSize);
    }
}
