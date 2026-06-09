package androidx.compose.runtime.collection;

import kotlin.io.FilesKt__UtilsKt;

/* JADX INFO: loaded from: classes.dex */
public final class IdentityArrayIntMap {
    public int size;
    public Object[] keys = new Object[4];
    public int[] values = new int[4];

    public final int add(int i, Object obj) {
        int i2;
        int i3 = this.size;
        if (i3 > 0) {
            int i4 = i3 - 1;
            int iIdentityHashCode = System.identityHashCode(obj);
            int i5 = 0;
            while (true) {
                if (i5 > i4) {
                    i2 = -(i5 + 1);
                    break;
                }
                i2 = (i5 + i4) >>> 1;
                Object obj2 = this.keys[i2];
                int iIdentityHashCode2 = System.identityHashCode(obj2);
                if (iIdentityHashCode2 < iIdentityHashCode) {
                    i5 = i2 + 1;
                } else if (iIdentityHashCode2 > iIdentityHashCode) {
                    i4 = i2 - 1;
                } else if (obj2 != obj) {
                    int i6 = i2 - 1;
                    while (-1 < i6) {
                        Object obj3 = this.keys[i6];
                        if (obj3 == obj) {
                            break;
                        }
                        if (System.identityHashCode(obj3) != iIdentityHashCode) {
                            break;
                        }
                        i6--;
                    }
                    i2++;
                    int i7 = this.size;
                    while (true) {
                        if (i2 < i7) {
                            Object obj4 = this.keys[i2];
                            if (obj4 == obj) {
                                break;
                            }
                            if (System.identityHashCode(obj4) != iIdentityHashCode) {
                                break;
                            }
                            i2++;
                        } else {
                            i2 = this.size;
                            break;
                        }
                    }
                    i6 = -(i2 + 1);
                    i2 = i6;
                }
            }
            if (i2 >= 0) {
                int[] iArr = this.values;
                int i8 = iArr[i2];
                iArr[i2] = i;
                return i8;
            }
        } else {
            i2 = -1;
        }
        int i9 = -(i2 + 1);
        int i10 = this.size;
        Object[] objArr = this.keys;
        if (i10 == objArr.length) {
            Object[] objArr2 = new Object[objArr.length * 2];
            int[] iArr2 = new int[objArr.length * 2];
            int i11 = i9 + 1;
            System.arraycopy(objArr, i9, objArr2, i11, i10 - i9);
            System.arraycopy(this.values, i9, iArr2, i11, this.size - i9);
            FilesKt__UtilsKt.copyInto$default(this.keys, objArr2, 0, i9, 6);
            FilesKt__UtilsKt.copyInto$default(this.values, iArr2, i9, 6);
            this.keys = objArr2;
            this.values = iArr2;
        } else {
            int i12 = i9 + 1;
            System.arraycopy(objArr, i9, objArr, i12, i10 - i9);
            int[] iArr3 = this.values;
            System.arraycopy(iArr3, i9, iArr3, i12, this.size - i9);
        }
        this.keys[i9] = obj;
        this.values[i9] = i;
        this.size++;
        return -1;
    }
}
