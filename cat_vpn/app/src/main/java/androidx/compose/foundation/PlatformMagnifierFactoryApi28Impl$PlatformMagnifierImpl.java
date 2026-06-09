package androidx.compose.foundation;

import android.widget.Magnifier;
import androidx.compose.ui.geometry.Offset;

/* JADX INFO: loaded from: classes.dex */
public class PlatformMagnifierFactoryApi28Impl$PlatformMagnifierImpl implements PlatformMagnifier {
    public final Magnifier magnifier;

    public PlatformMagnifierFactoryApi28Impl$PlatformMagnifierImpl(Magnifier magnifier) {
        this.magnifier = magnifier;
    }

    @Override // androidx.compose.foundation.PlatformMagnifier
    /* JADX INFO: renamed from: update-Wko1d7g */
    public void mo17updateWko1d7g(float f, long j, long j2) {
        this.magnifier.show(Offset.m203getXimpl(j), Offset.m204getYimpl(j));
    }
}
