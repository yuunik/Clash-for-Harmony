package androidx.compose.foundation.text;

import _COROUTINE.ArtificialStackFrames;
import androidx.compose.foundation.ScrollState$Companion$Saver$1;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.StructuralEqualityPolicy;
import androidx.compose.runtime.saveable.SaverKt$Saver$1;
import androidx.compose.ui.ActualKt;
import androidx.compose.ui.focus.FocusProperties$exit$1;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.text.TextRange;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class TextFieldScrollerPosition {
    public static final ArtificialStackFrames Companion = new ArtificialStackFrames(23, 0);
    public static final SaverKt$Saver$1 Saver = ActualKt.listSaver(ScrollState$Companion$Saver$1.INSTANCE$23, FocusProperties$exit$1.INSTANCE$3);
    public final ParcelableSnapshotMutableState offset$delegate;
    public final ParcelableSnapshotMutableState orientation$delegate;
    public final ParcelableSnapshotMutableState maximum$delegate = _UtilKt.mutableStateOf$default(Float.valueOf(0.0f));
    public Rect previousCursorRect = Rect.Zero;
    public long previousSelection = TextRange.Zero;

    public TextFieldScrollerPosition(Orientation orientation, float f) {
        this.offset$delegate = _UtilKt.mutableStateOf$default(Float.valueOf(f));
        this.orientation$delegate = new ParcelableSnapshotMutableState(orientation, StructuralEqualityPolicy.INSTANCE);
    }

    public final float getMaximum() {
        return ((Number) this.maximum$delegate.getValue()).floatValue();
    }

    public final float getOffset() {
        return ((Number) this.offset$delegate.getValue()).floatValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void update(androidx.compose.foundation.gestures.Orientation r9, androidx.compose.ui.geometry.Rect r10, int r11, int r12) {
        /*
            r8 = this;
            int r12 = r12 - r11
            float r12 = (float) r12
            androidx.compose.runtime.ParcelableSnapshotMutableState r0 = r8.maximum$delegate
            java.lang.Float r1 = java.lang.Float.valueOf(r12)
            r0.setValue(r1)
            androidx.compose.ui.geometry.Rect r0 = r8.previousCursorRect
            float r1 = r0.left
            float r2 = r10.left
            int r1 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            r3 = 1
            r4 = 0
            if (r1 != 0) goto L19
            r1 = r3
            goto L1a
        L19:
            r1 = r4
        L1a:
            androidx.compose.runtime.ParcelableSnapshotMutableState r5 = r8.offset$delegate
            r6 = 0
            float r7 = r10.top
            if (r1 == 0) goto L2c
            float r0 = r0.top
            int r0 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r0 != 0) goto L29
            r0 = r3
            goto L2a
        L29:
            r0 = r4
        L2a:
            if (r0 != 0) goto L6d
        L2c:
            androidx.compose.foundation.gestures.Orientation r0 = androidx.compose.foundation.gestures.Orientation.Vertical
            if (r9 != r0) goto L31
            goto L32
        L31:
            r3 = r4
        L32:
            if (r3 == 0) goto L35
            r2 = r7
        L35:
            if (r3 == 0) goto L3a
            float r9 = r10.bottom
            goto L3c
        L3a:
            float r9 = r10.right
        L3c:
            float r0 = r8.getOffset()
            float r11 = (float) r11
            float r1 = r0 + r11
            int r3 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r3 <= 0) goto L48
            goto L52
        L48:
            int r3 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r3 >= 0) goto L54
            float r4 = r9 - r2
            int r4 = (r4 > r11 ? 1 : (r4 == r11 ? 0 : -1))
            if (r4 <= 0) goto L54
        L52:
            float r9 = r9 - r1
            goto L5f
        L54:
            if (r3 >= 0) goto L5e
            float r9 = r9 - r2
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 > 0) goto L5e
            float r9 = r2 - r0
            goto L5f
        L5e:
            r9 = r6
        L5f:
            float r11 = r8.getOffset()
            float r11 = r11 + r9
            java.lang.Float r9 = java.lang.Float.valueOf(r11)
            r5.setValue(r9)
            r8.previousCursorRect = r10
        L6d:
            float r9 = r8.getOffset()
            float r9 = okio.Utf8.coerceIn(r9, r6, r12)
            java.lang.Float r9 = java.lang.Float.valueOf(r9)
            r5.setValue(r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.TextFieldScrollerPosition.update(androidx.compose.foundation.gestures.Orientation, androidx.compose.ui.geometry.Rect, int, int):void");
    }
}
