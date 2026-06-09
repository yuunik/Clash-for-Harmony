package androidx.compose.foundation.lazy.layout;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;

/* JADX INFO: loaded from: classes.dex */
public interface IntervalList {

    public final class Interval {
        public final int size;
        public final int startIndex;
        public final Object value;

        public Interval(int i, int i2, LazyLayoutIntervalContent lazyLayoutIntervalContent) {
            this.startIndex = i;
            this.size = i2;
            this.value = lazyLayoutIntervalContent;
            if (!(i >= 0)) {
                throw new IllegalArgumentException(_BOUNDARY$$ExternalSyntheticOutline0.m("startIndex should be >= 0, but was ", i).toString());
            }
            if (!(i2 > 0)) {
                throw new IllegalArgumentException(_BOUNDARY$$ExternalSyntheticOutline0.m("size should be >0, but was ", i2).toString());
            }
        }
    }
}
