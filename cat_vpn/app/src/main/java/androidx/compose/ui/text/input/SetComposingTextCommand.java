package androidx.compose.ui.text.input;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import androidx.compose.ui.text.AnnotatedString;
import java.util.ArrayList;
import kotlin.UnsignedKt;

/* JADX INFO: loaded from: classes.dex */
public final class SetComposingTextCommand implements EditCommand {
    public final AnnotatedString annotatedString;
    public final int newCursorPosition;

    public SetComposingTextCommand(String str, int i) {
        this.annotatedString = new AnnotatedString(str, (ArrayList) null, 6);
        this.newCursorPosition = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0039 A[PHI: r0
  0x0039: PHI (r0v2 int) = (r0v1 int), (r0v0 int) binds: [B:18:0x0037, B:12:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.compose.ui.text.input.EditCommand
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void applyTo(androidx.compose.ui.text.input.EditingBuffer r8) {
        /*
            r7 = this;
            int r0 = r8.compositionStart
            r1 = 1
            r2 = 0
            r3 = -1
            if (r0 == r3) goto L9
            r4 = r1
            goto La
        L9:
            r4 = r2
        La:
            androidx.compose.ui.text.AnnotatedString r5 = r7.annotatedString
            if (r4 == 0) goto L23
            int r4 = r8.compositionEnd
            java.lang.String r6 = r5.text
            r8.replace$ui_text_release(r0, r4, r6)
            java.lang.String r4 = r5.text
            int r4 = r4.length()
            if (r4 <= 0) goto L1f
            r4 = r1
            goto L20
        L1f:
            r4 = r2
        L20:
            if (r4 == 0) goto L43
            goto L39
        L23:
            int r0 = r8.selectionStart
            int r4 = r8.selectionEnd
            java.lang.String r6 = r5.text
            r8.replace$ui_text_release(r0, r4, r6)
            java.lang.String r4 = r5.text
            int r4 = r4.length()
            if (r4 <= 0) goto L36
            r4 = r1
            goto L37
        L36:
            r4 = r2
        L37:
            if (r4 == 0) goto L43
        L39:
            java.lang.String r4 = r5.text
            int r4 = r4.length()
            int r4 = r4 + r0
            r8.setComposition$ui_text_release(r0, r4)
        L43:
            int r0 = r8.selectionStart
            int r4 = r8.selectionEnd
            if (r0 != r4) goto L4a
            r3 = r4
        L4a:
            int r0 = r7.newCursorPosition
            int r3 = r3 + r0
            if (r0 <= 0) goto L51
            int r3 = r3 - r1
            goto L58
        L51:
            java.lang.String r0 = r5.text
            int r0 = r0.length()
            int r3 = r3 - r0
        L58:
            int r0 = r8.getLength$ui_text_release()
            int r0 = okio.Utf8.coerceIn(r3, r2, r0)
            r8.setSelection$ui_text_release(r0, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.text.input.SetComposingTextCommand.applyTo(androidx.compose.ui.text.input.EditingBuffer):void");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SetComposingTextCommand)) {
            return false;
        }
        SetComposingTextCommand setComposingTextCommand = (SetComposingTextCommand) obj;
        return UnsignedKt.areEqual(this.annotatedString.text, setComposingTextCommand.annotatedString.text) && this.newCursorPosition == setComposingTextCommand.newCursorPosition;
    }

    public final int hashCode() {
        return (this.annotatedString.text.hashCode() * 31) + this.newCursorPosition;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SetComposingTextCommand(text='");
        sb.append(this.annotatedString.text);
        sb.append("', newCursorPosition=");
        return _BOUNDARY$$ExternalSyntheticOutline0.m(sb, this.newCursorPosition, ')');
    }
}
