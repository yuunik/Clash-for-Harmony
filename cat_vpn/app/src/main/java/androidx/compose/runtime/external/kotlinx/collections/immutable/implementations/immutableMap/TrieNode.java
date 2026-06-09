package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap;

import androidx.compose.ui.Alignment;
import java.util.Arrays;
import kotlin.UnsignedKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.ranges.IntProgression;
import okhttp3.ConnectionPool;
import okio.Utf8;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class TrieNode {
    public static final TrieNode EMPTY = new TrieNode(0, 0, new Object[0], null);
    public Object[] buffer;
    public int dataMap;
    public int nodeMap;
    public final Alignment.Companion ownedBy;

    public TrieNode(int i, int i2, Object[] objArr, Alignment.Companion companion) {
        this.dataMap = i;
        this.nodeMap = i2;
        this.ownedBy = companion;
        this.buffer = objArr;
    }

    public static TrieNode makeNode(int i, Object obj, Object obj2, int i2, Object obj3, Object obj4, int i3, Alignment.Companion companion) {
        if (i3 > 30) {
            return new TrieNode(0, 0, new Object[]{obj, obj2, obj3, obj4}, companion);
        }
        int i4 = (i >> i3) & 31;
        int i5 = (i2 >> i3) & 31;
        if (i4 == i5) {
            return new TrieNode(0, 1 << i4, new Object[]{makeNode(i, obj, obj2, i2, obj3, obj4, i3 + 5, companion)}, companion);
        }
        Object[] objArr = new Object[4];
        if (i4 < i5) {
            objArr[0] = obj;
            objArr[1] = obj2;
            objArr[2] = obj3;
            objArr[3] = obj4;
        } else {
            objArr[0] = obj3;
            objArr[1] = obj4;
            objArr[2] = obj;
            objArr[3] = obj2;
        }
        return new TrieNode((1 << i5) | (1 << i4), 0, objArr, companion);
    }

    public final Object[] bufferMoveEntryToNode(int i, int i2, int i3, Object obj, Object obj2, int i4, Alignment.Companion companion) {
        Object obj3 = this.buffer[i];
        TrieNode trieNodeMakeNode = makeNode(obj3 != null ? obj3.hashCode() : 0, obj3, valueAtKeyIndex(i), i3, obj, obj2, i4 + 5, companion);
        int iNodeIndex$runtime_release = nodeIndex$runtime_release(i2) + 1;
        Object[] objArr = this.buffer;
        int i5 = iNodeIndex$runtime_release - 2;
        Object[] objArr2 = new Object[(objArr.length - 2) + 1];
        FilesKt__UtilsKt.copyInto$default(objArr, objArr2, 0, i, 6);
        int i6 = i + 2;
        System.arraycopy(objArr, i6, objArr2, i, iNodeIndex$runtime_release - i6);
        objArr2[i5] = trieNodeMakeNode;
        System.arraycopy(objArr, iNodeIndex$runtime_release, objArr2, i5 + 1, objArr.length - iNodeIndex$runtime_release);
        return objArr2;
    }

    public final int calculateSize() {
        if (this.nodeMap == 0) {
            return this.buffer.length / 2;
        }
        int iBitCount = Integer.bitCount(this.dataMap);
        int length = this.buffer.length;
        for (int i = iBitCount * 2; i < length; i++) {
            iBitCount += nodeAtIndex$runtime_release(i).calculateSize();
        }
        return iBitCount;
    }

    public final boolean collisionContainsKey(Object obj) {
        IntProgression intProgressionStep = Utf8.step(Utf8.until(0, this.buffer.length), 2);
        int i = intProgressionStep.first;
        int i2 = intProgressionStep.last;
        int i3 = intProgressionStep.step;
        if ((i3 > 0 && i <= i2) || (i3 < 0 && i2 <= i)) {
            while (!UnsignedKt.areEqual(obj, this.buffer[i])) {
                if (i != i2) {
                    i += i3;
                }
            }
            return true;
        }
        return false;
    }

    public final boolean containsKey(int i, int i2, Object obj) {
        int i3 = 1 << ((i >> i2) & 31);
        if (hasEntryAt$runtime_release(i3)) {
            return UnsignedKt.areEqual(obj, this.buffer[entryKeyIndex$runtime_release(i3)]);
        }
        if (!hasNodeAt(i3)) {
            return false;
        }
        TrieNode trieNodeNodeAtIndex$runtime_release = nodeAtIndex$runtime_release(nodeIndex$runtime_release(i3));
        return i2 == 30 ? trieNodeNodeAtIndex$runtime_release.collisionContainsKey(obj) : trieNodeNodeAtIndex$runtime_release.containsKey(i, i2 + 5, obj);
    }

    public final boolean elementsIdentityEquals(TrieNode trieNode) {
        if (this == trieNode) {
            return true;
        }
        if (this.nodeMap != trieNode.nodeMap || this.dataMap != trieNode.dataMap) {
            return false;
        }
        int length = this.buffer.length;
        for (int i = 0; i < length; i++) {
            if (this.buffer[i] != trieNode.buffer[i]) {
                return false;
            }
        }
        return true;
    }

    public final int entryKeyIndex$runtime_release(int i) {
        return Integer.bitCount((i - 1) & this.dataMap) * 2;
    }

    public final Object get(int i, int i2, Object obj) {
        int i3 = 1 << ((i >> i2) & 31);
        if (hasEntryAt$runtime_release(i3)) {
            int iEntryKeyIndex$runtime_release = entryKeyIndex$runtime_release(i3);
            if (UnsignedKt.areEqual(obj, this.buffer[iEntryKeyIndex$runtime_release])) {
                return valueAtKeyIndex(iEntryKeyIndex$runtime_release);
            }
            return null;
        }
        if (!hasNodeAt(i3)) {
            return null;
        }
        TrieNode trieNodeNodeAtIndex$runtime_release = nodeAtIndex$runtime_release(nodeIndex$runtime_release(i3));
        if (i2 != 30) {
            return trieNodeNodeAtIndex$runtime_release.get(i, i2 + 5, obj);
        }
        IntProgression intProgressionStep = Utf8.step(Utf8.until(0, trieNodeNodeAtIndex$runtime_release.buffer.length), 2);
        int i4 = intProgressionStep.first;
        int i5 = intProgressionStep.last;
        int i6 = intProgressionStep.step;
        if ((i6 <= 0 || i4 > i5) && (i6 >= 0 || i5 > i4)) {
            return null;
        }
        while (!UnsignedKt.areEqual(obj, trieNodeNodeAtIndex$runtime_release.buffer[i4])) {
            if (i4 == i5) {
                return null;
            }
            i4 += i6;
        }
        return trieNodeNodeAtIndex$runtime_release.valueAtKeyIndex(i4);
    }

    public final boolean hasEntryAt$runtime_release(int i) {
        return (i & this.dataMap) != 0;
    }

    public final boolean hasNodeAt(int i) {
        return (i & this.nodeMap) != 0;
    }

    public final TrieNode mutableCollisionRemoveEntryAtIndex(int i, PersistentHashMapBuilder persistentHashMapBuilder) {
        persistentHashMapBuilder.setSize(persistentHashMapBuilder.size - 1);
        persistentHashMapBuilder.operationResult = valueAtKeyIndex(i);
        Object[] objArr = this.buffer;
        if (objArr.length == 2) {
            return null;
        }
        Alignment.Companion companion = persistentHashMapBuilder.ownership;
        Alignment.Companion companion2 = this.ownedBy;
        Object[] objArrAccess$removeEntryAtIndex = _UtilKt.access$removeEntryAtIndex(objArr, i);
        if (companion2 != companion) {
            return new TrieNode(0, 0, objArrAccess$removeEntryAtIndex, persistentHashMapBuilder.ownership);
        }
        this.buffer = objArrAccess$removeEntryAtIndex;
        return this;
    }

    public final TrieNode mutablePut(int i, Object obj, Object obj2, int i2, PersistentHashMapBuilder persistentHashMapBuilder) {
        TrieNode trieNodeMutablePut;
        int i3 = 1 << ((i >> i2) & 31);
        boolean zHasEntryAt$runtime_release = hasEntryAt$runtime_release(i3);
        Alignment.Companion companion = this.ownedBy;
        if (zHasEntryAt$runtime_release) {
            int iEntryKeyIndex$runtime_release = entryKeyIndex$runtime_release(i3);
            if (!UnsignedKt.areEqual(obj, this.buffer[iEntryKeyIndex$runtime_release])) {
                persistentHashMapBuilder.setSize(persistentHashMapBuilder.size + 1);
                Alignment.Companion companion2 = persistentHashMapBuilder.ownership;
                Object[] objArrBufferMoveEntryToNode = bufferMoveEntryToNode(iEntryKeyIndex$runtime_release, i3, i, obj, obj2, i2, companion2);
                if (companion != companion2) {
                    return new TrieNode(this.dataMap ^ i3, this.nodeMap | i3, objArrBufferMoveEntryToNode, companion2);
                }
                this.buffer = objArrBufferMoveEntryToNode;
                this.dataMap ^= i3;
                this.nodeMap |= i3;
                return this;
            }
            persistentHashMapBuilder.operationResult = valueAtKeyIndex(iEntryKeyIndex$runtime_release);
            if (valueAtKeyIndex(iEntryKeyIndex$runtime_release) == obj2) {
                return this;
            }
            if (companion == persistentHashMapBuilder.ownership) {
                this.buffer[iEntryKeyIndex$runtime_release + 1] = obj2;
                return this;
            }
            persistentHashMapBuilder.modCount++;
            Object[] objArr = this.buffer;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            objArrCopyOf[iEntryKeyIndex$runtime_release + 1] = obj2;
            return new TrieNode(this.dataMap, this.nodeMap, objArrCopyOf, persistentHashMapBuilder.ownership);
        }
        if (!hasNodeAt(i3)) {
            persistentHashMapBuilder.setSize(persistentHashMapBuilder.size + 1);
            Alignment.Companion companion3 = persistentHashMapBuilder.ownership;
            int iEntryKeyIndex$runtime_release2 = entryKeyIndex$runtime_release(i3);
            if (companion != companion3) {
                return new TrieNode(this.dataMap | i3, this.nodeMap, _UtilKt.access$insertEntryAtIndex(this.buffer, iEntryKeyIndex$runtime_release2, obj, obj2), companion3);
            }
            this.buffer = _UtilKt.access$insertEntryAtIndex(this.buffer, iEntryKeyIndex$runtime_release2, obj, obj2);
            this.dataMap |= i3;
            return this;
        }
        int iNodeIndex$runtime_release = nodeIndex$runtime_release(i3);
        TrieNode trieNodeNodeAtIndex$runtime_release = nodeAtIndex$runtime_release(iNodeIndex$runtime_release);
        if (i2 == 30) {
            IntProgression intProgressionStep = Utf8.step(Utf8.until(0, trieNodeNodeAtIndex$runtime_release.buffer.length), 2);
            int i4 = intProgressionStep.first;
            int i5 = intProgressionStep.last;
            int i6 = intProgressionStep.step;
            if ((i6 <= 0 || i4 > i5) && (i6 >= 0 || i5 > i4)) {
                persistentHashMapBuilder.setSize(persistentHashMapBuilder.size + 1);
                trieNodeMutablePut = new TrieNode(0, 0, _UtilKt.access$insertEntryAtIndex(trieNodeNodeAtIndex$runtime_release.buffer, 0, obj, obj2), persistentHashMapBuilder.ownership);
                break;
            }
            while (!UnsignedKt.areEqual(obj, trieNodeNodeAtIndex$runtime_release.buffer[i4])) {
                if (i4 == i5) {
                    persistentHashMapBuilder.setSize(persistentHashMapBuilder.size + 1);
                    trieNodeMutablePut = new TrieNode(0, 0, _UtilKt.access$insertEntryAtIndex(trieNodeNodeAtIndex$runtime_release.buffer, 0, obj, obj2), persistentHashMapBuilder.ownership);
                    break;
                }
                i4 += i6;
            }
            persistentHashMapBuilder.operationResult = trieNodeNodeAtIndex$runtime_release.valueAtKeyIndex(i4);
            if (trieNodeNodeAtIndex$runtime_release.ownedBy == persistentHashMapBuilder.ownership) {
                trieNodeNodeAtIndex$runtime_release.buffer[i4 + 1] = obj2;
                trieNodeMutablePut = trieNodeNodeAtIndex$runtime_release;
            } else {
                persistentHashMapBuilder.modCount++;
                Object[] objArr2 = trieNodeNodeAtIndex$runtime_release.buffer;
                Object[] objArrCopyOf2 = Arrays.copyOf(objArr2, objArr2.length);
                objArrCopyOf2[i4 + 1] = obj2;
                trieNodeMutablePut = new TrieNode(0, 0, objArrCopyOf2, persistentHashMapBuilder.ownership);
            }
        } else {
            trieNodeMutablePut = trieNodeNodeAtIndex$runtime_release.mutablePut(i, obj, obj2, i2 + 5, persistentHashMapBuilder);
        }
        return trieNodeNodeAtIndex$runtime_release == trieNodeMutablePut ? this : mutableUpdateNodeAtIndex(iNodeIndex$runtime_release, trieNodeMutablePut, persistentHashMapBuilder.ownership);
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x0184 A[PHI: r4 r11 r18
  0x0184: PHI (r4v23 androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode) = 
  (r4v21 androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode)
  (r4v27 androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode)
 binds: [B:76:0x0182, B:64:0x014d] A[DONT_GENERATE, DONT_INLINE]
  0x0184: PHI (r11v3 int) = (r11v2 int), (r11v6 int) binds: [B:76:0x0182, B:64:0x014d] A[DONT_GENERATE, DONT_INLINE]
  0x0184: PHI (r18v1 java.lang.Object[]) = (r18v0 java.lang.Object[]), (r18v5 java.lang.Object[]) binds: [B:76:0x0182, B:64:0x014d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode mutablePutAll(androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r29, int r30, androidx.compose.runtime.external.kotlinx.collections.immutable.internal.DeltaCounter r31, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder r32) {
        /*
            Method dump skipped, instruction units count: 581
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode.mutablePutAll(androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode, int, androidx.compose.runtime.external.kotlinx.collections.immutable.internal.DeltaCounter, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder):androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode");
    }

    public final TrieNode mutableRemove(int i, Object obj, int i2, PersistentHashMapBuilder persistentHashMapBuilder) {
        TrieNode trieNodeMutableRemove;
        TrieNode trieNode;
        int i3 = 1 << ((i >> i2) & 31);
        if (hasEntryAt$runtime_release(i3)) {
            int iEntryKeyIndex$runtime_release = entryKeyIndex$runtime_release(i3);
            return UnsignedKt.areEqual(obj, this.buffer[iEntryKeyIndex$runtime_release]) ? mutableRemoveEntryAtIndex(iEntryKeyIndex$runtime_release, i3, persistentHashMapBuilder) : this;
        }
        if (!hasNodeAt(i3)) {
            return this;
        }
        int iNodeIndex$runtime_release = nodeIndex$runtime_release(i3);
        TrieNode trieNodeNodeAtIndex$runtime_release = nodeAtIndex$runtime_release(iNodeIndex$runtime_release);
        if (i2 == 30) {
            IntProgression intProgressionStep = Utf8.step(Utf8.until(0, trieNodeNodeAtIndex$runtime_release.buffer.length), 2);
            int i4 = intProgressionStep.first;
            int i5 = intProgressionStep.last;
            int i6 = intProgressionStep.step;
            if ((i6 > 0 && i4 <= i5) || (i6 < 0 && i5 <= i4)) {
                while (!UnsignedKt.areEqual(obj, trieNodeNodeAtIndex$runtime_release.buffer[i4])) {
                    if (i4 != i5) {
                        i4 += i6;
                    }
                }
                trieNodeMutableRemove = trieNodeNodeAtIndex$runtime_release.mutableCollisionRemoveEntryAtIndex(i4, persistentHashMapBuilder);
            }
            trieNode = trieNodeNodeAtIndex$runtime_release;
            return mutableReplaceNode(trieNodeNodeAtIndex$runtime_release, trieNode, iNodeIndex$runtime_release, i3, persistentHashMapBuilder.ownership);
        }
        trieNodeMutableRemove = trieNodeNodeAtIndex$runtime_release.mutableRemove(i, obj, i2 + 5, persistentHashMapBuilder);
        trieNode = trieNodeMutableRemove;
        return mutableReplaceNode(trieNodeNodeAtIndex$runtime_release, trieNode, iNodeIndex$runtime_release, i3, persistentHashMapBuilder.ownership);
    }

    public final TrieNode mutableRemoveEntryAtIndex(int i, int i2, PersistentHashMapBuilder persistentHashMapBuilder) {
        persistentHashMapBuilder.setSize(persistentHashMapBuilder.size - 1);
        persistentHashMapBuilder.operationResult = valueAtKeyIndex(i);
        Object[] objArr = this.buffer;
        if (objArr.length == 2) {
            return null;
        }
        Alignment.Companion companion = persistentHashMapBuilder.ownership;
        Alignment.Companion companion2 = this.ownedBy;
        Object[] objArrAccess$removeEntryAtIndex = _UtilKt.access$removeEntryAtIndex(objArr, i);
        if (companion2 != companion) {
            return new TrieNode(i2 ^ this.dataMap, this.nodeMap, objArrAccess$removeEntryAtIndex, persistentHashMapBuilder.ownership);
        }
        this.buffer = objArrAccess$removeEntryAtIndex;
        this.dataMap ^= i2;
        return this;
    }

    public final TrieNode mutableReplaceNode(TrieNode trieNode, TrieNode trieNode2, int i, int i2, Alignment.Companion companion) {
        Alignment.Companion companion2 = this.ownedBy;
        if (trieNode2 == null) {
            Object[] objArr = this.buffer;
            if (objArr.length == 1) {
                return null;
            }
            Object[] objArr2 = new Object[objArr.length - 1];
            FilesKt__UtilsKt.copyInto$default(objArr, objArr2, 0, i, 6);
            int i3 = i + 1;
            System.arraycopy(objArr, i3, objArr2, i, objArr.length - i3);
            if (companion2 != companion) {
                return new TrieNode(this.dataMap, i2 ^ this.nodeMap, objArr2, companion);
            }
            this.buffer = objArr2;
            this.nodeMap ^= i2;
        } else if (companion2 == companion || trieNode != trieNode2) {
            return mutableUpdateNodeAtIndex(i, trieNode2, companion);
        }
        return this;
    }

    public final TrieNode mutableUpdateNodeAtIndex(int i, TrieNode trieNode, Alignment.Companion companion) {
        Object[] objArr = this.buffer;
        if (objArr.length == 1 && trieNode.buffer.length == 2 && trieNode.nodeMap == 0) {
            trieNode.dataMap = this.nodeMap;
            return trieNode;
        }
        if (this.ownedBy == companion) {
            objArr[i] = trieNode;
            return this;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        objArrCopyOf[i] = trieNode;
        return new TrieNode(this.dataMap, this.nodeMap, objArrCopyOf, companion);
    }

    public final TrieNode nodeAtIndex$runtime_release(int i) {
        return (TrieNode) this.buffer[i];
    }

    public final int nodeIndex$runtime_release(int i) {
        return (this.buffer.length - 1) - Integer.bitCount((i - 1) & this.nodeMap);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00c3 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final androidx.compose.ui.input.pointer.util.Vector put(java.lang.Object r12, int r13, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.Links r14, int r15) {
        /*
            Method dump skipped, instruction units count: 242
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode.put(java.lang.Object, int, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.Links, int):androidx.compose.ui.input.pointer.util.Vector");
    }

    public final TrieNode remove(int i, int i2, ConnectionPool connectionPool) {
        TrieNode trieNodeRemove;
        int i3 = 1 << ((i >> i2) & 31);
        if (hasEntryAt$runtime_release(i3)) {
            int iEntryKeyIndex$runtime_release = entryKeyIndex$runtime_release(i3);
            if (!UnsignedKt.areEqual(connectionPool, this.buffer[iEntryKeyIndex$runtime_release])) {
                return this;
            }
            Object[] objArr = this.buffer;
            if (objArr.length == 2) {
                return null;
            }
            return new TrieNode(this.dataMap ^ i3, this.nodeMap, _UtilKt.access$removeEntryAtIndex(objArr, iEntryKeyIndex$runtime_release), null);
        }
        if (!hasNodeAt(i3)) {
            return this;
        }
        int iNodeIndex$runtime_release = nodeIndex$runtime_release(i3);
        TrieNode trieNodeNodeAtIndex$runtime_release = nodeAtIndex$runtime_release(iNodeIndex$runtime_release);
        if (i2 == 30) {
            IntProgression intProgressionStep = Utf8.step(Utf8.until(0, trieNodeNodeAtIndex$runtime_release.buffer.length), 2);
            int i4 = intProgressionStep.first;
            int i5 = intProgressionStep.last;
            int i6 = intProgressionStep.step;
            if ((i6 <= 0 || i4 > i5) && (i6 >= 0 || i5 > i4)) {
                trieNodeRemove = trieNodeNodeAtIndex$runtime_release;
                break;
            }
            while (!UnsignedKt.areEqual(connectionPool, trieNodeNodeAtIndex$runtime_release.buffer[i4])) {
                if (i4 == i5) {
                    trieNodeRemove = trieNodeNodeAtIndex$runtime_release;
                    break;
                }
                i4 += i6;
            }
            Object[] objArr2 = trieNodeNodeAtIndex$runtime_release.buffer;
            trieNodeRemove = objArr2.length == 2 ? null : new TrieNode(0, 0, _UtilKt.access$removeEntryAtIndex(objArr2, i4), null);
        } else {
            trieNodeRemove = trieNodeNodeAtIndex$runtime_release.remove(i, i2 + 5, connectionPool);
        }
        if (trieNodeRemove != null) {
            return trieNodeNodeAtIndex$runtime_release != trieNodeRemove ? updateNodeAtIndex(iNodeIndex$runtime_release, i3, trieNodeRemove) : this;
        }
        Object[] objArr3 = this.buffer;
        if (objArr3.length == 1) {
            return null;
        }
        Object[] objArr4 = new Object[objArr3.length - 1];
        FilesKt__UtilsKt.copyInto$default(objArr3, objArr4, 0, iNodeIndex$runtime_release, 6);
        int i7 = iNodeIndex$runtime_release + 1;
        System.arraycopy(objArr3, i7, objArr4, iNodeIndex$runtime_release, objArr3.length - i7);
        return new TrieNode(this.dataMap, i3 ^ this.nodeMap, objArr4, null);
    }

    public final TrieNode updateNodeAtIndex(int i, int i2, TrieNode trieNode) {
        Object[] objArr = trieNode.buffer;
        if (objArr.length != 2 || trieNode.nodeMap != 0) {
            Object[] objArr2 = this.buffer;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length);
            objArrCopyOf[i] = trieNode;
            return new TrieNode(this.dataMap, this.nodeMap, objArrCopyOf, null);
        }
        if (this.buffer.length == 1) {
            trieNode.dataMap = this.nodeMap;
            return trieNode;
        }
        int iEntryKeyIndex$runtime_release = entryKeyIndex$runtime_release(i2);
        Object[] objArr3 = this.buffer;
        Object obj = objArr[0];
        Object obj2 = objArr[1];
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr3, objArr3.length + 1);
        int i3 = i + 1;
        System.arraycopy(objArrCopyOf2, i3, objArrCopyOf2, i + 2, objArr3.length - i3);
        System.arraycopy(objArrCopyOf2, iEntryKeyIndex$runtime_release, objArrCopyOf2, iEntryKeyIndex$runtime_release + 2, i - iEntryKeyIndex$runtime_release);
        objArrCopyOf2[iEntryKeyIndex$runtime_release] = obj;
        objArrCopyOf2[iEntryKeyIndex$runtime_release + 1] = obj2;
        return new TrieNode(this.dataMap ^ i2, i2 ^ this.nodeMap, objArrCopyOf2, null);
    }

    public final Object valueAtKeyIndex(int i) {
        return this.buffer[i + 1];
    }

    public final TrieNode mutableRemove(int i, Object obj, Object obj2, int i2, PersistentHashMapBuilder persistentHashMapBuilder) {
        TrieNode trieNodeMutableRemove;
        TrieNode trieNode;
        int i3 = 1 << ((i >> i2) & 31);
        if (hasEntryAt$runtime_release(i3)) {
            int iEntryKeyIndex$runtime_release = entryKeyIndex$runtime_release(i3);
            return (UnsignedKt.areEqual(obj, this.buffer[iEntryKeyIndex$runtime_release]) && UnsignedKt.areEqual(obj2, valueAtKeyIndex(iEntryKeyIndex$runtime_release))) ? mutableRemoveEntryAtIndex(iEntryKeyIndex$runtime_release, i3, persistentHashMapBuilder) : this;
        }
        if (!hasNodeAt(i3)) {
            return this;
        }
        int iNodeIndex$runtime_release = nodeIndex$runtime_release(i3);
        TrieNode trieNodeNodeAtIndex$runtime_release = nodeAtIndex$runtime_release(iNodeIndex$runtime_release);
        if (i2 == 30) {
            IntProgression intProgressionStep = Utf8.step(Utf8.until(0, trieNodeNodeAtIndex$runtime_release.buffer.length), 2);
            int i4 = intProgressionStep.first;
            int i5 = intProgressionStep.last;
            int i6 = intProgressionStep.step;
            if ((i6 > 0 && i4 <= i5) || (i6 < 0 && i5 <= i4)) {
                while (true) {
                    if (!UnsignedKt.areEqual(obj, trieNodeNodeAtIndex$runtime_release.buffer[i4]) || !UnsignedKt.areEqual(obj2, trieNodeNodeAtIndex$runtime_release.valueAtKeyIndex(i4))) {
                        if (i4 == i5) {
                            break;
                        }
                        i4 += i6;
                    } else {
                        trieNodeMutableRemove = trieNodeNodeAtIndex$runtime_release.mutableCollisionRemoveEntryAtIndex(i4, persistentHashMapBuilder);
                        break;
                    }
                }
            }
            trieNode = trieNodeNodeAtIndex$runtime_release;
            return mutableReplaceNode(trieNodeNodeAtIndex$runtime_release, trieNode, iNodeIndex$runtime_release, i3, persistentHashMapBuilder.ownership);
        }
        trieNodeMutableRemove = trieNodeNodeAtIndex$runtime_release.mutableRemove(i, obj, obj2, i2 + 5, persistentHashMapBuilder);
        trieNode = trieNodeMutableRemove;
        return mutableReplaceNode(trieNodeNodeAtIndex$runtime_release, trieNode, iNodeIndex$runtime_release, i3, persistentHashMapBuilder.ownership);
    }
}
