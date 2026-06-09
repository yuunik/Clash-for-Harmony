package androidx.compose.runtime.snapshots;

import androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableSet;
import androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.UnsignedKt;
import kotlin.collections.AbstractMap;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.jvm.internal.markers.KMutableMap;
import kotlin.sequences.SequencesKt___SequencesJvmKt;

/* JADX INFO: loaded from: classes.dex */
public final class SnapshotMapKeySet extends SnapshotMapSet {
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnapshotMapKeySet(SnapshotStateMap snapshotStateMap, int i) {
        super(snapshotStateMap);
        this.$r8$classId = i;
        if (i == 1) {
            super(snapshotStateMap);
        } else if (i != 2) {
        } else {
            super(snapshotStateMap);
        }
    }

    private boolean retainAll$androidx$compose$runtime$snapshots$SnapshotMapEntrySet(Collection collection) {
        PersistentMap persistentMap;
        int i;
        boolean z;
        Snapshot snapshotCurrentSnapshot;
        int iMapCapacity = UnsignedKt.mapCapacity(SequencesKt___SequencesJvmKt.collectionSizeOrDefault(collection, 10));
        if (iMapCapacity < 16) {
            iMapCapacity = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), entry.getValue());
        }
        SnapshotStateMap snapshotStateMap = this.map;
        boolean z2 = false;
        do {
            synchronized (SnapshotStateMapKt.sync) {
                SnapshotStateMap.StateMapStateRecord stateMapStateRecord = (SnapshotStateMap.StateMapStateRecord) SnapshotKt.current(snapshotStateMap.firstStateRecord);
                persistentMap = stateMapStateRecord.map;
                i = stateMapStateRecord.modification;
            }
            PersistentHashMapBuilder persistentHashMapBuilder = new PersistentHashMapBuilder((PersistentHashMap) persistentMap);
            Object it2 = snapshotStateMap.entries.iterator();
            while (true) {
                z = true;
                if (!((StateMapMutableIterator) it2).hasNext()) {
                    break;
                }
                Map.Entry entry2 = (Map.Entry) ((StateMapMutableKeysIterator) it2).next();
                if ((linkedHashMap.containsKey(entry2.getKey()) && UnsignedKt.areEqual(linkedHashMap.get(entry2.getKey()), entry2.getValue())) ? false : true) {
                    persistentHashMapBuilder.remove(entry2.getKey());
                    z2 = true;
                }
            }
            PersistentHashMap persistentHashMapBuild = persistentHashMapBuilder.build();
            if (UnsignedKt.areEqual(persistentHashMapBuild, persistentMap)) {
                break;
            }
            SnapshotStateMap.StateMapStateRecord stateMapStateRecord2 = snapshotStateMap.firstStateRecord;
            synchronized (SnapshotKt.lock) {
                snapshotCurrentSnapshot = SnapshotKt.currentSnapshot();
                SnapshotStateMap.StateMapStateRecord stateMapStateRecord3 = (SnapshotStateMap.StateMapStateRecord) SnapshotKt.writableRecord(stateMapStateRecord2, snapshotStateMap, snapshotCurrentSnapshot);
                synchronized (SnapshotStateMapKt.sync) {
                    int i2 = stateMapStateRecord3.modification;
                    if (i2 == i) {
                        stateMapStateRecord3.map = persistentHashMapBuild;
                        stateMapStateRecord3.modification = i2 + 1;
                    } else {
                        z = false;
                    }
                }
            }
            SnapshotKt.notifyWrite(snapshotCurrentSnapshot, snapshotStateMap);
        } while (!z);
        return z2;
    }

    private boolean retainAll$androidx$compose$runtime$snapshots$SnapshotMapValueSet(Collection collection) {
        PersistentMap persistentMap;
        int i;
        boolean z;
        Snapshot snapshotCurrentSnapshot;
        Set set = CollectionsKt___CollectionsKt.toSet(collection);
        SnapshotStateMap snapshotStateMap = this.map;
        boolean z2 = false;
        do {
            synchronized (SnapshotStateMapKt.sync) {
                SnapshotStateMap.StateMapStateRecord stateMapStateRecord = (SnapshotStateMap.StateMapStateRecord) SnapshotKt.current(snapshotStateMap.firstStateRecord);
                persistentMap = stateMapStateRecord.map;
                i = stateMapStateRecord.modification;
            }
            PersistentHashMapBuilder persistentHashMapBuilder = new PersistentHashMapBuilder((PersistentHashMap) persistentMap);
            Object it = snapshotStateMap.entries.iterator();
            while (true) {
                z = true;
                if (!((StateMapMutableIterator) it).hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) ((StateMapMutableKeysIterator) it).next();
                if (!set.contains(entry.getValue())) {
                    persistentHashMapBuilder.remove(entry.getKey());
                    z2 = true;
                }
            }
            PersistentHashMap persistentHashMapBuild = persistentHashMapBuilder.build();
            if (UnsignedKt.areEqual(persistentHashMapBuild, persistentMap)) {
                break;
            }
            SnapshotStateMap.StateMapStateRecord stateMapStateRecord2 = snapshotStateMap.firstStateRecord;
            synchronized (SnapshotKt.lock) {
                snapshotCurrentSnapshot = SnapshotKt.currentSnapshot();
                SnapshotStateMap.StateMapStateRecord stateMapStateRecord3 = (SnapshotStateMap.StateMapStateRecord) SnapshotKt.writableRecord(stateMapStateRecord2, snapshotStateMap, snapshotCurrentSnapshot);
                synchronized (SnapshotStateMapKt.sync) {
                    int i2 = stateMapStateRecord3.modification;
                    if (i2 == i) {
                        stateMapStateRecord3.map = persistentHashMapBuild;
                        stateMapStateRecord3.modification = i2 + 1;
                    } else {
                        z = false;
                    }
                }
            }
            SnapshotKt.notifyWrite(snapshotCurrentSnapshot, snapshotStateMap);
        } while (!z);
        return z2;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        int i = this.$r8$classId;
        switch (i) {
            case 0:
                switch (i) {
                    case 0:
                        SnapshotStateMapKt.unsupported();
                        throw null;
                    default:
                        SnapshotStateMapKt.unsupported();
                        throw null;
                }
            case 1:
                SnapshotStateMapKt.unsupported();
                throw null;
            default:
                switch (i) {
                    case 0:
                        SnapshotStateMapKt.unsupported();
                        throw null;
                    default:
                        SnapshotStateMapKt.unsupported();
                        throw null;
                }
        }
    }

    public final void addAll() {
        switch (this.$r8$classId) {
            case 0:
                SnapshotStateMapKt.unsupported();
                throw null;
            case 1:
                SnapshotStateMapKt.unsupported();
                throw null;
            default:
                SnapshotStateMapKt.unsupported();
                throw null;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        int i = this.$r8$classId;
        SnapshotStateMap snapshotStateMap = this.map;
        switch (i) {
            case 0:
                return snapshotStateMap.containsKey(obj);
            case 1:
                if (!((obj instanceof Map.Entry) && (!(obj instanceof KMappedMarker) || (obj instanceof KMutableMap.Entry)))) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return UnsignedKt.areEqual(snapshotStateMap.get(entry.getKey()), entry.getValue());
            default:
                return snapshotStateMap.containsValue(obj);
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        int i = this.$r8$classId;
        SnapshotStateMap snapshotStateMap = this.map;
        switch (i) {
            case 0:
                if (!collection.isEmpty()) {
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        if (!snapshotStateMap.containsKey(it.next())) {
                            break;
                        }
                    }
                }
                break;
            case 1:
                if (!collection.isEmpty()) {
                    Iterator it2 = collection.iterator();
                    while (it2.hasNext()) {
                        if (!contains((Map.Entry) it2.next())) {
                            break;
                        }
                    }
                }
                break;
            default:
                if (!collection.isEmpty()) {
                    Iterator it3 = collection.iterator();
                    while (it3.hasNext()) {
                        if (!snapshotStateMap.containsValue(it3.next())) {
                            break;
                        }
                    }
                }
                break;
        }
        return true;
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        int i = this.$r8$classId;
        SnapshotStateMap snapshotStateMap = this.map;
        switch (i) {
            case 0:
                return new StateMapMutableKeysIterator(snapshotStateMap, ((ImmutableSet) ((AbstractMap) snapshotStateMap.getReadable$runtime_release().map).entrySet()).iterator(), 0);
            case 1:
                return new StateMapMutableKeysIterator(snapshotStateMap, ((ImmutableSet) ((AbstractMap) snapshotStateMap.getReadable$runtime_release().map).entrySet()).iterator(), 1);
            default:
                return new StateMapMutableKeysIterator(snapshotStateMap, ((ImmutableSet) ((AbstractMap) snapshotStateMap.getReadable$runtime_release().map).entrySet()).iterator(), 2);
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        Object next;
        int i = this.$r8$classId;
        SnapshotStateMap snapshotStateMap = this.map;
        switch (i) {
            case 0:
                return snapshotStateMap.remove(obj) != null;
            case 1:
                if ((obj instanceof Map.Entry) && (!(obj instanceof KMappedMarker) || (obj instanceof KMutableMap.Entry))) {
                    return snapshotStateMap.remove(((Map.Entry) obj).getKey()) != null;
                }
                return false;
            default:
                Object it = snapshotStateMap.entries.iterator();
                while (true) {
                    if (((StateMapMutableIterator) it).hasNext()) {
                        next = ((StateMapMutableKeysIterator) it).next();
                        if (UnsignedKt.areEqual(((Map.Entry) next).getValue(), obj)) {
                        }
                    } else {
                        next = null;
                    }
                }
                Map.Entry entry = (Map.Entry) next;
                if (entry == null) {
                    return false;
                }
                snapshotStateMap.remove(entry.getKey());
                return true;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        PersistentMap persistentMap;
        int i;
        Snapshot snapshotCurrentSnapshot;
        boolean z;
        switch (this.$r8$classId) {
            case 0:
                Iterator it = collection.iterator();
                while (true) {
                    boolean z2 = false;
                    while (it.hasNext()) {
                        if (this.map.remove(it.next()) != null || z2) {
                            z2 = true;
                        }
                    }
                    return z2;
                }
                break;
            case 1:
                Iterator it2 = collection.iterator();
                while (true) {
                    boolean z3 = false;
                    while (it2.hasNext()) {
                        if (this.map.remove(((Map.Entry) it2.next()).getKey()) != null || z3) {
                            z3 = true;
                        }
                    }
                    return z3;
                }
                break;
            default:
                Set set = CollectionsKt___CollectionsKt.toSet(collection);
                SnapshotStateMap snapshotStateMap = this.map;
                boolean z4 = false;
                do {
                    synchronized (SnapshotStateMapKt.sync) {
                        SnapshotStateMap.StateMapStateRecord stateMapStateRecord = (SnapshotStateMap.StateMapStateRecord) SnapshotKt.current(snapshotStateMap.firstStateRecord);
                        persistentMap = stateMapStateRecord.map;
                        i = stateMapStateRecord.modification;
                    }
                    PersistentHashMapBuilder persistentHashMapBuilder = new PersistentHashMapBuilder((PersistentHashMap) persistentMap);
                    Object it3 = snapshotStateMap.entries.iterator();
                    while (((StateMapMutableIterator) it3).hasNext()) {
                        Map.Entry entry = (Map.Entry) ((StateMapMutableKeysIterator) it3).next();
                        if (set.contains(entry.getValue())) {
                            persistentHashMapBuilder.remove(entry.getKey());
                            z4 = true;
                        }
                    }
                    PersistentHashMap persistentHashMapBuild = persistentHashMapBuilder.build();
                    if (!UnsignedKt.areEqual(persistentHashMapBuild, persistentMap)) {
                        SnapshotStateMap.StateMapStateRecord stateMapStateRecord2 = snapshotStateMap.firstStateRecord;
                        synchronized (SnapshotKt.lock) {
                            snapshotCurrentSnapshot = SnapshotKt.currentSnapshot();
                            SnapshotStateMap.StateMapStateRecord stateMapStateRecord3 = (SnapshotStateMap.StateMapStateRecord) SnapshotKt.writableRecord(stateMapStateRecord2, snapshotStateMap, snapshotCurrentSnapshot);
                            synchronized (SnapshotStateMapKt.sync) {
                                int i2 = stateMapStateRecord3.modification;
                                if (i2 == i) {
                                    stateMapStateRecord3.map = persistentHashMapBuild;
                                    stateMapStateRecord3.modification = i2 + 1;
                                    z = true;
                                } else {
                                    z = false;
                                }
                            }
                        }
                        SnapshotKt.notifyWrite(snapshotCurrentSnapshot, snapshotStateMap);
                    }
                    return z4;
                } while (!z);
                return z4;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        PersistentMap persistentMap;
        int i;
        boolean z;
        Snapshot snapshotCurrentSnapshot;
        switch (this.$r8$classId) {
            case 0:
                Set set = CollectionsKt___CollectionsKt.toSet(collection);
                SnapshotStateMap snapshotStateMap = this.map;
                boolean z2 = false;
                do {
                    synchronized (SnapshotStateMapKt.sync) {
                        SnapshotStateMap.StateMapStateRecord stateMapStateRecord = (SnapshotStateMap.StateMapStateRecord) SnapshotKt.current(snapshotStateMap.firstStateRecord);
                        persistentMap = stateMapStateRecord.map;
                        i = stateMapStateRecord.modification;
                    }
                    PersistentHashMapBuilder persistentHashMapBuilder = new PersistentHashMapBuilder((PersistentHashMap) persistentMap);
                    Object it = snapshotStateMap.entries.iterator();
                    while (true) {
                        z = true;
                        if (!((StateMapMutableIterator) it).hasNext()) {
                            PersistentHashMap persistentHashMapBuild = persistentHashMapBuilder.build();
                            if (!UnsignedKt.areEqual(persistentHashMapBuild, persistentMap)) {
                                SnapshotStateMap.StateMapStateRecord stateMapStateRecord2 = snapshotStateMap.firstStateRecord;
                                synchronized (SnapshotKt.lock) {
                                    snapshotCurrentSnapshot = SnapshotKt.currentSnapshot();
                                    SnapshotStateMap.StateMapStateRecord stateMapStateRecord3 = (SnapshotStateMap.StateMapStateRecord) SnapshotKt.writableRecord(stateMapStateRecord2, snapshotStateMap, snapshotCurrentSnapshot);
                                    synchronized (SnapshotStateMapKt.sync) {
                                        int i2 = stateMapStateRecord3.modification;
                                        if (i2 == i) {
                                            stateMapStateRecord3.map = persistentHashMapBuild;
                                            stateMapStateRecord3.modification = i2 + 1;
                                        } else {
                                            z = false;
                                        }
                                    }
                                }
                                SnapshotKt.notifyWrite(snapshotCurrentSnapshot, snapshotStateMap);
                            }
                            return z2;
                        }
                        Map.Entry entry = (Map.Entry) ((StateMapMutableKeysIterator) it).next();
                        if (!set.contains(entry.getKey())) {
                            persistentHashMapBuilder.remove(entry.getKey());
                            z2 = true;
                        }
                    }
                } while (!z);
                return z2;
            case 1:
                return retainAll$androidx$compose$runtime$snapshots$SnapshotMapEntrySet(collection);
            default:
                return retainAll$androidx$compose$runtime$snapshots$SnapshotMapValueSet(collection);
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final /* bridge */ /* synthetic */ boolean addAll(Collection collection) {
        switch (this.$r8$classId) {
            case 0:
                addAll();
                throw null;
            case 1:
                addAll();
                throw null;
            default:
                addAll();
                throw null;
        }
    }
}
