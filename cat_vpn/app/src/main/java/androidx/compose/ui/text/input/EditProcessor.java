package androidx.compose.ui.text.input;

import androidx.compose.runtime.Latch$await$2$2;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.AnnotatedStringKt;
import androidx.compose.ui.text.TextRange;
import java.util.ArrayList;
import java.util.List;
import kotlin.UnsignedKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* JADX INFO: loaded from: classes.dex */
public final class EditProcessor {
    public EditingBuffer mBuffer;
    public TextFieldValue mBufferState;

    public EditProcessor() {
        AnnotatedString annotatedString = AnnotatedStringKt.EmptyAnnotatedString;
        TextFieldValue textFieldValue = new TextFieldValue(annotatedString, TextRange.Zero, (TextRange) null);
        this.mBufferState = textFieldValue;
        this.mBuffer = new EditingBuffer(annotatedString, textFieldValue.selection);
    }

    public final TextFieldValue apply(List list) {
        EditCommand editCommand;
        Exception e;
        EditCommand editCommand2;
        try {
            int size = list.size();
            int i = 0;
            editCommand = null;
            while (i < size) {
                try {
                    editCommand2 = (EditCommand) list.get(i);
                    try {
                        editCommand2.applyTo(this.mBuffer);
                        i++;
                        editCommand = editCommand2;
                    } catch (Exception e2) {
                        e = e2;
                        StringBuilder sb = new StringBuilder();
                        StringBuilder sb2 = new StringBuilder("Error while applying EditCommand batch to buffer (length=");
                        sb2.append(this.mBuffer.getLength$ui_text_release());
                        sb2.append(", composition=");
                        sb2.append(this.mBuffer.m436getCompositionMzsxiRA$ui_text_release());
                        sb2.append(", selection=");
                        EditingBuffer editingBuffer = this.mBuffer;
                        sb2.append((Object) TextRange.m432toStringimpl(UnsignedKt.TextRange(editingBuffer.selectionStart, editingBuffer.selectionEnd)));
                        sb2.append("):");
                        sb.append(sb2.toString());
                        sb.append('\n');
                        CollectionsKt___CollectionsKt.joinTo(list, sb, (124 & 2) != 0 ? ", " : "\n", (124 & 4) != 0 ? "" : null, (124 & 8) != 0 ? "" : null, (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : new Latch$await$2$2(editCommand2, 29, this));
                        throw new RuntimeException(sb.toString(), e);
                    }
                } catch (Exception e3) {
                    e = e3;
                    editCommand2 = editCommand;
                    StringBuilder sb3 = new StringBuilder();
                    StringBuilder sb22 = new StringBuilder("Error while applying EditCommand batch to buffer (length=");
                    sb22.append(this.mBuffer.getLength$ui_text_release());
                    sb22.append(", composition=");
                    sb22.append(this.mBuffer.m436getCompositionMzsxiRA$ui_text_release());
                    sb22.append(", selection=");
                    EditingBuffer editingBuffer2 = this.mBuffer;
                    sb22.append((Object) TextRange.m432toStringimpl(UnsignedKt.TextRange(editingBuffer2.selectionStart, editingBuffer2.selectionEnd)));
                    sb22.append("):");
                    sb3.append(sb22.toString());
                    sb3.append('\n');
                    CollectionsKt___CollectionsKt.joinTo(list, sb3, (124 & 2) != 0 ? ", " : "\n", (124 & 4) != 0 ? "" : null, (124 & 8) != 0 ? "" : null, (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : new Latch$await$2$2(editCommand2, 29, this));
                    throw new RuntimeException(sb3.toString(), e);
                }
            }
            AnnotatedString annotatedString = new AnnotatedString(this.mBuffer.toString(), (ArrayList) null, 6);
            EditingBuffer editingBuffer3 = this.mBuffer;
            TextFieldValue textFieldValue = new TextFieldValue(annotatedString, UnsignedKt.TextRange(editingBuffer3.selectionStart, editingBuffer3.selectionEnd), this.mBuffer.m436getCompositionMzsxiRA$ui_text_release());
            this.mBufferState = textFieldValue;
            return textFieldValue;
        } catch (Exception e4) {
            editCommand = null;
            e = e4;
        }
    }
}
