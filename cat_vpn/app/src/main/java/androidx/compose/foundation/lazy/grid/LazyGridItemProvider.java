package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider;

/* JADX INFO: loaded from: classes.dex */
public interface LazyGridItemProvider extends LazyLayoutItemProvider {
    boolean getHasCustomSpans();

    /* JADX INFO: renamed from: getSpan-_-orMbw, reason: not valid java name */
    long mo69getSpan_orMbw(int i);

    LazyGridSpanLayoutProvider getSpanLayoutProvider();
}
