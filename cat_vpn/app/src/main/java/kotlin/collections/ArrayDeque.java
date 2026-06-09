package kotlin.collections;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.UnsignedKt;
import kotlin.io.FilesKt__UtilsKt;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class ArrayDeque extends AbstractMutableList {
    public static final Object[] emptyElementData = new Object[0];
    public Object[] elementData = emptyElementData;
    public int head;
    public int size;

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2 = this.size;
        if (i < 0 || i > i2) {
            throw new IndexOutOfBoundsException(_BOUNDARY$$ExternalSyntheticOutline0.m("index: ", i, ", size: ", i2));
        }
        if (i == i2) {
            addLast(obj);
            return;
        }
        if (i == 0) {
            ensureCapacity(i2 + 1);
            int length = this.head;
            if (length == 0) {
                length = this.elementData.length;
            }
            int i3 = length - 1;
            this.head = i3;
            this.elementData[i3] = obj;
            this.size++;
            return;
        }
        ensureCapacity(i2 + 1);
        int iPositiveMod = positiveMod(this.head + i);
        int i4 = this.size;
        if (i < ((i4 + 1) >> 1)) {
            int length2 = iPositiveMod == 0 ? this.elementData.length - 1 : iPositiveMod - 1;
            int i5 = this.head;
            int length3 = i5 == 0 ? this.elementData.length - 1 : i5 - 1;
            Object[] objArr = this.elementData;
            if (length2 >= i5) {
                objArr[length3] = objArr[i5];
                int i6 = i5 + 1;
                System.arraycopy(objArr, i6, objArr, i5, (length2 + 1) - i6);
            } else {
                System.arraycopy(objArr, i5, objArr, i5 - 1, objArr.length - i5);
                Object[] objArr2 = this.elementData;
                objArr2[objArr2.length - 1] = objArr2[0];
                System.arraycopy(objArr2, 1, objArr2, 0, (length2 + 1) - 1);
            }
            this.elementData[length2] = obj;
            this.head = length3;
        } else {
            int iPositiveMod2 = positiveMod(i4 + this.head);
            Object[] objArr3 = this.elementData;
            if (iPositiveMod < iPositiveMod2) {
                System.arraycopy(objArr3, iPositiveMod, objArr3, iPositiveMod + 1, iPositiveMod2 - iPositiveMod);
            } else {
                System.arraycopy(objArr3, 0, objArr3, 1, iPositiveMod2 - 0);
                Object[] objArr4 = this.elementData;
                objArr4[0] = objArr4[objArr4.length - 1];
                System.arraycopy(objArr4, iPositiveMod, objArr4, iPositiveMod + 1, (objArr4.length - 1) - iPositiveMod);
            }
            this.elementData[iPositiveMod] = obj;
        }
        this.size++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        int i2 = this.size;
        if (i < 0 || i > i2) {
            throw new IndexOutOfBoundsException(_BOUNDARY$$ExternalSyntheticOutline0.m("index: ", i, ", size: ", i2));
        }
        if (collection.isEmpty()) {
            return false;
        }
        int i3 = this.size;
        if (i == i3) {
            return addAll(collection);
        }
        ensureCapacity(collection.size() + i3);
        int iPositiveMod = positiveMod(this.size + this.head);
        int iPositiveMod2 = positiveMod(this.head + i);
        int size = collection.size();
        if (i < ((this.size + 1) >> 1)) {
            int i4 = this.head;
            int length = i4 - size;
            if (iPositiveMod2 < i4) {
                Object[] objArr = this.elementData;
                System.arraycopy(objArr, i4, objArr, length, objArr.length - i4);
                Object[] objArr2 = this.elementData;
                int length2 = objArr2.length - size;
                if (size >= iPositiveMod2) {
                    System.arraycopy(objArr2, 0, objArr2, length2, iPositiveMod2 + 0);
                } else {
                    System.arraycopy(objArr2, 0, objArr2, length2, size + 0);
                    Object[] objArr3 = this.elementData;
                    System.arraycopy(objArr3, size, objArr3, 0, iPositiveMod2 - size);
                }
            } else if (length >= 0) {
                Object[] objArr4 = this.elementData;
                System.arraycopy(objArr4, i4, objArr4, length, iPositiveMod2 - i4);
            } else {
                Object[] objArr5 = this.elementData;
                length += objArr5.length;
                int i5 = iPositiveMod2 - i4;
                int length3 = objArr5.length - length;
                if (length3 >= i5) {
                    System.arraycopy(objArr5, i4, objArr5, length, i5);
                } else {
                    System.arraycopy(objArr5, i4, objArr5, length, (i4 + length3) - i4);
                    Object[] objArr6 = this.elementData;
                    int i6 = this.head + length3;
                    System.arraycopy(objArr6, i6, objArr6, 0, iPositiveMod2 - i6);
                }
            }
            this.head = length;
            iPositiveMod2 -= size;
            if (iPositiveMod2 < 0) {
                iPositiveMod2 += this.elementData.length;
            }
        } else {
            int length4 = iPositiveMod2 + size;
            if (iPositiveMod2 < iPositiveMod) {
                int i7 = size + iPositiveMod;
                Object[] objArr7 = this.elementData;
                if (i7 <= objArr7.length) {
                    System.arraycopy(objArr7, iPositiveMod2, objArr7, length4, iPositiveMod - iPositiveMod2);
                } else if (length4 >= objArr7.length) {
                    length4 -= objArr7.length;
                    System.arraycopy(objArr7, iPositiveMod2, objArr7, length4, iPositiveMod - iPositiveMod2);
                } else {
                    int length5 = iPositiveMod - (i7 - objArr7.length);
                    System.arraycopy(objArr7, length5, objArr7, 0, iPositiveMod - length5);
                    Object[] objArr8 = this.elementData;
                    System.arraycopy(objArr8, iPositiveMod2, objArr8, length4, length5 - iPositiveMod2);
                }
            } else {
                Object[] objArr9 = this.elementData;
                System.arraycopy(objArr9, 0, objArr9, size, iPositiveMod - 0);
                Object[] objArr10 = this.elementData;
                if (length4 >= objArr10.length) {
                    System.arraycopy(objArr10, iPositiveMod2, objArr10, length4 - objArr10.length, objArr10.length - iPositiveMod2);
                } else {
                    int length6 = objArr10.length - size;
                    System.arraycopy(objArr10, length6, objArr10, 0, objArr10.length - length6);
                    Object[] objArr11 = this.elementData;
                    System.arraycopy(objArr11, iPositiveMod2, objArr11, length4, (objArr11.length - size) - iPositiveMod2);
                }
            }
        }
        copyCollectionElements(iPositiveMod2, collection);
        return true;
    }

    public final void addLast(Object obj) {
        ensureCapacity(getSize() + 1);
        this.elementData[positiveMod(getSize() + this.head)] = obj;
        this.size = getSize() + 1;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        int iPositiveMod = positiveMod(getSize() + this.head);
        int i = this.head;
        if (i < iPositiveMod) {
            Arrays.fill(this.elementData, i, iPositiveMod, (Object) null);
        } else if (!isEmpty()) {
            Object[] objArr = this.elementData;
            Arrays.fill(objArr, this.head, objArr.length, (Object) null);
            Arrays.fill(this.elementData, 0, iPositiveMod, (Object) null);
        }
        this.head = 0;
        this.size = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void copyCollectionElements(int i, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.elementData.length;
        while (i < length && it.hasNext()) {
            this.elementData[i] = it.next();
            i++;
        }
        int i2 = this.head;
        for (int i3 = 0; i3 < i2 && it.hasNext(); i3++) {
            this.elementData[i3] = it.next();
        }
        this.size = collection.size() + getSize();
    }

    public final void ensureCapacity(int i) {
        if (i < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.elementData;
        if (i <= objArr.length) {
            return;
        }
        if (objArr == emptyElementData) {
            if (i < 10) {
                i = 10;
            }
            this.elementData = new Object[i];
            return;
        }
        int length = objArr.length;
        int i2 = length + (length >> 1);
        if (i2 - i < 0) {
            i2 = i;
        }
        if (i2 - 2147483639 > 0) {
            i2 = i > 2147483639 ? Integer.MAX_VALUE : 2147483639;
        }
        Object[] objArr2 = new Object[i2];
        int i3 = this.head;
        System.arraycopy(objArr, i3, objArr2, 0, objArr.length - i3);
        Object[] objArr3 = this.elementData;
        int length2 = objArr3.length;
        int i4 = this.head;
        System.arraycopy(objArr3, 0, objArr2, length2 - i4, i4 - 0);
        this.head = 0;
        this.elementData = objArr2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        int size = getSize();
        if (i < 0 || i >= size) {
            throw new IndexOutOfBoundsException(_BOUNDARY$$ExternalSyntheticOutline0.m("index: ", i, ", size: ", size));
        }
        return this.elementData[positiveMod(this.head + i)];
    }

    @Override // kotlin.collections.AbstractMutableList
    public final int getSize() {
        return this.size;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int iPositiveMod = positiveMod(getSize() + this.head);
        int length = this.head;
        if (length < iPositiveMod) {
            while (length < iPositiveMod) {
                if (!UnsignedKt.areEqual(obj, this.elementData[length])) {
                    length++;
                }
            }
            return -1;
        }
        if (length < iPositiveMod) {
            return -1;
        }
        int length2 = this.elementData.length;
        while (true) {
            if (length >= length2) {
                for (int i = 0; i < iPositiveMod; i++) {
                    if (UnsignedKt.areEqual(obj, this.elementData[i])) {
                        length = i + this.elementData.length;
                    }
                }
                return -1;
            }
            if (UnsignedKt.areEqual(obj, this.elementData[length])) {
                break;
            }
            length++;
        }
        return length - this.head;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return getSize() == 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int length;
        int iPositiveMod = positiveMod(getSize() + this.head);
        int i = this.head;
        if (i < iPositiveMod) {
            length = iPositiveMod - 1;
            if (i <= length) {
                while (!UnsignedKt.areEqual(obj, this.elementData[length])) {
                    if (length != i) {
                        length--;
                    }
                }
                return length - this.head;
            }
            return -1;
        }
        if (i > iPositiveMod) {
            int i2 = iPositiveMod - 1;
            while (true) {
                if (-1 >= i2) {
                    length = this.elementData.length - 1;
                    int i3 = this.head;
                    if (i3 <= length) {
                        while (!UnsignedKt.areEqual(obj, this.elementData[length])) {
                            if (length != i3) {
                                length--;
                            }
                        }
                    }
                } else {
                    if (UnsignedKt.areEqual(obj, this.elementData[i2])) {
                        length = i2 + this.elementData.length;
                        break;
                    }
                    i2--;
                }
            }
        }
        return -1;
    }

    public final int positiveMod(int i) {
        Object[] objArr = this.elementData;
        return i >= objArr.length ? i - objArr.length : i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        removeAt(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        int iPositiveMod;
        boolean z = false;
        if (!isEmpty()) {
            if (!(this.elementData.length == 0)) {
                int iPositiveMod2 = positiveMod(this.size + this.head);
                int i = this.head;
                if (i < iPositiveMod2) {
                    iPositiveMod = i;
                    while (i < iPositiveMod2) {
                        Object obj = this.elementData[i];
                        if (!collection.contains(obj)) {
                            this.elementData[iPositiveMod] = obj;
                            iPositiveMod++;
                        } else {
                            z = true;
                        }
                        i++;
                    }
                    Arrays.fill(this.elementData, iPositiveMod, iPositiveMod2, (Object) null);
                } else {
                    int length = this.elementData.length;
                    boolean z2 = false;
                    int i2 = i;
                    while (i < length) {
                        Object[] objArr = this.elementData;
                        Object obj2 = objArr[i];
                        objArr[i] = null;
                        if (!collection.contains(obj2)) {
                            this.elementData[i2] = obj2;
                            i2++;
                        } else {
                            z2 = true;
                        }
                        i++;
                    }
                    iPositiveMod = positiveMod(i2);
                    for (int i3 = 0; i3 < iPositiveMod2; i3++) {
                        Object[] objArr2 = this.elementData;
                        Object obj3 = objArr2[i3];
                        objArr2[i3] = null;
                        if (!collection.contains(obj3)) {
                            Object[] objArr3 = this.elementData;
                            objArr3[iPositiveMod] = obj3;
                            iPositiveMod = iPositiveMod == objArr3.length + (-1) ? 0 : iPositiveMod + 1;
                        } else {
                            z2 = true;
                        }
                    }
                    z = z2;
                }
                if (z) {
                    int length2 = iPositiveMod - this.head;
                    if (length2 < 0) {
                        length2 += this.elementData.length;
                    }
                    this.size = length2;
                }
            }
        }
        return z;
    }

    @Override // kotlin.collections.AbstractMutableList
    public final Object removeAt(int i) {
        int i2 = this.size;
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException(_BOUNDARY$$ExternalSyntheticOutline0.m("index: ", i, ", size: ", i2));
        }
        if (i == Sui.getLastIndex(this)) {
            return removeLast();
        }
        if (i == 0) {
            return removeFirst();
        }
        int iPositiveMod = positiveMod(this.head + i);
        Object[] objArr = this.elementData;
        Object obj = objArr[iPositiveMod];
        if (i < (this.size >> 1)) {
            int i3 = this.head;
            if (iPositiveMod >= i3) {
                System.arraycopy(objArr, i3, objArr, i3 + 1, iPositiveMod - i3);
            } else {
                System.arraycopy(objArr, 0, objArr, 1, iPositiveMod - 0);
                Object[] objArr2 = this.elementData;
                objArr2[0] = objArr2[objArr2.length - 1];
                int i4 = this.head;
                System.arraycopy(objArr2, i4, objArr2, i4 + 1, (objArr2.length - 1) - i4);
            }
            Object[] objArr3 = this.elementData;
            int i5 = this.head;
            objArr3[i5] = null;
            this.head = i5 != objArr3.length + (-1) ? i5 + 1 : 0;
        } else {
            int iPositiveMod2 = positiveMod(Sui.getLastIndex(this) + this.head);
            Object[] objArr4 = this.elementData;
            if (iPositiveMod <= iPositiveMod2) {
                int i6 = iPositiveMod + 1;
                System.arraycopy(objArr4, i6, objArr4, iPositiveMod, (iPositiveMod2 + 1) - i6);
            } else {
                int i7 = iPositiveMod + 1;
                System.arraycopy(objArr4, i7, objArr4, iPositiveMod, objArr4.length - i7);
                Object[] objArr5 = this.elementData;
                objArr5[objArr5.length - 1] = objArr5[0];
                System.arraycopy(objArr5, 1, objArr5, 0, (iPositiveMod2 + 1) - 1);
            }
            this.elementData[iPositiveMod2] = null;
        }
        this.size--;
        return obj;
    }

    public final Object removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        Object[] objArr = this.elementData;
        int i = this.head;
        Object obj = objArr[i];
        objArr[i] = null;
        this.head = i == objArr.length + (-1) ? 0 : i + 1;
        this.size--;
        return obj;
    }

    public final Object removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        int iPositiveMod = positiveMod(Sui.getLastIndex(this) + this.head);
        Object[] objArr = this.elementData;
        Object obj = objArr[iPositiveMod];
        objArr[iPositiveMod] = null;
        this.size = getSize() - 1;
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        int iPositiveMod;
        boolean z = false;
        if (!isEmpty()) {
            if (!(this.elementData.length == 0)) {
                int iPositiveMod2 = positiveMod(this.size + this.head);
                int i = this.head;
                if (i < iPositiveMod2) {
                    iPositiveMod = i;
                    while (i < iPositiveMod2) {
                        Object obj = this.elementData[i];
                        if (collection.contains(obj)) {
                            this.elementData[iPositiveMod] = obj;
                            iPositiveMod++;
                        } else {
                            z = true;
                        }
                        i++;
                    }
                    Arrays.fill(this.elementData, iPositiveMod, iPositiveMod2, (Object) null);
                } else {
                    int length = this.elementData.length;
                    boolean z2 = false;
                    int i2 = i;
                    while (i < length) {
                        Object[] objArr = this.elementData;
                        Object obj2 = objArr[i];
                        objArr[i] = null;
                        if (collection.contains(obj2)) {
                            this.elementData[i2] = obj2;
                            i2++;
                        } else {
                            z2 = true;
                        }
                        i++;
                    }
                    iPositiveMod = positiveMod(i2);
                    for (int i3 = 0; i3 < iPositiveMod2; i3++) {
                        Object[] objArr2 = this.elementData;
                        Object obj3 = objArr2[i3];
                        objArr2[i3] = null;
                        if (collection.contains(obj3)) {
                            Object[] objArr3 = this.elementData;
                            objArr3[iPositiveMod] = obj3;
                            iPositiveMod = iPositiveMod == objArr3.length + (-1) ? 0 : iPositiveMod + 1;
                        } else {
                            z2 = true;
                        }
                    }
                    z = z2;
                }
                if (z) {
                    int length2 = iPositiveMod - this.head;
                    if (length2 < 0) {
                        length2 += this.elementData.length;
                    }
                    this.size = length2;
                }
            }
        }
        return z;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        int size = getSize();
        if (i < 0 || i >= size) {
            throw new IndexOutOfBoundsException(_BOUNDARY$$ExternalSyntheticOutline0.m("index: ", i, ", size: ", size));
        }
        int iPositiveMod = positiveMod(this.head + i);
        Object[] objArr = this.elementData;
        Object obj2 = objArr[iPositiveMod];
        objArr[iPositiveMod] = obj;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[getSize()]);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        int length = objArr.length;
        int i = this.size;
        if (length < i) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i);
        }
        int iPositiveMod = positiveMod(this.size + this.head);
        int i2 = this.head;
        if (i2 < iPositiveMod) {
            FilesKt__UtilsKt.copyInto$default(this.elementData, objArr, i2, iPositiveMod, 2);
        } else if (!isEmpty()) {
            Object[] objArr2 = this.elementData;
            int i3 = this.head;
            System.arraycopy(objArr2, i3, objArr, 0, objArr2.length - i3);
            Object[] objArr3 = this.elementData;
            System.arraycopy(objArr3, 0, objArr, objArr3.length - this.head, iPositiveMod - 0);
        }
        int length2 = objArr.length;
        int i4 = this.size;
        if (length2 > i4) {
            objArr[i4] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        ensureCapacity(collection.size() + getSize());
        copyCollectionElements(positiveMod(getSize() + this.head), collection);
        return true;
    }
}
