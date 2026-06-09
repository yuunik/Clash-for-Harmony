package androidx.compose.material.ripple;

import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.unit.Dp;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public abstract class RippleKt {
    public static final TweenSpec DefaultTweenSpec = new TweenSpec(15, EasingKt.LinearEasing, 2);

    /* JADX INFO: renamed from: rememberRipple-9IZ8Weo, reason: not valid java name */
    public static final PlatformRipple m103rememberRipple9IZ8Weo(float f, Composer composer, int i, int i2) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startReplaceableGroup(1635163520);
        boolean z = (i2 & 1) != 0;
        if ((i2 & 2) != 0) {
            f = Float.NaN;
        }
        MutableState mutableStateRememberUpdatedState = _UtilKt.rememberUpdatedState(new Color((i2 & 4) != 0 ? Color.Unspecified : 0L), composerImpl);
        Boolean boolValueOf = Boolean.valueOf(z);
        Dp dp = new Dp(f);
        composerImpl.startReplaceableGroup(511388516);
        boolean zChanged = composerImpl.changed(boolValueOf) | composerImpl.changed(dp);
        Object objNextSlot = composerImpl.nextSlot();
        if (zChanged || objNextSlot == Alignment.Companion.Empty) {
            objNextSlot = new PlatformRipple(z, f, mutableStateRememberUpdatedState);
            composerImpl.updateValue(objNextSlot);
        }
        composerImpl.end(false);
        PlatformRipple platformRipple = (PlatformRipple) objNextSlot;
        composerImpl.end(false);
        return platformRipple;
    }
}
