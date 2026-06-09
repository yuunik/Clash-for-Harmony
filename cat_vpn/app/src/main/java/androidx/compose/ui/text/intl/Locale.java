package androidx.compose.ui.text.intl;

import kotlin.UnsignedKt;

/* JADX INFO: loaded from: classes.dex */
public final class Locale {
    public final AndroidLocale platformLocale;

    public Locale(AndroidLocale androidLocale) {
        this.platformLocale = androidLocale;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof Locale)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return UnsignedKt.areEqual(this.platformLocale.javaLocale.toLanguageTag(), ((Locale) obj).platformLocale.javaLocale.toLanguageTag());
    }

    public final int hashCode() {
        return this.platformLocale.javaLocale.toLanguageTag().hashCode();
    }

    public final String toString() {
        return this.platformLocale.javaLocale.toLanguageTag();
    }
}
