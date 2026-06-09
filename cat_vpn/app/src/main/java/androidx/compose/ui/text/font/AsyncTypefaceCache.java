package androidx.compose.ui.text.font;

import androidx.compose.ui.Alignment;
import androidx.compose.ui.text.caches.LruCache;
import androidx.compose.ui.text.caches.SimpleArrayMap;

/* JADX INFO: loaded from: classes.dex */
public final class AsyncTypefaceCache {
    public AsyncTypefaceCache() {
        new LruCache();
        new SimpleArrayMap();
        new Alignment.Companion();
    }
}
