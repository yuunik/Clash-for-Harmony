package androidx.compose.runtime.snapshots;

import androidx.compose.ui.focus.FocusProperties$exit$1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;
import kotlin.UnsignedKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import okio.Okio;

/* JADX INFO: loaded from: classes.dex */
public class MutableSnapshot extends Snapshot {
    public boolean applied;
    public Set modified;
    public SnapshotIdSet previousIds;
    public int[] previousPinnedSnapshots;
    public final Function1 readObserver;
    public int snapshots;
    public final Function1 writeObserver;

    public MutableSnapshot(int i, SnapshotIdSet snapshotIdSet, Function1 function1, Function1 function12) {
        super(i, snapshotIdSet);
        this.readObserver = function1;
        this.writeObserver = function12;
        this.previousIds = SnapshotIdSet.EMPTY;
        this.previousPinnedSnapshots = new int[0];
        this.snapshots = 1;
    }

    public final void advance$runtime_release() {
        recordPrevious$runtime_release(getId());
        if (this.applied || this.disposed) {
            return;
        }
        int id = getId();
        synchronized (SnapshotKt.lock) {
            int i = SnapshotKt.nextSnapshotId;
            SnapshotKt.nextSnapshotId = i + 1;
            setId$runtime_release(i);
            SnapshotKt.openSnapshots = SnapshotKt.openSnapshots.set(getId());
        }
        SnapshotIdSet invalid$runtime_release = getInvalid$runtime_release();
        int id2 = getId();
        for (int i2 = id + 1; i2 < id2; i2++) {
            invalid$runtime_release = invalid$runtime_release.set(i2);
        }
        setInvalid$runtime_release(invalid$runtime_release);
    }

