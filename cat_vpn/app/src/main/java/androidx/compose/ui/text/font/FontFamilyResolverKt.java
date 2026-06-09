package androidx.compose.ui.text.font;

import androidx.compose.ui.platform.WeakCache;

/* JADX INFO: loaded from: classes.dex */
public abstract class FontFamilyResolverKt {
    public static final WeakCache GlobalTypefaceRequestCache = new WeakCache(6);
    public static final AsyncTypefaceCache GlobalAsyncTypefaceCache = new AsyncTypefaceCache();
}
