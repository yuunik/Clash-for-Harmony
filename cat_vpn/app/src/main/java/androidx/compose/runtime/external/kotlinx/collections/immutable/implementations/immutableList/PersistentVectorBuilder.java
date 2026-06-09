package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;

import androidx.compose.animation.core.VectorizedFloatAnimationSpec;
import androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.Alignment;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.ResultKt;
import kotlin.UIntArray;
import kotlin.collections.AbstractCollection;
import kotlin.collections.AbstractMutableList;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.internal.markers.KMutableCollection;

/* JADX INFO: loaded from: classes.dex */
public final class PersistentVectorBuilder extends AbstractMutableList implements Collection, KMutableCollection {
    public Alignment.Companion ownership = new Alignment.Companion();
    public Object[] root;
    public int rootShift;
    public int size;
    public Object[] tail;
    public PersistentList vector;
    public Object[] vectorRoot;
    public Object[] vectorTail;

    /* JADX WARN: Multi-variable type inference failed */
    public PersistentVectorBuilder(PersistentList persistentList, Object[] objArr, Object[] objArr2, int i) {
        this.vector = persistentList;
        this.vectorRoot = objArr;
        this.vectorTail = objArr2;
        this.rootShift = i;
        this.root = objArr;
        this.tail = objArr2;
        this.size = ((AbstractCollection) persistentList).getSize();
    }

