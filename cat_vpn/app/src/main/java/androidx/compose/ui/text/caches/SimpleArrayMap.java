package androidx.compose.ui.text.caches;

import androidx.compose.ui.ActualKt;
import java.util.Map;
import kotlin.UnsignedKt;

/* JADX INFO: loaded from: classes.dex */
public final class SimpleArrayMap {
    public int[] hashes = ActualKt.EMPTY_INTS;
    public Object[] keyValues = ActualKt.EMPTY_OBJECTS;
    public int _size = 0;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (!(obj instanceof SimpleArrayMap)) {
                if (!(obj instanceof Map) || this._size != ((Map) obj).size()) {
                    return false;
                }
                int i = this._size;
                for (int i2 = 0; i2 < i; i2++) {
                    Object[] objArr = this.keyValues;
                    int i3 = i2 << 1;
                    Object obj2 = objArr[i3];
                    Object obj3 = objArr[i3 + 1];
                    Object obj4 = ((Map) obj).get(obj2);
                    if (obj3 == null) {
                        if (obj4 != null || !((Map) obj).containsKey(obj2)) {
                            return false;
                        }
                    } else if (!UnsignedKt.areEqual(obj3, obj4)) {
                        return false;
                    }
                }
                return true;
            }
            SimpleArrayMap simpleArrayMap = (SimpleArrayMap) obj;
            int i4 = this._size;
            if (i4 != simpleArrayMap._size) {
                return false;
            }
            for (int i5 = 0; i5 < i4; i5++) {
                Object[] objArr2 = this.keyValues;
                int i6 = i5 << 1;
                Object obj5 = objArr2[i6];
                Object obj6 = objArr2[i6 + 1];
                int iIndexOfNull = obj5 == null ? simpleArrayMap.indexOfNull() : simpleArrayMap.indexOf(obj5.hashCode(), obj5);
                Object obj7 = iIndexOfNull >= 0 ? simpleArrayMap.keyValues[(iIndexOfNull << 1) + 1] : null;
                if (obj6 == null) {
                    if (obj7 == null) {
                        if (!((obj5 == null ? simpleArrayMap.indexOfNull() : simpleArrayMap.indexOf(obj5.hashCode(), obj5)) >= 0)) {
                        }
                    }
                    return false;
                }
                if (!UnsignedKt.areEqual(obj6, obj7)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    public final int hashCode() {
        int[] iArr = this.hashes;
        Object[] objArr = this.keyValues;
        int i = this._size;
        int i2 = 1;
        int i3 = 0;
        int iHashCode = 0;
        while (i3 < i) {
            Object obj = objArr[i2];
            iHashCode += (obj != null ? obj.hashCode() : 0) ^ iArr[i3];
            i3++;
            i2 += 2;
        }
        return iHashCode;
    }

    public final int indexOf(int i, Object obj) {
        int i2;
        int i3 = this._size;
        if (i3 == 0) {
            return -1;
        }
        int[] iArr = this.hashes;
        int i4 = i3 - 1;
        int i5 = 0;
        while (true) {
            if (i5 > i4) {
                i2 = ~i5;
                break;
            }
            i2 = (i5 + i4) >>> 1;
            int i6 = iArr[i2];
            if (i6 >= i) {
                if (i6 <= i) {
                    break;
                }
                i4 = i2 - 1;
            } else {
                i5 = i2 + 1;
            }
        }
        if (i2 < 0 || UnsignedKt.areEqual(obj, this.keyValues[i2 << 1])) {
            return i2;
        }
        int i7 = i2 + 1;
        while (i7 < i3 && this.hashes[i7] == i) {
            if (UnsignedKt.areEqual(obj, this.keyValues[i7 << 1])) {
                return i7;
            }
            i7++;
        }
        for (int i8 = i2 - 1; i8 >= 0 && this.hashes[i8] == i; i8--) {
            if (UnsignedKt.areEqual(obj, this.keyValues[i8 << 1])) {
                return i8;
            }
        }
        return ~i7;
    }

    public final int indexOfNull() {
        int i;
        int i2 = this._size;
        if (i2 == 0) {
            return -1;
        }
        int[] iArr = this.hashes;
        int i3 = i2 - 1;
        int i4 = 0;
        while (true) {
            if (i4 > i3) {
                i = ~i4;
                break;
            }
            i = (i4 + i3) >>> 1;
            int i5 = iArr[i];
            if (i5 >= 0) {
                if (i5 <= 0) {
                    break;
                }
                i3 = i - 1;
            } else {
                i4 = i + 1;
            }
        }
        if (i < 0 || this.keyValues[i << 1] == null) {
            return i;
        }
        int i6 = i + 1;
        while (i6 < i2 && this.hashes[i6] == 0) {
            if (this.keyValues[i6 << 1] == null) {
                return i6;
            }
            i6++;
        }
        for (int i7 = i - 1; i7 >= 0 && this.hashes[i7] == 0; i7--) {
            if (this.keyValues[i7 << 1] == null) {
                return i7;
            }
        }
        return ~i6;
    }

    public final String toString() {
        int i = this._size;
        if (i <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(i * 28);
        sb.append('{');
        int i2 = this._size;
        for (int i3 = 0; i3 < i2; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            int i4 = i3 << 1;
            Object obj = this.keyValues[i4];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            Object obj2 = this.keyValues[i4 + 1];
            if (obj2 != this) {
                sb.append(obj2);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
