package androidx.compose.animation;

import kotlin.UnsignedKt;

/* JADX INFO: loaded from: classes.dex */
public final class ExitTransitionImpl {
    public static final ExitTransitionImpl None = new ExitTransitionImpl(new TransitionData(null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 15));
    public final TransitionData data;

    public ExitTransitionImpl(TransitionData transitionData) {
        this.data = transitionData;
    }

    /* JADX INFO: renamed from: equals$androidx$compose$animation$ExitTransition, reason: merged with bridge method [inline-methods] */
    public final boolean equals(Object obj) {
        return (obj instanceof ExitTransitionImpl) && UnsignedKt.areEqual(((ExitTransitionImpl) obj).data, this.data);
    }

    /* JADX INFO: renamed from: hashCode$androidx$compose$animation$ExitTransition, reason: merged with bridge method [inline-methods] */
    public final int hashCode() {
        return this.data.hashCode();
    }

    public final ExitTransitionImpl plus(ExitTransitionImpl exitTransitionImpl) {
        TransitionData transitionData = this.data;
        Fade fade = transitionData.fade;
        TransitionData transitionData2 = exitTransitionImpl.data;
        if (fade == null) {
            fade = transitionData2.fade;
        }
        Slide slide = transitionData.slide;
        if (slide == null) {
            slide = transitionData2.slide;
        }
        ChangeSize changeSize = transitionData.changeSize;
        if (changeSize == null) {
            changeSize = transitionData2.changeSize;
        }
        transitionData2.getClass();
        return new ExitTransitionImpl(new TransitionData(fade, slide, changeSize));
    }

    /* JADX INFO: renamed from: toString$androidx$compose$animation$ExitTransition, reason: merged with bridge method [inline-methods] */
    public final String toString() {
        if (UnsignedKt.areEqual(this, None)) {
            return "ExitTransition.None";
        }
        StringBuilder sb = new StringBuilder("ExitTransition: \nFade - ");
        TransitionData transitionData = this.data;
        Fade fade = transitionData.fade;
        sb.append(fade != null ? fade.toString() : null);
        sb.append(",\nSlide - ");
        Slide slide = transitionData.slide;
        sb.append(slide != null ? slide.toString() : null);
        sb.append(",\nShrink - ");
        ChangeSize changeSize = transitionData.changeSize;
        sb.append(changeSize != null ? changeSize.toString() : null);
        sb.append(",\nScale - ");
        sb.append((String) null);
        return sb.toString();
    }
}
