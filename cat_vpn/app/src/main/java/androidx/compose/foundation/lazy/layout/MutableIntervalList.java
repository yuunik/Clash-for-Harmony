package androidx.compose.foundation.lazy.layout;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import androidx.compose.foundation.lazy.layout.IntervalList;
import androidx.compose.runtime.collection.MutableVector;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class MutableIntervalList implements IntervalList {
    public final MutableVector intervals = new MutableVector(new IntervalList.Interval[16]);
    public IntervalList.Interval lastInterval;
    public int size;

    public final void addInterval(int i, LazyLayoutIntervalContent lazyLayoutIntervalContent) {
        if (!(i >= 0)) {
            throw new IllegalArgumentException(_BOUNDARY$$ExternalSyntheticOutline0.m("size should be >=0, but was ", i).toString());
        }
        if (i == 0) {
            return;
        }
        IntervalList.Interval interval = new IntervalList.Interval(this.size, i, lazyLayoutIntervalContent);
        this.size += i;
        this.intervals.add(interval);
    }

    public final void checkIndexBounds(int i) {
        boolean z = false;
        if (i >= 0 && i < this.size) {
            z = true;
        }
        if (z) {
            return;
        }
        StringBuilder sbM1m = _BOUNDARY$$ExternalSyntheticOutline0.m1m("Index ", i, ", size ");
        sbM1m.append(this.size);
        throw new IndexOutOfBoundsException(sbM1m.toString());
    }

    public final IntervalList.Interval get(int i) {
        checkIndexBounds(i);
        IntervalList.Interval interval = this.lastInterval;
        if (interval != null) {
            int i2 = interval.size;
            int i3 = interval.startIndex;
            if (i < i2 + i3 && i3 <= i) {
                return interval;
            }
        }
        MutableVector mutableVector = this.intervals;
        IntervalList.Interval interval2 = (IntervalList.Interval) mutableVector.content[_UtilKt.access$binarySearch(i, mutableVector)];
        this.lastInterval = interval2;
        return interval2;
    }
}
