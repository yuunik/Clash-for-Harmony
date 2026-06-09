package kotlin.collections.builders;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.runtime.snapshots.SnapshotStateListKt;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import kotlin.UInt;
import kotlin.UnsignedKt;
import kotlin.collections.AbstractMutableList;
import kotlin.jvm.internal.markers.KMappedMarker;
import okio.Utf8;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class ListBuilder extends AbstractMutableList implements RandomAccess, Serializable {
    public Object[] array;
    public final ListBuilder backing;
    public boolean isReadOnly;
    public int length;
    public final int offset;
    public final ListBuilder root;

    public final class Itr implements ListIterator, KMappedMarker {
        public final /* synthetic */ int $r8$classId;
        public int index;
        public int lastIndex;
        public final Object list;

        public Itr(SnapshotStateList snapshotStateList, int i) {
            this.$r8$classId = 1;
            this.list = snapshotStateList;
            this.index = i - 1;
            this.lastIndex = snapshotStateList.getModification$runtime_release();
        }

        @Override // java.util.ListIterator
        public final void add(Object obj) {
            Object obj2 = this.list;
            switch (this.$r8$classId) {
                case 0:
                    int i = this.index;
                    this.index = i + 1;
                    ((ListBuilder) obj2).add(i, obj);
                    this.lastIndex = -1;
                    break;
                default:
                    validateModification();
                    SnapshotStateList snapshotStateList = (SnapshotStateList) obj2;
                    snapshotStateList.add(this.index + 1, obj);
                    this.index++;
                    this.lastIndex = snapshotStateList.getModification$runtime_release();
                    break;
            }
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final boolean hasNext() {
            Object obj = this.list;
            switch (this.$r8$classId) {
                case 0:
                    if (this.index >= ((ListBuilder) obj).length) {
                        break;
                    }
                    break;
                default:
                    if (this.index >= ((SnapshotStateList) obj).size() - 1) {
                        break;
                    }
                    break;
            }
            return false;
        }

        @Override // java.util.ListIterator
        public final boolean hasPrevious() {
            switch (this.$r8$classId) {
                case 0:
                    if (this.index <= 0) {
                        break;
                    }
                    break;
                default:
                    if (this.index < 0) {
                        break;
                    }
                    break;
            }
            return false;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final Object next() {
            Object obj = this.list;
            switch (this.$r8$classId) {
                case 0:
                    int i = this.index;
                    ListBuilder listBuilder = (ListBuilder) obj;
                    if (i >= listBuilder.length) {
                        throw new NoSuchElementException();
                    }
                    this.index = i + 1;
                    this.lastIndex = i;
                    return listBuilder.array[listBuilder.offset + i];
                default:
                    validateModification();
                    int i2 = this.index + 1;
                    SnapshotStateList snapshotStateList = (SnapshotStateList) obj;
                    SnapshotStateListKt.access$validateRange(i2, snapshotStateList.size());
                    Object obj2 = snapshotStateList.get(i2);
                    this.index = i2;
                    return obj2;
            }
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
            switch (this.$r8$classId) {
                case 0:
                    return this.index;
                default:
                    return this.index + 1;
            }
        }

        @Override // java.util.ListIterator
        public final Object previous() {
            Object obj = this.list;
            switch (this.$r8$classId) {
                case 0:
                    int i = this.index;
                    if (i <= 0) {
                        throw new NoSuchElementException();
                    }
                    int i2 = i - 1;
                    this.index = i2;
                    this.lastIndex = i2;
                    ListBuilder listBuilder = (ListBuilder) obj;
                    return listBuilder.array[listBuilder.offset + i2];
                default:
                    validateModification();
                    SnapshotStateList snapshotStateList = (SnapshotStateList) obj;
                    SnapshotStateListKt.access$validateRange(this.index, snapshotStateList.size());
                    this.index--;
                    return snapshotStateList.get(this.index);
            }
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
            switch (this.$r8$classId) {
                case 0:
                    return this.index - 1;
                default:
                    return this.index;
            }
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final void remove() {
            Object obj = this.list;
            switch (this.$r8$classId) {
                case 0:
                    int i = this.lastIndex;
                    if (!(i != -1)) {
                        throw new IllegalStateException("Call next() or previous() before removing element from the iterator.".toString());
                    }
                    ((ListBuilder) obj).removeAt(i);
                    this.index = this.lastIndex;
                    this.lastIndex = -1;
                    return;
                default:
                    validateModification();
                    SnapshotStateList snapshotStateList = (SnapshotStateList) obj;
                    snapshotStateList.remove(this.index);
                    this.index--;
                    this.lastIndex = snapshotStateList.getModification$runtime_release();
                    return;
            }
        }

        @Override // java.util.ListIterator
        public final void set(Object obj) {
            Object obj2 = this.list;
            switch (this.$r8$classId) {
                case 0:
                    int i = this.lastIndex;
                    if (!(i != -1)) {
                        throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.".toString());
                    }
                    ((ListBuilder) obj2).set(i, obj);
                    return;
                default:
                    validateModification();
                    SnapshotStateList snapshotStateList = (SnapshotStateList) obj2;
                    snapshotStateList.set(this.index, obj);
                    this.lastIndex = snapshotStateList.getModification$runtime_release();
                    return;
            }
        }

        public final void validateModification() {
            if (((SnapshotStateList) this.list).getModification$runtime_release() != this.lastIndex) {
                throw new ConcurrentModificationException();
            }
        }

        public Itr(ListBuilder listBuilder, int i) {
            this.$r8$classId = 0;
            this.list = listBuilder;
            this.index = i;
            this.lastIndex = -1;
        }
    }

    public ListBuilder() {
        this(10);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        checkIsMutable();
        int i2 = this.length;
        if (i < 0 || i > i2) {
            throw new IndexOutOfBoundsException(_BOUNDARY$$ExternalSyntheticOutline0.m("index: ", i, ", size: ", i2));
        }
        addAtInternal(this.offset + i, obj);
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        checkIsMutable();
        int i2 = this.length;
        if (i < 0 || i > i2) {
            throw new IndexOutOfBoundsException(_BOUNDARY$$ExternalSyntheticOutline0.m("index: ", i, ", size: ", i2));
        }
        int size = collection.size();
        addAllInternal(this.offset + i, size, collection);
        return size > 0;
    }

    public final void addAllInternal(int i, int i2, Collection collection) {
        ListBuilder listBuilder = this.backing;
        if (listBuilder != null) {
            listBuilder.addAllInternal(i, i2, collection);
            this.array = listBuilder.array;
            this.length += i2;
        } else {
            insertAtInternal(i, i2);
            Iterator it = collection.iterator();
            for (int i3 = 0; i3 < i2; i3++) {
                this.array[i + i3] = it.next();
            }
        }
    }

    public final void addAtInternal(int i, Object obj) {
        ListBuilder listBuilder = this.backing;
        if (listBuilder == null) {
            insertAtInternal(i, 1);
            this.array[i] = obj;
        } else {
            listBuilder.addAtInternal(i, obj);
            this.array = listBuilder.array;
            this.length++;
        }
    }

    public final void checkIsMutable() {
        ListBuilder listBuilder;
        if (this.isReadOnly || ((listBuilder = this.root) != null && listBuilder.isReadOnly)) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        checkIsMutable();
        removeRangeInternal(this.offset, this.length);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r8) {
        /*
            r7 = this;
            r0 = 1
            if (r8 == r7) goto L31
            boolean r1 = r8 instanceof java.util.List
            r2 = 0
            if (r1 == 0) goto L30
            java.util.List r8 = (java.util.List) r8
            java.lang.Object[] r1 = r7.array
            int r3 = r7.length
            int r4 = r8.size()
            if (r3 == r4) goto L15
            goto L27
        L15:
            r4 = r2
        L16:
            if (r4 >= r3) goto L2c
            int r5 = r7.offset
            int r5 = r5 + r4
            r5 = r1[r5]
            java.lang.Object r6 = r8.get(r4)
            boolean r5 = kotlin.UnsignedKt.areEqual(r5, r6)
            if (r5 != 0) goto L29
        L27:
            r8 = r2
            goto L2d
        L29:
            int r4 = r4 + 1
            goto L16
        L2c:
            r8 = r0
        L2d:
            if (r8 == 0) goto L30
            goto L31
        L30:
            r0 = r2
        L31:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.builders.ListBuilder.equals(java.lang.Object):boolean");
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        int i2 = this.length;
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException(_BOUNDARY$$ExternalSyntheticOutline0.m("index: ", i, ", size: ", i2));
        }
        return this.array[this.offset + i];
    }

    @Override // kotlin.collections.AbstractMutableList
    public final int getSize() {
        return this.length;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        Object[] objArr = this.array;
        int i = this.length;
        int iHashCode = 1;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = objArr[this.offset + i2];
            iHashCode = (iHashCode * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return iHashCode;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        for (int i = 0; i < this.length; i++) {
            if (UnsignedKt.areEqual(this.array[this.offset + i], obj)) {
                return i;
            }
        }
        return -1;
    }

    public final void insertAtInternal(int i, int i2) {
        int i3 = this.length + i2;
        if (this.backing != null) {
            throw new IllegalStateException();
        }
        if (i3 < 0) {
            throw new OutOfMemoryError();
        }
        Object[] objArr = this.array;
        if (i3 > objArr.length) {
            int length = objArr.length;
            int i4 = length + (length >> 1);
            if (i4 - i3 < 0) {
                i4 = i3;
            }
            if (i4 - 2147483639 > 0) {
                i4 = i3 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
            }
            this.array = Arrays.copyOf(objArr, i4);
        }
        Object[] objArr2 = this.array;
        System.arraycopy(objArr2, i, objArr2, i + i2, (this.offset + this.length) - i);
        this.length += i2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.length == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new Itr(this, 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        for (int i = this.length - 1; i >= 0; i--) {
            if (UnsignedKt.areEqual(this.array[this.offset + i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return new Itr(this, 0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        checkIsMutable();
        int iIndexOf = indexOf(obj);
        if (iIndexOf >= 0) {
            removeAt(iIndexOf);
        }
        return iIndexOf >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        checkIsMutable();
        return retainOrRemoveAllInternal(this.offset, this.length, collection, false) > 0;
    }

    @Override // kotlin.collections.AbstractMutableList
    public final Object removeAt(int i) {
        checkIsMutable();
        int i2 = this.length;
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException(_BOUNDARY$$ExternalSyntheticOutline0.m("index: ", i, ", size: ", i2));
        }
        return removeAtInternal(this.offset + i);
    }

    public final Object removeAtInternal(int i) {
        ListBuilder listBuilder = this.backing;
        if (listBuilder != null) {
            this.length--;
            return listBuilder.removeAtInternal(i);
        }
        Object[] objArr = this.array;
        Object obj = objArr[i];
        int i2 = i + 1;
        System.arraycopy(objArr, i2, objArr, i, (this.length + this.offset) - i2);
        Object[] objArr2 = this.array;
        int i3 = this.length;
        objArr2[(r4 + i3) - 1] = null;
        this.length = i3 - 1;
        return obj;
    }

    public final void removeRangeInternal(int i, int i2) {
        ListBuilder listBuilder = this.backing;
        if (listBuilder != null) {
            listBuilder.removeRangeInternal(i, i2);
        } else {
            Object[] objArr = this.array;
            int i3 = i + i2;
            System.arraycopy(objArr, i3, objArr, i, this.length - i3);
            Object[] objArr2 = this.array;
            int i4 = this.length;
            Sui.resetRange(i4 - i2, i4, objArr2);
        }
        this.length -= i2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        checkIsMutable();
        return retainOrRemoveAllInternal(this.offset, this.length, collection, true) > 0;
    }

    public final int retainOrRemoveAllInternal(int i, int i2, Collection collection, boolean z) {
        ListBuilder listBuilder = this.backing;
        if (listBuilder != null) {
            int iRetainOrRemoveAllInternal = listBuilder.retainOrRemoveAllInternal(i, i2, collection, z);
            this.length -= iRetainOrRemoveAllInternal;
            return iRetainOrRemoveAllInternal;
        }
        int i3 = 0;
        int i4 = 0;
        while (i3 < i2) {
            int i5 = i + i3;
            if (collection.contains(this.array[i5]) == z) {
                Object[] objArr = this.array;
                i3++;
                objArr[i4 + i] = objArr[i5];
                i4++;
            } else {
                i3++;
            }
        }
        int i6 = i2 - i4;
        Object[] objArr2 = this.array;
        int i7 = i2 + i;
        System.arraycopy(objArr2, i7, objArr2, i + i4, this.length - i7);
        Object[] objArr3 = this.array;
        int i8 = this.length;
        Sui.resetRange(i8 - i6, i8, objArr3);
        this.length -= i6;
        return i6;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        checkIsMutable();
        int i2 = this.length;
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException(_BOUNDARY$$ExternalSyntheticOutline0.m("index: ", i, ", size: ", i2));
        }
        Object[] objArr = this.array;
        int i3 = this.offset;
        Object obj2 = objArr[i3 + i];
        objArr[i3 + i] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i, int i2) {
        UInt.Companion.checkRangeIndexes$kotlin_stdlib(i, i2, this.length);
        Object[] objArr = this.array;
        int i3 = this.offset + i;
        int i4 = i2 - i;
        boolean z = this.isReadOnly;
        ListBuilder listBuilder = this.root;
        return new ListBuilder(objArr, i3, i4, z, this, listBuilder == null ? this : listBuilder);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        Object[] objArr = this.array;
        int i = this.length;
        int i2 = this.offset;
        int i3 = i + i2;
        Utf8.copyOfRangeToIndexCheck(i3, objArr.length);
        return Arrays.copyOfRange(objArr, i2, i3);
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        Object[] objArr = this.array;
        int i = this.length;
        StringBuilder sb = new StringBuilder((i * 3) + 2);
        sb.append("[");
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            sb.append(objArr[this.offset + i2]);
        }
        sb.append("]");
        return sb.toString();
    }

    public ListBuilder(int i) {
        this(Sui.arrayOfUninitializedElements(i), 0, 0, false, null, null);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        int i2 = this.length;
        if (i < 0 || i > i2) {
            throw new IndexOutOfBoundsException(_BOUNDARY$$ExternalSyntheticOutline0.m("index: ", i, ", size: ", i2));
        }
        return new Itr(this, i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        int length = objArr.length;
        int i = this.length;
        int i2 = this.offset;
        if (length < i) {
            return Arrays.copyOfRange(this.array, i2, i + i2, objArr.getClass());
        }
        System.arraycopy(this.array, i2, objArr, 0, (i + i2) - i2);
        int length2 = objArr.length;
        int i3 = this.length;
        if (length2 > i3) {
            objArr[i3] = null;
        }
        return objArr;
    }

    public ListBuilder(Object[] objArr, int i, int i2, boolean z, ListBuilder listBuilder, ListBuilder listBuilder2) {
        this.array = objArr;
        this.offset = i;
        this.length = i2;
        this.isReadOnly = z;
        this.backing = listBuilder;
        this.root = listBuilder2;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        checkIsMutable();
        addAtInternal(this.offset + this.length, obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        checkIsMutable();
        int size = collection.size();
        addAllInternal(this.offset + this.length, size, collection);
        return size > 0;
    }
}
