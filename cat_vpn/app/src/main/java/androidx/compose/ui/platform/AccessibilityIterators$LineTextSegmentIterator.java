package androidx.compose.ui.platform;

import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import kotlin.UnsignedKt;

/* JADX INFO: loaded from: classes.dex */
public final class AccessibilityIterators$LineTextSegmentIterator extends AccessibilityIterators$AbstractTextSegmentIterator {
    public static AccessibilityIterators$LineTextSegmentIterator lineInstance;
    public TextLayoutResult layoutResult;

    @Override // androidx.compose.ui.platform.AccessibilityIterators$TextSegmentIterator
    public final int[] following(int i) {
        int lineForOffset;
        if (getText().length() <= 0 || i >= getText().length()) {
            return null;
        }
        ResolvedTextDirection resolvedTextDirection = ResolvedTextDirection.Rtl;
        if (i < 0) {
            TextLayoutResult textLayoutResult = this.layoutResult;
            if (textLayoutResult == null) {
                UnsignedKt.throwUninitializedPropertyAccessException("layoutResult");
                throw null;
            }
            lineForOffset = textLayoutResult.getLineForOffset(0);
        } else {
            TextLayoutResult textLayoutResult2 = this.layoutResult;
            if (textLayoutResult2 == null) {
                UnsignedKt.throwUninitializedPropertyAccessException("layoutResult");
                throw null;
            }
            int lineForOffset2 = textLayoutResult2.getLineForOffset(i);
            lineForOffset = getLineEdgeIndex(lineForOffset2, resolvedTextDirection) == i ? lineForOffset2 : lineForOffset2 + 1;
        }
        TextLayoutResult textLayoutResult3 = this.layoutResult;
        if (textLayoutResult3 == null) {
            UnsignedKt.throwUninitializedPropertyAccessException("layoutResult");
            throw null;
        }
        if (lineForOffset >= textLayoutResult3.multiParagraph.lineCount) {
            return null;
        }
        return getRange(getLineEdgeIndex(lineForOffset, resolvedTextDirection), getLineEdgeIndex(lineForOffset, ResolvedTextDirection.Ltr) + 1);
    }

    public final int getLineEdgeIndex(int i, ResolvedTextDirection resolvedTextDirection) {
        TextLayoutResult textLayoutResult = this.layoutResult;
        if (textLayoutResult == null) {
            UnsignedKt.throwUninitializedPropertyAccessException("layoutResult");
            throw null;
        }
        int lineStart = textLayoutResult.getLineStart(i);
        TextLayoutResult textLayoutResult2 = this.layoutResult;
        if (textLayoutResult2 == null) {
            UnsignedKt.throwUninitializedPropertyAccessException("layoutResult");
            throw null;
        }
        if (resolvedTextDirection != textLayoutResult2.getParagraphDirection(lineStart)) {
            TextLayoutResult textLayoutResult3 = this.layoutResult;
            if (textLayoutResult3 != null) {
                return textLayoutResult3.getLineStart(i);
            }
            UnsignedKt.throwUninitializedPropertyAccessException("layoutResult");
            throw null;
        }
        if (this.layoutResult != null) {
            return r6.getLineEnd(i, false) - 1;
        }
        UnsignedKt.throwUninitializedPropertyAccessException("layoutResult");
        throw null;
    }

    @Override // androidx.compose.ui.platform.AccessibilityIterators$TextSegmentIterator
    public final int[] preceding(int i) {
        int lineForOffset;
        if (getText().length() <= 0 || i <= 0) {
            return null;
        }
        int length = getText().length();
        ResolvedTextDirection resolvedTextDirection = ResolvedTextDirection.Ltr;
        if (i > length) {
            TextLayoutResult textLayoutResult = this.layoutResult;
            if (textLayoutResult == null) {
                UnsignedKt.throwUninitializedPropertyAccessException("layoutResult");
                throw null;
            }
            lineForOffset = textLayoutResult.getLineForOffset(getText().length());
        } else {
            TextLayoutResult textLayoutResult2 = this.layoutResult;
            if (textLayoutResult2 == null) {
                UnsignedKt.throwUninitializedPropertyAccessException("layoutResult");
                throw null;
            }
            int lineForOffset2 = textLayoutResult2.getLineForOffset(i);
            lineForOffset = getLineEdgeIndex(lineForOffset2, resolvedTextDirection) + 1 == i ? lineForOffset2 : lineForOffset2 - 1;
        }
        if (lineForOffset < 0) {
            return null;
        }
        return getRange(getLineEdgeIndex(lineForOffset, ResolvedTextDirection.Rtl), getLineEdgeIndex(lineForOffset, resolvedTextDirection) + 1);
    }
}
