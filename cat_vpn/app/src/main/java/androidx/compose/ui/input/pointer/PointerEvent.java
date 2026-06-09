package androidx.compose.ui.input.pointer;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class PointerEvent {
    public final List changes;
    public int type;

    /* JADX WARN: Removed duplicated region for block: B:27:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public PointerEvent(java.util.List r8, com.github.kr328.clash.misc.BugReportBuilder r9) {
        /*
            r7 = this;
            r7.<init>()
            r7.changes = r8
            r0 = 0
            if (r9 == 0) goto Lf
            java.lang.Object r1 = r9.zip
            androidx.compose.ui.input.pointer.PointerInputEvent r1 = (androidx.compose.ui.input.pointer.PointerInputEvent) r1
            android.view.MotionEvent r1 = r1.motionEvent
            goto L10
        Lf:
            r1 = r0
        L10:
            r2 = 0
            if (r1 == 0) goto L16
            r1.getButtonState()
        L16:
            if (r9 == 0) goto L1f
            java.lang.Object r1 = r9.zip
            androidx.compose.ui.input.pointer.PointerInputEvent r1 = (androidx.compose.ui.input.pointer.PointerInputEvent) r1
            android.view.MotionEvent r1 = r1.motionEvent
            goto L20
        L1f:
            r1 = r0
        L20:
            if (r1 == 0) goto L25
            r1.getMetaState()
        L25:
            if (r9 == 0) goto L2d
            java.lang.Object r9 = r9.zip
            androidx.compose.ui.input.pointer.PointerInputEvent r9 = (androidx.compose.ui.input.pointer.PointerInputEvent) r9
            android.view.MotionEvent r0 = r9.motionEvent
        L2d:
            r9 = 1
            r1 = 3
            r3 = 2
            if (r0 == 0) goto L4d
            int r8 = r0.getActionMasked()
            if (r8 == 0) goto L4a
            if (r8 == r9) goto L48
            if (r8 == r3) goto L46
            switch(r8) {
                case 5: goto L4a;
                case 6: goto L48;
                case 7: goto L46;
                case 8: goto L44;
                case 9: goto L42;
                case 10: goto L40;
                default: goto L3f;
            }
        L3f:
            goto L4b
        L40:
            r2 = 5
            goto L4b
        L42:
            r2 = 4
            goto L4b
        L44:
            r2 = 6
            goto L4b
        L46:
            r2 = r1
            goto L4b
        L48:
            r2 = r3
            goto L4b
        L4a:
            r2 = r9
        L4b:
            r9 = r2
            goto L74
        L4d:
            int r0 = r8.size()
            r4 = r2
        L52:
            if (r4 >= r0) goto L73
            java.lang.Object r5 = r8.get(r4)
            androidx.compose.ui.input.pointer.PointerInputChange r5 = (androidx.compose.ui.input.pointer.PointerInputChange) r5
            boolean r6 = okio.Utf8.changedToUpIgnoreConsumed(r5)
            if (r6 == 0) goto L62
            r9 = r3
            goto L74
        L62:
            boolean r6 = r5.previousPressed
            if (r6 != 0) goto L6c
            boolean r5 = r5.pressed
            if (r5 == 0) goto L6c
            r5 = r9
            goto L6d
        L6c:
            r5 = r2
        L6d:
            if (r5 == 0) goto L70
            goto L74
        L70:
            int r4 = r4 + 1
            goto L52
        L73:
            r9 = r1
        L74:
            r7.type = r9
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.input.pointer.PointerEvent.<init>(java.util.List, com.github.kr328.clash.misc.BugReportBuilder):void");
    }
}
