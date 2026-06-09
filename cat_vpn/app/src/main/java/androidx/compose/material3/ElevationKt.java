package androidx.compose.material3;

import androidx.compose.animation.core.CubicBezierEasing;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.TweenSpec;

/* JADX INFO: loaded from: classes.dex */
public abstract class ElevationKt {
    public static final TweenSpec DefaultIncomingSpec;
    public static final TweenSpec DefaultOutgoingSpec;
    public static final TweenSpec HoveredOutgoingSpec;

    static {
        CubicBezierEasing cubicBezierEasing = new CubicBezierEasing(0.4f, 0.6f);
        DefaultIncomingSpec = new TweenSpec(120, EasingKt.FastOutSlowInEasing, 2);
        DefaultOutgoingSpec = new TweenSpec(150, cubicBezierEasing, 2);
        HoveredOutgoingSpec = new TweenSpec(120, cubicBezierEasing, 2);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0032  */
    /* JADX INFO: renamed from: animateElevation-rAjV9yQ, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object m135animateElevationrAjV9yQ(androidx.compose.animation.core.Animatable r2, float r3, androidx.compose.foundation.interaction.Interaction r4, androidx.compose.foundation.interaction.Interaction r5, kotlin.coroutines.Continuation r6) {
        /*
            if (r5 == 0) goto L18
            boolean r4 = r5 instanceof androidx.compose.foundation.interaction.PressInteraction$Press
            if (r4 == 0) goto L7
            goto L15
        L7:
            boolean r4 = r5 instanceof androidx.compose.foundation.interaction.DragInteraction$Start
            if (r4 == 0) goto Lc
            goto L15
        Lc:
            boolean r4 = r5 instanceof androidx.compose.foundation.interaction.HoverInteraction$Enter
            if (r4 == 0) goto L11
            goto L15
        L11:
            boolean r4 = r5 instanceof androidx.compose.foundation.interaction.FocusInteraction$Focus
            if (r4 == 0) goto L32
        L15:
            androidx.compose.animation.core.TweenSpec r4 = androidx.compose.material3.ElevationKt.DefaultIncomingSpec
            goto L33
        L18:
            if (r4 == 0) goto L32
            boolean r5 = r4 instanceof androidx.compose.foundation.interaction.PressInteraction$Press
            if (r5 == 0) goto L1f
            goto L2f
        L1f:
            boolean r5 = r4 instanceof androidx.compose.foundation.interaction.DragInteraction$Start
            if (r5 == 0) goto L24
            goto L2f
        L24:
            boolean r5 = r4 instanceof androidx.compose.foundation.interaction.HoverInteraction$Enter
            if (r5 == 0) goto L2b
            androidx.compose.animation.core.TweenSpec r4 = androidx.compose.material3.ElevationKt.HoveredOutgoingSpec
            goto L33
        L2b:
            boolean r4 = r4 instanceof androidx.compose.foundation.interaction.FocusInteraction$Focus
            if (r4 == 0) goto L32
        L2f:
            androidx.compose.animation.core.TweenSpec r4 = androidx.compose.material3.ElevationKt.DefaultOutgoingSpec
            goto L33
        L32:
            r4 = 0
        L33:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            if (r4 == 0) goto L46
            androidx.compose.ui.unit.Dp r1 = new androidx.compose.ui.unit.Dp
            r1.<init>(r3)
            java.lang.Object r2 = androidx.compose.animation.core.Animatable.animateTo$default(r2, r1, r4, r6)
            if (r2 != r0) goto L45
            return r2
        L45:
            return r5
        L46:
            androidx.compose.ui.unit.Dp r4 = new androidx.compose.ui.unit.Dp
            r4.<init>(r3)
            java.lang.Object r2 = r2.snapTo(r4, r6)
            if (r2 != r0) goto L52
            return r2
        L52:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.ElevationKt.m135animateElevationrAjV9yQ(androidx.compose.animation.core.Animatable, float, androidx.compose.foundation.interaction.Interaction, androidx.compose.foundation.interaction.Interaction, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
