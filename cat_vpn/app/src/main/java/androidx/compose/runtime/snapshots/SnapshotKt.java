package androidx.compose.runtime.snapshots;

import androidx.compose.ui.platform.WeakCache;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public abstract class SnapshotKt {
    public static final ArrayList applyObservers;
    public static final AtomicReference currentGlobalSnapshot;
    public static final ArrayList globalWriteObservers;
    public static int nextSnapshotId;
    public static SnapshotIdSet openSnapshots;
    public static final SnapshotDoubleIndexHeap pinningTable;
    public static final Snapshot snapshotInitializer;
    public static final WeakCache threadSnapshot = new WeakCache(3);
    public static final Object lock = new Object();

    static {
        SnapshotIdSet snapshotIdSet = SnapshotIdSet.EMPTY;
        openSnapshots = snapshotIdSet;
        nextSnapshotId = 1;
        pinningTable = new SnapshotDoubleIndexHeap();
        applyObservers = new ArrayList();
        globalWriteObservers = new ArrayList();
        int i = nextSnapshotId;
        nextSnapshotId = i + 1;
        GlobalSnapshot globalSnapshot = new GlobalSnapshot(i, snapshotIdSet);
        openSnapshots = openSnapshots.set(globalSnapshot.id);
        AtomicReference atomicReference = new AtomicReference(globalSnapshot);
        currentGlobalSnapshot = atomicReference;
        snapshotInitializer = (Snapshot) atomicReference.get();
    }

    public static final Function1 access$mergedWriteObserver(Function1 function1, Function1 function12) {
        return (function1 == null || function12 == null || UnsignedKt.areEqual(function1, function12)) ? function1 == null ? function12 : function1 : new AnonymousClass1(function1, function12, 3);
    }

    public static final HashMap access$optimisticMerges(MutableSnapshot mutableSnapshot, MutableSnapshot mutableSnapshot2, SnapshotIdSet snapshotIdSet) {
        StateRecord stateRecord;
        Set<StateObject> modified$runtime_release = mutableSnapshot2.getModified$runtime_release();
        int id = mutableSnapshot.getId();
        if (modified$runtime_release == null) {
            return null;
        }
        SnapshotIdSet snapshotIdSetOr = mutableSnapshot2.getInvalid$runtime_release().set(mutableSnapshot2.getId()).or(mutableSnapshot2.previousIds);
        HashMap map = null;
        for (StateObject stateObject : modified$runtime_release) {
            StateRecord firstStateRecord = stateObject.getFirstStateRecord();
            StateRecord stateRecord2 = readable(firstStateRecord, id, snapshotIdSet);
            if (stateRecord2 != null && (stateRecord = readable(firstStateRecord, id, snapshotIdSetOr)) != null && !UnsignedKt.areEqual(stateRecord2, stateRecord)) {
                StateRecord stateRecord3 = readable(firstStateRecord, mutableSnapshot2.getId(), mutableSnapshot2.getInvalid$runtime_release());
                if (stateRecord3 == null) {
                    readError();
                    throw null;
                }
                StateRecord stateRecordMergeRecords = stateObject.mergeRecords(stateRecord, stateRecord2, stateRecord3);
                if (stateRecordMergeRecords == null) {
                    return null;
                }
                if (map == null) {
                    map = new HashMap();
                }
                map.put(stateRecord2, stateRecordMergeRecords);
            }
        }
        return map;
    }

    public static final void access$validateOpen(Snapshot snapshot) {
        if (!openSnapshots.get(snapshot.getId())) {
            throw new IllegalStateException("Snapshot is not open".toString());
        }
    }

    public static final Object advanceGlobalSnapshot(Function1 function1) {
        Object obj;
        Object objTakeNewGlobalSnapshot;
        ArrayList arrayList;
        Object obj2 = lock;
        synchronized (obj2) {
            obj = currentGlobalSnapshot.get();
            objTakeNewGlobalSnapshot = takeNewGlobalSnapshot((Snapshot) obj, function1);
        }
        Set set = ((GlobalSnapshot) obj).modified;
        if (set != null) {
            synchronized (obj2) {
                arrayList = new ArrayList(applyObservers);
            }
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((Function2) arrayList.get(i)).invoke(set, obj);
            }
        }
        synchronized (lock) {
            if (set != null) {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    overwriteUnusedRecordsLocked((StateObject) it.next());
                }
            }
        }
        return objTakeNewGlobalSnapshot;
    }

    public static final Snapshot createTransparentSnapshotWithNoParentReadObserver(Snapshot snapshot, Function1 function1, boolean z) {
        boolean z2 = snapshot instanceof MutableSnapshot;
        if (z2 || snapshot == null) {
            return new TransparentObserverMutableSnapshot(z2 ? (MutableSnapshot) snapshot : null, function1, null, false, z);
        }
        return new TransparentObserverSnapshot(snapshot, function1, z);
    }

    public static final StateRecord current(StateRecord stateRecord) {
        StateRecord stateRecord2;
        Snapshot snapshotCurrentSnapshot = currentSnapshot();
        StateRecord stateRecord3 = readable(stateRecord, snapshotCurrentSnapshot.getId(), snapshotCurrentSnapshot.getInvalid$runtime_release());
        if (stateRecord3 != null) {
            return stateRecord3;
        }
        synchronized (lock) {
            Snapshot snapshotCurrentSnapshot2 = currentSnapshot();
            stateRecord2 = readable(stateRecord, snapshotCurrentSnapshot2.getId(), snapshotCurrentSnapshot2.getInvalid$runtime_release());
        }
        if (stateRecord2 != null) {
            return stateRecord2;
        }
        readError();
        throw null;
    }

    public static final Snapshot currentSnapshot() {
        Snapshot snapshot = (Snapshot) threadSnapshot.get();
        return snapshot == null ? (Snapshot) currentGlobalSnapshot.get() : snapshot;
    }

    public static final Function1 mergedReadObserver(Function1 function1, Function1 function12, boolean z) {
        if (!z) {
            function12 = null;
        }
        return (function1 == null || function12 == null || UnsignedKt.areEqual(function1, function12)) ? function1 == null ? function12 : function1 : new AnonymousClass1(function1, function12, 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0056, code lost:
    
        r2 = r0;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x005a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final androidx.compose.runtime.snapshots.StateRecord newOverwritableRecordLocked(androidx.compose.runtime.snapshots.StateRecord r12, androidx.compose.runtime.snapshots.StateObject r13) {
        /*
            androidx.compose.runtime.snapshots.StateRecord r0 = r13.getFirstStateRecord()
            int r1 = androidx.compose.runtime.snapshots.SnapshotKt.nextSnapshotId
            androidx.compose.runtime.snapshots.SnapshotDoubleIndexHeap r2 = androidx.compose.runtime.snapshots.SnapshotKt.pinningTable
            int r3 = r2.size
            r4 = 0
            if (r3 <= 0) goto L11
            int[] r1 = r2.values
            r1 = r1[r4]
        L11:
            int r1 = r1 + (-1)
            r2 = 0
            r3 = r2
        L15:
            if (r0 == 0) goto L5d
            int r5 = r0.snapshotId
            if (r5 != 0) goto L1c
            goto L56
        L1c:
            if (r5 == 0) goto L49
            if (r5 > r1) goto L49
            int r5 = r5 + 0
            r6 = 1
            r7 = 0
            r9 = 1
            r11 = 64
            if (r5 < 0) goto L37
            if (r5 >= r11) goto L37
            long r9 = r9 << r5
            long r9 = r9 & r7
            int r5 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r5 == 0) goto L35
        L33:
            r5 = r6
            goto L46
        L35:
            r5 = r4
            goto L46
        L37:
            if (r5 < r11) goto L35
            r11 = 128(0x80, float:1.8E-43)
            if (r5 >= r11) goto L35
            int r5 = r5 + (-64)
            long r9 = r9 << r5
            long r9 = r9 & r7
            int r5 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r5 == 0) goto L35
            goto L33
        L46:
            if (r5 != 0) goto L49
            goto L4a
        L49:
            r6 = r4
        L4a:
            if (r6 == 0) goto L5a
            if (r3 != 0) goto L50
            r3 = r0
            goto L5a
        L50:
            int r1 = r0.snapshotId
            int r2 = r3.snapshotId
            if (r1 >= r2) goto L58
        L56:
            r2 = r0
            goto L5d
        L58:
            r2 = r3
            goto L5d
        L5a:
            androidx.compose.runtime.snapshots.StateRecord r0 = r0.next
            goto L15
        L5d:
            r0 = 2147483647(0x7fffffff, float:NaN)
            if (r2 == 0) goto L65
            r2.snapshotId = r0
            goto L74
        L65:
            androidx.compose.runtime.snapshots.StateRecord r2 = r12.create()
            r2.snapshotId = r0
            androidx.compose.runtime.snapshots.StateRecord r12 = r13.getFirstStateRecord()
            r2.next = r12
            r13.prependStateRecord(r2)
        L74:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.snapshots.SnapshotKt.newOverwritableRecordLocked(androidx.compose.runtime.snapshots.StateRecord, androidx.compose.runtime.snapshots.StateObject):androidx.compose.runtime.snapshots.StateRecord");
    }

    public static final void notifyWrite(Snapshot snapshot, StateObject stateObject) {
        Function1 writeObserver$runtime_release = snapshot.getWriteObserver$runtime_release();
        if (writeObserver$runtime_release != null) {
            writeObserver$runtime_release.invoke(stateObject);
        }
    }

    public static final boolean overwriteUnusedRecordsLocked(StateObject stateObject) {
        StateRecord stateRecord;
        int i = nextSnapshotId;
        SnapshotDoubleIndexHeap snapshotDoubleIndexHeap = pinningTable;
        if (snapshotDoubleIndexHeap.size > 0) {
            i = snapshotDoubleIndexHeap.values[0];
        }
        int i2 = i - 1;
        StateRecord stateRecord2 = null;
        int i3 = 0;
        for (StateRecord firstStateRecord = stateObject.getFirstStateRecord(); firstStateRecord != null; firstStateRecord = firstStateRecord.next) {
            int i4 = firstStateRecord.snapshotId;
            if (i4 != 0) {
                if (i4 > i2) {
                    i3++;
                } else if (stateRecord2 == null) {
                    stateRecord2 = firstStateRecord;
                } else {
                    if (i4 < stateRecord2.snapshotId) {
                        stateRecord = stateRecord2;
                        stateRecord2 = firstStateRecord;
                    } else {
                        stateRecord = firstStateRecord;
                    }
                    stateRecord2.snapshotId = 0;
                    stateRecord2.assign(stateRecord);
                    stateRecord2 = stateRecord;
                }
            }
        }
        return i3 < 1;
    }

    public static final void readError() {
        throw new IllegalStateException("Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied".toString());
    }

    public static final StateRecord readable(StateRecord stateRecord, int i, SnapshotIdSet snapshotIdSet) {
        StateRecord stateRecord2 = null;
        while (stateRecord != null) {
            int i2 = stateRecord.snapshotId;
            if (((i2 == 0 || i2 > i || snapshotIdSet.get(i2)) ? false : true) && (stateRecord2 == null || stateRecord2.snapshotId < stateRecord.snapshotId)) {
                stateRecord2 = stateRecord;
            }
            stateRecord = stateRecord.next;
        }
        if (stateRecord2 != null) {
            return stateRecord2;
        }
        return null;
    }

    public static final void releasePinningLocked(int i) {
        int i2;
        SnapshotDoubleIndexHeap snapshotDoubleIndexHeap = pinningTable;
        int i3 = snapshotDoubleIndexHeap.handles[i];
        snapshotDoubleIndexHeap.swap(i3, snapshotDoubleIndexHeap.size - 1);
        snapshotDoubleIndexHeap.size--;
        int[] iArr = snapshotDoubleIndexHeap.values;
        int i4 = iArr[i3];
        int i5 = i3;
        while (i5 > 0) {
            int i6 = ((i5 + 1) >> 1) - 1;
            if (iArr[i6] <= i4) {
                break;
            }
            snapshotDoubleIndexHeap.swap(i6, i5);
            i5 = i6;
        }
        int[] iArr2 = snapshotDoubleIndexHeap.values;
        int i7 = snapshotDoubleIndexHeap.size >> 1;
        while (i3 < i7) {
            int i8 = (i3 + 1) << 1;
            int i9 = i8 - 1;
            if (i8 < snapshotDoubleIndexHeap.size && (i2 = iArr2[i8]) < iArr2[i9]) {
                if (i2 >= iArr2[i3]) {
                    break;
                }
                snapshotDoubleIndexHeap.swap(i8, i3);
                i3 = i8;
            } else {
                if (iArr2[i9] >= iArr2[i3]) {
                    break;
                }
                snapshotDoubleIndexHeap.swap(i9, i3);
                i3 = i9;
            }
        }
        snapshotDoubleIndexHeap.handles[i] = snapshotDoubleIndexHeap.firstFreeHandle;
        snapshotDoubleIndexHeap.firstFreeHandle = i;
    }

    public static final Object takeNewGlobalSnapshot(Snapshot snapshot, Function1 function1) {
        Object objInvoke = function1.invoke(openSnapshots.clear(snapshot.getId()));
        synchronized (lock) {
            int i = nextSnapshotId;
            nextSnapshotId = i + 1;
            SnapshotIdSet snapshotIdSetClear = openSnapshots.clear(snapshot.getId());
            openSnapshots = snapshotIdSetClear;
            currentGlobalSnapshot.set(new GlobalSnapshot(i, snapshotIdSetClear));
            snapshot.dispose();
            openSnapshots = openSnapshots.set(i);
        }
        return objInvoke;
    }

    public static final StateRecord writableRecord(StateRecord stateRecord, StateObject stateObject, Snapshot snapshot) {
        StateRecord stateRecordNewOverwritableRecordLocked;
        if (snapshot.getReadOnly()) {
            snapshot.recordModified$runtime_release(stateObject);
        }
        StateRecord stateRecord2 = readable(stateRecord, snapshot.getId(), snapshot.getInvalid$runtime_release());
        if (stateRecord2 == null) {
            readError();
            throw null;
        }
        if (stateRecord2.snapshotId == snapshot.getId()) {
            return stateRecord2;
        }
        synchronized (lock) {
            stateRecordNewOverwritableRecordLocked = newOverwritableRecordLocked(stateRecord2, stateObject);
            stateRecordNewOverwritableRecordLocked.assign(stateRecord2);
            stateRecordNewOverwritableRecordLocked.snapshotId = snapshot.getId();
        }
        snapshot.recordModified$runtime_release(stateObject);
        return stateRecordNewOverwritableRecordLocked;
    }

    public static final StateRecord readable(StateRecord stateRecord, StateObject stateObject) {
        StateRecord stateRecord2;
        Snapshot snapshotCurrentSnapshot = currentSnapshot();
        Function1 readObserver$runtime_release = snapshotCurrentSnapshot.getReadObserver$runtime_release();
        if (readObserver$runtime_release != null) {
            readObserver$runtime_release.invoke(stateObject);
        }
        StateRecord stateRecord3 = readable(stateRecord, snapshotCurrentSnapshot.getId(), snapshotCurrentSnapshot.getInvalid$runtime_release());
        if (stateRecord3 != null) {
            return stateRecord3;
        }
        synchronized (lock) {
            Snapshot snapshotCurrentSnapshot2 = currentSnapshot();
            stateRecord2 = readable(stateObject.getFirstStateRecord(), snapshotCurrentSnapshot2.getId(), snapshotCurrentSnapshot2.getInvalid$runtime_release());
            if (stateRecord2 == null) {
                readError();
                throw null;
            }
        }
        return stateRecord2;
    }

    /* JADX INFO: renamed from: androidx.compose.runtime.snapshots.SnapshotKt$mergedReadObserver$1, reason: invalid class name */
    public final class AnonymousClass1 extends Lambda implements Function1 {
        public final /* synthetic */ Function1 $parentObserver;
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ Function1 $readObserver;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass1(Function1 function1, Function1 function12, int i) {
            super(1);
            this.$r8$classId = i;
            this.$readObserver = function1;
            this.$parentObserver = function12;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            int i;
            switch (this.$r8$classId) {
                case 0:
                    m165invoke(obj);
                    break;
                case 1:
                    SnapshotIdSet snapshotIdSet = (SnapshotIdSet) obj;
                    synchronized (SnapshotKt.lock) {
                        i = SnapshotKt.nextSnapshotId;
                        SnapshotKt.nextSnapshotId = i + 1;
                    }
                    return new MutableSnapshot(i, snapshotIdSet, this.$readObserver, this.$parentObserver);
                case 2:
                    m165invoke(obj);
                    break;
                default:
                    m165invoke(obj);
                    break;
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m165invoke(Object obj) {
            int i = this.$r8$classId;
            Function1 function1 = this.$parentObserver;
            Function1 function12 = this.$readObserver;
            switch (i) {
                case 0:
                    function12.invoke(obj);
                    function1.invoke(obj);
                    break;
                case 1:
                default:
                    function12.invoke(obj);
                    function1.invoke(obj);
                    break;
                case 2:
                    function12.invoke(obj);
                    function1.invoke(obj);
                    break;
            }
        }
    }
}
