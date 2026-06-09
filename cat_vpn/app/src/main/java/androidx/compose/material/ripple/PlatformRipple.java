package androidx.compose.material.ripple;

import _COROUTINE.ArtificialStackFrames;
import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.foundation.Indication;
import androidx.compose.foundation.IndicationInstance;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.unit.Dp;
import kotlin.UnsignedKt;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class PlatformRipple implements Indication {
    public final boolean bounded;
    public final State color;
    public final float radius;

    public PlatformRipple(boolean z, float f, MutableState mutableState) {
        this.bounded = z;
        this.radius = f;
        this.color = mutableState;
    }

    /* JADX INFO: renamed from: equals$androidx$compose$material$ripple$Ripple, reason: merged with bridge method [inline-methods] */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PlatformRipple)) {
            return false;
        }
        PlatformRipple platformRipple = (PlatformRipple) obj;
        return this.bounded == platformRipple.bounded && Dp.m455equalsimpl0(this.radius, platformRipple.radius) && UnsignedKt.areEqual(this.color, platformRipple.color);
    }

    /* JADX INFO: renamed from: hashCode$androidx$compose$material$ripple$Ripple, reason: merged with bridge method [inline-methods] */
    public final int hashCode() {
        return this.color.hashCode() + _BOUNDARY$$ExternalSyntheticOutline0.m(this.radius, Boolean.hashCode(this.bounded) * 31, 31);
    }

    @Override // androidx.compose.foundation.Indication
    public final IndicationInstance rememberUpdatedInstance(InteractionSource interactionSource, Composer composer) {
        View rippleContainer;
        RippleIndicationInstance rippleIndicationInstance;
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startReplaceableGroup(988743187);
        RippleTheme rippleTheme = (RippleTheme) composerImpl.consume(RippleThemeKt.LocalRippleTheme);
        composerImpl.startReplaceableGroup(-1524341038);
        State state = this.color;
        long jMo97defaultColorWaAFU9c = (((Color) state.getValue()).value > Color.Unspecified ? 1 : (((Color) state.getValue()).value == Color.Unspecified ? 0 : -1)) != 0 ? ((Color) state.getValue()).value : rippleTheme.mo97defaultColorWaAFU9c(composerImpl);
        composerImpl.end(false);
        MutableState mutableStateRememberUpdatedState = _UtilKt.rememberUpdatedState(new Color(jMo97defaultColorWaAFU9c), composerImpl);
        MutableState mutableStateRememberUpdatedState2 = _UtilKt.rememberUpdatedState(rippleTheme.rippleAlpha(composerImpl), composerImpl);
        boolean z = this.bounded;
        float f = this.radius;
        composerImpl.startReplaceableGroup(331259447);
        composerImpl.startReplaceableGroup(-1737891121);
        Object objConsume = composerImpl.consume(AndroidCompositionLocals_androidKt.LocalView);
        while (!(objConsume instanceof ViewGroup)) {
            ViewParent parent = ((View) objConsume).getParent();
            if (!(parent instanceof View)) {
                throw new IllegalArgumentException(("Couldn't find a valid parent for " + objConsume + ". Are you overriding LocalView and providing a View that is not attached to the view hierarchy?").toString());
            }
            objConsume = parent;
        }
        ViewGroup viewGroup = (ViewGroup) objConsume;
        composerImpl.end(false);
        composerImpl.startReplaceableGroup(1643267286);
        boolean zIsInEditMode = viewGroup.isInEditMode();
        ArtificialStackFrames artificialStackFrames = Alignment.Companion.Empty;
        if (zIsInEditMode) {
            composerImpl.startReplaceableGroup(511388516);
            boolean zChanged = composerImpl.changed(interactionSource) | composerImpl.changed(this);
            Object objNextSlot = composerImpl.nextSlot();
            if (zChanged || objNextSlot == artificialStackFrames) {
                objNextSlot = new CommonRippleIndicationInstance(z, f, mutableStateRememberUpdatedState, mutableStateRememberUpdatedState2);
                composerImpl.updateValue(objNextSlot);
            }
            composerImpl.end(false);
            rippleIndicationInstance = (CommonRippleIndicationInstance) objNextSlot;
            composerImpl.end(false);
        } else {
            composerImpl.end(false);
            int childCount = viewGroup.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    rippleContainer = null;
                    break;
                }
                rippleContainer = viewGroup.getChildAt(i);
                if (rippleContainer instanceof RippleContainer) {
                    break;
                }
                i++;
            }
            if (rippleContainer == null) {
                rippleContainer = new RippleContainer(viewGroup.getContext());
                viewGroup.addView(rippleContainer);
            }
            composerImpl.startReplaceableGroup(1618982084);
            boolean zChanged2 = composerImpl.changed(interactionSource) | composerImpl.changed(this) | composerImpl.changed(rippleContainer);
            Object objNextSlot2 = composerImpl.nextSlot();
            if (zChanged2 || objNextSlot2 == artificialStackFrames) {
                objNextSlot2 = new AndroidRippleIndicationInstance(z, f, mutableStateRememberUpdatedState, mutableStateRememberUpdatedState2, (RippleContainer) rippleContainer);
                composerImpl.updateValue(objNextSlot2);
            }
            composerImpl.end(false);
            rippleIndicationInstance = (AndroidRippleIndicationInstance) objNextSlot2;
        }
        composerImpl.end(false);
        UnsignedKt.LaunchedEffect(rippleIndicationInstance, interactionSource, new Ripple$rememberUpdatedInstance$1(interactionSource, rippleIndicationInstance, null), composerImpl);
        composerImpl.end(false);
        return rippleIndicationInstance;
    }
}
