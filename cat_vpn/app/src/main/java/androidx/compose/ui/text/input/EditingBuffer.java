package androidx.compose.ui.text.input;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextRange;
import kotlin.ResultKt;
import kotlin.UnsignedKt;

/* JADX INFO: loaded from: classes.dex */
public final class EditingBuffer {
    public final PartialGapBuffer gapBuffer;
    public int selectionEnd;
    public int selectionStart;
    public int compositionStart = -1;
    public int compositionEnd = -1;

    public EditingBuffer(AnnotatedString annotatedString, long j) {
        this.gapBuffer = new PartialGapBuffer(annotatedString.text);
        this.selectionStart = TextRange.m430getMinimpl(j);
        this.selectionEnd = TextRange.m429getMaximpl(j);
        int iM430getMinimpl = TextRange.m430getMinimpl(j);
        int iM429getMaximpl = TextRange.m429getMaximpl(j);
        if (iM430getMinimpl < 0 || iM430getMinimpl > annotatedString.length()) {
            StringBuilder sbM1m = _BOUNDARY$$ExternalSyntheticOutline0.m1m("start (", iM430getMinimpl, ") offset is outside of text region ");
            sbM1m.append(annotatedString.length());
            throw new IndexOutOfBoundsException(sbM1m.toString());
        }
        if (iM429getMaximpl < 0 || iM429getMaximpl > annotatedString.length()) {
            StringBuilder sbM1m2 = _BOUNDARY$$ExternalSyntheticOutline0.m1m("end (", iM429getMaximpl, ") offset is outside of text region ");
            sbM1m2.append(annotatedString.length());
            throw new IndexOutOfBoundsException(sbM1m2.toString());
        }
        if (iM430getMinimpl > iM429getMaximpl) {
            throw new IllegalArgumentException(_BOUNDARY$$ExternalSyntheticOutline0.m("Do not set reversed range: ", iM430getMinimpl, " > ", iM429getMaximpl));
        }
    }

    public final void delete$ui_text_release(int i, int i2) {
        long jTextRange = UnsignedKt.TextRange(i, i2);
        this.gapBuffer.replace(i, i2, "");
        long jM557updateRangeAfterDeletepWDy79M = ResultKt.m557updateRangeAfterDeletepWDy79M(UnsignedKt.TextRange(this.selectionStart, this.selectionEnd), jTextRange);
        setSelectionStart(TextRange.m430getMinimpl(jM557updateRangeAfterDeletepWDy79M));
        setSelectionEnd(TextRange.m429getMaximpl(jM557updateRangeAfterDeletepWDy79M));
        int i3 = this.compositionStart;
        if (i3 != -1) {
            long jM557updateRangeAfterDeletepWDy79M2 = ResultKt.m557updateRangeAfterDeletepWDy79M(UnsignedKt.TextRange(i3, this.compositionEnd), jTextRange);
            if (TextRange.m426getCollapsedimpl(jM557updateRangeAfterDeletepWDy79M2)) {
                this.compositionStart = -1;
                this.compositionEnd = -1;
            } else {
                this.compositionStart = TextRange.m430getMinimpl(jM557updateRangeAfterDeletepWDy79M2);
                this.compositionEnd = TextRange.m429getMaximpl(jM557updateRangeAfterDeletepWDy79M2);
            }
        }
    }

    public final char get$ui_text_release(int i) {
        String str;
        int i2;
        PartialGapBuffer partialGapBuffer = this.gapBuffer;
        GapBuffer gapBuffer = partialGapBuffer.buffer;
        if (gapBuffer != null && i >= (i2 = partialGapBuffer.bufStart)) {
            int i3 = gapBuffer.capacity;
            int i4 = gapBuffer.gapEnd;
            int i5 = gapBuffer.gapStart;
            int i6 = i3 - (i4 - i5);
            if (i < i6 + i2) {
                int i7 = i - i2;
                char[] cArr = gapBuffer.buffer;
                return i7 < i5 ? cArr[i7] : cArr[(i7 - i5) + i4];
            }
            String str2 = partialGapBuffer.text;
            i -= (i6 - partialGapBuffer.bufEnd) + i2;
            str = str2;
        } else {
            str = partialGapBuffer.text;
        }
        return str.charAt(i);
    }

