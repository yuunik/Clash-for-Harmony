package androidx.compose.ui.text.android.selection;

import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class WordBoundary {
    public final WordIterator wordIterator;

    public WordBoundary(Locale locale, CharSequence charSequence) {
        this.wordIterator = new WordIterator(charSequence, charSequence.length(), locale);
    }
}
