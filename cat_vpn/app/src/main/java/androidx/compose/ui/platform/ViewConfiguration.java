package androidx.compose.ui.platform;

import androidx.compose.ui.unit.Dp;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public interface ViewConfiguration {
    void getDoubleTapMinTimeMillis();

    long getDoubleTapTimeoutMillis();

    long getLongPressTimeoutMillis();

    /* JADX INFO: renamed from: getMinimumTouchTargetSize-MYxV2XQ */
    default long mo355getMinimumTouchTargetSizeMYxV2XQ() {
        float f = 48;
        int i = Dp.$r8$clinit;
        return _UtilKt.m646DpSizeYgX7TsA(f, f);
    }

    float getTouchSlop();
}
