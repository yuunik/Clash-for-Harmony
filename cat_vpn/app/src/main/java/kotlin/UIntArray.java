package kotlin;

import androidx.compose.runtime.collection.IdentityArraySet;
import java.util.Arrays;
import java.util.Collection;
import java.util.NoSuchElementException;
import kotlin.collections.AbstractList;
import kotlin.jvm.internal.markers.KMappedMarker;
import okio.Okio;

/* JADX INFO: loaded from: classes.dex */
public final class UIntArray implements Collection, KMappedMarker {
    public final int[] storage;

    public class Iterator implements java.util.Iterator, KMappedMarker {
        public final /* synthetic */ int $r8$classId;
        public final Object array;
        public int index;

        public /* synthetic */ Iterator(int i, Object obj) {
            this.$r8$classId = i;
            this.array = obj;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            int i = this.$r8$classId;
            Object obj = this.array;
            switch (i) {
                case 0:
                    if (this.index >= ((int[]) obj).length) {
                        break;
                    }
                    break;
                case 1:
                    if (this.index >= ((IdentityArraySet) obj).size) {
                        break;
                    }
                    break;
                case 2:
                    if (this.index >= ((byte[]) obj).length) {
                        break;
                    }
                    break;
                case 3:
                    if (this.index >= ((long[]) obj).length) {
                        break;
                    }
                    break;
                case 4:
                    if (this.index >= ((short[]) obj).length) {
                        break;
                    }
                    break;
                case 5:
                    if (this.index >= ((AbstractList) obj).getSize()) {
                        break;
                    }
                    break;
                default:
                    if (this.index >= ((Object[]) obj).length) {
                        break;
                    }
                    break;
            }
            return false;
        }

        @Override // java.util.Iterator
        public final Object next() {
            int i = this.$r8$classId;
            Object obj = this.array;
            switch (i) {
                case 0:
                    int i2 = this.index;
                    int[] iArr = (int[]) obj;
                    if (i2 >= iArr.length) {
                        throw new NoSuchElementException(String.valueOf(this.index));
                    }
                    this.index = i2 + 1;
                    return new UInt(iArr[i2]);
                case 1:
                    Object[] objArr = ((IdentityArraySet) obj).values;
                    int i3 = this.index;
                    this.index = i3 + 1;
                    return objArr[i3];
                case 2:
                    int i4 = this.index;
                    byte[] bArr = (byte[]) obj;
                    if (i4 >= bArr.length) {
                        throw new NoSuchElementException(String.valueOf(this.index));
                    }
                    this.index = i4 + 1;
                    return new UByte(bArr[i4]);
                case 3:
                    int i5 = this.index;
                    long[] jArr = (long[]) obj;
                    if (i5 >= jArr.length) {
                        throw new NoSuchElementException(String.valueOf(this.index));
                    }
                    this.index = i5 + 1;
                    return new ULong(jArr[i5]);
                case 4:
                    int i6 = this.index;
                    short[] sArr = (short[]) obj;
                    if (i6 >= sArr.length) {
                        throw new NoSuchElementException(String.valueOf(this.index));
                    }
                    this.index = i6 + 1;
                    return new UShort(sArr[i6]);
                case 5:
                    if (!hasNext()) {
                        throw new NoSuchElementException();
                    }
                    int i7 = this.index;
                    this.index = i7 + 1;
                    return ((AbstractList) obj).get(i7);
                default:
                    try {
                        int i8 = this.index;
                        this.index = i8 + 1;
                        return ((Object[]) obj)[i8];
                    } catch (ArrayIndexOutOfBoundsException e) {
                        this.index--;
                        throw new NoSuchElementException(e.getMessage());
                    }
            }
        }

        @Override // java.util.Iterator
        public final void remove() {
            switch (this.$r8$classId) {
                case 0:
                    throw new UnsupportedOperationException("Operation is not supported for read-only collection");
                case 1:
                    throw new UnsupportedOperationException("Operation is not supported for read-only collection");
                case 2:
                    throw new UnsupportedOperationException("Operation is not supported for read-only collection");
                case 3:
                    throw new UnsupportedOperationException("Operation is not supported for read-only collection");
                case 4:
                    throw new UnsupportedOperationException("Operation is not supported for read-only collection");
                case 5:
                    throw new UnsupportedOperationException("Operation is not supported for read-only collection");
                default:
                    throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            }
        }

        public Iterator(byte[] bArr) {
            this.$r8$classId = 2;
            this.array = bArr;
        }

        public Iterator(int[] iArr) {
            this.$r8$classId = 0;
            this.array = iArr;
        }

        public Iterator(long[] jArr) {
            this.$r8$classId = 3;
            this.array = jArr;
        }

        public Iterator(Object[] objArr) {
            this.$r8$classId = 6;
            this.array = objArr;
        }

        public Iterator(short[] sArr) {
            this.$r8$classId = 4;
            this.array = sArr;
        }
    }

    @Override // java.util.Collection
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        if (!(obj instanceof UInt)) {
            return false;
        }
        int i = ((UInt) obj).data;
        int[] iArr = this.storage;
        int length = iArr.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                i2 = -1;
                break;
            }
            if (i == iArr[i2]) {
                break;
            }
            i2++;
        }
        return i2 >= 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0037  */
    @Override // java.util.Collection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean containsAll(java.util.Collection r8) {
        /*
            r7 = this;
            boolean r0 = r8.isEmpty()
            r1 = 1
            if (r0 == 0) goto L8
            goto L3b
        L8:
            java.util.Iterator r8 = r8.iterator()
        Lc:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L3b
            java.lang.Object r0 = r8.next()
            boolean r2 = r0 instanceof kotlin.UInt
            r3 = 0
            if (r2 == 0) goto L37
            kotlin.UInt r0 = (kotlin.UInt) r0
            int r0 = r0.data
            int[] r2 = r7.storage
            int r4 = r2.length
            r5 = r3
        L23:
            if (r5 >= r4) goto L2d
            r6 = r2[r5]
            if (r0 != r6) goto L2a
            goto L2e
        L2a:
            int r5 = r5 + 1
            goto L23
        L2d:
            r5 = -1
        L2e:
            if (r5 < 0) goto L32
            r0 = r1
            goto L33
        L32:
            r0 = r3
        L33:
            if (r0 == 0) goto L37
            r0 = r1
            goto L38
        L37:
            r0 = r3
        L38:
            if (r0 != 0) goto Lc
            r1 = r3
        L3b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.UIntArray.containsAll(java.util.Collection):boolean");
    }

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (obj instanceof UIntArray) {
            return UnsignedKt.areEqual(this.storage, ((UIntArray) obj).storage);
        }
        return false;
    }

    @Override // java.util.Collection
    public final int hashCode() {
        return Arrays.hashCode(this.storage);
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.storage.length == 0;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final java.util.Iterator iterator() {
        return new Iterator(this.storage);
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final int size() {
        return this.storage.length;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        return Okio.toArray(this);
    }

    public final String toString() {
        return "UIntArray(storage=" + Arrays.toString(this.storage) + ')';
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return Okio.toArray(this, objArr);
    }
}
