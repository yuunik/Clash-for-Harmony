package androidx.compose.foundation.lazy.layout;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class LazyLayoutPinnableItem {
    public final Object key;
    public final LazyLayoutPinnedItemList pinnedItemList;
    public final ParcelableSnapshotMutableState index$delegate = _UtilKt.mutableStateOf$default(-1);
    public final ParcelableSnapshotMutableState pinsCount$delegate = _UtilKt.mutableStateOf$default(0);
    public final ParcelableSnapshotMutableState parentHandle$delegate = _UtilKt.mutableStateOf$default(null);
    public final ParcelableSnapshotMutableState _parentPinnableContainer$delegate = _UtilKt.mutableStateOf$default(null);

    public LazyLayoutPinnableItem(Object obj, LazyLayoutPinnedItemList lazyLayoutPinnedItemList) {
        this.key = obj;
        this.pinnedItemList = lazyLayoutPinnedItemList;
    }

    public final int getIndex() {
        return ((Number) this.index$delegate.getValue()).intValue();
    }

    public final int getPinsCount() {
        return ((Number) this.pinsCount$delegate.getValue()).intValue();
    }

    public final LazyLayoutPinnableItem pin() {
        if (getPinsCount() == 0) {
            this.pinnedItemList.items.add(this);
            LazyLayoutPinnableItem lazyLayoutPinnableItem = (LazyLayoutPinnableItem) this._parentPinnableContainer$delegate.getValue();
            if (lazyLayoutPinnableItem != null) {
                lazyLayoutPinnableItem.pin();
            } else {
                lazyLayoutPinnableItem = null;
            }
            this.parentHandle$delegate.setValue(lazyLayoutPinnableItem);
        }
        this.pinsCount$delegate.setValue(Integer.valueOf(getPinsCount() + 1));
        return this;
    }

    public final void release() {
        if (!(getPinsCount() > 0)) {
            throw new IllegalStateException("Release should only be called once".toString());
        }
        this.pinsCount$delegate.setValue(Integer.valueOf(getPinsCount() - 1));
        if (getPinsCount() == 0) {
            this.pinnedItemList.items.remove(this);
            ParcelableSnapshotMutableState parcelableSnapshotMutableState = this.parentHandle$delegate;
            LazyLayoutPinnableItem lazyLayoutPinnableItem = (LazyLayoutPinnableItem) parcelableSnapshotMutableState.getValue();
            if (lazyLayoutPinnableItem != null) {
                lazyLayoutPinnableItem.release();
            }
            parcelableSnapshotMutableState.setValue(null);
        }
    }
}
