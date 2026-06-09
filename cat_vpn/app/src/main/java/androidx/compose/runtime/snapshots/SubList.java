package androidx.compose.runtime.snapshots;

import androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVectorBuilder;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.UnsignedKt;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.jvm.internal.markers.KMutableCollection;
import kotlin.ranges.IntProgressionIterator;
import okio.Okio;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public final class SubList implements List, KMutableCollection {
    public int modification;
    public final int offset;
    public final SnapshotStateList parentList;
    public int size;

    /* JADX INFO: renamed from: androidx.compose.runtime.snapshots.SubList$listIterator$1, reason: invalid class name */
    public final class AnonymousClass1 implements ListIterator, KMappedMarker {
        public final /* synthetic */ Ref$IntRef $current;
        public final /* synthetic */ SubList this$0;

        public AnonymousClass1(Ref$IntRef ref$IntRef, SubList subList) {
            this.$current = ref$IntRef;
            this.this$0 = subList;
        }

        @Override // java.util.ListIterator
        public final void add(Object obj) {
            Object obj2 = SnapshotStateListKt.sync;
            throw new IllegalStateException("Cannot modify a state list through an iterator".toString());
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final boolean hasNext() {
            return this.$current.element < this.this$0.size - 1;
        }

        @Override // java.util.ListIterator
        public final boolean hasPrevious() {
            return this.$current.element >= 0;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final Object next() {
            Ref$IntRef ref$IntRef = this.$current;
            int i = ref$IntRef.element + 1;
            SubList subList = this.this$0;
            SnapshotStateListKt.access$validateRange(i, subList.size);
            ref$IntRef.element = i;
            return subList.get(i);
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
            return this.$current.element + 1;
        }

        @Override // java.util.ListIterator
        public final Object previous() {
            Ref$IntRef ref$IntRef = this.$current;
            int i = ref$IntRef.element;
            SubList subList = this.this$0;
            SnapshotStateListKt.access$validateRange(i, subList.size);
            ref$IntRef.element = i - 1;
            return subList.get(i);
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
            return this.$current.element;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final void remove() {
            Object obj = SnapshotStateListKt.sync;
            throw new IllegalStateException("Cannot modify a state list through an iterator".toString());
        }

        @Override // java.util.ListIterator
        public final void set(Object obj) {
            Object obj2 = SnapshotStateListKt.sync;
            throw new IllegalStateException("Cannot modify a state list through an iterator".toString());
        }
    }

    public SubList(SnapshotStateList snapshotStateList, int i, int i2) {
        this.parentList = snapshotStateList;
        this.offset = i;
        this.modification = snapshotStateList.getModification$runtime_release();
        this.size = i2 - i;
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        validateModification();
        int i2 = this.offset + i;
        SnapshotStateList snapshotStateList = this.parentList;
        snapshotStateList.add(i2, obj);
        this.size++;
        this.modification = snapshotStateList.getModification$runtime_release();
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        validateModification();
        int i2 = i + this.offset;
        SnapshotStateList snapshotStateList = this.parentList;
        boolean zAddAll = snapshotStateList.addAll(i2, collection);
        if (zAddAll) {
            this.size = collection.size() + this.size;
            this.modification = snapshotStateList.getModification$runtime_release();
        }
        return zAddAll;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        int i;
        PersistentList persistentList;
        Snapshot snapshotCurrentSnapshot;
        boolean z;
        if (this.size > 0) {
            validateModification();
            SnapshotStateList snapshotStateList = this.parentList;
            int i2 = this.offset;
            int i3 = this.size + i2;
            snapshotStateList.getClass();
            do {
                Object obj = SnapshotStateListKt.sync;
                synchronized (obj) {
                    SnapshotStateList.StateListStateRecord stateListStateRecord = (SnapshotStateList.StateListStateRecord) SnapshotKt.current(snapshotStateList.firstStateRecord);
                    i = stateListStateRecord.modification;
                    persistentList = stateListStateRecord.list;
                }
                PersistentVectorBuilder persistentVectorBuilderBuilder = persistentList.builder();
                persistentVectorBuilderBuilder.subList(i2, i3).clear();
                PersistentList persistentListBuild = persistentVectorBuilderBuilder.build();
                if (UnsignedKt.areEqual(persistentListBuild, persistentList)) {
                    break;
                }
                SnapshotStateList.StateListStateRecord stateListStateRecord2 = snapshotStateList.firstStateRecord;
                synchronized (SnapshotKt.lock) {
                    snapshotCurrentSnapshot = SnapshotKt.currentSnapshot();
                    SnapshotStateList.StateListStateRecord stateListStateRecord3 = (SnapshotStateList.StateListStateRecord) SnapshotKt.writableRecord(stateListStateRecord2, snapshotStateList, snapshotCurrentSnapshot);
                    synchronized (obj) {
                        int i4 = stateListStateRecord3.modification;
                        if (i4 == i) {
                            stateListStateRecord3.list = persistentListBuild;
                            stateListStateRecord3.modification = i4 + 1;
                            z = true;
                        } else {
                            z = false;
                        }
                    }
                }
                SnapshotKt.notifyWrite(snapshotCurrentSnapshot, snapshotStateList);
            } while (!z);
            this.size = 0;
            this.modification = this.parentList.getModification$runtime_release();
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        if (collection.isEmpty()) {
            return true;
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i) {
        validateModification();
        SnapshotStateListKt.access$validateRange(i, this.size);
        return this.parentList.get(this.offset + i);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        validateModification();
        int i = this.size;
        int i2 = this.offset;
        Iterator it = Utf8.until(i2, i + i2).iterator();
        while (it.hasNext()) {
            int iNextInt = ((IntProgressionIterator) it).nextInt();
            if (UnsignedKt.areEqual(obj, this.parentList.get(iNextInt))) {
                return iNextInt - i2;
            }
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.size == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        validateModification();
        int i = this.size;
        int i2 = this.offset;
        for (int i3 = (i + i2) - 1; i3 >= i2; i3--) {
            if (UnsignedKt.areEqual(obj, this.parentList.get(i3))) {
                return i3 - i2;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        validateModification();
        int i2 = this.offset + i;
        SnapshotStateList snapshotStateList = this.parentList;
        Object objRemove = snapshotStateList.remove(i2);
        this.size--;
        this.modification = snapshotStateList.getModification$runtime_release();
        return objRemove;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        Iterator it = collection.iterator();
        while (true) {
            boolean z = false;
            while (it.hasNext()) {
                if (remove(it.next()) || z) {
                    z = true;
                }
            }
            return z;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        int i;
        PersistentList persistentList;
        Snapshot snapshotCurrentSnapshot;
        boolean z;
        validateModification();
        SnapshotStateList snapshotStateList = this.parentList;
        int i2 = this.offset;
        int i3 = this.size + i2;
        int size = snapshotStateList.size();
        do {
            Object obj = SnapshotStateListKt.sync;
            synchronized (obj) {
                SnapshotStateList.StateListStateRecord stateListStateRecord = (SnapshotStateList.StateListStateRecord) SnapshotKt.current(snapshotStateList.firstStateRecord);
                i = stateListStateRecord.modification;
                persistentList = stateListStateRecord.list;
            }
            PersistentVectorBuilder persistentVectorBuilderBuilder = persistentList.builder();
            persistentVectorBuilderBuilder.subList(i2, i3).retainAll(collection);
            PersistentList persistentListBuild = persistentVectorBuilderBuilder.build();
            if (UnsignedKt.areEqual(persistentListBuild, persistentList)) {
                break;
            }
            SnapshotStateList.StateListStateRecord stateListStateRecord2 = snapshotStateList.firstStateRecord;
            synchronized (SnapshotKt.lock) {
                snapshotCurrentSnapshot = SnapshotKt.currentSnapshot();
                SnapshotStateList.StateListStateRecord stateListStateRecord3 = (SnapshotStateList.StateListStateRecord) SnapshotKt.writableRecord(stateListStateRecord2, snapshotStateList, snapshotCurrentSnapshot);
                synchronized (obj) {
                    int i4 = stateListStateRecord3.modification;
                    if (i4 == i) {
                        stateListStateRecord3.list = persistentListBuild;
                        stateListStateRecord3.modification = i4 + 1;
                        z = true;
                    } else {
                        z = false;
                    }
                }
            }
            SnapshotKt.notifyWrite(snapshotCurrentSnapshot, snapshotStateList);
        } while (!z);
        int size2 = size - snapshotStateList.size();
        if (size2 > 0) {
            this.modification = this.parentList.getModification$runtime_release();
            this.size -= size2;
        }
        return size2 > 0;
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        SnapshotStateListKt.access$validateRange(i, this.size);
        validateModification();
        int i2 = i + this.offset;
        SnapshotStateList snapshotStateList = this.parentList;
        Object obj2 = snapshotStateList.set(i2, obj);
        this.modification = snapshotStateList.getModification$runtime_release();
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.size;
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        if (!((i >= 0 && i <= i2) && i2 <= this.size)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        validateModification();
        int i3 = this.offset;
        return new SubList(this.parentList, i + i3, i2 + i3);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return Okio.toArray(this);
    }

    public final void validateModification() {
        if (this.parentList.getModification$runtime_release() != this.modification) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        validateModification();
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        ref$IntRef.element = i - 1;
        return new AnonymousClass1(ref$IntRef, this);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return Okio.toArray(this, objArr);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        validateModification();
        int i = this.offset + this.size;
        SnapshotStateList snapshotStateList = this.parentList;
        snapshotStateList.add(i, obj);
        this.size++;
        this.modification = snapshotStateList.getModification$runtime_release();
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        return addAll(this.size, collection);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }
}
