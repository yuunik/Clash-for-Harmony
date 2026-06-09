package androidx.compose.ui.text.input;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import androidx.compose.ui.text.AnnotatedString;
import java.util.ArrayList;
import kotlin.UnsignedKt;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public final class CommitTextCommand implements EditCommand {
    public final AnnotatedString annotatedString;
    public final int newCursorPosition;

    public CommitTextCommand(AnnotatedString annotatedString, int i) {
        this.annotatedString = annotatedString;
        this.newCursorPosition = i;
    }

    @Override // androidx.compose.ui.text.input.EditCommand
    public final void applyTo(EditingBuffer editingBuffer) {
        int i;
        int i2 = editingBuffer.compositionStart;
        if (i2 != -1) {
            i = editingBuffer.compositionEnd;
        } else {
            i2 = editingBuffer.selectionStart;
            i = editingBuffer.selectionEnd;
        }
        AnnotatedString annotatedString = this.annotatedString;
        editingBuffer.replace$ui_text_release(i2, i, annotatedString.text);
        int i3 = editingBuffer.selectionStart;
        int i4 = editingBuffer.selectionEnd;
        if (i3 != i4) {
            i4 = -1;
        }
        int i5 = this.newCursorPosition;
        int i6 = i4 + i5;
        int iCoerceIn = Utf8.coerceIn(i5 > 0 ? i6 - 1 : i6 - annotatedString.text.length(), 0, editingBuffer.getLength$ui_text_release());
        editingBuffer.setSelection$ui_text_release(iCoerceIn, iCoerceIn);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommitTextCommand)) {
            return false;
        }
        CommitTextCommand commitTextCommand = (CommitTextCommand) obj;
        return UnsignedKt.areEqual(this.annotatedString.text, commitTextCommand.annotatedString.text) && this.newCursorPosition == commitTextCommand.newCursorPosition;
    }

    public final int hashCode() {
        return (this.annotatedString.text.hashCode() * 31) + this.newCursorPosition;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CommitTextCommand(text='");
        sb.append(this.annotatedString.text);
        sb.append("', newCursorPosition=");
        return _BOUNDARY$$ExternalSyntheticOutline0.m(sb, this.newCursorPosition, ')');
    }

    public CommitTextCommand(String str, int i) {
        this(new AnnotatedString(str, (ArrayList) null, 6), i);
    }
}
