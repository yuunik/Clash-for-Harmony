package androidx.compose.ui.text.android.selection;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.text.android.CharSequenceCharacterIterator;
import java.text.BreakIterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class WordIterator {
    public final CharSequence charSequence;
    public final int end;
    public final BreakIterator iterator;
    public final int start;

    public WordIterator(CharSequence charSequence, int i, Locale locale) {
        this.charSequence = charSequence;
        if (!(charSequence.length() >= 0)) {
            throw new IllegalArgumentException("input start index is outside the CharSequence".toString());
        }
        if (!(i >= 0 && i <= charSequence.length())) {
            throw new IllegalArgumentException("input end index is outside the CharSequence".toString());
        }
        BreakIterator wordInstance = BreakIterator.getWordInstance(locale);
        this.iterator = wordInstance;
        this.start = Math.max(0, -50);
        this.end = Math.min(charSequence.length(), i + 50);
        wordInstance.setText(new CharSequenceCharacterIterator(charSequence, i));
    }

    public final void checkOffsetIsValid(int i) {
        boolean z = false;
        int i2 = this.start;
        int i3 = this.end;
        if (i <= i3 && i2 <= i) {
            z = true;
        }
        if (z) {
            return;
        }
        StringBuilder sb = new StringBuilder("Invalid offset: ");
        sb.append(i);
        sb.append(". Valid range is [");
        sb.append(i2);
        sb.append(" , ");
        throw new IllegalArgumentException(_BOUNDARY$$ExternalSyntheticOutline0.m(sb, i3, ']').toString());
    }

    public final boolean isAfterLetterOrDigit(int i) {
        return (i <= this.end && this.start + 1 <= i) && Character.isLetterOrDigit(Character.codePointBefore(this.charSequence, i));
    }

    public final boolean isAfterPunctuation(int i) {
        if (i <= this.end && this.start + 1 <= i) {
            return Alignment.Companion.isPunctuation$ui_text_release(Character.codePointBefore(this.charSequence, i));
        }
        return false;
    }

    public final boolean isOnLetterOrDigit(int i) {
        return (i < this.end && this.start <= i) && Character.isLetterOrDigit(Character.codePointAt(this.charSequence, i));
    }

    public final boolean isOnPunctuation(int i) {
        if (i < this.end && this.start <= i) {
            return Alignment.Companion.isPunctuation$ui_text_release(Character.codePointAt(this.charSequence, i));
        }
        return false;
    }
}
