package androidx.compose.ui.platform;

import android.graphics.Rect;
import androidx.compose.ui.semantics.SemanticsNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import kotlin.ResultKt;
import kotlin.UnsignedKt;

/* JADX INFO: loaded from: classes.dex */
public final class AccessibilityIterators$PageTextSegmentIterator extends AccessibilityIterators$AbstractTextSegmentIterator {
    public static AccessibilityIterators$PageTextSegmentIterator pageInstance;
    public TextLayoutResult layoutResult;
    public SemanticsNode node;

    public AccessibilityIterators$PageTextSegmentIterator() {
        new Rect();
    }

    @Override // androidx.compose.ui.platform.AccessibilityIterators$TextSegmentIterator
    public final int[] following(int i) {
        int lineForVerticalPosition;
        if (getText().length() <= 0 || i >= getText().length()) {
            return null;
        }
        try {
            SemanticsNode semanticsNode = this.node;
            if (semanticsNode == null) {
                UnsignedKt.throwUninitializedPropertyAccessException("node");
                throw null;
            }
            androidx.compose.ui.geometry.Rect boundsInRoot = semanticsNode.getBoundsInRoot();
            int iRoundToInt = ResultKt.roundToInt(boundsInRoot.bottom - boundsInRoot.top);
            if (i <= 0) {
                i = 0;
            }
            TextLayoutResult textLayoutResult = this.layoutResult;
            if (textLayoutResult == null) {
                UnsignedKt.throwUninitializedPropertyAccessException("layoutResult");
                throw null;
            }
            int lineForOffset = textLayoutResult.getLineForOffset(i);
            TextLayoutResult textLayoutResult2 = this.layoutResult;
            if (textLayoutResult2 == null) {
                UnsignedKt.throwUninitializedPropertyAccessException("layoutResult");
                throw null;
            }
            float lineTop = textLayoutResult2.getLineTop(lineForOffset) + iRoundToInt;
            TextLayoutResult textLayoutResult3 = this.layoutResult;
            if (textLayoutResult3 == null) {
                UnsignedKt.throwUninitializedPropertyAccessException("layoutResult");
                throw null;
            }
            if (lineTop < textLayoutResult3.getLineTop(textLayoutResult3.multiParagraph.lineCount - 1)) {
                TextLayoutResult textLayoutResult4 = this.layoutResult;
                if (textLayoutResult4 == null) {
                    UnsignedKt.throwUninitializedPropertyAccessException("layoutResult");
                    throw null;
                }
                lineForVerticalPosition = textLayoutResult4.getLineForVerticalPosition(lineTop);
            } else {
                TextLayoutResult textLayoutResult5 = this.layoutResult;
                if (textLayoutResult5 == null) {
                    UnsignedKt.throwUninitializedPropertyAccessException("layoutResult");
                    throw null;
                }
                lineForVerticalPosition = textLayoutResult5.multiParagraph.lineCount;
            }
            return getRange(i, getLineEdgeIndex(lineForVerticalPosition - 1, ResolvedTextDirection.Ltr) + 1);
        } catch (IllegalStateException unused) {
            return null;
        }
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
        int lineForVerticalPosition;
        if (getText().length() <= 0 || i <= 0) {
            return null;
        }
        try {
            SemanticsNode semanticsNode = this.node;
            if (semanticsNode == null) {
                UnsignedKt.throwUninitializedPropertyAccessException("node");
                throw null;
            }
            androidx.compose.ui.geometry.Rect boundsInRoot = semanticsNode.getBoundsInRoot();
            int iRoundToInt = ResultKt.roundToInt(boundsInRoot.bottom - boundsInRoot.top);
            int length = getText().length();
            if (length <= i) {
                i = length;
            }
            TextLayoutResult textLayoutResult = this.layoutResult;
            if (textLayoutResult == null) {
                UnsignedKt.throwUninitializedPropertyAccessException("layoutResult");
                throw null;
            }
            int lineForOffset = textLayoutResult.getLineForOffset(i);
            TextLayoutResult textLayoutResult2 = this.layoutResult;
            if (textLayoutResult2 == null) {
                UnsignedKt.throwUninitializedPropertyAccessException("layoutResult");
                throw null;
            }
            float lineTop = textLayoutResult2.getLineTop(lineForOffset) - iRoundToInt;
            if (lineTop > 0.0f) {
                TextLayoutResult textLayoutResult3 = this.layoutResult;
                if (textLayoutResult3 == null) {
                    UnsignedKt.throwUninitializedPropertyAccessException("layoutResult");
                    throw null;
                }
                lineForVerticalPosition = textLayoutResult3.getLineForVerticalPosition(lineTop);
            } else {
                lineForVerticalPosition = 0;
            }
            if (i == getText().length() && lineForVerticalPosition < lineForOffset) {
                lineForVerticalPosition++;
            }
            return getRange(getLineEdgeIndex(lineForVerticalPosition, ResolvedTextDirection.Rtl), i);
        } catch (IllegalStateException unused) {
            return null;
        }
    }
}
