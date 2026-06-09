package androidx.compose.foundation;

import android.view.View;
import android.widget.Magnifier;
import androidx.compose.ui.ActualKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidBlendMode_androidKt$$ExternalSyntheticApiModelOutline0;
import androidx.compose.ui.unit.Density;
import androidx.core.view.DisplayCutoutCompat$$ExternalSyntheticApiModelOutline0;
import kotlin.ResultKt;
import kotlin.UnsignedKt;

/* JADX INFO: loaded from: classes.dex */
public final class PlatformMagnifierFactoryApi29Impl implements PlatformMagnifierFactory {
    public static final PlatformMagnifierFactoryApi29Impl INSTANCE = new PlatformMagnifierFactoryApi29Impl();

    public final class PlatformMagnifierImpl extends PlatformMagnifierFactoryApi28Impl$PlatformMagnifierImpl {
        public PlatformMagnifierImpl(Magnifier magnifier) {
            super(magnifier);
        }

        @Override // androidx.compose.foundation.PlatformMagnifierFactoryApi28Impl$PlatformMagnifierImpl, androidx.compose.foundation.PlatformMagnifier
        /* JADX INFO: renamed from: update-Wko1d7g */
        public final void mo17updateWko1d7g(float f, long j, long j2) {
            boolean zIsNaN = Float.isNaN(f);
            Magnifier magnifier = this.magnifier;
            if (!zIsNaN) {
                magnifier.setZoom(f);
            }
            if (ActualKt.m171isSpecifiedk4lQ0M(j2)) {
                magnifier.show(Offset.m203getXimpl(j), Offset.m204getYimpl(j), Offset.m203getXimpl(j2), Offset.m204getYimpl(j2));
            } else {
                magnifier.show(Offset.m203getXimpl(j), Offset.m204getYimpl(j));
            }
        }
    }

    @Override // androidx.compose.foundation.PlatformMagnifierFactory
    public final PlatformMagnifier create(MagnifierStyle magnifierStyle, View view, Density density, float f) {
        if (UnsignedKt.areEqual(magnifierStyle, MagnifierStyle.TextDefault)) {
            DisplayCutoutCompat$$ExternalSyntheticApiModelOutline0.m();
            return new PlatformMagnifierImpl(DisplayCutoutCompat$$ExternalSyntheticApiModelOutline0.m(view));
        }
        long jMo37toSizeXkaWNTQ = density.mo37toSizeXkaWNTQ(magnifierStyle.size);
        float fMo36toPx0680j_4 = density.mo36toPx0680j_4(Float.NaN);
        float fMo36toPx0680j_42 = density.mo36toPx0680j_4(Float.NaN);
        AndroidBlendMode_androidKt$$ExternalSyntheticApiModelOutline0.m217m();
        Magnifier.Builder builderM = AndroidBlendMode_androidKt$$ExternalSyntheticApiModelOutline0.m(view);
        if (jMo37toSizeXkaWNTQ != Size.Unspecified) {
            builderM.setSize(ResultKt.roundToInt(Size.m214getWidthimpl(jMo37toSizeXkaWNTQ)), ResultKt.roundToInt(Size.m212getHeightimpl(jMo37toSizeXkaWNTQ)));
        }
        if (!Float.isNaN(fMo36toPx0680j_4)) {
            builderM.setCornerRadius(fMo36toPx0680j_4);
        }
        if (!Float.isNaN(fMo36toPx0680j_42)) {
            builderM.setElevation(fMo36toPx0680j_42);
        }
        if (!Float.isNaN(f)) {
            builderM.setInitialZoom(f);
        }
        builderM.setClippingEnabled(true);
        return new PlatformMagnifierImpl(builderM.build());
    }

    @Override // androidx.compose.foundation.PlatformMagnifierFactory
    public final boolean getCanUpdateZoom() {
        return true;
    }
}
