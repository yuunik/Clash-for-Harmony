package androidx.compose.ui.graphics;

import android.graphics.Paint;

/* JADX INFO: loaded from: classes.dex */
public final class WrapperVerificationHelperMethods {
    public static final WrapperVerificationHelperMethods INSTANCE = new WrapperVerificationHelperMethods();

    /* JADX INFO: renamed from: setBlendMode-GB0RdKg, reason: not valid java name */
    public final void m283setBlendModeGB0RdKg(Paint paint, int i) {
        paint.setBlendMode(Matrix.m273toAndroidBlendModes9anfk8(i));
    }
}
