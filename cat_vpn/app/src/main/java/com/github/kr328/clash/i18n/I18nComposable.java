package com.github.kr328.clash.i18n;

import kotlin.UnsignedKt;

/* JADX INFO: loaded from: classes.dex */
public final class I18nComposable {
    public final I18nImpl IMPL;

    public /* synthetic */ I18nComposable(I18nImpl i18nImpl) {
        this.IMPL = i18nImpl;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof I18nComposable) {
            return UnsignedKt.areEqual(this.IMPL, ((I18nComposable) obj).IMPL);
        }
        return false;
    }

    public final int hashCode() {
        return this.IMPL.hashCode();
    }

    public final String toString() {
        return "I18nComposable(IMPL=" + this.IMPL + ")";
    }
}