    public Okio apply() {
        HashMap mapAccess$optimisticMerges;
        Pair pair;
        Set modified$runtime_release = getModified$runtime_release();
        if (modified$runtime_release != null) {
            AtomicReference atomicReference = SnapshotKt.currentGlobalSnapshot;
            mapAccess$optimisticMerges = SnapshotKt.access$optimisticMerges((MutableSnapshot) atomicReference.get(), this, SnapshotKt.openSnapshots.clear(((GlobalSnapshot) atomicReference.get()).id));
        } else {
            mapAccess$optimisticMerges = null;
        }
        synchronized (SnapshotKt.lock) {
            SnapshotKt.access$validateOpen(this);
            boolean z = true;
            if (modified$runtime_release == null || modified$runtime_release.size() == 0) {
                closeLocked$runtime_release();
                GlobalSnapshot globalSnapshot = (GlobalSnapshot) SnapshotKt.currentGlobalSnapshot.get();
                SnapshotKt.takeNewGlobalSnapshot(globalSnapshot, FocusProperties$exit$1.INSTANCE$12);
                Set set = globalSnapshot.modified;
                pair = (set == null || !(set.isEmpty() ^ true)) ? new Pair(EmptyList.INSTANCE, null) : new Pair(new ArrayList(SnapshotKt.applyObservers), set);
            } else {
                GlobalSnapshot globalSnapshot2 = (GlobalSnapshot) SnapshotKt.currentGlobalSnapshot.get();
                Okio okioInnerApplyLocked$runtime_release = innerApplyLocked$runtime_release(SnapshotKt.nextSnapshotId, mapAccess$optimisticMerges, SnapshotKt.openSnapshots.clear(globalSnapshot2.id));
                if (!UnsignedKt.areEqual(okioInnerApplyLocked$runtime_release, SnapshotApplyResult$Success.INSTANCE)) {
                    return okioInnerApplyLocked$runtime_release;
                }
                closeLocked$runtime_release();
                SnapshotKt.takeNewGlobalSnapshot(globalSnapshot2, FocusProperties$exit$1.INSTANCE$12);
                Set set2 = globalSnapshot2.modified;
                setModified(null);
                globalSnapshot2.modified = null;
                pair = new Pair(new ArrayList(SnapshotKt.applyObservers), set2);
            }
            List list = (List) pair.first;
            Set set3 = (Set) pair.second;
            this.applied = true;
            if (!(set3 == null || set3.isEmpty())) {
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    ((Function2) list.get(i)).invoke(set3, this);
                }
            }
            if (modified$runtime_release != null && !modified$runtime_release.isEmpty()) {
                z = false;
            }
            if (!z) {
                int size2 = list.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    ((Function2) list.get(i2)).invoke(modified$runtime_release, this);
                }
            }
            synchronized (SnapshotKt.lock) {
                releasePinnedSnapshotsForCloseLocked$runtime_release();
                if (set3 != null) {
                    Iterator it = set3.iterator();
                    while (it.hasNext()) {
                        SnapshotKt.overwriteUnusedRecordsLocked((StateObject) it.next());
                    }
                }
                if (modified$runtime_release != null) {
                    Iterator it2 = modified$runtime_release.iterator();
                    while (it2.hasNext()) {
                        SnapshotKt.overwriteUnusedRecordsLocked((StateObject) it2.next());
                    }
                }
            }
            return SnapshotApplyResult$Success.INSTANCE;
        }
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public final void closeLocked$runtime_release() {
        SnapshotKt.openSnapshots = SnapshotKt.openSnapshots.clear(getId()).andNot(this.previousIds);
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public void dispose() {
        if (this.disposed) {
            return;
        }
        this.disposed = true;
        synchronized (SnapshotKt.lock) {
            int i = this.pinningTrackingHandle;
            if (i >= 0) {
                SnapshotKt.releasePinningLocked(i);
                this.pinningTrackingHandle = -1;
            }
        }
        nestedDeactivated$runtime_release();
    }

    public Set getModified$runtime_release() {
        return this.modified;
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public final Function1 getReadObserver$runtime_release() {
        return this.readObserver;
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public boolean getReadOnly() {
        return false;
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public final Function1 getWriteObserver$runtime_release() {
        return this.writeObserver;
    }

    public final Okio innerApplyLocked$runtime_release(int i, HashMap map, SnapshotIdSet snapshotIdSet) {
        StateRecord stateRecord;
        StateRecord stateRecordMergeRecords;
        SnapshotIdSet snapshotIdSetOr = getInvalid$runtime_release().set(getId()).or(this.previousIds);
        Set<StateObject> modified$runtime_release = getModified$runtime_release();
        ArrayList arrayList = null;
        ArrayList arrayList2 = null;
        for (StateObject stateObject : modified$runtime_release) {
            StateRecord firstStateRecord = stateObject.getFirstStateRecord();
            StateRecord stateRecord2 = SnapshotKt.readable(firstStateRecord, i, snapshotIdSet);
            if (stateRecord2 != null && (stateRecord = SnapshotKt.readable(firstStateRecord, getId(), snapshotIdSetOr)) != null && !UnsignedKt.areEqual(stateRecord2, stateRecord)) {
                StateRecord stateRecord3 = SnapshotKt.readable(firstStateRecord, getId(), getInvalid$runtime_release());
                if (stateRecord3 == null) {
                    SnapshotKt.readError();
                    throw null;
                }
                if (map == null || (stateRecordMergeRecords = (StateRecord) map.get(stateRecord2)) == null) {
                    stateRecordMergeRecords = stateObject.mergeRecords(stateRecord, stateRecord2, stateRecord3);
                }
                if (stateRecordMergeRecords == null) {
                    return new SnapshotApplyResult$Failure();
                }
                if (!UnsignedKt.areEqual(stateRecordMergeRecords, stateRecord3)) {
                    if (UnsignedKt.areEqual(stateRecordMergeRecords, stateRecord2)) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(new Pair(stateObject, stateRecord2.create()));
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        arrayList2.add(stateObject);
                    } else {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(!UnsignedKt.areEqual(stateRecordMergeRecords, stateRecord) ? new Pair(stateObject, stateRecordMergeRecords) : new Pair(stateObject, stateRecord.create()));
                    }
                }
            }
        }
        if (arrayList != null) {
            advance$runtime_release();
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                Pair pair = (Pair) arrayList.get(i2);
                StateObject stateObject2 = (StateObject) pair.first;
                StateRecord stateRecord4 = (StateRecord) pair.second;
                stateRecord4.snapshotId = getId();
                synchronized (SnapshotKt.lock) {
                    stateRecord4.next = stateObject2.getFirstStateRecord();
                    stateObject2.prependStateRecord(stateRecord4);
                }
            }
        }
        if (arrayList2 != null) {
            modified$runtime_release.removeAll(arrayList2);
        }
        return SnapshotApplyResult$Success.INSTANCE;
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public void nestedActivated$runtime_release() {
        this.snapshots++;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0086  */
    @Override // androidx.compose.runtime.snapshots.Snapshot
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void nestedDeactivated$runtime_release() {
        /*
            r11 = this;
            int r0 = r11.snapshots
            r1 = 0
            r2 = 1
            if (r0 <= 0) goto L8
            r3 = r2
            goto L9
        L8:
            r3 = r1
        L9:
            if (r3 == 0) goto L9b
            r3 = -1
            int r0 = r0 + r3
            r11.snapshots = r0
            if (r0 != 0) goto L9a
            boolean r0 = r11.applied
            if (r0 != 0) goto L9a
            java.util.Set r0 = r11.getModified$runtime_release()
            if (r0 == 0) goto L97
            boolean r4 = r11.applied
            r4 = r4 ^ r2
            if (r4 == 0) goto L8b
            r4 = 0
            r11.setModified(r4)
            int r5 = r11.getId()
            java.util.Iterator r0 = r0.iterator()
        L2c:
            boolean r6 = r0.hasNext()
            if (r6 == 0) goto L97
            java.lang.Object r6 = r0.next()
            androidx.compose.runtime.snapshots.StateObject r6 = (androidx.compose.runtime.snapshots.StateObject) r6
            androidx.compose.runtime.snapshots.StateRecord r6 = r6.getFirstStateRecord()
        L3c:
            if (r6 == 0) goto L2c
            int r7 = r6.snapshotId
            if (r7 == r5) goto L86
            androidx.compose.runtime.snapshots.SnapshotIdSet r8 = r11.previousIds
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            boolean r9 = r8 instanceof java.util.Collection
            if (r9 == 0) goto L53
            java.util.Collection r8 = (java.util.Collection) r8
            boolean r7 = r8.contains(r7)
            goto L84
        L53:
            boolean r9 = r8 instanceof java.util.List
            if (r9 == 0) goto L5e
            java.util.List r8 = (java.util.List) r8
            int r7 = r8.indexOf(r7)
            goto L7f
        L5e:
            java.util.Iterator r8 = r8.iterator()
            r9 = r1
        L63:
            boolean r10 = r8.hasNext()
            if (r10 == 0) goto L7e
            java.lang.Object r10 = r8.next()
            if (r9 < 0) goto L7a
            boolean r10 = kotlin.UnsignedKt.areEqual(r7, r10)
            if (r10 == 0) goto L77
            r7 = r9
            goto L7f
        L77:
            int r9 = r9 + 1
            goto L63
        L7a:
            rikka.sui.Sui.throwIndexOverflow()
            throw r4
        L7e:
            r7 = r3
        L7f:
            if (r7 < 0) goto L83
            r7 = r2
            goto L84
        L83:
            r7 = r1
        L84:
            if (r7 == 0) goto L88
        L86:
            r6.snapshotId = r1
        L88:
            androidx.compose.runtime.snapshots.StateRecord r6 = r6.next
            goto L3c
        L8b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Unsupported operation on a snapshot that has been applied"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L97:
            r11.closeAndReleasePinning$runtime_release()
        L9a:
            return
        L9b:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Failed requirement."
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.snapshots.MutableSnapshot.nestedDeactivated$runtime_release():void");
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public void notifyObjectsInitialized$runtime_release() {
        if (this.applied || this.disposed) {
            return;
        }
        advance$runtime_release();
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public void recordModified$runtime_release(StateObject stateObject) {
        Set modified$runtime_release = getModified$runtime_release();
        HashSet hashSet = modified$runtime_release;
        if (modified$runtime_release == null) {
            HashSet hashSet2 = new HashSet();
            setModified(hashSet2);
            hashSet = hashSet2;
        }
        hashSet.add(stateObject);
    }

    public final void recordPrevious$runtime_release(int i) {
        synchronized (SnapshotKt.lock) {
            this.previousIds = this.previousIds.set(i);
        }
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public final void releasePinnedSnapshotsForCloseLocked$runtime_release() {
        int length = this.previousPinnedSnapshots.length;
        for (int i = 0; i < length; i++) {
            SnapshotKt.releasePinningLocked(this.previousPinnedSnapshots[i]);
        }
        int i2 = this.pinningTrackingHandle;
        if (i2 >= 0) {
            SnapshotKt.releasePinningLocked(i2);
            this.pinningTrackingHandle = -1;
        }
    }

    public void setModified(HashSet hashSet) {
        this.modified = hashSet;
    }

    public MutableSnapshot takeNestedMutableSnapshot(Function1 function1, Function1 function12) {
        NestedMutableSnapshot nestedMutableSnapshot;
        if (!(!this.disposed)) {
            throw new IllegalArgumentException("Cannot use a disposed snapshot".toString());
        }
        validateNotAppliedOrPinned$runtime_release();
        recordPrevious$runtime_release(getId());
        Object obj = SnapshotKt.lock;
        synchronized (obj) {
            int i = SnapshotKt.nextSnapshotId;
            SnapshotKt.nextSnapshotId = i + 1;
            SnapshotKt.openSnapshots = SnapshotKt.openSnapshots.set(i);
            SnapshotIdSet invalid$runtime_release = getInvalid$runtime_release();
            setInvalid$runtime_release(invalid$runtime_release.set(i));
            SnapshotIdSet snapshotIdSet = invalid$runtime_release;
            for (int id = getId() + 1; id < i; id++) {
                snapshotIdSet = snapshotIdSet.set(id);
            }
            nestedMutableSnapshot = new NestedMutableSnapshot(i, snapshotIdSet, SnapshotKt.mergedReadObserver(function1, this.readObserver, true), SnapshotKt.access$mergedWriteObserver(function12, this.writeObserver), this);
        }
        if (!this.applied && !this.disposed) {
            int id2 = getId();
            synchronized (obj) {
                int i2 = SnapshotKt.nextSnapshotId;
                SnapshotKt.nextSnapshotId = i2 + 1;
                setId$runtime_release(i2);
                SnapshotKt.openSnapshots = SnapshotKt.openSnapshots.set(getId());
            }
            SnapshotIdSet invalid$runtime_release2 = getInvalid$runtime_release();
            int id3 = getId();
            for (int i3 = id2 + 1; i3 < id3; i3++) {
                invalid$runtime_release2 = invalid$runtime_release2.set(i3);
            }
            setInvalid$runtime_release(invalid$runtime_release2);
        }
        return nestedMutableSnapshot;
    }

    @Override // androidx.compose.runtime.snapshots.Snapshot
    public Snapshot takeNestedSnapshot(Function1 function1) {
        NestedReadonlySnapshot nestedReadonlySnapshot;
        if (!(!this.disposed)) {
            throw new IllegalArgumentException("Cannot use a disposed snapshot".toString());
        }
        validateNotAppliedOrPinned$runtime_release();
        int id = getId();
        recordPrevious$runtime_release(getId());
        Object obj = SnapshotKt.lock;
        synchronized (obj) {
            int i = SnapshotKt.nextSnapshotId;
            SnapshotKt.nextSnapshotId = i + 1;
            SnapshotKt.openSnapshots = SnapshotKt.openSnapshots.set(i);
            SnapshotIdSet invalid$runtime_release = getInvalid$runtime_release();
            while (true) {
                id++;
                if (id >= i) {
                    break;
                }
                invalid$runtime_release = invalid$runtime_release.set(id);
            }
            nestedReadonlySnapshot = new NestedReadonlySnapshot(i, invalid$runtime_release, function1, this);
        }
        if (!this.applied && !this.disposed) {
            int id2 = getId();
            synchronized (obj) {
                int i2 = SnapshotKt.nextSnapshotId;
                SnapshotKt.nextSnapshotId = i2 + 1;
                setId$runtime_release(i2);
                SnapshotKt.openSnapshots = SnapshotKt.openSnapshots.set(getId());
            }
            SnapshotIdSet invalid$runtime_release2 = getInvalid$runtime_release();
            int id3 = getId();
            for (int i3 = id2 + 1; i3 < id3; i3++) {
                invalid$runtime_release2 = invalid$runtime_release2.set(i3);
            }
            setInvalid$runtime_release(invalid$runtime_release2);
        }
        return nestedReadonlySnapshot;
    }

    public final void validateNotAppliedOrPinned$runtime_release() {
        boolean z = true;
        if (this.applied) {
            if (!(this.pinningTrackingHandle >= 0)) {
                z = false;
            }
        }
        if (!z) {
            throw new IllegalStateException("Unsupported operation on a disposed or applied snapshot".toString());
        }
    }
}
