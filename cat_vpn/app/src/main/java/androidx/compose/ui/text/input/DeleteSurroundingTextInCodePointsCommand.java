package androidx.compose.ui.text.input;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;

/* JADX INFO: loaded from: classes.dex */
public final class DeleteSurroundingTextInCodePointsCommand implements EditCommand {
    public final int lengthAfterCursor;
    public final int lengthBeforeCursor;

    public DeleteSurroundingTextInCodePointsCommand(int i, int i2) {
        this.lengthBeforeCursor = i;
        this.lengthAfterCursor = i2;
        if (i >= 0 && i2 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i + " and " + i2 + " respectively.").toString());
    }

    @Override // androidx.compose.ui.text.input.EditCommand
    public final void applyTo(EditingBuffer editingBuffer) {
        int i = 0;
        for (int i2 = 0; i2 < this.lengthBeforeCursor; i2++) {
            i++;
            int i3 = editingBuffer.selectionStart;
            if (i3 > i) {
                if (Character.isHighSurrogate(editingBuffer.get$ui_text_release((i3 - i) + (-1))) && Character.isLowSurrogate(editingBuffer.get$ui_text_release(editingBuffer.selectionStart - i))) {
                    i++;
                }
            }
            if (i == editingBuffer.selectionStart) {
                break;
            }
        }
        int i4 = 0;
        for (int i5 = 0; i5 < this.lengthAfterCursor; i5++) {
            i4++;
            if (editingBuffer.selectionEnd + i4 < editingBuffer.getLength$ui_text_release()) {
                if (Character.isHighSurrogate(editingBuffer.get$ui_text_release((editingBuffer.selectionEnd + i4) + (-1))) && Character.isLowSurrogate(editingBuffer.get$ui_text_release(editingBuffer.selectionEnd + i4))) {
                    i4++;
                }
            }
            if (editingBuffer.selectionEnd + i4 == editingBuffer.getLength$ui_text_release()) {
                break;
            }
        }
        int i6 = editingBuffer.selectionEnd;
        editingBuffer.delete$ui_text_release(i6, i4 + i6);
        int i7 = editingBuffer.selectionStart;
        editingBuffer.delete$ui_text_release(i7 - i, i7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeleteSurroundingTextInCodePointsCommand)) {
            return false;
        }
        DeleteSurroundingTextInCodePointsCommand deleteSurroundingTextInCodePointsCommand = (DeleteSurroundingTextInCodePointsCommand) obj;
        return this.lengthBeforeCursor == deleteSurroundingTextInCodePointsCommand.lengthBeforeCursor && this.lengthAfterCursor == deleteSurroundingTextInCodePointsCommand.lengthAfterCursor;
    }

    public final int hashCode() {
        return (this.lengthBeforeCursor * 31) + this.lengthAfterCursor;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DeleteSurroundingTextInCodePointsCommand(lengthBeforeCursor=");
        sb.append(this.lengthBeforeCursor);
        sb.append(", lengthAfterCursor=");
        return _BOUNDARY$$ExternalSyntheticOutline0.m(sb, this.lengthAfterCursor, ')');
    }
}
