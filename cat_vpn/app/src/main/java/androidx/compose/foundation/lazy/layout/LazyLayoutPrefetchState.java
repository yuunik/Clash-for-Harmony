package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.lazy.layout.LazyLayoutPrefetcher;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class LazyLayoutPrefetchState {
    public final ParcelableSnapshotMutableState prefetcher$delegate = _UtilKt.mutableStateOf$default(null);

    public interface PrefetchHandle {
        void cancel();
    }

    public interface Prefetcher {
    }

    /* JADX INFO: renamed from: schedulePrefetch-0kLqBqw, reason: not valid java name */
    public final PrefetchHandle m77schedulePrefetch0kLqBqw(long j, int i) {
        Prefetcher prefetcher = (Prefetcher) this.prefetcher$delegate.getValue();
        if (prefetcher == null) {
            return DummyHandle.INSTANCE;
        }
        LazyLayoutPrefetcher lazyLayoutPrefetcher = (LazyLayoutPrefetcher) prefetcher;
        LazyLayoutPrefetcher.PrefetchRequest prefetchRequest = new LazyLayoutPrefetcher.PrefetchRequest(i, j);
        lazyLayoutPrefetcher.prefetchRequests.add(prefetchRequest);
        if (lazyLayoutPrefetcher.prefetchScheduled) {
            return prefetchRequest;
        }
        lazyLayoutPrefetcher.prefetchScheduled = true;
        lazyLayoutPrefetcher.view.post(lazyLayoutPrefetcher);
        return prefetchRequest;
    }
}
