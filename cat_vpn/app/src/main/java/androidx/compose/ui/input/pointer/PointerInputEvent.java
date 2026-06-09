package androidx.compose.ui.input.pointer;

import android.view.MotionEvent;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class PointerInputEvent {
    public final MotionEvent motionEvent;
    public final List pointers;

    public PointerInputEvent(ArrayList arrayList, MotionEvent motionEvent) {
        this.pointers = arrayList;
        this.motionEvent = motionEvent;
    }
}