    public static void copyToBuffer(Object[] objArr, int i, Iterator it) {
        while (i < 32 && it.hasNext()) {
            objArr[i] = it.next();
            i++;
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        ResultKt.checkPositionIndex$runtime_release(i, getSize());
        if (i == getSize()) {
            add(obj);
            return;
        }
        ((AbstractList) this).modCount++;
        int iRootSize = rootSize();
        if (i >= iRootSize) {
            insertIntoTail(this.root, i - iRootSize, obj);
        } else {
            VectorizedFloatAnimationSpec.AnonymousClass1 anonymousClass1 = new VectorizedFloatAnimationSpec.AnonymousClass1(2, (Object) null);
            insertIntoTail(insertIntoRoot(this.root, this.rootShift, i, obj, anonymousClass1), 0, anonymousClass1.getValue());
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        Object[] objArrMutableBuffer;
        ResultKt.checkPositionIndex$runtime_release(i, this.size);
        if (i == this.size) {
            return addAll(collection);
        }
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int i2 = (i >> 5) << 5;
        int size = ((collection.size() + (this.size - i2)) - 1) / 32;
        if (size == 0) {
            int i3 = i & 31;
            int size2 = ((collection.size() + i) - 1) & 31;
            Object[] objArr = this.tail;
            Object[] objArrMakeMutable = makeMutable(objArr);
            System.arraycopy(objArr, i3, objArrMakeMutable, size2 + 1, tailSize() - i3);
            copyToBuffer(objArrMakeMutable, i3, collection.iterator());
            this.tail = objArrMakeMutable;
        } else {
            Object[][] objArr2 = new Object[size][];
            int iTailSize = tailSize();
            int size3 = collection.size() + this.size;
            if (size3 > 32) {
                size3 -= (size3 - 1) & (-32);
            }
            if (i >= rootSize()) {
                objArrMutableBuffer = mutableBuffer();
                splitToBuffers(collection, i, this.tail, iTailSize, objArr2, size, objArrMutableBuffer);
            } else if (size3 > iTailSize) {
                int i4 = size3 - iTailSize;
                objArrMutableBuffer = makeMutableShiftingRight(this.tail, i4);
                insertIntoRoot(collection, i, i4, objArr2, size, objArrMutableBuffer);
            } else {
                Object[] objArr3 = this.tail;
                objArrMutableBuffer = mutableBuffer();
                int i5 = iTailSize - size3;
                System.arraycopy(objArr3, i5, objArrMutableBuffer, 0, iTailSize - i5);
                int i6 = 32 - i5;
                Object[] objArrMakeMutableShiftingRight = makeMutableShiftingRight(this.tail, i6);
                int i7 = size - 1;
                objArr2[i7] = objArrMakeMutableShiftingRight;
                insertIntoRoot(collection, i, i6, objArr2, i7, objArrMakeMutableShiftingRight);
            }
            this.root = pushBuffersIncreasingHeightIfNeeded(this.root, i2, objArr2);
            this.tail = objArrMutableBuffer;
        }
        this.size = collection.size() + this.size;
        return true;
    }

    public final PersistentList build() {
        PersistentList persistentVector;
        Object[] objArr = this.root;
        if (objArr == this.vectorRoot && this.tail == this.vectorTail) {
            persistentVector = this.vector;
        } else {
            this.ownership = new Alignment.Companion();
            this.vectorRoot = objArr;
            Object[] objArr2 = this.tail;
            this.vectorTail = objArr2;
            if (objArr == null) {
                persistentVector = objArr2.length == 0 ? SmallPersistentVector.EMPTY : new SmallPersistentVector(Arrays.copyOf(objArr2, getSize()));
            } else {
                persistentVector = new PersistentVector(objArr, objArr2, getSize(), this.rootShift);
            }
        }
        this.vector = persistentVector;
        return persistentVector;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        Object[] objArr;
        ResultKt.checkElementIndex$runtime_release(i, getSize());
        if (rootSize() <= i) {
            objArr = this.tail;
        } else {
            objArr = this.root;
            for (int i2 = this.rootShift; i2 > 0; i2 -= 5) {
                objArr = (Object[]) objArr[(i >> i2) & 31];
            }
        }
        return objArr[i & 31];
    }

    public final int getModCount$runtime_release() {
        return ((AbstractList) this).modCount;
    }

    @Override // kotlin.collections.AbstractMutableList
    public final int getSize() {
        return this.size;
    }

    public final void insertIntoRoot(Collection collection, int i, int i2, Object[][] objArr, int i3, Object[] objArr2) {
        if (this.root == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        int i4 = i >> 5;
        AbstractListIterator abstractListIteratorLeafBufferIterator = leafBufferIterator(rootSize() >> 5);
        int i5 = i3;
        Object[] objArrMakeMutableShiftingRight = objArr2;
        while (abstractListIteratorLeafBufferIterator.index - 1 != i4) {
            Object[] objArr3 = (Object[]) abstractListIteratorLeafBufferIterator.previous();
            int i6 = 32 - i2;
            System.arraycopy(objArr3, i6, objArrMakeMutableShiftingRight, 0, 32 - i6);
            objArrMakeMutableShiftingRight = makeMutableShiftingRight(objArr3, i2);
            i5--;
            objArr[i5] = objArrMakeMutableShiftingRight;
        }
        Object[] objArr4 = (Object[]) abstractListIteratorLeafBufferIterator.previous();
        int iRootSize = i3 - (((rootSize() >> 5) - 1) - i4);
        if (iRootSize < i3) {
            objArr2 = objArr[iRootSize];
        }
        splitToBuffers(collection, i, objArr4, 32, objArr, iRootSize, objArr2);
    }

    public final void insertIntoTail(Object[] objArr, int i, Object obj) {
        int iTailSize = tailSize();
        Object[] objArrMakeMutable = makeMutable(this.tail);
        if (iTailSize < 32) {
            System.arraycopy(this.tail, i, objArrMakeMutable, i + 1, iTailSize - i);
            objArrMakeMutable[i] = obj;
            this.root = objArr;
            this.tail = objArrMakeMutable;
            this.size = getSize() + 1;
            return;
        }
        Object[] objArr2 = this.tail;
        Object obj2 = objArr2[31];
        System.arraycopy(objArr2, i, objArrMakeMutable, i + 1, 31 - i);
        objArrMakeMutable[i] = obj;
        pushFilledTail(objArr, objArrMakeMutable, mutableBufferWith(obj2));
    }

    public final boolean isMutable(Object[] objArr) {
        return objArr.length == 33 && objArr[32] == this.ownership;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final AbstractListIterator leafBufferIterator(int i) {
        if (this.root == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        int iRootSize = rootSize() >> 5;
        ResultKt.checkPositionIndex$runtime_release(i, iRootSize);
        int i2 = this.rootShift;
        if (i2 == 0) {
            return new BufferIterator(i, this.root);
        }
        return new TrieIterator(this.root, i, iRootSize, i2 / 5);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    public final Object[] makeMutable(Object[] objArr) {
        if (objArr == null) {
            return mutableBuffer();
        }
        if (isMutable(objArr)) {
            return objArr;
        }
        Object[] objArrMutableBuffer = mutableBuffer();
        int length = objArr.length;
        if (length > 32) {
            length = 32;
        }
        FilesKt__UtilsKt.copyInto$default(objArr, objArrMutableBuffer, 0, length, 6);
        return objArrMutableBuffer;
    }

    public final Object[] makeMutableShiftingRight(Object[] objArr, int i) {
        if (isMutable(objArr)) {
            System.arraycopy(objArr, 0, objArr, i, (32 - i) - 0);
            return objArr;
        }
        Object[] objArrMutableBuffer = mutableBuffer();
        System.arraycopy(objArr, 0, objArrMutableBuffer, i, (32 - i) - 0);
        return objArrMutableBuffer;
    }

    public final Object[] mutableBuffer() {
        Object[] objArr = new Object[33];
        objArr[32] = this.ownership;
        return objArr;
    }

    public final Object[] mutableBufferWith(Object obj) {
        Object[] objArr = new Object[33];
        objArr[0] = obj;
        objArr[32] = this.ownership;
        return objArr;
    }

    public final Object[] nullifyAfter(int i, int i2, Object[] objArr) {
        if (!(i2 >= 0)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (i2 == 0) {
            return objArr;
        }
        int i3 = (i >> i2) & 31;
        Object objNullifyAfter = nullifyAfter(i, i2 - 5, (Object[]) objArr[i3]);
        if (i3 < 31) {
            int i4 = i3 + 1;
            if (objArr[i4] != null) {
                if (isMutable(objArr)) {
                    Arrays.fill(objArr, i4, 32, (Object) null);
                }
                Object[] objArrMutableBuffer = mutableBuffer();
                System.arraycopy(objArr, 0, objArrMutableBuffer, 0, i4 - 0);
                objArr = objArrMutableBuffer;
            }
        }
        if (objNullifyAfter == objArr[i3]) {
            return objArr;
        }
        Object[] objArrMakeMutable = makeMutable(objArr);
        objArrMakeMutable[i3] = objNullifyAfter;
        return objArrMakeMutable;
    }

    public final Object[] pullLastBuffer(Object[] objArr, int i, int i2, VectorizedFloatAnimationSpec.AnonymousClass1 anonymousClass1) {
        Object[] objArrPullLastBuffer;
        int i3 = ((i2 - 1) >> i) & 31;
        if (i == 5) {
            anonymousClass1.$anim = objArr[i3];
            objArrPullLastBuffer = null;
        } else {
            objArrPullLastBuffer = pullLastBuffer((Object[]) objArr[i3], i - 5, i2, anonymousClass1);
        }
        if (objArrPullLastBuffer == null && i3 == 0) {
            return null;
        }
        Object[] objArrMakeMutable = makeMutable(objArr);
        objArrMakeMutable[i3] = objArrPullLastBuffer;
        return objArrMakeMutable;
    }

    public final void pullLastBufferFromRoot(int i, int i2, Object[] objArr) {
        if (i2 == 0) {
            this.root = null;
            if (objArr == null) {
                objArr = new Object[0];
            }
            this.tail = objArr;
            this.size = i;
            this.rootShift = i2;
            return;
        }
        VectorizedFloatAnimationSpec.AnonymousClass1 anonymousClass1 = new VectorizedFloatAnimationSpec.AnonymousClass1(2, (Object) null);
        Object[] objArrPullLastBuffer = pullLastBuffer(objArr, i2, i, anonymousClass1);
        this.tail = (Object[]) anonymousClass1.getValue();
        this.size = i;
        if (objArrPullLastBuffer[1] == null) {
            this.root = (Object[]) objArrPullLastBuffer[0];
            i2 -= 5;
        } else {
            this.root = objArrPullLastBuffer;
        }
        this.rootShift = i2;
    }

    public final Object[] pushBuffers(Object[] objArr, int i, int i2, Iterator it) {
        if (!it.hasNext()) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (!(i2 >= 0)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (i2 == 0) {
            return (Object[]) it.next();
        }
        Object[] objArrMakeMutable = makeMutable(objArr);
        int i3 = (i >> i2) & 31;
        int i4 = i2 - 5;
        objArrMakeMutable[i3] = pushBuffers((Object[]) objArrMakeMutable[i3], i, i4, it);
        while (true) {
            i3++;
            if (i3 >= 32 || !it.hasNext()) {
                break;
            }
            objArrMakeMutable[i3] = pushBuffers((Object[]) objArrMakeMutable[i3], 0, i4, it);
        }
        return objArrMakeMutable;
    }

    public final Object[] pushBuffersIncreasingHeightIfNeeded(Object[] objArr, int i, Object[][] objArr2) {
        UIntArray.Iterator iterator = new UIntArray.Iterator(objArr2);
        int i2 = i >> 5;
        int i3 = this.rootShift;
        Object[] objArrPushBuffers = i2 < (1 << i3) ? pushBuffers(objArr, i, i3, iterator) : makeMutable(objArr);
        while (iterator.hasNext()) {
            this.rootShift += 5;
            objArrPushBuffers = mutableBufferWith(objArrPushBuffers);
            int i4 = this.rootShift;
            pushBuffers(objArrPushBuffers, 1 << i4, i4, iterator);
        }
        return objArrPushBuffers;
    }

    public final void pushFilledTail(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int i = this.size >> 5;
        int i2 = this.rootShift;
        if (i > (1 << i2)) {
            this.root = pushTail(this.rootShift + 5, mutableBufferWith(objArr), objArr2);
            this.tail = objArr3;
            this.rootShift += 5;
        } else {
            if (objArr == null) {
                this.root = objArr2;
            } else {
                this.root = pushTail(i2, objArr, objArr2);
            }
            this.tail = objArr3;
        }
        this.size++;
    }

    public final Object[] pushTail(int i, Object[] objArr, Object[] objArr2) {
        int size = ((getSize() - 1) >> i) & 31;
        Object[] objArrMakeMutable = makeMutable(objArr);
        if (i == 5) {
            objArrMakeMutable[size] = objArr2;
        } else {
            objArrMakeMutable[size] = pushTail(i - 5, (Object[]) objArrMakeMutable[size], objArr2);
        }
        return objArrMakeMutable;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int recyclableRemoveAll(SnapshotStateList.C00351 c00351, Object[] objArr, int i, int i2, VectorizedFloatAnimationSpec.AnonymousClass1 anonymousClass1, ArrayList arrayList, ArrayList arrayList2) {
        if (isMutable(objArr)) {
            arrayList.add(objArr);
        }
        Object[] objArr2 = (Object[]) anonymousClass1.getValue();
        Object[] objArrMutableBuffer = objArr2;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (!((Boolean) c00351.invoke(obj)).booleanValue()) {
                if (i2 == 32) {
                    objArrMutableBuffer = arrayList.isEmpty() ^ true ? (Object[]) arrayList.remove(arrayList.size() - 1) : mutableBuffer();
                    i2 = 0;
                }
                objArrMutableBuffer[i2] = obj;
                i2++;
            }
        }
        anonymousClass1.$anim = objArrMutableBuffer;
        if (objArr2 != anonymousClass1.getValue()) {
            arrayList2.add(objArr2);
        }
        return i2;
    }

    public final int removeAll(SnapshotStateList.C00351 c00351, Object[] objArr, int i, VectorizedFloatAnimationSpec.AnonymousClass1 anonymousClass1) {
        Object[] objArrMakeMutable = objArr;
        int i2 = i;
        boolean z = false;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (((Boolean) c00351.invoke(obj)).booleanValue()) {
                if (!z) {
                    objArrMakeMutable = makeMutable(objArr);
                    z = true;
                    i2 = i3;
                }
            } else if (z) {
                objArrMakeMutable[i2] = obj;
                i2++;
            }
        }
        anonymousClass1.$anim = objArrMakeMutable;
        return i2;
    }

    public final int removeAllFromTail(SnapshotStateList.C00351 c00351, int i, VectorizedFloatAnimationSpec.AnonymousClass1 anonymousClass1) {
        int iRemoveAll = removeAll(c00351, this.tail, i, anonymousClass1);
        if (iRemoveAll == i) {
            return i;
        }
        Object[] objArr = (Object[]) anonymousClass1.getValue();
        Arrays.fill(objArr, iRemoveAll, i, (Object) null);
        this.tail = objArr;
        this.size -= i - iRemoveAll;
        return iRemoveAll;
    }

    public final boolean removeAllWithPredicate(SnapshotStateList.C00351 c00351) {
        int i;
        int iTailSize = tailSize();
        Object[] objArrNullifyAfter = null;
        VectorizedFloatAnimationSpec.AnonymousClass1 anonymousClass1 = new VectorizedFloatAnimationSpec.AnonymousClass1(2, (Object) null);
        boolean z = false;
        if (this.root != null) {
            AbstractListIterator abstractListIteratorLeafBufferIterator = leafBufferIterator(0);
            int i2 = 32;
            int iRemoveAll = 32;
            while (iRemoveAll == 32 && abstractListIteratorLeafBufferIterator.hasNext()) {
                iRemoveAll = removeAll(c00351, (Object[]) abstractListIteratorLeafBufferIterator.next(), 32, anonymousClass1);
            }
            if (iRemoveAll == 32) {
                int iRemoveAllFromTail = removeAllFromTail(c00351, iTailSize, anonymousClass1);
                if (iRemoveAllFromTail == 0) {
                    pullLastBufferFromRoot(this.size, this.rootShift, this.root);
                }
                if (iRemoveAllFromTail != iTailSize) {
                }
            } else {
                int i3 = (abstractListIteratorLeafBufferIterator.index - 1) << 5;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                int iRecyclableRemoveAll = iRemoveAll;
                while (abstractListIteratorLeafBufferIterator.hasNext()) {
                    iRecyclableRemoveAll = recyclableRemoveAll(c00351, (Object[]) abstractListIteratorLeafBufferIterator.next(), 32, iRecyclableRemoveAll, anonymousClass1, arrayList2, arrayList);
                    i3 = i3;
                    i2 = i2;
                }
                int i4 = i3;
                int iRecyclableRemoveAll2 = recyclableRemoveAll(c00351, this.tail, iTailSize, iRecyclableRemoveAll, anonymousClass1, arrayList2, arrayList);
                Object[] objArr = (Object[]) anonymousClass1.getValue();
                Arrays.fill(objArr, iRecyclableRemoveAll2, i2, (Object) null);
                Object[] objArrPushBuffers = arrayList.isEmpty() ? this.root : pushBuffers(this.root, i4, this.rootShift, arrayList.iterator());
                int size = i4 + (arrayList.size() << 5);
                if (!((size & 31) == 0)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                if (size == 0) {
                    this.rootShift = 0;
                } else {
                    int i5 = size - 1;
                    while (true) {
                        i = this.rootShift;
                        if ((i5 >> i) != 0) {
                            break;
                        }
                        this.rootShift = i - 5;
                        objArrPushBuffers = objArrPushBuffers[0];
                    }
                    objArrNullifyAfter = nullifyAfter(i5, i, objArrPushBuffers);
                }
                this.root = objArrNullifyAfter;
                this.tail = objArr;
                this.size = size + iRecyclableRemoveAll2;
            }
            z = true;
        } else if (removeAllFromTail(c00351, iTailSize, anonymousClass1) != iTailSize) {
            z = true;
        }
        if (z) {
            ((AbstractList) this).modCount++;
        }
        return z;
    }

    @Override // kotlin.collections.AbstractMutableList
    public final Object removeAt(int i) {
        ResultKt.checkElementIndex$runtime_release(i, getSize());
        ((AbstractList) this).modCount++;
        int iRootSize = rootSize();
        if (i >= iRootSize) {
            return removeFromTailAt(this.root, iRootSize, this.rootShift, i - iRootSize);
        }
        VectorizedFloatAnimationSpec.AnonymousClass1 anonymousClass1 = new VectorizedFloatAnimationSpec.AnonymousClass1(2, this.tail[0]);
        removeFromTailAt(removeFromRootAt(this.root, this.rootShift, i, anonymousClass1), iRootSize, this.rootShift, 0);
        return anonymousClass1.getValue();
    }

    public final Object[] removeFromRootAt(Object[] objArr, int i, int i2, VectorizedFloatAnimationSpec.AnonymousClass1 anonymousClass1) {
        int i3 = (i2 >> i) & 31;
        if (i == 0) {
            Object obj = objArr[i3];
            Object[] objArrMakeMutable = makeMutable(objArr);
            int i4 = i3 + 1;
            System.arraycopy(objArr, i4, objArrMakeMutable, i3, 32 - i4);
            objArrMakeMutable[31] = anonymousClass1.getValue();
            anonymousClass1.$anim = obj;
            return objArrMakeMutable;
        }
        int iRootSize = objArr[31] == null ? 31 & ((rootSize() - 1) >> i) : 31;
        Object[] objArrMakeMutable2 = makeMutable(objArr);
        int i5 = i - 5;
        int i6 = i3 + 1;
        if (i6 <= iRootSize) {
            while (true) {
                objArrMakeMutable2[iRootSize] = removeFromRootAt((Object[]) objArrMakeMutable2[iRootSize], i5, 0, anonymousClass1);
                if (iRootSize == i6) {
                    break;
                }
                iRootSize--;
            }
        }
        objArrMakeMutable2[i3] = removeFromRootAt((Object[]) objArrMakeMutable2[i3], i5, i2, anonymousClass1);
        return objArrMakeMutable2;
    }

    public final Object removeFromTailAt(Object[] objArr, int i, int i2, int i3) {
        int size = getSize() - i;
        if (size == 1) {
            Object obj = this.tail[0];
            pullLastBufferFromRoot(i, i2, objArr);
            return obj;
        }
        Object[] objArr2 = this.tail;
        Object obj2 = objArr2[i3];
        Object[] objArrMakeMutable = makeMutable(objArr2);
        int i4 = i3 + 1;
        System.arraycopy(objArr2, i4, objArrMakeMutable, i3, size - i4);
        objArrMakeMutable[size - 1] = null;
        this.root = objArr;
        this.tail = objArrMakeMutable;
        this.size = (i + size) - 1;
        this.rootShift = i2;
        return obj2;
    }

    public final int rootSize() {
        if (getSize() <= 32) {
            return 0;
        }
        return (getSize() - 1) & (-32);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        ResultKt.checkElementIndex$runtime_release(i, getSize());
        if (rootSize() > i) {
            VectorizedFloatAnimationSpec.AnonymousClass1 anonymousClass1 = new VectorizedFloatAnimationSpec.AnonymousClass1(2, (Object) null);
            this.root = setInRoot(this.root, this.rootShift, i, obj, anonymousClass1);
            return anonymousClass1.getValue();
        }
        Object[] objArrMakeMutable = makeMutable(this.tail);
        if (objArrMakeMutable != this.tail) {
            ((AbstractList) this).modCount++;
        }
        int i2 = i & 31;
        Object obj2 = objArrMakeMutable[i2];
        objArrMakeMutable[i2] = obj;
        this.tail = objArrMakeMutable;
        return obj2;
    }

    public final Object[] setInRoot(Object[] objArr, int i, int i2, Object obj, VectorizedFloatAnimationSpec.AnonymousClass1 anonymousClass1) {
        int i3 = (i2 >> i) & 31;
        Object[] objArrMakeMutable = makeMutable(objArr);
        if (i != 0) {
            objArrMakeMutable[i3] = setInRoot((Object[]) objArrMakeMutable[i3], i - 5, i2, obj, anonymousClass1);
            return objArrMakeMutable;
        }
        if (objArrMakeMutable != objArr) {
            ((AbstractList) this).modCount++;
        }
        anonymousClass1.$anim = objArrMakeMutable[i3];
        objArrMakeMutable[i3] = obj;
        return objArrMakeMutable;
    }

    public final void splitToBuffers(Collection collection, int i, Object[] objArr, int i2, Object[][] objArr2, int i3, Object[] objArr3) {
        Object[] objArrMutableBuffer;
        if (!(i3 >= 1)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        Object[] objArrMakeMutable = makeMutable(objArr);
        objArr2[0] = objArrMakeMutable;
        int i4 = i & 31;
        int size = ((collection.size() + i) - 1) & 31;
        int i5 = i2 - i4;
        int i6 = size + i5;
        if (i6 < 32) {
            System.arraycopy(objArrMakeMutable, i4, objArr3, size + 1, i5);
        } else {
            int i7 = (i6 - 32) + 1;
            if (i3 == 1) {
                objArrMutableBuffer = objArrMakeMutable;
            } else {
                objArrMutableBuffer = mutableBuffer();
                i3--;
                objArr2[i3] = objArrMutableBuffer;
            }
            int i8 = i2 - i7;
            System.arraycopy(objArrMakeMutable, i8, objArr3, 0, i2 - i8);
            System.arraycopy(objArrMakeMutable, i4, objArrMutableBuffer, size + 1, i8 - i4);
            objArr3 = objArrMutableBuffer;
        }
        Iterator it = collection.iterator();
        copyToBuffer(objArrMakeMutable, i4, it);
        for (int i9 = 1; i9 < i3; i9++) {
            Object[] objArrMutableBuffer2 = mutableBuffer();
            copyToBuffer(objArrMutableBuffer2, 0, it);
            objArr2[i9] = objArrMutableBuffer2;
        }
        copyToBuffer(objArr3, 0, it);
    }

    public final int tailSize() {
        int i = this.size;
        return i <= 32 ? i : i - ((i - 1) & (-32));
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        ResultKt.checkPositionIndex$runtime_release(i, getSize());
        return new PersistentVectorMutableIterator(this, i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        return removeAllWithPredicate(new SnapshotStateList.C00351(2, collection));
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        ((AbstractList) this).modCount++;
        int iTailSize = tailSize();
        if (iTailSize < 32) {
            Object[] objArrMakeMutable = makeMutable(this.tail);
            objArrMakeMutable[iTailSize] = obj;
            this.tail = objArrMakeMutable;
            this.size = getSize() + 1;
        } else {
            pushFilledTail(this.root, this.tail, mutableBufferWith(obj));
        }
        return true;
    }

    public final Object[] insertIntoRoot(Object[] objArr, int i, int i2, Object obj, VectorizedFloatAnimationSpec.AnonymousClass1 anonymousClass1) {
        Object obj2;
        int i3 = (i2 >> i) & 31;
        if (i == 0) {
            anonymousClass1.$anim = objArr[31];
            Object[] objArrMakeMutable = makeMutable(objArr);
            System.arraycopy(objArr, i3, objArrMakeMutable, i3 + 1, 31 - i3);
            objArrMakeMutable[i3] = obj;
            return objArrMakeMutable;
        }
        Object[] objArrMakeMutable2 = makeMutable(objArr);
        int i4 = i - 5;
        objArrMakeMutable2[i3] = insertIntoRoot((Object[]) objArrMakeMutable2[i3], i4, i2, obj, anonymousClass1);
        while (true) {
            i3++;
            if (i3 >= 32 || (obj2 = objArrMakeMutable2[i3]) == null) {
                break;
            }
            objArrMakeMutable2[i3] = insertIntoRoot((Object[]) obj2, i4, 0, anonymousClass1.getValue(), anonymousClass1);
        }
        return objArrMakeMutable2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int iTailSize = tailSize();
        Iterator it = collection.iterator();
        if (32 - iTailSize >= collection.size()) {
            Object[] objArrMakeMutable = makeMutable(this.tail);
            copyToBuffer(objArrMakeMutable, iTailSize, it);
            this.tail = objArrMakeMutable;
        } else {
            int size = ((collection.size() + iTailSize) - 1) / 32;
            Object[][] objArr = new Object[size][];
            Object[] objArrMakeMutable2 = makeMutable(this.tail);
            copyToBuffer(objArrMakeMutable2, iTailSize, it);
            objArr[0] = objArrMakeMutable2;
            for (int i = 1; i < size; i++) {
                Object[] objArrMutableBuffer = mutableBuffer();
                copyToBuffer(objArrMutableBuffer, 0, it);
                objArr[i] = objArrMutableBuffer;
            }
            this.root = pushBuffersIncreasingHeightIfNeeded(this.root, rootSize(), objArr);
            Object[] objArrMutableBuffer2 = mutableBuffer();
            copyToBuffer(objArrMutableBuffer2, 0, it);
            this.tail = objArrMutableBuffer2;
        }
        this.size = collection.size() + this.size;
        return true;
    }
}
