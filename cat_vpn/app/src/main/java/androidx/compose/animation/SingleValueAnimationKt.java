package androidx.compose.animation;

import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.animation.core.TwoWayConverterImpl;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.State;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.colorspace.ColorSpace;
import kotlin.jvm.functions.Function1;
import okio.Okio;

/* JADX INFO: loaded from: classes.dex */
public abstract class SingleValueAnimationKt {
    public static final SpringSpec colorDefaultSpring = Okio.spring$default(0.0f, null, 7);

    /* JADX INFO: renamed from: animateColorAsState-KTwxG1Y, reason: not valid java name */
    public static final State m4animateColorAsStateKTwxG1Y(long j, TweenSpec tweenSpec, Composer composer, int i) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startReplaceableGroup(-1942442407);
        State stateM5animateColorAsStateeuL9pac = m5animateColorAsStateeuL9pac(j, tweenSpec, null, composerImpl, (i & 14) | 64 | ((i << 3) & 7168), 4);
        composerImpl.end(false);
        return stateM5animateColorAsStateeuL9pac;
    }

    /* JADX INFO: renamed from: animateColorAsState-euL9pac, reason: not valid java name */
    public static final State m5animateColorAsStateeuL9pac(long j, AnimationSpec animationSpec, Function1 function1, Composer composer, int i, int i2) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startReplaceableGroup(-451899108);
        if ((i2 & 2) != 0) {
            animationSpec = colorDefaultSpring;
        }
        AnimationSpec animationSpec2 = animationSpec;
        String str = (i2 & 4) != 0 ? "ColorAnimation" : null;
        Function1 function12 = (i2 & 8) != 0 ? null : function1;
        ColorSpace colorSpaceM255getColorSpaceimpl = Color.m255getColorSpaceimpl(j);
        composerImpl.startReplaceableGroup(1157296644);
        boolean zChanged = composerImpl.changed(colorSpaceM255getColorSpaceimpl);
        Object objNextSlot = composerImpl.nextSlot();
        if (zChanged || objNextSlot == Alignment.Companion.Empty) {
            objNextSlot = (TwoWayConverterImpl) EnterExitTransitionKt.AnonymousClass1.INSTANCE$2.invoke(Color.m255getColorSpaceimpl(j));
            composerImpl.updateValue(objNextSlot);
        }
        composerImpl.end(false);
        int i3 = i << 6;
        State stateAnimateValueAsState = AnimateAsStateKt.animateValueAsState(new Color(j), (TwoWayConverterImpl) objNextSlot, animationSpec2, null, str, function12, composerImpl, (i3 & 458752) | (i & 14) | 576 | (57344 & i3), 8);
        composerImpl.end(false);
        return stateAnimateValueAsState;
    }
}
