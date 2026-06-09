package androidx.compose.ui.text.input;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import androidx.compose.runtime.saveable.SaverKt;
import androidx.compose.runtime.saveable.SaverKt$Saver$1;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextRange;
import java.util.ArrayList;
import kotlin.UnsignedKt;

/* JADX INFO: loaded from: classes.dex */
public final class TextFieldValue {
    public final AnnotatedString annotatedString;
    public final TextRange composition;
    public final long selection;

    static {
        SaverKt$Saver$1 saverKt$Saver$1 = SaverKt.AutoSaver;
    }

    public TextFieldValue(AnnotatedString annotatedString, long j, TextRange textRange) {
        this.annotatedString = annotatedString;
        this.selection = UnsignedKt.m565constrain8ffj60Q(annotatedString.text.length(), j);
        this.composition = textRange != null ? new TextRange(UnsignedKt.m565constrain8ffj60Q(annotatedString.text.length(), textRange.packedValue)) : null;
    }

    /* JADX INFO: renamed from: copy-3r_uNRQ$default, reason: not valid java name */
    public static TextFieldValue m438copy3r_uNRQ$default(TextFieldValue textFieldValue, AnnotatedString annotatedString, long j, int i) {
        if ((i & 1) != 0) {
            annotatedString = textFieldValue.annotatedString;
        }
        if ((i & 2) != 0) {
            j = textFieldValue.selection;
        }
        TextRange textRange = (i & 4) != 0 ? textFieldValue.composition : null;
        textFieldValue.getClass();
        return new TextFieldValue(annotatedString, j, textRange);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextFieldValue)) {
            return false;
        }
        TextFieldValue textFieldValue = (TextFieldValue) obj;
        return TextRange.m425equalsimpl0(this.selection, textFieldValue.selection) && UnsignedKt.areEqual(this.composition, textFieldValue.composition) && UnsignedKt.areEqual(this.annotatedString, textFieldValue.annotatedString);
    }

    public final int hashCode() {
        int iHashCode = this.annotatedString.hashCode() * 31;
        int i = TextRange.$r8$clinit;
        int iM = _BOUNDARY$$ExternalSyntheticOutline0.m(this.selection, iHashCode, 31);
        TextRange textRange = this.composition;
        return iM + (textRange != null ? Long.hashCode(textRange.packedValue) : 0);
    }

    public final String toString() {
        return "TextFieldValue(text='" + ((Object) this.annotatedString) + "', selection=" + ((Object) TextRange.m432toStringimpl(this.selection)) + ", composition=" + this.composition + ')';
    }

    public TextFieldValue(String str, long j, int i) {
        this(new AnnotatedString((i & 1) != 0 ? "" : str, (ArrayList) null, 6), (i & 2) != 0 ? TextRange.Zero : j, (TextRange) null);
    }
}
