package com.github.kr328.clash.app.util;

import androidx.compose.runtime.snapshots.SnapshotMapKeySet;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.internal.markers.KMutableSet;
import kotlin.sequences.SequencesKt___SequencesJvmKt;
import okio.Okio;

/* JADX INFO: loaded from: classes.dex */
public final class MutableStateSet implements Set, KMutableSet {
    public final /* synthetic */ SnapshotMapKeySet $$delegate_0;
    public final SnapshotStateMap map;

    public MutableStateSet() {
        SnapshotStateMap snapshotStateMap = new SnapshotStateMap();
        this.map = snapshotStateMap;
        this.$$delegate_0 = snapshotStateMap.keys;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        SnapshotStateMap snapshotStateMap = this.map;
        if (snapshotStateMap.containsKey(obj)) {
            return false;
        }
        snapshotStateMap.put(obj, Unit.INSTANCE);
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        ArrayList arrayList = new ArrayList(SequencesKt___SequencesJvmKt.collectionSizeOrDefault(collection, 10));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(Boolean.valueOf(add(it.next())));
        }
        return !arrayList.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        this.$$delegate_0.clear();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        return this.$$delegate_0.contains(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        return this.$$delegate_0.containsAll(collection);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.$$delegate_0.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return this.$$delegate_0.iterator();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        return this.$$delegate_0.remove(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        return this.$$delegate_0.removeAll(collection);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        return this.$$delegate_0.retainAll(collection);
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.$$delegate_0.size();
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        return Okio.toArray(this);
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return Okio.toArray(this, objArr);
    }
}
