package kotlin.collections.builders;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.UInt;
import kotlin.UnsignedKt;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.jvm.internal.markers.KMutableMap;
import kotlin.ranges.IntProgressionIterator;
import kotlin.ranges.IntRange;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class MapBuilder implements Map, Serializable, KMutableMap {
    public MapBuilderKeys entriesView;
    public int[] hashArray;
    public int hashShift;
    public boolean isReadOnly;
    public Object[] keysArray;
    public MapBuilderKeys keysView;
    public int length;
    public int maxProbeDistance;
    public int[] presenceArray;
    public int size;
    public Object[] valuesArray;
    public MapBuilderValues valuesView;

    public final class EntryRef implements Map.Entry, KMutableMap.Entry {
        public final int index;
        public final MapBuilder map;

        public EntryRef(MapBuilder mapBuilder, int i) {
            this.map = mapBuilder;
            this.index = i;
        }

        @Override // java.util.Map.Entry
        public final boolean equals(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                if (UnsignedKt.areEqual(entry.getKey(), getKey()) && UnsignedKt.areEqual(entry.getValue(), getValue())) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.Map.Entry
        public final Object getKey() {
            return this.map.keysArray[this.index];
        }

        @Override // java.util.Map.Entry
        public final Object getValue() {
            return this.map.valuesArray[this.index];
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
            Object key = getKey();
            int iHashCode = key != null ? key.hashCode() : 0;
            Object value = getValue();
            return iHashCode ^ (value != null ? value.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public final Object setValue(Object obj) {
            MapBuilder mapBuilder = this.map;
            mapBuilder.checkIsMutable$kotlin_stdlib();
            Object[] objArrArrayOfUninitializedElements = mapBuilder.valuesArray;
            if (objArrArrayOfUninitializedElements == null) {
                objArrArrayOfUninitializedElements = Sui.arrayOfUninitializedElements(mapBuilder.keysArray.length);
                mapBuilder.valuesArray = objArrArrayOfUninitializedElements;
            }
            int i = this.index;
            Object obj2 = objArrArrayOfUninitializedElements[i];
            objArrArrayOfUninitializedElements[i] = obj;
            return obj2;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(getKey());
            sb.append('=');
            sb.append(getValue());
            return sb.toString();
        }
    }

    public abstract class Itr {
        public int index;
        public int lastIndex = -1;
        public final MapBuilder map;

        public Itr(MapBuilder mapBuilder) {
            this.map = mapBuilder;
            initNext$kotlin_stdlib();
        }

        public final boolean hasNext() {
            return this.index < this.map.length;
        }

        public final void initNext$kotlin_stdlib() {
            while (true) {
                int i = this.index;
                MapBuilder mapBuilder = this.map;
                if (i >= mapBuilder.length || mapBuilder.presenceArray[i] >= 0) {
                    return;
                } else {
                    this.index = i + 1;
                }
            }
        }

        public final void remove() {
            if (!(this.lastIndex != -1)) {
                throw new IllegalStateException("Call next() before removing element from the iterator.".toString());
            }
            MapBuilder mapBuilder = this.map;
            mapBuilder.checkIsMutable$kotlin_stdlib();
            mapBuilder.removeKeyAt(this.lastIndex);
            this.lastIndex = -1;
        }
    }

    public final class KeysItr extends Itr implements Iterator, KMappedMarker {
        public final /* synthetic */ int $r8$classId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public KeysItr(MapBuilder mapBuilder, int i) {
            super(mapBuilder);
            this.$r8$classId = i;
            if (i == 1) {
                super(mapBuilder);
            } else if (i != 2) {
            } else {
                super(mapBuilder);
            }
        }

        @Override // java.util.Iterator
        public final Object next() {
            int i = this.$r8$classId;
            MapBuilder mapBuilder = this.map;
            switch (i) {
                case 0:
                    int i2 = this.index;
                    if (i2 >= mapBuilder.length) {
                        throw new NoSuchElementException();
                    }
                    this.index = i2 + 1;
                    this.lastIndex = i2;
                    Object obj = mapBuilder.keysArray[i2];
                    initNext$kotlin_stdlib();
                    return obj;
                case 1:
                    int i3 = this.index;
                    if (i3 >= mapBuilder.length) {
                        throw new NoSuchElementException();
                    }
                    this.index = i3 + 1;
                    this.lastIndex = i3;
                    EntryRef entryRef = new EntryRef(mapBuilder, i3);
                    initNext$kotlin_stdlib();
                    return entryRef;
                default:
                    int i4 = this.index;
                    if (i4 >= mapBuilder.length) {
                        throw new NoSuchElementException();
                    }
                    this.index = i4 + 1;
                    this.lastIndex = i4;
                    Object obj2 = mapBuilder.valuesArray[i4];
                    initNext$kotlin_stdlib();
                    return obj2;
            }
        }
    }

    static {
        new UInt.Companion();
    }

    public MapBuilder() {
        Object[] objArrArrayOfUninitializedElements = Sui.arrayOfUninitializedElements(8);
        int iHighestOneBit = Integer.highestOneBit(24);
        this.keysArray = objArrArrayOfUninitializedElements;
        this.valuesArray = null;
        this.presenceArray = new int[8];
        this.hashArray = new int[iHighestOneBit];
        this.maxProbeDistance = 2;
        this.length = 0;
        this.hashShift = Integer.numberOfLeadingZeros(iHighestOneBit) + 1;
    }

    public final int addKey$kotlin_stdlib(Object obj) {
        checkIsMutable$kotlin_stdlib();
        while (true) {
            int iHash = hash(obj);
            int i = this.maxProbeDistance * 2;
            int length = this.hashArray.length / 2;
            if (i > length) {
                i = length;
            }
            int i2 = 0;
            while (true) {
                int[] iArr = this.hashArray;
                int i3 = iArr[iHash];
                if (i3 <= 0) {
                    int i4 = this.length;
                    Object[] objArr = this.keysArray;
                    if (i4 < objArr.length) {
                        int i5 = i4 + 1;
                        this.length = i5;
                        objArr[i4] = obj;
                        this.presenceArray[i4] = iHash;
                        iArr[iHash] = i5;
                        this.size++;
                        if (i2 > this.maxProbeDistance) {
                            this.maxProbeDistance = i2;
                        }
                        return i4;
                    }
                    ensureExtraCapacity(1);
                } else {
                    if (UnsignedKt.areEqual(this.keysArray[i3 - 1], obj)) {
                        return -i3;
                    }
                    i2++;
                    if (i2 > i) {
                        rehash(this.hashArray.length * 2);
                        break;
                    }
                    iHash = iHash == 0 ? this.hashArray.length - 1 : iHash - 1;
                }
            }
        }
    }

    public final void checkIsMutable$kotlin_stdlib() {
        if (this.isReadOnly) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final void clear() {
        checkIsMutable$kotlin_stdlib();
        IntProgressionIterator it = new IntRange(0, this.length - 1).iterator();
        while (it.hasNext) {
            int iNextInt = it.nextInt();
            int[] iArr = this.presenceArray;
            int i = iArr[iNextInt];
            if (i >= 0) {
                this.hashArray[i] = 0;
                iArr[iNextInt] = -1;
            }
        }
        Sui.resetRange(0, this.length, this.keysArray);
        Object[] objArr = this.valuesArray;
        if (objArr != null) {
            Sui.resetRange(0, this.length, objArr);
        }
        this.size = 0;
        this.length = 0;
    }

    public final boolean containsAllEntries$kotlin_stdlib(Collection collection) {
        for (Object obj : collection) {
            if (obj != null) {
                try {
                    Map.Entry entry = (Map.Entry) obj;
                    int iFindKey = findKey(entry.getKey());
                    if (!(iFindKey < 0 ? false : UnsignedKt.areEqual(this.valuesArray[iFindKey], entry.getValue()))) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return findKey(obj) >= 0;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        int i;
        int i2 = this.length;
        while (true) {
            i = -1;
            i2--;
            if (i2 >= 0) {
                if (this.presenceArray[i2] >= 0 && UnsignedKt.areEqual(this.valuesArray[i2], obj)) {
                    i = i2;
                    break;
                }
            } else {
                break;
            }
        }
        return i >= 0;
    }

    public final void ensureExtraCapacity(int i) {
        Object[] objArr = this.keysArray;
        int length = objArr.length;
        int i2 = this.length;
        int i3 = length - i2;
        int i4 = i2 - this.size;
        if (i3 < i && i3 + i4 >= i && i4 >= objArr.length / 4) {
            rehash(this.hashArray.length);
            return;
        }
        int i5 = i2 + i;
        if (i5 < 0) {
            throw new OutOfMemoryError();
        }
        if (i5 > objArr.length) {
            int length2 = (objArr.length * 3) / 2;
            if (i5 <= length2) {
                i5 = length2;
            }
            this.keysArray = Arrays.copyOf(objArr, i5);
            Object[] objArr2 = this.valuesArray;
            this.valuesArray = objArr2 != null ? Arrays.copyOf(objArr2, i5) : null;
            this.presenceArray = Arrays.copyOf(this.presenceArray, i5);
            int iHighestOneBit = Integer.highestOneBit((i5 >= 1 ? i5 : 1) * 3);
            if (iHighestOneBit > this.hashArray.length) {
                rehash(iHighestOneBit);
            }
        }
    }

    @Override // java.util.Map
    public final Set entrySet() {
        MapBuilderKeys mapBuilderKeys = this.entriesView;
        if (mapBuilderKeys != null) {
            return mapBuilderKeys;
        }
        MapBuilderKeys mapBuilderKeys2 = new MapBuilderKeys(this, 1);
        this.entriesView = mapBuilderKeys2;
        return mapBuilderKeys2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (this.size == map.size() && containsAllEntries$kotlin_stdlib(map.entrySet())) {
                return true;
            }
        }
        return false;
    }

    public final int findKey(Object obj) {
        int iHash = hash(obj);
        int i = this.maxProbeDistance;
        while (true) {
            int i2 = this.hashArray[iHash];
            if (i2 == 0) {
                return -1;
            }
            if (i2 > 0) {
                int i3 = i2 - 1;
                if (UnsignedKt.areEqual(this.keysArray[i3], obj)) {
                    return i3;
                }
            }
            i--;
            if (i < 0) {
                return -1;
            }
            iHash = iHash == 0 ? this.hashArray.length - 1 : iHash - 1;
        }
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        int iFindKey = findKey(obj);
        if (iFindKey < 0) {
            return null;
        }
        return this.valuesArray[iFindKey];
    }

    public final int hash(Object obj) {
        return ((obj != null ? obj.hashCode() : 0) * (-1640531527)) >>> this.hashShift;
    }

    @Override // java.util.Map
    public final int hashCode() {
        KeysItr keysItr = new KeysItr(this, 1);
        int i = 0;
        while (keysItr.hasNext()) {
            int i2 = keysItr.index;
            MapBuilder mapBuilder = keysItr.map;
            if (i2 >= mapBuilder.length) {
                throw new NoSuchElementException();
            }
            keysItr.index = i2 + 1;
            keysItr.lastIndex = i2;
            Object obj = mapBuilder.keysArray[i2];
            int iHashCode = obj != null ? obj.hashCode() : 0;
            Object obj2 = mapBuilder.valuesArray[keysItr.lastIndex];
            int iHashCode2 = obj2 != null ? obj2.hashCode() : 0;
            keysItr.initNext$kotlin_stdlib();
            i += iHashCode ^ iHashCode2;
        }
        return i;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.size == 0;
    }

    @Override // java.util.Map
    public final Set keySet() {
        MapBuilderKeys mapBuilderKeys = this.keysView;
        if (mapBuilderKeys != null) {
            return mapBuilderKeys;
        }
        MapBuilderKeys mapBuilderKeys2 = new MapBuilderKeys(this, 0);
        this.keysView = mapBuilderKeys2;
        return mapBuilderKeys2;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        checkIsMutable$kotlin_stdlib();
        int iAddKey$kotlin_stdlib = addKey$kotlin_stdlib(obj);
        Object[] objArrArrayOfUninitializedElements = this.valuesArray;
        if (objArrArrayOfUninitializedElements == null) {
            objArrArrayOfUninitializedElements = Sui.arrayOfUninitializedElements(this.keysArray.length);
            this.valuesArray = objArrArrayOfUninitializedElements;
        }
        if (iAddKey$kotlin_stdlib >= 0) {
            objArrArrayOfUninitializedElements[iAddKey$kotlin_stdlib] = obj2;
            return null;
        }
        int i = (-iAddKey$kotlin_stdlib) - 1;
        Object obj3 = objArrArrayOfUninitializedElements[i];
        objArrArrayOfUninitializedElements[i] = obj2;
        return obj3;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        checkIsMutable$kotlin_stdlib();
        Set<Map.Entry> setEntrySet = map.entrySet();
        if (setEntrySet.isEmpty()) {
            return;
        }
        ensureExtraCapacity(setEntrySet.size());
        for (Map.Entry entry : setEntrySet) {
            int iAddKey$kotlin_stdlib = addKey$kotlin_stdlib(entry.getKey());
            Object[] objArrArrayOfUninitializedElements = this.valuesArray;
            if (objArrArrayOfUninitializedElements == null) {
                objArrArrayOfUninitializedElements = Sui.arrayOfUninitializedElements(this.keysArray.length);
                this.valuesArray = objArrArrayOfUninitializedElements;
            }
            if (iAddKey$kotlin_stdlib >= 0) {
                objArrArrayOfUninitializedElements[iAddKey$kotlin_stdlib] = entry.getValue();
            } else {
                int i = (-iAddKey$kotlin_stdlib) - 1;
                if (!UnsignedKt.areEqual(entry.getValue(), objArrArrayOfUninitializedElements[i])) {
                    objArrArrayOfUninitializedElements[i] = entry.getValue();
                }
            }
        }
    }

    public final void rehash(int i) {
        boolean z;
        int i2;
        if (this.length > this.size) {
            Object[] objArr = this.valuesArray;
            int i3 = 0;
            int i4 = 0;
            while (true) {
                i2 = this.length;
                if (i3 >= i2) {
                    break;
                }
                if (this.presenceArray[i3] >= 0) {
                    Object[] objArr2 = this.keysArray;
                    objArr2[i4] = objArr2[i3];
                    if (objArr != null) {
                        objArr[i4] = objArr[i3];
                    }
                    i4++;
                }
                i3++;
            }
            Sui.resetRange(i4, i2, this.keysArray);
            if (objArr != null) {
                Sui.resetRange(i4, this.length, objArr);
            }
            this.length = i4;
        }
        int[] iArr = this.hashArray;
        if (i != iArr.length) {
            this.hashArray = new int[i];
            this.hashShift = Integer.numberOfLeadingZeros(i) + 1;
        } else {
            Arrays.fill(iArr, 0, iArr.length, 0);
        }
        int i5 = 0;
        while (i5 < this.length) {
            int i6 = i5 + 1;
            int iHash = hash(this.keysArray[i5]);
            int i7 = this.maxProbeDistance;
            while (true) {
                int[] iArr2 = this.hashArray;
                if (iArr2[iHash] == 0) {
                    iArr2[iHash] = i6;
                    this.presenceArray[i5] = iHash;
                    z = true;
                    break;
                } else {
                    i7--;
                    if (i7 < 0) {
                        z = false;
                        break;
                    }
                    iHash = iHash == 0 ? iArr2.length - 1 : iHash - 1;
                }
            }
            if (!z) {
                throw new IllegalStateException("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
            }
            i5 = i6;
        }
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        checkIsMutable$kotlin_stdlib();
        int iFindKey = findKey(obj);
        if (iFindKey < 0) {
            iFindKey = -1;
        } else {
            removeKeyAt(iFindKey);
        }
        if (iFindKey < 0) {
            return null;
        }
        Object[] objArr = this.valuesArray;
        Object obj2 = objArr[iFindKey];
        objArr[iFindKey] = null;
        return obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x005a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[LOOP:0: B:6:0x0019->B:30:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void removeKeyAt(int r12) {
        /*
            r11 = this;
            java.lang.Object[] r0 = r11.keysArray
            r1 = 0
            r0[r12] = r1
            int[] r0 = r11.presenceArray
            r0 = r0[r12]
            int r1 = r11.maxProbeDistance
            int r1 = r1 * 2
            int[] r2 = r11.hashArray
            int r2 = r2.length
            int r2 = r2 / 2
            if (r1 <= r2) goto L15
            r1 = r2
        L15:
            r2 = 0
            r3 = r1
            r4 = r2
            r1 = r0
        L19:
            int r5 = r0 + (-1)
            r6 = -1
            if (r0 != 0) goto L23
            int[] r0 = r11.hashArray
            int r0 = r0.length
            int r0 = r0 + r6
            goto L24
        L23:
            r0 = r5
        L24:
            int r4 = r4 + 1
            int r5 = r11.maxProbeDistance
            if (r4 <= r5) goto L2f
            int[] r0 = r11.hashArray
            r0[r1] = r2
            goto L5e
        L2f:
            int[] r5 = r11.hashArray
            r7 = r5[r0]
            if (r7 != 0) goto L38
            r5[r1] = r2
            goto L5e
        L38:
            if (r7 >= 0) goto L3d
            r5[r1] = r6
            goto L55
        L3d:
            java.lang.Object[] r5 = r11.keysArray
            int r8 = r7 + (-1)
            r5 = r5[r8]
            int r5 = r11.hash(r5)
            int r5 = r5 - r0
            int[] r9 = r11.hashArray
            int r10 = r9.length
            int r10 = r10 + r6
            r5 = r5 & r10
            if (r5 < r4) goto L57
            r9[r1] = r7
            int[] r4 = r11.presenceArray
            r4[r8] = r1
        L55:
            r1 = r0
            r4 = r2
        L57:
            int r3 = r3 + r6
            if (r3 >= 0) goto L19
            int[] r0 = r11.hashArray
            r0[r1] = r6
        L5e:
            int[] r0 = r11.presenceArray
            r0[r12] = r6
            int r12 = r11.size
            int r12 = r12 + r6
            r11.size = r12
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.builders.MapBuilder.removeKeyAt(int):void");
    }

    @Override // java.util.Map
    public final int size() {
        return this.size;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder((this.size * 3) + 2);
        sb.append("{");
        KeysItr keysItr = new KeysItr(this, 1);
        int i = 0;
        while (keysItr.hasNext()) {
            if (i > 0) {
                sb.append(", ");
            }
            int i2 = keysItr.index;
            MapBuilder mapBuilder = keysItr.map;
            if (i2 >= mapBuilder.length) {
                throw new NoSuchElementException();
            }
            keysItr.index = i2 + 1;
            keysItr.lastIndex = i2;
            Object obj = mapBuilder.keysArray[i2];
            if (UnsignedKt.areEqual(obj, mapBuilder)) {
                sb.append("(this Map)");
            } else {
                sb.append(obj);
            }
            sb.append('=');
            Object obj2 = mapBuilder.valuesArray[keysItr.lastIndex];
            if (UnsignedKt.areEqual(obj2, mapBuilder)) {
                sb.append("(this Map)");
            } else {
                sb.append(obj2);
            }
            keysItr.initNext$kotlin_stdlib();
            i++;
        }
        sb.append("}");
        return sb.toString();
    }

    @Override // java.util.Map
    public final Collection values() {
        MapBuilderValues mapBuilderValues = this.valuesView;
        if (mapBuilderValues != null) {
            return mapBuilderValues;
        }
        MapBuilderValues mapBuilderValues2 = new MapBuilderValues(this);
        this.valuesView = mapBuilderValues2;
        return mapBuilderValues2;
    }
}
