package androidx.compose.ui;

import androidx.compose.ui.Alignment;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes.dex */
public interface MotionDurationScale extends CoroutineContext.Element {
    public static final /* synthetic */ int $r8$clinit = 0;

    @Override // kotlin.coroutines.CoroutineContext.Element
    default CoroutineContext.Key getKey() {
        return Alignment.Companion.$$INSTANCE$1;
    }

    float getScaleFactor();
}
