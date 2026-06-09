package androidx.compose.foundation.lazy.grid;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.ui.unit.IntOffset;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class PlaceableInfo {
    public final Animatable animatedOffset;
    public final ParcelableSnapshotMutableState inProgress$delegate = _UtilKt.mutableStateOf$default(Boolean.FALSE);
    public int mainAxisSize;
    public long targetOffset;

    public PlaceableInfo(int i, long j) {
        this.mainAxisSize = i;
        this.animatedOffset = new Animatable(new IntOffset(j), VectorConvertersKt.IntOffsetToVector);
        this.targetOffset = j;
    }
}
