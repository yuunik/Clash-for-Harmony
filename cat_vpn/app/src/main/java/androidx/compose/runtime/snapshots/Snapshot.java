package androidx.compose.runtime.snapshots;

import androidx.compose.ui.platform.WeakCache;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public abstract class Snapshot {
    public boolean disposed;
    public int id;
    public SnapshotIdSet invalid;
    public int pinningTrackingHandle;

    /* JADX WARN: Removed duplicated region for block: B:15:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public Snapshot(int r9, androidx.compose.runtime.snapshots.SnapshotIdSet r10) {
        /*
            r8 = this;
            r8.<init>()
            r8.invalid = r10
            r8.id = r9
            r10 = -1
            if (r9 == 0) goto L94
            androidx.compose.runtime.snapshots.SnapshotIdSet r0 = r8.getInvalid$runtime_release()
            androidx.compose.ui.platform.WeakCache r1 = androidx.compose.runtime.snapshots.SnapshotKt.threadSnapshot
            int[] r1 = r0.belowBound
            r2 = 0
            if (r1 == 0) goto L19
            r9 = r1[r2]
            goto L85
        L19:
            long r3 = r0.lowerSet
            r5 = 0
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            int r7 = r0.lowerBound
            if (r1 == 0) goto L24
            goto L2c
        L24:
            long r3 = r0.upperSet
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 == 0) goto L85
            int r7 = r7 + 64
        L2c:
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r3
            int r9 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r9 != 0) goto L39
            r2 = 32
            long r3 = r3 >> r2
        L39:
            r0 = 65535(0xffff, double:3.23786E-319)
            long r0 = r0 & r3
            int r9 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r9 != 0) goto L46
            int r2 = r2 + 16
            r9 = 16
            long r3 = r3 >> r9
        L46:
            r0 = 255(0xff, double:1.26E-321)
            long r0 = r0 & r3
            int r9 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r9 != 0) goto L52
            int r2 = r2 + 8
            r9 = 8
            long r3 = r3 >> r9
        L52:
            r0 = 15
            long r0 = r0 & r3
            int r9 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r9 != 0) goto L5d
            int r2 = r2 + 4
            r9 = 4
            long r3 = r3 >> r9
        L5d:
            r0 = 1
            long r0 = r0 & r3
            int r9 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r9 == 0) goto L66
            r10 = r2
            goto L83
        L66:
            r0 = 2
            long r0 = r0 & r3
            int r9 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r9 == 0) goto L70
            int r10 = r2 + 1
            goto L83
        L70:
            r0 = 4
            long r0 = r0 & r3
            int r9 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r9 == 0) goto L7a
            int r10 = r2 + 2
            goto L83
        L7a:
            r0 = 8
            long r0 = r0 & r3
            int r9 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r9 == 0) goto L83
            int r10 = r2 + 3
        L83:
            int r9 = r10 + r7
        L85:
            java.lang.Object r10 = androidx.compose.runtime.snapshots.SnapshotKt.lock
            monitor-enter(r10)
            androidx.compose.runtime.snapshots.SnapshotDoubleIndexHeap r0 = androidx.compose.runtime.snapshots.SnapshotKt.pinningTable     // Catch: java.lang.Throwable -> L91
            int r9 = r0.add(r9)     // Catch: java.lang.Throwable -> L91
            monitor-exit(r10)
            r10 = r9
            goto L94
        L91:
            r9 = move-exception
            monitor-exit(r10)
            throw r9
        L94:
            r8.pinningTrackingHandle = r10
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.snapshots.Snapshot.<init>(int, androidx.compose.runtime.snapshots.SnapshotIdSet):void");
    }

    public static void restoreCurrent(Snapshot snapshot) {
        SnapshotKt.threadSnapshot.set(snapshot);
    }

    public final void closeAndReleasePinning$runtime_release() {
        synchronized (SnapshotKt.lock) {
            closeLocked$runtime_release();
            releasePinnedSnapshotsForCloseLocked$runtime_release();
        }
    }

    public void closeLocked$runtime_release() {
        SnapshotKt.openSnapshots = SnapshotKt.openSnapshots.clear(getId());
    }

    public abstract void dispose();

    public int getId() {
        return this.id;
    }

    public SnapshotIdSet getInvalid$runtime_release() {
        return this.invalid;
    }

    public abstract Function1 getReadObserver$runtime_release();

    public abstract boolean getReadOnly();

    public abstract Function1 getWriteObserver$runtime_release();

    public final Snapshot makeCurrent() {
        WeakCache weakCache = SnapshotKt.threadSnapshot;
        Snapshot snapshot = (Snapshot) weakCache.get();
        weakCache.set(this);
        return snapshot;
    }

    public abstract void nestedActivated$runtime_release();

    public abstract void nestedDeactivated$runtime_release();

    public abstract void notifyObjectsInitialized$runtime_release();

    public abstract void recordModified$runtime_release(StateObject stateObject);

    public void releasePinnedSnapshotsForCloseLocked$runtime_release() {
        int i = this.pinningTrackingHandle;
        if (i >= 0) {
            SnapshotKt.releasePinningLocked(i);
            this.pinningTrackingHandle = -1;
        }
    }

    public void setId$runtime_release(int i) {
        this.id = i;
    }

    public void setInvalid$runtime_release(SnapshotIdSet snapshotIdSet) {
        this.invalid = snapshotIdSet;
    }

    public abstract Snapshot takeNestedSnapshot(Function1 function1);
}
