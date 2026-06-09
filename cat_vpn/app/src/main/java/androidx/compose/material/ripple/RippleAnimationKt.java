package androidx.compose.material.ripple;

import androidx.compose.ui.ActualKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;

/* JADX INFO: loaded from: classes.dex */
public abstract class RippleAnimationKt {
    public static final float BoundedRippleExtraRadius;

    static {
        int i = Dp.$r8$clinit;
        BoundedRippleExtraRadius = 10;
    }

    /* JADX INFO: renamed from: getRippleEndRadius-cSwnlzA, reason: not valid java name */
    public static final float m98getRippleEndRadiuscSwnlzA(Density density, boolean z, long j) {
        float fM202getDistanceimpl = Offset.m202getDistanceimpl(ActualKt.Offset(Size.m214getWidthimpl(j), Size.m212getHeightimpl(j))) / 2.0f;
        return z ? fM202getDistanceimpl + density.mo36toPx0680j_4(BoundedRippleExtraRadius) : fM202getDistanceimpl;
    }
}
