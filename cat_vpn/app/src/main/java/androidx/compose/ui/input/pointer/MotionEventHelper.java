package androidx.compose.ui.input.pointer;

import android.view.MotionEvent;
import androidx.compose.ui.ActualKt;

/* JADX INFO: loaded from: classes.dex */
public final class MotionEventHelper {
    public static final MotionEventHelper INSTANCE = new MotionEventHelper();

    /* JADX INFO: renamed from: toRawOffset-dBAh8RU, reason: not valid java name */
    public final long m329toRawOffsetdBAh8RU(MotionEvent motionEvent, int i) {
        return ActualKt.Offset(motionEvent.getRawX(i), motionEvent.getRawY(i));
    }
}
