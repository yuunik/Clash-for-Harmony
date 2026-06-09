package androidx.compose.foundation.text;

import androidx.compose.ui.platform.WeakCache;

/* JADX INFO: loaded from: classes.dex */
public final class UndoManager {
    public boolean forceNextSnapshot;
    public Long lastSnapshot;
    public final int maxStoredCharacters = 100000;
    public WeakCache redoStack;
    public int storedCharacters;
    public WeakCache undoStack;

    /* JADX WARN: Removed duplicated region for block: B:34:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void makeSnapshot(androidx.compose.ui.text.input.TextFieldValue r5) {
        /*
            r4 = this;
            r0 = 0
            r4.forceNextSnapshot = r0
            androidx.compose.ui.platform.WeakCache r0 = r4.undoStack
            r1 = 0
            if (r0 == 0) goto Ld
            java.lang.Object r0 = r0.referenceQueue
            androidx.compose.ui.text.input.TextFieldValue r0 = (androidx.compose.ui.text.input.TextFieldValue) r0
            goto Le
        Ld:
            r0 = r1
        Le:
            boolean r0 = kotlin.UnsignedKt.areEqual(r5, r0)
            if (r0 == 0) goto L15
            return
        L15:
            androidx.compose.ui.text.AnnotatedString r0 = r5.annotatedString
            java.lang.String r2 = r0.text
            androidx.compose.ui.platform.WeakCache r3 = r4.undoStack
            if (r3 == 0) goto L28
            java.lang.Object r3 = r3.referenceQueue
            androidx.compose.ui.text.input.TextFieldValue r3 = (androidx.compose.ui.text.input.TextFieldValue) r3
            if (r3 == 0) goto L28
            androidx.compose.ui.text.AnnotatedString r3 = r3.annotatedString
            java.lang.String r3 = r3.text
            goto L29
        L28:
            r3 = r1
        L29:
            boolean r2 = kotlin.UnsignedKt.areEqual(r2, r3)
            if (r2 == 0) goto L37
            androidx.compose.ui.platform.WeakCache r0 = r4.undoStack
            if (r0 != 0) goto L34
            goto L36
        L34:
            r0.referenceQueue = r5
        L36:
            return
        L37:
            androidx.compose.ui.platform.WeakCache r2 = r4.undoStack
            androidx.compose.ui.platform.WeakCache r3 = new androidx.compose.ui.platform.WeakCache
            r3.<init>(r2, r5)
            r4.undoStack = r3
            r4.redoStack = r1
            int r5 = r4.storedCharacters
            java.lang.String r0 = r0.text
            int r0 = r0.length()
            int r0 = r0 + r5
            r4.storedCharacters = r0
            int r5 = r4.maxStoredCharacters
            if (r0 <= r5) goto L78
            androidx.compose.ui.platform.WeakCache r5 = r4.undoStack
            if (r5 == 0) goto L5a
            java.lang.Object r0 = r5.values
            androidx.compose.ui.platform.WeakCache r0 = (androidx.compose.ui.platform.WeakCache) r0
            goto L5b
        L5a:
            r0 = r1
        L5b:
            if (r0 != 0) goto L5e
            goto L78
        L5e:
            if (r5 == 0) goto L6b
            java.lang.Object r0 = r5.values
            androidx.compose.ui.platform.WeakCache r0 = (androidx.compose.ui.platform.WeakCache) r0
            if (r0 == 0) goto L6b
            java.lang.Object r0 = r0.values
            androidx.compose.ui.platform.WeakCache r0 = (androidx.compose.ui.platform.WeakCache) r0
            goto L6c
        L6b:
            r0 = r1
        L6c:
            if (r0 == 0) goto L73
            java.lang.Object r5 = r5.values
            androidx.compose.ui.platform.WeakCache r5 = (androidx.compose.ui.platform.WeakCache) r5
            goto L5e
        L73:
            if (r5 != 0) goto L76
            goto L78
        L76:
            r5.values = r1
        L78:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.UndoManager.makeSnapshot(androidx.compose.ui.text.input.TextFieldValue):void");
    }
}
