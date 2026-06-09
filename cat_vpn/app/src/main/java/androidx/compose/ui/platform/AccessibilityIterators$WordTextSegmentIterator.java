package androidx.compose.ui.platform;

import java.text.BreakIterator;
import java.util.Locale;
import kotlin.UnsignedKt;

/* JADX INFO: loaded from: classes.dex */
public final class AccessibilityIterators$WordTextSegmentIterator extends AccessibilityIterators$AbstractTextSegmentIterator {
    public static AccessibilityIterators$WordTextSegmentIterator instance;
    public BreakIterator impl;

    public AccessibilityIterators$WordTextSegmentIterator(Locale locale) {
        this.impl = BreakIterator.getWordInstance(locale);
    }

    @Override // androidx.compose.ui.platform.AccessibilityIterators$TextSegmentIterator
    public final int[] following(int i) {
        if (getText().length() <= 0 || i >= getText().length()) {
            return null;
        }
        if (i < 0) {
            i = 0;
        }
        while (!isLetterOrDigit(i)) {
            if (isLetterOrDigit(i) && (i == 0 || !isLetterOrDigit(i + (-1)))) {
                break;
            }
            BreakIterator breakIterator = this.impl;
            if (breakIterator == null) {
                UnsignedKt.throwUninitializedPropertyAccessException("impl");
                throw null;
            }
            i = breakIterator.following(i);
            if (i == -1) {
                return null;
            }
        }
        BreakIterator breakIterator2 = this.impl;
        if (breakIterator2 == null) {
            UnsignedKt.throwUninitializedPropertyAccessException("impl");
            throw null;
        }
        int iFollowing = breakIterator2.following(i);
        if (iFollowing == -1 || !isEndBoundary(iFollowing)) {
            return null;
        }
        return getRange(i, iFollowing);
    }

    @Override // androidx.compose.ui.platform.AccessibilityIterators$AbstractTextSegmentIterator
    public final void initialize(String str) {
        this.text = str;
        BreakIterator breakIterator = this.impl;
        if (breakIterator != null) {
            breakIterator.setText(str);
        } else {
            UnsignedKt.throwUninitializedPropertyAccessException("impl");
            throw null;
        }
    }

    public final boolean isEndBoundary(int i) {
        return i > 0 && isLetterOrDigit(i + (-1)) && (i == getText().length() || !isLetterOrDigit(i));
    }

    public final boolean isLetterOrDigit(int i) {
        if (i < 0 || i >= getText().length()) {
            return false;
        }
        return Character.isLetterOrDigit(getText().codePointAt(i));
    }

    @Override // androidx.compose.ui.platform.AccessibilityIterators$TextSegmentIterator
    public final int[] preceding(int i) {
        int length = getText().length();
        if (length <= 0 || i <= 0) {
            return null;
        }
        if (i > length) {
            i = length;
        }
        while (i > 0 && !isLetterOrDigit(i - 1) && !isEndBoundary(i)) {
            BreakIterator breakIterator = this.impl;
            if (breakIterator == null) {
                UnsignedKt.throwUninitializedPropertyAccessException("impl");
                throw null;
            }
            i = breakIterator.preceding(i);
            if (i == -1) {
                return null;
            }
        }
        BreakIterator breakIterator2 = this.impl;
        if (breakIterator2 == null) {
            UnsignedKt.throwUninitializedPropertyAccessException("impl");
            throw null;
        }
        int iPreceding = breakIterator2.preceding(i);
        if (iPreceding != -1) {
            if (isLetterOrDigit(iPreceding) && (iPreceding == 0 || !isLetterOrDigit(iPreceding + (-1)))) {
                return getRange(iPreceding, i);
            }
        }
        return null;
    }
}
