package androidx.compose.animation.core;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import kotlin.UnsignedKt;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class MutableTransitionState {
    public final ParcelableSnapshotMutableState currentState$delegate;
    public final ParcelableSnapshotMutableState isRunning$delegate = _UtilKt.mutableStateOf$default(Boolean.FALSE);
    public final ParcelableSnapshotMutableState targetState$delegate;

    public MutableTransitionState(Object obj) {
        this.currentState$delegate = _UtilKt.mutableStateOf$default(obj);
        this.targetState$delegate = _UtilKt.mutableStateOf$default(obj);
    }

    public final boolean isIdle() {
        return UnsignedKt.areEqual(this.currentState$delegate.getValue(), this.targetState$delegate.getValue()) && !((Boolean) this.isRunning$delegate.getValue()).booleanValue();
    }
}
