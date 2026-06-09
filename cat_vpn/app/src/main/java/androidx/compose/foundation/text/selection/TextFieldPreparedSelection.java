package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.TextLayoutResultProxy;
import androidx.compose.ui.ActualKt;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.input.CommitTextCommand;
import androidx.compose.ui.text.input.EditCommand;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.text.input.SetSelectionCommand;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import java.util.Collections;
import java.util.List;
import kotlin.UnsignedKt;
import kotlin.jvm.functions.Function1;
import okio._UtilKt;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class TextFieldPreparedSelection {
    public final AnnotatedString annotatedString;
    public final TextFieldValue currentValue;
    public final TextLayoutResult layoutResult;
    public final TextLayoutResultProxy layoutResultProxy;
    public final OffsetMapping offsetMapping;
    public final long originalSelection;
    public final AnnotatedString originalText;
    public long selection;
    public final TextPreparedSelectionState state;

    public TextFieldPreparedSelection(TextFieldValue textFieldValue, OffsetMapping offsetMapping, TextLayoutResultProxy textLayoutResultProxy, TextPreparedSelectionState textPreparedSelectionState) {
        TextLayoutResult textLayoutResult = textLayoutResultProxy != null ? textLayoutResultProxy.value : null;
        AnnotatedString annotatedString = textFieldValue.annotatedString;
        this.originalText = annotatedString;
        long j = textFieldValue.selection;
        this.originalSelection = j;
        this.layoutResult = textLayoutResult;
        this.offsetMapping = offsetMapping;
        this.state = textPreparedSelectionState;
        this.selection = j;
        this.annotatedString = annotatedString;
        this.currentValue = textFieldValue;
        this.layoutResultProxy = textLayoutResultProxy;
    }

    public final List deleteIfSelectedOr(Function1 function1) {
        if (!TextRange.m426getCollapsedimpl(this.selection)) {
            return Sui.listOf(new CommitTextCommand("", 0), new SetSelectionCommand(TextRange.m430getMinimpl(this.selection), TextRange.m430getMinimpl(this.selection)));
        }
        EditCommand editCommand = (EditCommand) function1.invoke(this);
        if (editCommand != null) {
            return Collections.singletonList(editCommand);
        }
        return null;
    }

    public final Integer getLineEndByOffset() {
        TextLayoutResult textLayoutResult = this.layoutResult;
        if (textLayoutResult == null) {
            return null;
        }
        int iM429getMaximpl = TextRange.m429getMaximpl(this.selection);
        OffsetMapping offsetMapping = this.offsetMapping;
        return Integer.valueOf(offsetMapping.transformedToOriginal(textLayoutResult.getLineEnd(textLayoutResult.getLineForOffset(offsetMapping.originalToTransformed(iM429getMaximpl)), true)));
    }

    public final Integer getLineStartByOffset() {
        TextLayoutResult textLayoutResult = this.layoutResult;
        if (textLayoutResult == null) {
            return null;
        }
        int iM430getMinimpl = TextRange.m430getMinimpl(this.selection);
        OffsetMapping offsetMapping = this.offsetMapping;
        return Integer.valueOf(offsetMapping.transformedToOriginal(textLayoutResult.getLineStart(textLayoutResult.getLineForOffset(offsetMapping.originalToTransformed(iM430getMinimpl)))));
    }

    public final Integer getNextWordOffset() {
        int length;
        TextLayoutResult textLayoutResult = this.layoutResult;
        if (textLayoutResult == null) {
            return null;
        }
        int iTransformedEndOffset = transformedEndOffset();
        while (true) {
            AnnotatedString annotatedString = this.originalText;
            if (iTransformedEndOffset < annotatedString.length()) {
                int length2 = this.annotatedString.text.length() - 1;
                if (iTransformedEndOffset <= length2) {
                    length2 = iTransformedEndOffset;
                }
                long jM424getWordBoundaryjx7JFs = textLayoutResult.m424getWordBoundaryjx7JFs(length2);
                if (TextRange.m427getEndimpl(jM424getWordBoundaryjx7JFs) > iTransformedEndOffset) {
                    length = this.offsetMapping.transformedToOriginal(TextRange.m427getEndimpl(jM424getWordBoundaryjx7JFs));
                    break;
                }
                iTransformedEndOffset++;
            } else {
                length = annotatedString.length();
                break;
            }
        }
        return Integer.valueOf(length);
    }

    public final Integer getPreviousWordOffset() {
        int iTransformedToOriginal;
        TextLayoutResult textLayoutResult = this.layoutResult;
        if (textLayoutResult == null) {
            return null;
        }
        int iTransformedEndOffset = transformedEndOffset();
        while (true) {
            if (iTransformedEndOffset <= 0) {
                iTransformedToOriginal = 0;
                break;
            }
            int length = this.annotatedString.text.length() - 1;
            if (iTransformedEndOffset <= length) {
                length = iTransformedEndOffset;
            }
            int iM424getWordBoundaryjx7JFs = (int) (textLayoutResult.m424getWordBoundaryjx7JFs(length) >> 32);
            if (iM424getWordBoundaryjx7JFs < iTransformedEndOffset) {
                iTransformedToOriginal = this.offsetMapping.transformedToOriginal(iM424getWordBoundaryjx7JFs);
                break;
            }
            iTransformedEndOffset--;
        }
        return Integer.valueOf(iTransformedToOriginal);
    }

    public final boolean isLtr() {
        TextLayoutResult textLayoutResult = this.layoutResult;
        return (textLayoutResult != null ? textLayoutResult.getParagraphDirection(transformedEndOffset()) : null) != ResolvedTextDirection.Rtl;
    }

    public final int jumpByLinesOffset(TextLayoutResult textLayoutResult, int i) {
        int iTransformedEndOffset = transformedEndOffset();
        TextPreparedSelectionState textPreparedSelectionState = this.state;
        if (textPreparedSelectionState.cachedX == null) {
            textPreparedSelectionState.cachedX = Float.valueOf(textLayoutResult.getCursorRect(iTransformedEndOffset).left);
        }
        int lineForOffset = textLayoutResult.getLineForOffset(iTransformedEndOffset) + i;
        if (lineForOffset < 0) {
            return 0;
        }
        if (lineForOffset >= textLayoutResult.multiParagraph.lineCount) {
            return this.annotatedString.text.length();
        }
        float lineBottom = textLayoutResult.getLineBottom(lineForOffset) - 1;
        Float f = textPreparedSelectionState.cachedX;
        float fFloatValue = f.floatValue();
        if ((isLtr() && fFloatValue >= textLayoutResult.getLineRight(lineForOffset)) || (!isLtr() && fFloatValue <= textLayoutResult.getLineLeft(lineForOffset))) {
            return textLayoutResult.getLineEnd(lineForOffset, true);
        }
        return this.offsetMapping.transformedToOriginal(textLayoutResult.m423getOffsetForPositionk4lQ0M(ActualKt.Offset(f.floatValue(), lineBottom)));
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int jumpByPagesOffset(androidx.compose.foundation.text.TextLayoutResultProxy r6, int r7) {
        /*
            r5 = this;
            androidx.compose.ui.layout.LayoutCoordinates r0 = r6.innerTextFieldCoordinates
            if (r0 == 0) goto L11
            androidx.compose.ui.layout.LayoutCoordinates r1 = r6.decorationBoxCoordinates
            if (r1 == 0) goto Le
            r2 = 1
            androidx.compose.ui.geometry.Rect r0 = r1.localBoundingBoxOf(r0, r2)
            goto Lf
        Le:
            r0 = 0
        Lf:
            if (r0 != 0) goto L13
        L11:
            androidx.compose.ui.geometry.Rect r0 = androidx.compose.ui.geometry.Rect.Zero
        L13:
            androidx.compose.ui.text.input.TextFieldValue r1 = r5.currentValue
            long r1 = r1.selection
            int r1 = androidx.compose.ui.text.TextRange.m427getEndimpl(r1)
            androidx.compose.ui.text.input.OffsetMapping r2 = r5.offsetMapping
            int r1 = r2.originalToTransformed(r1)
            androidx.compose.ui.text.TextLayoutResult r6 = r6.value
            androidx.compose.ui.geometry.Rect r1 = r6.getCursorRect(r1)
            float r3 = r0.right
            float r4 = r0.left
            float r3 = r3 - r4
            float r4 = r0.bottom
            float r0 = r0.top
            float r4 = r4 - r0
            long r3 = okio._UtilKt.Size(r3, r4)
            float r0 = androidx.compose.ui.geometry.Size.m212getHeightimpl(r3)
            float r7 = (float) r7
            float r0 = r0 * r7
            float r7 = r1.top
            float r0 = r0 + r7
            float r7 = r1.left
            long r0 = androidx.compose.ui.ActualKt.Offset(r7, r0)
            int r6 = r6.m423getOffsetForPositionk4lQ0M(r0)
            int r6 = r2.transformedToOriginal(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.TextFieldPreparedSelection.jumpByPagesOffset(androidx.compose.foundation.text.TextLayoutResultProxy, int):int");
    }

    public final void moveCursorLeft() {
        this.state.cachedX = null;
        if (this.annotatedString.text.length() > 0) {
            if (isLtr()) {
                moveCursorPrev();
            } else {
                moveCursorNext();
            }
        }
    }

    public final void moveCursorLeftByWord() {
        this.state.cachedX = null;
        if (this.annotatedString.text.length() > 0) {
            if (isLtr()) {
                moveCursorPrevByWord();
            } else {
                moveCursorNextByWord();
            }
        }
    }

    public final void moveCursorNext() {
        int iFindFollowingBreak;
        this.state.cachedX = null;
        AnnotatedString annotatedString = this.annotatedString;
        if (!(annotatedString.text.length() > 0) || (iFindFollowingBreak = _UtilKt.findFollowingBreak(annotatedString.text, TextRange.m427getEndimpl(this.selection))) == -1) {
            return;
        }
        setSelection(iFindFollowingBreak, iFindFollowingBreak);
    }

    public final void moveCursorNextByParagraph() {
        this.state.cachedX = null;
        AnnotatedString annotatedString = this.annotatedString;
        if (annotatedString.text.length() > 0) {
            int iM429getMaximpl = TextRange.m429getMaximpl(this.selection) + 1;
            String str = annotatedString.text;
            int length = str.length();
            while (true) {
                if (iM429getMaximpl >= length) {
                    iM429getMaximpl = str.length();
                    break;
                } else if (str.charAt(iM429getMaximpl) == '\n') {
                    break;
                } else {
                    iM429getMaximpl++;
                }
            }
            setSelection(iM429getMaximpl, iM429getMaximpl);
        }
    }

    public final void moveCursorNextByWord() {
        Integer nextWordOffset;
        this.state.cachedX = null;
        if (!(this.annotatedString.text.length() > 0) || (nextWordOffset = getNextWordOffset()) == null) {
            return;
        }
        int iIntValue = nextWordOffset.intValue();
        setSelection(iIntValue, iIntValue);
    }

    public final void moveCursorPrev() {
        int iFindPrecedingBreak;
        this.state.cachedX = null;
        AnnotatedString annotatedString = this.annotatedString;
        if (!(annotatedString.text.length() > 0) || (iFindPrecedingBreak = _UtilKt.findPrecedingBreak(annotatedString.text, TextRange.m427getEndimpl(this.selection))) == -1) {
            return;
        }
        setSelection(iFindPrecedingBreak, iFindPrecedingBreak);
    }

    public final void moveCursorPrevByParagraph() {
        this.state.cachedX = null;
        AnnotatedString annotatedString = this.annotatedString;
        int i = 0;
        if (annotatedString.text.length() > 0) {
            int iM430getMinimpl = TextRange.m430getMinimpl(this.selection) - 1;
            while (true) {
                if (iM430getMinimpl <= 0) {
                    break;
                }
                int i2 = iM430getMinimpl - 1;
                if (annotatedString.text.charAt(i2) == '\n') {
                    i = iM430getMinimpl;
                    break;
                }
                iM430getMinimpl = i2;
            }
            setSelection(i, i);
        }
    }

    public final void moveCursorPrevByWord() {
        Integer previousWordOffset;
        this.state.cachedX = null;
        if (!(this.annotatedString.text.length() > 0) || (previousWordOffset = getPreviousWordOffset()) == null) {
            return;
        }
        int iIntValue = previousWordOffset.intValue();
        setSelection(iIntValue, iIntValue);
    }

    public final void moveCursorRight() {
        this.state.cachedX = null;
        if (this.annotatedString.text.length() > 0) {
            if (isLtr()) {
                moveCursorNext();
            } else {
                moveCursorPrev();
            }
        }
    }

    public final void moveCursorRightByWord() {
        this.state.cachedX = null;
        if (this.annotatedString.text.length() > 0) {
            if (isLtr()) {
                moveCursorNextByWord();
            } else {
                moveCursorPrevByWord();
            }
        }
    }

    public final void moveCursorToEnd() {
        this.state.cachedX = null;
        AnnotatedString annotatedString = this.annotatedString;
        if (annotatedString.text.length() > 0) {
            int length = annotatedString.text.length();
            setSelection(length, length);
        }
    }

    public final void moveCursorToLineEnd() {
        Integer lineEndByOffset;
        this.state.cachedX = null;
        if (!(this.annotatedString.text.length() > 0) || (lineEndByOffset = getLineEndByOffset()) == null) {
            return;
        }
        int iIntValue = lineEndByOffset.intValue();
        setSelection(iIntValue, iIntValue);
    }

    public final void moveCursorToLineLeftSide() {
        this.state.cachedX = null;
        if (this.annotatedString.text.length() > 0) {
            if (isLtr()) {
                moveCursorToLineStart();
            } else {
                moveCursorToLineEnd();
            }
        }
    }

    public final void moveCursorToLineRightSide() {
        this.state.cachedX = null;
        if (this.annotatedString.text.length() > 0) {
            if (isLtr()) {
                moveCursorToLineEnd();
            } else {
                moveCursorToLineStart();
            }
        }
    }

    public final void moveCursorToLineStart() {
        Integer lineStartByOffset;
        this.state.cachedX = null;
        if (!(this.annotatedString.text.length() > 0) || (lineStartByOffset = getLineStartByOffset()) == null) {
            return;
        }
        int iIntValue = lineStartByOffset.intValue();
        setSelection(iIntValue, iIntValue);
    }

    public final void setSelection(int i, int i2) {
        this.selection = UnsignedKt.TextRange(i, i2);
    }

    public final int transformedEndOffset() {
        return this.offsetMapping.originalToTransformed(TextRange.m427getEndimpl(this.selection));
    }
}
