package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;

import androidx.compose.animation.core.VectorizedFloatAnimationSpec;
import androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import java.util.Arrays;
import java.util.ListIterator;
import kotlin.ResultKt;

/* JADX INFO: loaded from: classes.dex */
public final class PersistentVector extends AbstractPersistentList {
    public final Object[] root;
    public final int rootShift;
    public final int size;
    public final Object[] tail;

    public PersistentVector(Object[] objArr, Object[] objArr2, int i, int i2) {
        this.root = objArr;
        this.tail = objArr2;
        this.size = i;
        this.rootShift = i2;
        if (getSize() > 32) {
            return;
        }
        throw new IllegalArgumentException(("Trie-based persistent vector should have at least 33 elements, got " + getSize()).toString());
    }

    public static Object[] setInRoot(int i, int i2, Object obj, Object[] objArr) {
        int i3 = (i2 >> i) & 31;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 32);
        if (i == 0) {
            objArrCopyOf[i3] = obj;
        } else {
            objArrCopyOf[i3] = setInRoot(i - 5, i2, obj, (Object[]) objArrCopyOf[i3]);
        }
        return objArrCopyOf;
    }

    @Override // java.util.List, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList
    public final PersistentList add(int i, Object obj) {
        ResultKt.checkPositionIndex$runtime_release(i, getSize());
        if (i == getSize()) {
            return add(obj);
        }
        int iRootSize = rootSize();
        if (i >= iRootSize) {
            return insertIntoTail(this.root, i - iRootSize, obj);
        }
        VectorizedFloatAnimationSpec.AnonymousClass1 anonymousClass1 = new VectorizedFloatAnimationSpec.AnonymousClass1(2, (Object) null);
        return insertIntoTail(insertIntoRoot(this.root, this.rootShift, i, obj, anonymousClass1), 0, anonymousClass1.getValue());
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList
    /* JADX INFO: renamed from: builder$1, reason: merged with bridge method [inline-methods] */
    public final PersistentVectorBuilder builder() {
        return new PersistentVectorBuilder(this, this.root, this.tail, this.rootShift);
    }

    @Override // java.util.List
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

    @Override // kotlin.collections.AbstractCollection
    public final int getSize() {
        return this.size;
    }

    public final Object[] insertIntoRoot(Object[] objArr, int i, int i2, Object obj, VectorizedFloatAnimationSpec.AnonymousClass1 anonymousClass1) {
        int i3 = (i2 >> i) & 31;
        if (i == 0) {
            Object[] objArrCopyOf = i3 == 0 ? new Object[32] : Arrays.copyOf(objArr, 32);
            System.arraycopy(objArr, i3, objArrCopyOf, i3 + 1, 31 - i3);
            anonymousClass1.$anim = objArr[31];
            objArrCopyOf[i3] = obj;
            return objArrCopyOf;
        }
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, 32);
        int i4 = i - 5;
        objArrCopyOf2[i3] = insertIntoRoot((Object[]) objArr[i3], i4, i2, obj, anonymousClass1);
        while (true) {
            i3++;
            if (i3 >= 32 || objArrCopyOf2[i3] == null) {
                break;
            }
            objArrCopyOf2[i3] = insertIntoRoot((Object[]) objArr[i3], i4, 0, anonymousClass1.getValue(), anonymousClass1);
        }
        return objArrCopyOf2;
    }

    public final PersistentVector insertIntoTail(Object[] objArr, int i, Object obj) {
        int iRootSize = rootSize();
        int i2 = this.size;
        int i3 = i2 - iRootSize;
        Object[] objArr2 = this.tail;
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
        if (i3 < 32) {
            System.arraycopy(objArr2, i, objArrCopyOf, i + 1, i3 - i);
            objArrCopyOf[i] = obj;
            return new PersistentVector(objArr, objArrCopyOf, i2 + 1, this.rootShift);
        }
        Object obj2 = objArr2[31];
        System.arraycopy(objArr2, i, objArrCopyOf, i + 1, (i3 - 1) - i);
        objArrCopyOf[i] = obj;
        Object[] objArr3 = new Object[32];
        objArr3[0] = obj2;
        return pushFilledTail(objArr, objArrCopyOf, objArr3);
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        ResultKt.checkPositionIndex$runtime_release(i, getSize());
        return new PersistentVectorIterator(this.root, this.tail, i, getSize(), (this.rootShift / 5) + 1);
    }

    public final Object[] pullLastBuffer(Object[] objArr, int i, int i2, VectorizedFloatAnimationSpec.AnonymousClass1 anonymousClass1) {
        Object[] objArrPullLastBuffer;
        int i3 = (i2 >> i) & 31;
        if (i == 5) {
            anonymousClass1.$anim = objArr[i3];
            objArrPullLastBuffer = null;
        } else {
            objArrPullLastBuffer = pullLastBuffer((Object[]) objArr[i3], i - 5, i2, anonymousClass1);
        }
        if (objArrPullLastBuffer == null && i3 == 0) {
            return null;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 32);
        objArrCopyOf[i3] = objArrPullLastBuffer;
        return objArrCopyOf;
    }

    public final PersistentVector pushFilledTail(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int i = this.size;
        int i2 = i >> 5;
        int i3 = this.rootShift;
        if (i2 <= (1 << i3)) {
            return new PersistentVector(pushTail(i3, objArr, objArr2), objArr3, i + 1, i3);
        }
        Object[] objArr4 = new Object[32];
        objArr4[0] = objArr;
        int i4 = i3 + 5;
        return new PersistentVector(pushTail(i4, objArr4, objArr2), objArr3, i + 1, i4);
    }

    public final Object[] pushTail(int i, Object[] objArr, Object[] objArr2) {
        int size = ((getSize() - 1) >> i) & 31;
        Object[] objArrCopyOf = objArr != null ? Arrays.copyOf(objArr, 32) : new Object[32];
        if (i == 5) {
            objArrCopyOf[size] = objArr2;
        } else {
            objArrCopyOf[size] = pushTail(i - 5, (Object[]) objArrCopyOf[size], objArr2);
        }
        return objArrCopyOf;
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList
    public final PersistentList removeAll(SnapshotStateList.C00351 c00351) {
        PersistentVectorBuilder persistentVectorBuilderBuilder = builder();
        persistentVectorBuilderBuilder.removeAllWithPredicate(c00351);
        return persistentVectorBuilderBuilder.build();
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList
    public final PersistentList removeAt(int i) {
        ResultKt.checkElementIndex$runtime_release(i, this.size);
        int iRootSize = rootSize();
        Object[] objArr = this.root;
        int i2 = this.rootShift;
        return i >= iRootSize ? removeFromTailAt(objArr, iRootSize, i2, i - iRootSize) : removeFromTailAt(removeFromRootAt(objArr, i2, i, new VectorizedFloatAnimationSpec.AnonymousClass1(2, this.tail[0])), iRootSize, i2, 0);
    }

    public final Object[] removeFromRootAt(Object[] objArr, int i, int i2, VectorizedFloatAnimationSpec.AnonymousClass1 anonymousClass1) {
        int i3 = (i2 >> i) & 31;
        if (i == 0) {
            Object[] objArrCopyOf = i3 == 0 ? new Object[32] : Arrays.copyOf(objArr, 32);
            int i4 = i3 + 1;
            System.arraycopy(objArr, i4, objArrCopyOf, i3, 32 - i4);
            objArrCopyOf[31] = anonymousClass1.getValue();
            anonymousClass1.$anim = objArr[i3];
            return objArrCopyOf;
        }
        int iRootSize = objArr[31] == null ? 31 & ((rootSize() - 1) >> i) : 31;
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, 32);
        int i5 = i - 5;
        int i6 = i3 + 1;
        if (i6 <= iRootSize) {
            while (true) {
                objArrCopyOf2[iRootSize] = removeFromRootAt((Object[]) objArrCopyOf2[iRootSize], i5, 0, anonymousClass1);
                if (iRootSize == i6) {
                    break;
                }
                iRootSize--;
            }
        }
        objArrCopyOf2[i3] = removeFromRootAt((Object[]) objArrCopyOf2[i3], i5, i2, anonymousClass1);
        return objArrCopyOf2;
    }

    public final AbstractPersistentList removeFromTailAt(Object[] objArr, int i, int i2, int i3) {
        int i4 = this.size - i;
        if (i4 == 1) {
            if (i2 == 0) {
                if (objArr.length == 33) {
                    objArr = Arrays.copyOf(objArr, 32);
                }
                return new SmallPersistentVector(objArr);
            }
            VectorizedFloatAnimationSpec.AnonymousClass1 anonymousClass1 = new VectorizedFloatAnimationSpec.AnonymousClass1(2, (Object) null);
            Object[] objArrPullLastBuffer = pullLastBuffer(objArr, i2, i - 1, anonymousClass1);
            Object[] objArr2 = (Object[]) anonymousClass1.getValue();
            return objArrPullLastBuffer[1] == null ? new PersistentVector((Object[]) objArrPullLastBuffer[0], objArr2, i, i2 - 5) : new PersistentVector(objArrPullLastBuffer, objArr2, i, i2);
        }
        Object[] objArr3 = this.tail;
        Object[] objArrCopyOf = Arrays.copyOf(objArr3, 32);
        int i5 = i4 - 1;
        if (i3 < i5) {
            int i6 = i3 + 1;
            System.arraycopy(objArr3, i6, objArrCopyOf, i3, i4 - i6);
        }
        objArrCopyOf[i5] = null;
        return new PersistentVector(objArr, objArrCopyOf, (i + i4) - 1, i2);
    }

    public final int rootSize() {
        return (getSize() - 1) & (-32);
    }

    @Override // kotlin.collections.AbstractList, java.util.List, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList
    public final PersistentList set(int i, Object obj) {
        int i2 = this.size;
        ResultKt.checkElementIndex$runtime_release(i, i2);
        int iRootSize = rootSize();
        Object[] objArr = this.tail;
        Object[] objArr2 = this.root;
        int i3 = this.rootShift;
        if (iRootSize > i) {
            return new PersistentVector(setInRoot(i3, i, obj, objArr2), objArr, i2, i3);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 32);
        objArrCopyOf[i & 31] = obj;
        return new PersistentVector(objArr2, objArrCopyOf, i2, i3);
    }

    @Override // java.util.Collection, java.util.List, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList
    public final PersistentList add(Object obj) {
        int iRootSize = rootSize();
        int i = this.size;
        int i2 = i - iRootSize;
        Object[] objArr = this.tail;
        Object[] objArr2 = this.root;
        if (i2 < 32) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr, 32);
            objArrCopyOf[i2] = obj;
            return new PersistentVector(objArr2, objArrCopyOf, i + 1, this.rootShift);
        }
        Object[] objArr3 = new Object[32];
        objArr3[0] = obj;
        return pushFilledTail(objArr2, objArr, objArr3);
    }
}
