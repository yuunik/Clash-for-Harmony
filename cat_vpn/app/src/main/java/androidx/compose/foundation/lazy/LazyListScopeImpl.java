package androidx.compose.foundation.lazy;

import androidx.compose.foundation.lazy.layout.MutableIntervalList;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import okio.Okio;

/* JADX INFO: loaded from: classes.dex */
public final class LazyListScopeImpl {
    public final MutableIntervalList _intervals;
    public final MutableIntervalList intervals;

    public LazyListScopeImpl() {
        MutableIntervalList mutableIntervalList = new MutableIntervalList();
        this._intervals = mutableIntervalList;
        this.intervals = mutableIntervalList;
    }

    public static void item$default(LazyListScopeImpl lazyListScopeImpl, Class cls, ComposableLambdaImpl composableLambdaImpl, int i) {
        if ((i & 1) != 0) {
            cls = null;
        }
        lazyListScopeImpl.getClass();
        lazyListScopeImpl._intervals.addInterval(1, new LazyListIntervalContent(cls != null ? new LazyListScopeImpl$item$1(0, cls) : null, new LazyListScopeImpl$item$1(1, null), Okio.composableLambdaInstance(new LazyListScopeImpl$item$3(composableLambdaImpl, 0), true, -735119482)));
    }
}
