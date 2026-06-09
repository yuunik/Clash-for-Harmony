package androidx.compose.runtime.snapshots;

import androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.AbstractPersistentList;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVectorBuilder;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.SmallPersistentVector;
import androidx.compose.ui.layout.Placeable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.collections.AbstractCollection;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.markers.KMutableCollection;
import okio.Okio;

/* JADX INFO: loaded from: classes.dex */
public final class SnapshotStateList implements List, StateObject, KMutableCollection {
    public StateListStateRecord firstStateRecord = new StateListStateRecord(SmallPersistentVector.EMPTY);

    public final class StateListStateRecord extends StateRecord {
        public PersistentList list;
        public int modification;

        public StateListStateRecord(PersistentList persistentList) {
            this.list = persistentList;
        }

        @Override // androidx.compose.runtime.snapshots.StateRecord
        public final void assign(StateRecord stateRecord) {
            synchronized (SnapshotStateListKt.sync) {
                this.list = ((StateListStateRecord) stateRecord).list;
                this.modification = ((StateListStateRecord) stateRecord).modification;
            }
        }

        @Override // androidx.compose.runtime.snapshots.StateRecord
        public final StateRecord create() {
            return new StateListStateRecord(this.list);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.runtime.snapshots.SnapshotStateList$addAll$1, reason: invalid class name */
    public final class AnonymousClass1 extends Lambda implements Function1 {
        public final /* synthetic */ Collection $elements;
        public final /* synthetic */ int $index;
        public final /* synthetic */ int $r8$classId = 1;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(int i, ArrayList arrayList) {
            super(1);
            this.$elements = arrayList;
            this.$index = i;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            int i = this.$index;
            int i2 = this.$r8$classId;
            Collection collection = this.$elements;
            switch (i2) {
                case 0:
                    return Boolean.valueOf(((List) obj).addAll(i, collection));
                default:
                    Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
                    Iterator it = ((List) collection).iterator();
                    while (it.hasNext()) {
                        Placeable.PlacementScope.place$default(placementScope, (Placeable) it.next(), 0, i);
                    }
                    return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(int i, Collection collection) {
            super(1);
            this.$index = i;
            this.$elements = collection;
        }
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        int i2;
        PersistentList persistentList;
        Snapshot snapshotCurrentSnapshot;
        boolean z;
        do {
            Object obj2 = SnapshotStateListKt.sync;
            synchronized (obj2) {
                StateListStateRecord stateListStateRecord = (StateListStateRecord) SnapshotKt.current(this.firstStateRecord);
                i2 = stateListStateRecord.modification;
                persistentList = stateListStateRecord.list;
            }
            PersistentList persistentListAdd = persistentList.add(i, obj);
            if (UnsignedKt.areEqual(persistentListAdd, persistentList)) {
                return;
            }
            StateListStateRecord stateListStateRecord2 = this.firstStateRecord;
            synchronized (SnapshotKt.lock) {
                snapshotCurrentSnapshot = SnapshotKt.currentSnapshot();
                StateListStateRecord stateListStateRecord3 = (StateListStateRecord) SnapshotKt.writableRecord(stateListStateRecord2, this, snapshotCurrentSnapshot);
                synchronized (obj2) {
                    int i3 = stateListStateRecord3.modification;
                    if (i3 == i2) {
                        stateListStateRecord3.list = persistentListAdd;
                        stateListStateRecord3.modification = i3 + 1;
                        z = true;
                    } else {
                        z = false;
                    }
                }
            }
            SnapshotKt.notifyWrite(snapshotCurrentSnapshot, this);
        } while (!z);
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        return mutateBoolean(new AnonymousClass1(i, collection));
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        Snapshot snapshotCurrentSnapshot;
        StateListStateRecord stateListStateRecord = this.firstStateRecord;
        synchronized (SnapshotKt.lock) {
            snapshotCurrentSnapshot = SnapshotKt.currentSnapshot();
            StateListStateRecord stateListStateRecord2 = (StateListStateRecord) SnapshotKt.writableRecord(stateListStateRecord, this, snapshotCurrentSnapshot);
            synchronized (SnapshotStateListKt.sync) {
                stateListStateRecord2.list = SmallPersistentVector.EMPTY;
                stateListStateRecord2.modification++;
            }
        }
        SnapshotKt.notifyWrite(snapshotCurrentSnapshot, this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return ((AbstractPersistentList) getReadable$runtime_release().list).contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        return ((AbstractPersistentList) getReadable$runtime_release().list).containsAll(collection);
    }

    @Override // java.util.List
    public final Object get(int i) {
        return getReadable$runtime_release().list.get(i);
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    public final StateRecord getFirstStateRecord() {
        return this.firstStateRecord;
    }

    public final int getModification$runtime_release() {
        return ((StateListStateRecord) SnapshotKt.current(this.firstStateRecord)).modification;
    }

    public final StateListStateRecord getReadable$runtime_release() {
        return (StateListStateRecord) SnapshotKt.readable(this.firstStateRecord, this);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return getReadable$runtime_release().list.indexOf(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return ((AbstractCollection) getReadable$runtime_release().list).isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator();
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        return getReadable$runtime_release().list.lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new ListBuilder.Itr(this, 0);
    }

    public final boolean mutateBoolean(Function1 function1) {
        int i;
        PersistentList persistentList;
        Object objInvoke;
        Snapshot snapshotCurrentSnapshot;
        boolean z;
        do {
            Object obj = SnapshotStateListKt.sync;
            synchronized (obj) {
                StateListStateRecord stateListStateRecord = (StateListStateRecord) SnapshotKt.current(this.firstStateRecord);
                i = stateListStateRecord.modification;
                persistentList = stateListStateRecord.list;
            }
            PersistentVectorBuilder persistentVectorBuilderBuilder = persistentList.builder();
            objInvoke = function1.invoke(persistentVectorBuilderBuilder);
            PersistentList persistentListBuild = persistentVectorBuilderBuilder.build();
            if (UnsignedKt.areEqual(persistentListBuild, persistentList)) {
                break;
            }
            StateListStateRecord stateListStateRecord2 = this.firstStateRecord;
            synchronized (SnapshotKt.lock) {
                snapshotCurrentSnapshot = SnapshotKt.currentSnapshot();
                StateListStateRecord stateListStateRecord3 = (StateListStateRecord) SnapshotKt.writableRecord(stateListStateRecord2, this, snapshotCurrentSnapshot);
                synchronized (obj) {
                    int i2 = stateListStateRecord3.modification;
                    if (i2 == i) {
                        stateListStateRecord3.list = persistentListBuild;
                        stateListStateRecord3.modification = i2 + 1;
                        z = true;
                    } else {
                        z = false;
                    }
                }
            }
            SnapshotKt.notifyWrite(snapshotCurrentSnapshot, this);
        } while (!z);
        return ((Boolean) objInvoke).booleanValue();
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    public final void prependStateRecord(StateRecord stateRecord) {
        stateRecord.next = this.firstStateRecord;
        this.firstStateRecord = (StateListStateRecord) stateRecord;
    }

    @Override // java.util.List
    public final Object remove(int i) {
        int i2;
        PersistentList persistentList;
        Snapshot snapshotCurrentSnapshot;
        boolean z;
        Object obj = get(i);
        do {
            Object obj2 = SnapshotStateListKt.sync;
            synchronized (obj2) {
                StateListStateRecord stateListStateRecord = (StateListStateRecord) SnapshotKt.current(this.firstStateRecord);
                i2 = stateListStateRecord.modification;
                persistentList = stateListStateRecord.list;
            }
            PersistentList persistentListRemoveAt = persistentList.removeAt(i);
            if (UnsignedKt.areEqual(persistentListRemoveAt, persistentList)) {
                break;
            }
            StateListStateRecord stateListStateRecord2 = this.firstStateRecord;
            synchronized (SnapshotKt.lock) {
                snapshotCurrentSnapshot = SnapshotKt.currentSnapshot();
                StateListStateRecord stateListStateRecord3 = (StateListStateRecord) SnapshotKt.writableRecord(stateListStateRecord2, this, snapshotCurrentSnapshot);
                synchronized (obj2) {
                    int i3 = stateListStateRecord3.modification;
                    if (i3 == i2) {
                        stateListStateRecord3.list = persistentListRemoveAt;
                        stateListStateRecord3.modification = i3 + 1;
                        z = true;
                    } else {
                        z = false;
                    }
                }
            }
            SnapshotKt.notifyWrite(snapshotCurrentSnapshot, this);
        } while (!z);
        return obj;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        int i;
        PersistentList persistentList;
        boolean z;
        Snapshot snapshotCurrentSnapshot;
        do {
            Object obj = SnapshotStateListKt.sync;
            synchronized (obj) {
                StateListStateRecord stateListStateRecord = (StateListStateRecord) SnapshotKt.current(this.firstStateRecord);
                i = stateListStateRecord.modification;
                persistentList = stateListStateRecord.list;
            }
            PersistentList persistentListRemoveAll = ((AbstractPersistentList) persistentList).removeAll(new C00351(1, collection));
            z = false;
            if (UnsignedKt.areEqual(persistentListRemoveAll, persistentList)) {
                return false;
            }
            StateListStateRecord stateListStateRecord2 = this.firstStateRecord;
            synchronized (SnapshotKt.lock) {
                snapshotCurrentSnapshot = SnapshotKt.currentSnapshot();
                StateListStateRecord stateListStateRecord3 = (StateListStateRecord) SnapshotKt.writableRecord(stateListStateRecord2, this, snapshotCurrentSnapshot);
                synchronized (obj) {
                    int i2 = stateListStateRecord3.modification;
                    if (i2 == i) {
                        stateListStateRecord3.list = persistentListRemoveAll;
                        stateListStateRecord3.modification = i2 + 1;
                        z = true;
                    }
                }
            }
            SnapshotKt.notifyWrite(snapshotCurrentSnapshot, this);
        } while (!z);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        return mutateBoolean(new C00351(0, collection));
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        int i2;
        PersistentList persistentList;
        Snapshot snapshotCurrentSnapshot;
        boolean z;
        Object obj2 = get(i);
        do {
            Object obj3 = SnapshotStateListKt.sync;
            synchronized (obj3) {
                StateListStateRecord stateListStateRecord = (StateListStateRecord) SnapshotKt.current(this.firstStateRecord);
                i2 = stateListStateRecord.modification;
                persistentList = stateListStateRecord.list;
            }
            PersistentList persistentList2 = persistentList.set(i, obj);
            if (UnsignedKt.areEqual(persistentList2, persistentList)) {
                break;
            }
            StateListStateRecord stateListStateRecord2 = this.firstStateRecord;
            synchronized (SnapshotKt.lock) {
                snapshotCurrentSnapshot = SnapshotKt.currentSnapshot();
                StateListStateRecord stateListStateRecord3 = (StateListStateRecord) SnapshotKt.writableRecord(stateListStateRecord2, this, snapshotCurrentSnapshot);
                synchronized (obj3) {
                    int i3 = stateListStateRecord3.modification;
                    if (i3 == i2) {
                        stateListStateRecord3.list = persistentList2;
                        stateListStateRecord3.modification = i3 + 1;
                        z = true;
                    } else {
                        z = false;
                    }
                }
            }
            SnapshotKt.notifyWrite(snapshotCurrentSnapshot, this);
        } while (!z);
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return ((AbstractCollection) getReadable$runtime_release().list).getSize();
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        if ((i >= 0 && i <= i2) && i2 <= size()) {
            return new SubList(this, i, i2);
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return Okio.toArray(this);
    }

    /* JADX INFO: renamed from: androidx.compose.runtime.snapshots.SnapshotStateList$retainAll$1, reason: invalid class name and case insensitive filesystem */
    public final class C00351 extends Lambda implements Function1 {
        public final /* synthetic */ Collection $elements;
        public final /* synthetic */ int $r8$classId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ C00351(int i, Collection collection) {
            super(1);
            this.$r8$classId = i;
            this.$elements = collection;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(Object obj) {
            int i = this.$r8$classId;
            Collection collection = this.$elements;
            switch (i) {
            }
            return Boolean.valueOf(collection.contains(obj));
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            switch (this.$r8$classId) {
                case 0:
                    return Boolean.valueOf(((List) obj).retainAll(this.$elements));
                case 1:
                    return invoke(obj);
                default:
                    return invoke(obj);
            }
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        int i;
        PersistentList persistentList;
        boolean z;
        Snapshot snapshotCurrentSnapshot;
        do {
            Object obj = SnapshotStateListKt.sync;
            synchronized (obj) {
                StateListStateRecord stateListStateRecord = (StateListStateRecord) SnapshotKt.current(this.firstStateRecord);
                i = stateListStateRecord.modification;
                persistentList = stateListStateRecord.list;
            }
            PersistentList persistentListAddAll = persistentList.addAll(collection);
            z = false;
            if (UnsignedKt.areEqual(persistentListAddAll, persistentList)) {
                return false;
            }
            StateListStateRecord stateListStateRecord2 = this.firstStateRecord;
            synchronized (SnapshotKt.lock) {
                snapshotCurrentSnapshot = SnapshotKt.currentSnapshot();
                StateListStateRecord stateListStateRecord3 = (StateListStateRecord) SnapshotKt.writableRecord(stateListStateRecord2, this, snapshotCurrentSnapshot);
                synchronized (obj) {
                    int i2 = stateListStateRecord3.modification;
                    if (i2 == i) {
                        stateListStateRecord3.list = persistentListAddAll;
                        stateListStateRecord3.modification = i2 + 1;
                        z = true;
                    }
                }
            }
            SnapshotKt.notifyWrite(snapshotCurrentSnapshot, this);
        } while (!z);
        return true;
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        return new ListBuilder.Itr(this, i);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return Okio.toArray(this, objArr);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        int i;
        PersistentList persistentList;
        boolean z;
        Snapshot snapshotCurrentSnapshot;
        do {
            Object obj2 = SnapshotStateListKt.sync;
            synchronized (obj2) {
                StateListStateRecord stateListStateRecord = (StateListStateRecord) SnapshotKt.current(this.firstStateRecord);
                i = stateListStateRecord.modification;
                persistentList = stateListStateRecord.list;
            }
            PersistentList persistentListAdd = persistentList.add(obj);
            z = false;
            if (UnsignedKt.areEqual(persistentListAdd, persistentList)) {
                return false;
            }
            StateListStateRecord stateListStateRecord2 = this.firstStateRecord;
            synchronized (SnapshotKt.lock) {
                snapshotCurrentSnapshot = SnapshotKt.currentSnapshot();
                StateListStateRecord stateListStateRecord3 = (StateListStateRecord) SnapshotKt.writableRecord(stateListStateRecord2, this, snapshotCurrentSnapshot);
                synchronized (obj2) {
                    int i2 = stateListStateRecord3.modification;
                    if (i2 == i) {
                        stateListStateRecord3.list = persistentListAdd;
                        stateListStateRecord3.modification = i2 + 1;
                        z = true;
                    }
                }
            }
            SnapshotKt.notifyWrite(snapshotCurrentSnapshot, this);
        } while (!z);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int i;
        PersistentList persistentList;
        boolean z;
        Snapshot snapshotCurrentSnapshot;
        do {
            Object obj2 = SnapshotStateListKt.sync;
            synchronized (obj2) {
                StateListStateRecord stateListStateRecord = (StateListStateRecord) SnapshotKt.current(this.firstStateRecord);
                i = stateListStateRecord.modification;
                persistentList = stateListStateRecord.list;
            }
            AbstractPersistentList abstractPersistentList = (AbstractPersistentList) persistentList;
            int iIndexOf = abstractPersistentList.indexOf(obj);
            AbstractPersistentList abstractPersistentListRemoveAt = abstractPersistentList;
            if (iIndexOf != -1) {
                abstractPersistentListRemoveAt = abstractPersistentList.removeAt(iIndexOf);
            }
            z = false;
            if (UnsignedKt.areEqual(abstractPersistentListRemoveAt, persistentList)) {
                return false;
            }
            StateListStateRecord stateListStateRecord2 = this.firstStateRecord;
            synchronized (SnapshotKt.lock) {
                snapshotCurrentSnapshot = SnapshotKt.currentSnapshot();
                StateListStateRecord stateListStateRecord3 = (StateListStateRecord) SnapshotKt.writableRecord(stateListStateRecord2, this, snapshotCurrentSnapshot);
                synchronized (obj2) {
                    int i2 = stateListStateRecord3.modification;
                    if (i2 == i) {
                        stateListStateRecord3.list = abstractPersistentListRemoveAt;
                        stateListStateRecord3.modification = i2 + 1;
                        z = true;
                    }
                }
            }
            SnapshotKt.notifyWrite(snapshotCurrentSnapshot, this);
        } while (!z);
        return true;
    }
}
