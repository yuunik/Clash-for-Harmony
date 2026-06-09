package androidx.collection;

import androidx.collection.ArrayMap;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class MapCollections {
    public KeySet mEntrySet;
    public KeySet mKeySet;
    public ValuesCollection mValues;

    public final class ArrayIterator implements Iterator {
        public boolean mCanRemove = false;
        public int mIndex;
        public final int mOffset;
        public int mSize;

        public ArrayIterator(int i) {
            this.mOffset = i;
            this.mSize = MapCollections.this.colGetSize();
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.mIndex < this.mSize;
        }

        @Override // java.util.Iterator
        public final Object next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            Object objColGetEntry = MapCollections.this.colGetEntry(this.mIndex, this.mOffset);
            this.mIndex++;
            this.mCanRemove = true;
            return objColGetEntry;
        }

        @Override // java.util.Iterator
        public final void remove() {
            if (!this.mCanRemove) {
                throw new IllegalStateException();
            }
            int i = this.mIndex - 1;
            this.mIndex = i;
            this.mSize--;
            this.mCanRemove = false;
            MapCollections.this.colRemoveAt(i);
        }
    }

    public final class MapIterator implements Iterator, Map.Entry {
        public int mEnd;
        public boolean mEntryValid = false;
        public int mIndex = -1;

        public MapIterator() {
            this.mEnd = MapCollections.this.colGetSize() - 1;
        }

        @Override // java.util.Map.Entry
        public final boolean equals(Object obj) {
            if (!this.mEntryValid) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            int i = this.mIndex;
            MapCollections mapCollections = MapCollections.this;
            Object objColGetEntry = mapCollections.colGetEntry(i, 0);
            if (!(key == objColGetEntry || (key != null && key.equals(objColGetEntry)))) {
                return false;
            }
            Object value = entry.getValue();
            Object objColGetEntry2 = mapCollections.colGetEntry(this.mIndex, 1);
            return value == objColGetEntry2 || (value != null && value.equals(objColGetEntry2));
        }

        @Override // java.util.Map.Entry
        public final Object getKey() {
            if (!this.mEntryValid) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            }
            return MapCollections.this.colGetEntry(this.mIndex, 0);
        }

        @Override // java.util.Map.Entry
        public final Object getValue() {
            if (!this.mEntryValid) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            }
            return MapCollections.this.colGetEntry(this.mIndex, 1);
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.mIndex < this.mEnd;
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
            if (!this.mEntryValid) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            }
            int i = this.mIndex;
            MapCollections mapCollections = MapCollections.this;
            Object objColGetEntry = mapCollections.colGetEntry(i, 0);
            Object objColGetEntry2 = mapCollections.colGetEntry(this.mIndex, 1);
            return (objColGetEntry == null ? 0 : objColGetEntry.hashCode()) ^ (objColGetEntry2 != null ? objColGetEntry2.hashCode() : 0);
        }

        @Override // java.util.Iterator
        public final Object next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            this.mIndex++;
            this.mEntryValid = true;
            return this;
        }

        @Override // java.util.Iterator
        public final void remove() {
            if (!this.mEntryValid) {
                throw new IllegalStateException();
            }
            MapCollections.this.colRemoveAt(this.mIndex);
            this.mIndex--;
            this.mEnd--;
            this.mEntryValid = false;
        }

        @Override // java.util.Map.Entry
        public final Object setValue(Object obj) {
            if (!this.mEntryValid) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            }
            int i = this.mIndex;
            ArrayMap.AnonymousClass1 anonymousClass1 = (ArrayMap.AnonymousClass1) MapCollections.this;
            switch (anonymousClass1.$r8$classId) {
                case 0:
                    int i2 = (i << 1) + 1;
                    Object[] objArr = ((ArrayMap) anonymousClass1.this$0).mArray;
                    Object obj2 = objArr[i2];
                    objArr[i2] = obj;
                    return obj2;
                default:
                    throw new UnsupportedOperationException("not a map");
            }
        }

        public final String toString() {
            return getKey() + "=" + getValue();
        }
    }

    public static boolean equalsSetHelper(Set set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                if (set.size() == set2.size()) {
                    if (set.containsAll(set2)) {
                        return true;
                    }
                }
                return false;
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    public abstract void colClear();

    public abstract Object colGetEntry(int i, int i2);

    public abstract ArrayMap colGetMap();

    public abstract int colGetSize();

    public abstract int colIndexOfKey(Object obj);

    public abstract void colRemoveAt(int i);

    public final Object[] toArrayHelper(Object[] objArr, int i) {
        int iColGetSize = colGetSize();
        if (objArr.length < iColGetSize) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), iColGetSize);
        }
        for (int i2 = 0; i2 < iColGetSize; i2++) {
            objArr[i2] = colGetEntry(i2, i);
        }
        if (objArr.length > iColGetSize) {
            objArr[iColGetSize] = null;
        }
        return objArr;
    }

    public final class ValuesCollection implements Collection {
        public ValuesCollection() {
        }

        @Override // java.util.Collection
        public final boolean add(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Collection
        public final boolean addAll(Collection collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Collection
        public final void clear() {
            MapCollections.this.colClear();
        }

        @Override // java.util.Collection
        public final boolean contains(Object obj) {
            int iIndexOf;
            ArrayMap.AnonymousClass1 anonymousClass1 = (ArrayMap.AnonymousClass1) MapCollections.this;
            int i = anonymousClass1.$r8$classId;
            Object obj2 = anonymousClass1.this$0;
            switch (i) {
                case 0:
                    iIndexOf = ((ArrayMap) obj2).indexOfValue(obj);
                    break;
                default:
                    iIndexOf = ((ArraySet) obj2).indexOf(obj);
                    break;
            }
            return iIndexOf >= 0;
        }

        @Override // java.util.Collection
        public final boolean containsAll(Collection collection) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                if (!contains(it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.Collection
        public final boolean isEmpty() {
            return MapCollections.this.colGetSize() == 0;
        }

        @Override // java.util.Collection, java.lang.Iterable
        public final Iterator iterator() {
            return MapCollections.this.new ArrayIterator(1);
        }

        @Override // java.util.Collection
        public final boolean remove(Object obj) {
            int iIndexOf;
            MapCollections mapCollections = MapCollections.this;
            ArrayMap.AnonymousClass1 anonymousClass1 = (ArrayMap.AnonymousClass1) mapCollections;
            int i = anonymousClass1.$r8$classId;
            Object obj2 = anonymousClass1.this$0;
            switch (i) {
                case 0:
                    iIndexOf = ((ArrayMap) obj2).indexOfValue(obj);
                    break;
                default:
                    iIndexOf = ((ArraySet) obj2).indexOf(obj);
                    break;
            }
            if (iIndexOf < 0) {
                return false;
            }
            mapCollections.colRemoveAt(iIndexOf);
            return true;
        }

        @Override // java.util.Collection
        public final boolean removeAll(Collection collection) {
            MapCollections mapCollections = MapCollections.this;
            int iColGetSize = mapCollections.colGetSize();
            int i = 0;
            boolean z = false;
            while (i < iColGetSize) {
                if (collection.contains(mapCollections.colGetEntry(i, 1))) {
                    mapCollections.colRemoveAt(i);
                    i--;
                    iColGetSize--;
                    z = true;
                }
                i++;
            }
            return z;
        }

        @Override // java.util.Collection
        public final boolean retainAll(Collection collection) {
            MapCollections mapCollections = MapCollections.this;
            int iColGetSize = mapCollections.colGetSize();
            int i = 0;
            boolean z = false;
            while (i < iColGetSize) {
                if (!collection.contains(mapCollections.colGetEntry(i, 1))) {
                    mapCollections.colRemoveAt(i);
                    i--;
                    iColGetSize--;
                    z = true;
                }
                i++;
            }
            return z;
        }

        @Override // java.util.Collection
        public final int size() {
            return MapCollections.this.colGetSize();
        }

        @Override // java.util.Collection
        public final Object[] toArray() {
            MapCollections mapCollections = MapCollections.this;
            int iColGetSize = mapCollections.colGetSize();
            Object[] objArr = new Object[iColGetSize];
            for (int i = 0; i < iColGetSize; i++) {
                objArr[i] = mapCollections.colGetEntry(i, 1);
            }
            return objArr;
        }

        @Override // java.util.Collection
        public final Object[] toArray(Object[] objArr) {
            return MapCollections.this.toArrayHelper(objArr, 1);
        }
    }

    public final class KeySet implements Set {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ MapCollections this$0;

        public /* synthetic */ KeySet(MapCollections mapCollections, int i) {
            this.$r8$classId = i;
            this.this$0 = mapCollections;
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean add(Object obj) {
            switch (this.$r8$classId) {
                case 0:
                    throw new UnsupportedOperationException();
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean addAll(Collection collection) {
            switch (this.$r8$classId) {
                case 0:
                    throw new UnsupportedOperationException();
                default:
                    MapCollections mapCollections = this.this$0;
                    int iColGetSize = mapCollections.colGetSize();
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        ArrayMap.AnonymousClass1 anonymousClass1 = (ArrayMap.AnonymousClass1) mapCollections;
                        int i = anonymousClass1.$r8$classId;
                        Object obj = anonymousClass1.this$0;
                        switch (i) {
                            case 0:
                                ((ArrayMap) obj).put(key, value);
                                break;
                            default:
                                ((ArraySet) obj).add(key);
                                break;
                        }
                    }
                    return iColGetSize != mapCollections.colGetSize();
            }
        }

        @Override // java.util.Set, java.util.Collection
        public final void clear() {
            int i = this.$r8$classId;
            MapCollections mapCollections = this.this$0;
            switch (i) {
                case 0:
                    mapCollections.colClear();
                    break;
                default:
                    mapCollections.colClear();
                    break;
            }
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean contains(Object obj) {
            int i = this.$r8$classId;
            boolean z = true;
            MapCollections mapCollections = this.this$0;
            switch (i) {
                case 0:
                    return mapCollections.colIndexOfKey(obj) >= 0;
                default:
                    if (!(obj instanceof Map.Entry)) {
                        return false;
                    }
                    Map.Entry entry = (Map.Entry) obj;
                    int iColIndexOfKey = mapCollections.colIndexOfKey(entry.getKey());
                    if (iColIndexOfKey < 0) {
                        return false;
                    }
                    Object objColGetEntry = mapCollections.colGetEntry(iColIndexOfKey, 1);
                    Object value = entry.getValue();
                    if (objColGetEntry != value && (objColGetEntry == null || !objColGetEntry.equals(value))) {
                        z = false;
                    }
                    return z;
            }
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean containsAll(Collection collection) {
            switch (this.$r8$classId) {
                case 0:
                    ArrayMap arrayMapColGetMap = this.this$0.colGetMap();
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        if (!arrayMapColGetMap.containsKey(it.next())) {
                            break;
                        }
                    }
                    break;
                default:
                    Iterator it2 = collection.iterator();
                    while (it2.hasNext()) {
                        if (!contains(it2.next())) {
                            break;
                        }
                    }
                    break;
            }
            return true;
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean equals(Object obj) {
            switch (this.$r8$classId) {
            }
            return MapCollections.equalsSetHelper(this, obj);
        }

        @Override // java.util.Set, java.util.Collection
        public final int hashCode() {
            int i = this.$r8$classId;
            MapCollections mapCollections = this.this$0;
            switch (i) {
                case 0:
                    int iHashCode = 0;
                    for (int iColGetSize = mapCollections.colGetSize() - 1; iColGetSize >= 0; iColGetSize--) {
                        Object objColGetEntry = mapCollections.colGetEntry(iColGetSize, 0);
                        iHashCode += objColGetEntry == null ? 0 : objColGetEntry.hashCode();
                    }
                    return iHashCode;
                default:
                    int iHashCode2 = 0;
                    for (int iColGetSize2 = mapCollections.colGetSize() - 1; iColGetSize2 >= 0; iColGetSize2--) {
                        Object objColGetEntry2 = mapCollections.colGetEntry(iColGetSize2, 0);
                        Object objColGetEntry3 = mapCollections.colGetEntry(iColGetSize2, 1);
                        iHashCode2 += (objColGetEntry2 == null ? 0 : objColGetEntry2.hashCode()) ^ (objColGetEntry3 == null ? 0 : objColGetEntry3.hashCode());
                    }
                    return iHashCode2;
            }
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean isEmpty() {
            int i = this.$r8$classId;
            MapCollections mapCollections = this.this$0;
            switch (i) {
                case 0:
                    if (mapCollections.colGetSize() != 0) {
                        break;
                    }
                    break;
                default:
                    if (mapCollections.colGetSize() != 0) {
                        break;
                    }
                    break;
            }
            return false;
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        public final Iterator iterator() {
            int i = this.$r8$classId;
            MapCollections mapCollections = this.this$0;
            switch (i) {
                case 0:
                    return mapCollections.new ArrayIterator(0);
                default:
                    return mapCollections.new MapIterator();
            }
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean remove(Object obj) {
            switch (this.$r8$classId) {
                case 0:
                    MapCollections mapCollections = this.this$0;
                    int iColIndexOfKey = mapCollections.colIndexOfKey(obj);
                    if (iColIndexOfKey < 0) {
                        return false;
                    }
                    mapCollections.colRemoveAt(iColIndexOfKey);
                    return true;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean removeAll(Collection collection) {
            switch (this.$r8$classId) {
                case 0:
                    ArrayMap arrayMapColGetMap = this.this$0.colGetMap();
                    int i = arrayMapColGetMap.mSize;
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        arrayMapColGetMap.remove(it.next());
                    }
                    return i != arrayMapColGetMap.mSize;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean retainAll(Collection collection) {
            switch (this.$r8$classId) {
                case 0:
                    ArrayMap arrayMapColGetMap = this.this$0.colGetMap();
                    int i = arrayMapColGetMap.mSize;
                    Iterator it = ((KeySet) arrayMapColGetMap.keySet()).iterator();
                    while (it.hasNext()) {
                        if (!collection.contains(it.next())) {
                            it.remove();
                        }
                    }
                    return i != arrayMapColGetMap.mSize;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // java.util.Set, java.util.Collection
        public final int size() {
            int i = this.$r8$classId;
            MapCollections mapCollections = this.this$0;
            switch (i) {
            }
            return mapCollections.colGetSize();
        }

        @Override // java.util.Set, java.util.Collection
        public final Object[] toArray() {
            switch (this.$r8$classId) {
                case 0:
                    MapCollections mapCollections = this.this$0;
                    int iColGetSize = mapCollections.colGetSize();
                    Object[] objArr = new Object[iColGetSize];
                    for (int i = 0; i < iColGetSize; i++) {
                        objArr[i] = mapCollections.colGetEntry(i, 0);
                    }
                    return objArr;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // java.util.Set, java.util.Collection
        public final Object[] toArray(Object[] objArr) {
            switch (this.$r8$classId) {
                case 0:
                    return this.this$0.toArrayHelper(objArr, 0);
                default:
                    throw new UnsupportedOperationException();
            }
        }
    }
}
