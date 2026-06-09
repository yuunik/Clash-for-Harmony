package androidx.compose.foundation.lazy;

import androidx.compose.foundation.lazy.grid.ItemIndex;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class LazyListScrollPosition {
    public final /* synthetic */ int $r8$classId;
    public boolean hadFirstNotEmptyLayout;
    public final ParcelableSnapshotMutableState index$delegate;
    public Object lastKnownFirstItemKey;
    public final ParcelableSnapshotMutableState scrollOffset$delegate;

    public LazyListScrollPosition(int i, int i2, int i3) {
        this.$r8$classId = i3;
        if (i3 != 1) {
            this.index$delegate = _UtilKt.mutableStateOf$default(new DataIndex(i));
            this.scrollOffset$delegate = _UtilKt.mutableStateOf$default(Integer.valueOf(i2));
        } else {
            this.index$delegate = _UtilKt.mutableStateOf$default(new ItemIndex(i));
            this.scrollOffset$delegate = _UtilKt.mutableStateOf$default(Integer.valueOf(i2));
        }
    }

    public final int getScrollOffset() {
        int i = this.$r8$classId;
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = this.scrollOffset$delegate;
        switch (i) {
        }
        return ((Number) parcelableSnapshotMutableState.getValue()).intValue();
    }

    public final void setScrollOffset(int i) {
        int i2 = this.$r8$classId;
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = this.scrollOffset$delegate;
        switch (i2) {
            case 0:
                parcelableSnapshotMutableState.setValue(Integer.valueOf(i));
                break;
            default:
                parcelableSnapshotMutableState.setValue(Integer.valueOf(i));
                break;
        }
    }

    /* JADX INFO: renamed from: update-AhXoVpI, reason: not valid java name */
    public final void m65updateAhXoVpI(int i, int i2) {
        if (!(((float) i) >= 0.0f)) {
            throw new IllegalArgumentException(("Index should be non-negative (" + i + ')').toString());
        }
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = this.index$delegate;
        if (!(i == ((DataIndex) parcelableSnapshotMutableState.getValue()).value)) {
            parcelableSnapshotMutableState.setValue(new DataIndex(i));
        }
        if (i2 != getScrollOffset()) {
            setScrollOffset(i2);
        }
    }

    /* JADX INFO: renamed from: update-yO3Fmg4, reason: not valid java name */
    public final void m66updateyO3Fmg4(int i, int i2) {
        if (!(((float) i) >= 0.0f)) {
            throw new IllegalArgumentException(("Index should be non-negative (" + i + ')').toString());
        }
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = this.index$delegate;
        if (!(i == ((ItemIndex) parcelableSnapshotMutableState.getValue()).value)) {
            parcelableSnapshotMutableState.setValue(new ItemIndex(i));
        }
        if (i2 != getScrollOffset()) {
            setScrollOffset(i2);
        }
    }
}
