package androidx.compose.runtime.snapshots;

import androidx.compose.runtime.snapshots.SnapshotKt;
import androidx.compose.ui.focus.FocusProperties$exit$1;
import androidx.compose.ui.layout.RootMeasurePolicy$measure$4;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.internal.ExceptionsConstructorKt$safeCtor$1;
import okio.Okio;

/* JADX INFO: loaded from: classes.dex */
public final class GlobalSnapshot extends MutableSnapshot {
    public GlobalSnapshot(int i, SnapshotIdSet snapshotIdSet) {
        Function1 rootMeasurePolicy$measure$4;
        synchronized (SnapshotKt.lock) {
            ArrayList arrayList = SnapshotKt.globalWriteObservers;
            ArrayList arrayList2 = arrayList.isEmpty() ^ true ? new ArrayList(arrayList) : null;
            if (arrayList2 != null) {
                rootMeasurePolicy$measure$4 = (Function1) (arrayList2.size() == 1 ? arrayList2.get(0) : null);
                if (rootMeasurePolicy$measure$4 == null) {
                    rootMeasurePolicy$measure$4 = new RootMeasurePolicy$measure$4(6, arrayList2);
                }
            } else {
                rootMeasurePolicy$measure$4 = null;
            }
        }
        super(i, snapshotIdSet, null, rootMeasurePolicy$measure$4);
    }

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot
    public final Okio apply() {
        throw new IllegalStateException("Cannot apply the global snapshot directly. Call Snapshot.advanceGlobalSnapshot".toString());
    }

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot, androidx.compose.runtime.snapshots.Snapshot
    public final void dispose() {
        synchronized (SnapshotKt.lock) {
            int i = this.pinningTrackingHandle;
            if (i >= 0) {
                SnapshotKt.releasePinningLocked(i);
                this.pinningTrackingHandle = -1;
            }
        }
    }

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot, androidx.compose.runtime.snapshots.Snapshot
    public final void nestedActivated$runtime_release() {
        SnapshotStateMapKt.unsupported();
        throw null;
    }

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot, androidx.compose.runtime.snapshots.Snapshot
    public final void nestedDeactivated$runtime_release() {
        SnapshotStateMapKt.unsupported();
        throw null;
    }

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot, androidx.compose.runtime.snapshots.Snapshot
    public final void notifyObjectsInitialized$runtime_release() {
        SnapshotKt.advanceGlobalSnapshot(FocusProperties$exit$1.INSTANCE$11);
    }

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot
    public final MutableSnapshot takeNestedMutableSnapshot(Function1 function1, Function1 function12) {
        return (MutableSnapshot) ((Snapshot) SnapshotKt.advanceGlobalSnapshot(new ExceptionsConstructorKt$safeCtor$1(11, new SnapshotKt.AnonymousClass1(function1, function12, 1))));
    }

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot, androidx.compose.runtime.snapshots.Snapshot
    public final Snapshot takeNestedSnapshot(Function1 function1) {
        return (Snapshot) SnapshotKt.advanceGlobalSnapshot(new ExceptionsConstructorKt$safeCtor$1(11, new ExceptionsConstructorKt$safeCtor$1(10, function1)));
    }
}