    /* JADX INFO: renamed from: getComposition-MzsxiRA$ui_text_release, reason: not valid java name */
    public final TextRange m436getCompositionMzsxiRA$ui_text_release() {
        int i = this.compositionStart;
        if (i != -1) {
            return new TextRange(UnsignedKt.TextRange(i, this.compositionEnd));
        }
        return null;
    }

    public final int getLength$ui_text_release() {
        return this.gapBuffer.getLength();
    }

    public final void replace$ui_text_release(int i, int i2, String str) {
        PartialGapBuffer partialGapBuffer = this.gapBuffer;
        if (i < 0 || i > partialGapBuffer.getLength()) {
            StringBuilder sbM1m = _BOUNDARY$$ExternalSyntheticOutline0.m1m("start (", i, ") offset is outside of text region ");
            sbM1m.append(partialGapBuffer.getLength());
            throw new IndexOutOfBoundsException(sbM1m.toString());
        }
        if (i2 < 0 || i2 > partialGapBuffer.getLength()) {
            StringBuilder sbM1m2 = _BOUNDARY$$ExternalSyntheticOutline0.m1m("end (", i2, ") offset is outside of text region ");
            sbM1m2.append(partialGapBuffer.getLength());
            throw new IndexOutOfBoundsException(sbM1m2.toString());
        }
        if (i > i2) {
            throw new IllegalArgumentException(_BOUNDARY$$ExternalSyntheticOutline0.m("Do not set reversed range: ", i, " > ", i2));
        }
        partialGapBuffer.replace(i, i2, str);
        setSelectionStart(str.length() + i);
        setSelectionEnd(str.length() + i);
        this.compositionStart = -1;
        this.compositionEnd = -1;
    }

    public final void setComposition$ui_text_release(int i, int i2) {
        PartialGapBuffer partialGapBuffer = this.gapBuffer;
        if (i < 0 || i > partialGapBuffer.getLength()) {
            StringBuilder sbM1m = _BOUNDARY$$ExternalSyntheticOutline0.m1m("start (", i, ") offset is outside of text region ");
            sbM1m.append(partialGapBuffer.getLength());
            throw new IndexOutOfBoundsException(sbM1m.toString());
        }
        if (i2 < 0 || i2 > partialGapBuffer.getLength()) {
            StringBuilder sbM1m2 = _BOUNDARY$$ExternalSyntheticOutline0.m1m("end (", i2, ") offset is outside of text region ");
            sbM1m2.append(partialGapBuffer.getLength());
            throw new IndexOutOfBoundsException(sbM1m2.toString());
        }
        if (i >= i2) {
            throw new IllegalArgumentException(_BOUNDARY$$ExternalSyntheticOutline0.m("Do not set reversed or empty range: ", i, " > ", i2));
        }
        this.compositionStart = i;
        this.compositionEnd = i2;
    }

    public final void setSelection$ui_text_release(int i, int i2) {
        PartialGapBuffer partialGapBuffer = this.gapBuffer;
        if (i < 0 || i > partialGapBuffer.getLength()) {
            StringBuilder sbM1m = _BOUNDARY$$ExternalSyntheticOutline0.m1m("start (", i, ") offset is outside of text region ");
            sbM1m.append(partialGapBuffer.getLength());
            throw new IndexOutOfBoundsException(sbM1m.toString());
        }
        if (i2 < 0 || i2 > partialGapBuffer.getLength()) {
            StringBuilder sbM1m2 = _BOUNDARY$$ExternalSyntheticOutline0.m1m("end (", i2, ") offset is outside of text region ");
            sbM1m2.append(partialGapBuffer.getLength());
            throw new IndexOutOfBoundsException(sbM1m2.toString());
        }
        if (i > i2) {
            throw new IllegalArgumentException(_BOUNDARY$$ExternalSyntheticOutline0.m("Do not set reversed range: ", i, " > ", i2));
        }
        setSelectionStart(i);
        setSelectionEnd(i2);
    }

    public final void setSelectionEnd(int i) {
        if (!(i >= 0)) {
            throw new IllegalArgumentException(_BOUNDARY$$ExternalSyntheticOutline0.m("Cannot set selectionEnd to a negative value: ", i).toString());
        }
        this.selectionEnd = i;
    }

    public final void setSelectionStart(int i) {
        if (!(i >= 0)) {
            throw new IllegalArgumentException(_BOUNDARY$$ExternalSyntheticOutline0.m("Cannot set selectionStart to a negative value: ", i).toString());
        }
        this.selectionStart = i;
    }

    public final String toString() {
        return this.gapBuffer.toString();
    }
}
