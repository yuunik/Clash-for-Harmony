package androidx.compose.runtime;

import _COROUTINE.ArtificialStackFrames;
import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import androidx.compose.ui.Alignment;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.UnsignedKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import okhttp3.CertificatePinner;
import okio.Utf8;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class SlotWriter {
    public ArrayList anchors;
    public boolean closed;
    public int currentGroup;
    public int currentGroupEnd;
    public int currentSlot;
    public int currentSlotEnd;
    public final IntStack endStack;
    public int groupGapLen;
    public int groupGapStart;
    public int[] groups;
    public int insertCount;
    public int nodeCount;
    public final IntStack nodeCountStack;
    public int parent;
    public CertificatePinner.Builder pendingRecalculateMarks;
    public Object[] slots;
    public int slotsGapLen;
    public int slotsGapOwner;
    public int slotsGapStart;
    public final IntStack startStack;
    public final SlotTable table;

    static {
        new Alignment.Companion();
    }

    public SlotWriter(SlotTable slotTable) {
        this.table = slotTable;
        int[] iArr = slotTable.groups;
        this.groups = iArr;
        Object[] objArr = slotTable.slots;
        this.slots = objArr;
        this.anchors = slotTable.anchors;
        int i = slotTable.groupsSize;
        this.groupGapStart = i;
        this.groupGapLen = (iArr.length / 5) - i;
        this.currentGroupEnd = i;
        int i2 = slotTable.slotsSize;
        this.slotsGapStart = i2;
        this.slotsGapLen = objArr.length - i2;
        this.slotsGapOwner = i;
        this.startStack = new IntStack();
        this.endStack = new IntStack();
        this.nodeCountStack = new IntStack();
        this.parent = -1;
    }

    public static void markGroup$default(SlotWriter slotWriter) {
        int i = slotWriter.parent;
        int iGroupIndexToAddress = slotWriter.groupIndexToAddress(i);
        int[] iArr = slotWriter.groups;
        int i2 = (iGroupIndexToAddress * 5) + 1;
        int i3 = iArr[i2];
        if ((i3 & 134217728) != 0) {
            return;
        }
        iArr[i2] = i3 | 134217728;
        if (_UtilKt.access$containsMark(iArr, iGroupIndexToAddress)) {
            return;
        }
        slotWriter.updateContainsMark(slotWriter.parent(i));
    }

    public final void advanceBy(int i) {
        if (!(i >= 0)) {
            Utf8.composeRuntimeError("Cannot seek backwards".toString());
            throw null;
        }
        if (!(this.insertCount <= 0)) {
            throw new IllegalStateException("Cannot call seek() while inserting".toString());
        }
        if (i == 0) {
            return;
        }
        int i2 = this.currentGroup + i;
        if (i2 >= this.parent && i2 <= this.currentGroupEnd) {
            this.currentGroup = i2;
            int iDataIndex = dataIndex(this.groups, groupIndexToAddress(i2));
            this.currentSlot = iDataIndex;
            this.currentSlotEnd = iDataIndex;
            return;
        }
        Utf8.composeRuntimeError(("Cannot seek outside the current group (" + this.parent + '-' + this.currentGroupEnd + ')').toString());
        throw null;
    }

    public final Anchor anchor(int i) {
        ArrayList arrayList = this.anchors;
        int iSearch = _UtilKt.search(arrayList, i, getSize$runtime_release());
        if (iSearch >= 0) {
            return (Anchor) arrayList.get(iSearch);
        }
        if (i > this.groupGapStart) {
            i = -(getSize$runtime_release() - i);
        }
        Anchor anchor = new Anchor(i);
        arrayList.add(-(iSearch + 1), anchor);
        return anchor;
    }

    public final int anchorIndex(Anchor anchor) {
        int i = anchor.location;
        return i < 0 ? i + getSize$runtime_release() : i;
    }

    public final int auxIndex(int[] iArr, int i) {
        return _UtilKt.countOneBits(iArr[(i * 5) + 1] >> 29) + dataIndex(iArr, i);
    }

    public final void beginInsert() {
        int i = this.insertCount;
        this.insertCount = i + 1;
        if (i == 0) {
            this.endStack.push(((this.groups.length / 5) - this.groupGapLen) - this.currentGroupEnd);
        }
    }

    public final void close() {
        this.closed = true;
        if (this.startStack.tos == 0) {
            moveGroupGapTo(getSize$runtime_release());
            moveSlotGapTo(this.slots.length - this.slotsGapLen, this.groupGapStart);
            recalculateMarks();
        }
        int[] iArr = this.groups;
        int i = this.groupGapStart;
        Object[] objArr = this.slots;
        int i2 = this.slotsGapStart;
        ArrayList arrayList = this.anchors;
        SlotTable slotTable = this.table;
        slotTable.getClass();
        if (!slotTable.writer) {
            throw new IllegalArgumentException("Unexpected writer close()".toString());
        }
        slotTable.writer = false;
        slotTable.groups = iArr;
        slotTable.groupsSize = i;
        slotTable.slots = objArr;
        slotTable.slotsSize = i2;
        slotTable.anchors = arrayList;
    }

    public final int dataIndex(int[] iArr, int i) {
        if (i >= this.groups.length / 5) {
            return this.slots.length - this.slotsGapLen;
        }
        int i2 = iArr[(i * 5) + 4];
        return i2 < 0 ? (this.slots.length - this.slotsGapLen) + i2 + 1 : i2;
    }

    public final int dataIndexToDataAddress(int i) {
        return i < this.slotsGapStart ? i : i + this.slotsGapLen;
    }

    public final void endGroup() {
        boolean z = this.insertCount > 0;
        int i = this.currentGroup;
        int i2 = this.currentGroupEnd;
        int i3 = this.parent;
        int iGroupIndexToAddress = groupIndexToAddress(i3);
        int i4 = this.nodeCount;
        int i5 = i - i3;
        boolean zAccess$isNode = _UtilKt.access$isNode(this.groups, iGroupIndexToAddress);
        IntStack intStack = this.nodeCountStack;
        if (z) {
            _UtilKt.access$updateGroupSize(this.groups, iGroupIndexToAddress, i5);
            _UtilKt.access$updateNodeCount(this.groups, iGroupIndexToAddress, i4);
            this.nodeCount = intStack.pop() + (zAccess$isNode ? 1 : i4);
            this.parent = parent(this.groups, i3);
            return;
        }
        if ((i != i2 ? 0 : 1) == 0) {
            Utf8.composeRuntimeError("Expected to be at the end of a group".toString());
            throw null;
        }
        int iAccess$groupSize = _UtilKt.access$groupSize(this.groups, iGroupIndexToAddress);
        int iAccess$nodeCount = _UtilKt.access$nodeCount(this.groups, iGroupIndexToAddress);
        _UtilKt.access$updateGroupSize(this.groups, iGroupIndexToAddress, i5);
        _UtilKt.access$updateNodeCount(this.groups, iGroupIndexToAddress, i4);
        int iPop = this.startStack.pop();
        this.currentGroupEnd = ((this.groups.length / 5) - this.groupGapLen) - this.endStack.pop();
        this.parent = iPop;
        int iParent = parent(this.groups, i3);
        int iPop2 = intStack.pop();
        this.nodeCount = iPop2;
        if (iParent == iPop) {
            this.nodeCount = iPop2 + (zAccess$isNode ? 0 : i4 - iAccess$nodeCount);
            return;
        }
        int i6 = i5 - iAccess$groupSize;
        int i7 = zAccess$isNode ? 0 : i4 - iAccess$nodeCount;
        if (i6 != 0 || i7 != 0) {
            while (iParent != 0 && iParent != iPop && (i7 != 0 || i6 != 0)) {
                int iGroupIndexToAddress2 = groupIndexToAddress(iParent);
                if (i6 != 0) {
                    _UtilKt.access$updateGroupSize(this.groups, iGroupIndexToAddress2, _UtilKt.access$groupSize(this.groups, iGroupIndexToAddress2) + i6);
                }
                if (i7 != 0) {
                    int[] iArr = this.groups;
                    _UtilKt.access$updateNodeCount(iArr, iGroupIndexToAddress2, _UtilKt.access$nodeCount(iArr, iGroupIndexToAddress2) + i7);
                }
                if (_UtilKt.access$isNode(this.groups, iGroupIndexToAddress2)) {
                    i7 = 0;
                }
                iParent = parent(this.groups, iParent);
            }
        }
        this.nodeCount += i7;
    }

    public final void endInsert() {
        int i = this.insertCount;
        if (!(i > 0)) {
            throw new IllegalStateException("Unbalanced begin/end insert".toString());
        }
        int i2 = i - 1;
        this.insertCount = i2;
        if (i2 == 0) {
            if (this.nodeCountStack.tos == this.startStack.tos) {
                this.currentGroupEnd = ((this.groups.length / 5) - this.groupGapLen) - this.endStack.pop();
            } else {
                Utf8.composeRuntimeError("startGroup/endGroup mismatch while inserting".toString());
                throw null;
            }
        }
    }

    public final void ensureStarted(int i) {
        if (!(this.insertCount <= 0)) {
            Utf8.composeRuntimeError("Cannot call ensureStarted() while inserting".toString());
            throw null;
        }
        int i2 = this.parent;
        if (i2 != i) {
            if (!(i >= i2 && i < this.currentGroupEnd)) {
                Utf8.composeRuntimeError(("Started group at " + i + " must be a subgroup of the group at " + i2).toString());
                throw null;
            }
            int i3 = this.currentGroup;
            int i4 = this.currentSlot;
            int i5 = this.currentSlotEnd;
            this.currentGroup = i;
            startGroup();
            this.currentGroup = i3;
            this.currentSlot = i4;
            this.currentSlotEnd = i5;
        }
    }

    public final void fixParentAnchorsFor(int i, int i2, int i3) {
        if (i >= this.groupGapStart) {
            i = -((getSize$runtime_release() - i) + 2);
        }
        while (i3 < i2) {
            this.groups[(groupIndexToAddress(i3) * 5) + 2] = i;
            int iAccess$groupSize = _UtilKt.access$groupSize(this.groups, groupIndexToAddress(i3)) + i3;
            fixParentAnchorsFor(i3, iAccess$groupSize, i3 + 1);
            i3 = iAccess$groupSize;
        }
    }

    public final int getSize$runtime_release() {
        return (this.groups.length / 5) - this.groupGapLen;
    }

    public final int groupIndexToAddress(int i) {
        return i < this.groupGapStart ? i : i + this.groupGapLen;
    }

    public final int groupSize(int i) {
        return _UtilKt.access$groupSize(this.groups, groupIndexToAddress(i));
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean indexInGroup(int r6, int r7) {
        /*
            r5 = this;
            int r0 = r5.parent
            r1 = 0
            if (r7 != r0) goto L8
            int r0 = r5.currentGroupEnd
            goto L3e
        L8:
            androidx.compose.runtime.IntStack r0 = r5.startStack
            int r2 = r0.tos
            if (r2 <= 0) goto L15
            int[] r3 = r0.slots
            int r4 = r2 + (-1)
            r3 = r3[r4]
            goto L16
        L15:
            r3 = r1
        L16:
            if (r7 <= r3) goto L19
            goto L29
        L19:
            r3 = r1
        L1a:
            if (r3 >= r2) goto L26
            int[] r4 = r0.slots
            r4 = r4[r3]
            if (r4 != r7) goto L23
            goto L27
        L23:
            int r3 = r3 + 1
            goto L1a
        L26:
            r3 = -1
        L27:
            if (r3 >= 0) goto L2f
        L29:
            int r0 = r5.groupSize(r7)
            int r0 = r0 + r7
            goto L3e
        L2f:
            int[] r0 = r5.groups
            int r0 = r0.length
            int r0 = r0 / 5
            int r2 = r5.groupGapLen
            int r0 = r0 - r2
            androidx.compose.runtime.IntStack r2 = r5.endStack
            int[] r2 = r2.slots
            r2 = r2[r3]
            int r0 = r0 - r2
        L3e:
            if (r6 <= r7) goto L43
            if (r6 >= r0) goto L43
            r1 = 1
        L43:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.SlotWriter.indexInGroup(int, int):boolean");
    }

    public final void insertGroups(int i) {
        if (i > 0) {
            int i2 = this.currentGroup;
            moveGroupGapTo(i2);
            int i3 = this.groupGapStart;
            int i4 = this.groupGapLen;
            int[] iArr = this.groups;
            int length = iArr.length / 5;
            int i5 = length - i4;
            if (i4 < i) {
                int iMax = Math.max(Math.max(length * 2, i5 + i), 32);
                int[] iArr2 = new int[iMax * 5];
                int i6 = iMax - i5;
                System.arraycopy(iArr, 0, iArr2, 0, (i3 * 5) - 0);
                int i7 = (i4 + i3) * 5;
                System.arraycopy(iArr, i7, iArr2, (i3 + i6) * 5, (length * 5) - i7);
                this.groups = iArr2;
                i4 = i6;
            }
            int i8 = this.currentGroupEnd;
            if (i8 >= i3) {
                this.currentGroupEnd = i8 + i;
            }
            int i9 = i3 + i;
            this.groupGapStart = i9;
            this.groupGapLen = i4 - i;
            int iDataIndex = i5 > 0 ? dataIndex(this.groups, groupIndexToAddress(i2 + i)) : 0;
            int i10 = this.slotsGapOwner >= i3 ? this.slotsGapStart : 0;
            int i11 = this.slotsGapLen;
            int length2 = this.slots.length;
            if (iDataIndex > i10) {
                iDataIndex = -(((length2 - i11) - iDataIndex) + 1);
            }
            for (int i12 = i3; i12 < i9; i12++) {
                this.groups[(i12 * 5) + 4] = iDataIndex;
            }
            int i13 = this.slotsGapOwner;
            if (i13 >= i3) {
                this.slotsGapOwner = i13 + i;
            }
        }
    }

    public final void insertSlots(int i, int i2) {
        if (i > 0) {
            moveSlotGapTo(this.currentSlot, i2);
            int i3 = this.slotsGapStart;
            int i4 = this.slotsGapLen;
            if (i4 < i) {
                Object[] objArr = this.slots;
                int length = objArr.length;
                int i5 = length - i4;
                int iMax = Math.max(Math.max(length * 2, i5 + i), 32);
                Object[] objArr2 = new Object[iMax];
                for (int i6 = 0; i6 < iMax; i6++) {
                    objArr2[i6] = null;
                }
                int i7 = iMax - i5;
                int i8 = i4 + i3;
                System.arraycopy(objArr, 0, objArr2, 0, i3 + 0);
                System.arraycopy(objArr, i8, objArr2, i3 + i7, length - i8);
                this.slots = objArr2;
                i4 = i7;
            }
            int i9 = this.currentSlotEnd;
            if (i9 >= i3) {
                this.currentSlotEnd = i9 + i;
            }
            this.slotsGapStart = i3 + i;
            this.slotsGapLen = i4 - i;
        }
    }

    public final boolean isNode(int i) {
        return _UtilKt.access$isNode(this.groups, groupIndexToAddress(i));
    }

    public final void moveFrom(SlotTable slotTable, int i) {
        Utf8.runtimeCheck(this.insertCount > 0);
        if (i != 0 || this.currentGroup != 0 || this.table.groupsSize != 0) {
            SlotWriter slotWriterOpenWriter = slotTable.openWriter();
            try {
                Alignment.Companion.access$moveGroup(slotWriterOpenWriter, i, this, true, true);
                return;
            } finally {
                slotWriterOpenWriter.close();
            }
        }
        int[] iArr = this.groups;
        Object[] objArr = this.slots;
        ArrayList arrayList = this.anchors;
        int[] iArr2 = slotTable.groups;
        int i2 = slotTable.groupsSize;
        Object[] objArr2 = slotTable.slots;
        int i3 = slotTable.slotsSize;
        this.groups = iArr2;
        this.slots = objArr2;
        this.anchors = slotTable.anchors;
        this.groupGapStart = i2;
        this.groupGapLen = (iArr2.length / 5) - i2;
        this.slotsGapStart = i3;
        this.slotsGapLen = objArr2.length - i3;
        this.slotsGapOwner = i2;
        slotTable.groups = iArr;
        slotTable.groupsSize = 0;
        slotTable.slots = objArr;
        slotTable.slotsSize = 0;
        slotTable.anchors = arrayList;
    }

    public final void moveGroupGapTo(int i) {
        Anchor anchor;
        int i2;
        Anchor anchor2;
        int i3;
        int i4;
        int i5 = this.groupGapLen;
        int i6 = this.groupGapStart;
        if (i6 != i) {
            if (!this.anchors.isEmpty()) {
                int length = (this.groups.length / 5) - this.groupGapLen;
                if (i6 < i) {
                    for (int iAccess$locationOf = _UtilKt.access$locationOf(this.anchors, i6, length); iAccess$locationOf < this.anchors.size() && (i3 = (anchor2 = (Anchor) this.anchors.get(iAccess$locationOf)).location) < 0 && (i4 = i3 + length) < i; iAccess$locationOf++) {
                        anchor2.location = i4;
                    }
                } else {
                    for (int iAccess$locationOf2 = _UtilKt.access$locationOf(this.anchors, i, length); iAccess$locationOf2 < this.anchors.size() && (i2 = (anchor = (Anchor) this.anchors.get(iAccess$locationOf2)).location) >= 0; iAccess$locationOf2++) {
                        anchor.location = -(length - i2);
                    }
                }
            }
            if (i5 > 0) {
                int[] iArr = this.groups;
                int i7 = i * 5;
                int i8 = i5 * 5;
                int i9 = i6 * 5;
                if (i < i6) {
                    System.arraycopy(iArr, i7, iArr, i8 + i7, i9 - i7);
                } else {
                    int i10 = i9 + i8;
                    System.arraycopy(iArr, i10, iArr, i9, (i7 + i8) - i10);
                }
            }
            if (i < i6) {
                i6 = i + i5;
            }
            int length2 = this.groups.length / 5;
            Utf8.runtimeCheck(i6 < length2);
            while (i6 < length2) {
                int i11 = (i6 * 5) + 2;
                int i12 = this.groups[i11];
                int size$runtime_release = i12 > -2 ? i12 : getSize$runtime_release() + i12 + 2;
                if (size$runtime_release >= i) {
                    size$runtime_release = -((getSize$runtime_release() - size$runtime_release) + 2);
                }
                if (size$runtime_release != i12) {
                    this.groups[i11] = size$runtime_release;
                }
                i6++;
                if (i6 == i) {
                    i6 += i5;
                }
            }
        }
        this.groupGapStart = i;
    }

    public final void moveSlotGapTo(int i, int i2) {
        int i3 = this.slotsGapLen;
        int i4 = this.slotsGapStart;
        int i5 = this.slotsGapOwner;
        if (i4 != i) {
            Object[] objArr = this.slots;
            if (i < i4) {
                System.arraycopy(objArr, i, objArr, i + i3, i4 - i);
            } else {
                int i6 = i4 + i3;
                System.arraycopy(objArr, i6, objArr, i4, (i + i3) - i6);
            }
            Arrays.fill(objArr, i, i + i3, (Object) null);
        }
        int iMin = Math.min(i2 + 1, getSize$runtime_release());
        if (i5 != iMin) {
            int length = this.slots.length - i3;
            if (iMin < i5) {
                int iGroupIndexToAddress = groupIndexToAddress(iMin);
                int iGroupIndexToAddress2 = groupIndexToAddress(i5);
                int i7 = this.groupGapStart;
                while (iGroupIndexToAddress < iGroupIndexToAddress2) {
                    int[] iArr = this.groups;
                    int i8 = (iGroupIndexToAddress * 5) + 4;
                    int i9 = iArr[i8];
                    if (!(i9 >= 0)) {
                        Utf8.composeRuntimeError("Unexpected anchor value, expected a positive anchor".toString());
                        throw null;
                    }
                    iArr[i8] = -((length - i9) + 1);
                    iGroupIndexToAddress++;
                    if (iGroupIndexToAddress == i7) {
                        iGroupIndexToAddress += this.groupGapLen;
                    }
                }
            } else {
                int iGroupIndexToAddress3 = groupIndexToAddress(i5);
                int iGroupIndexToAddress4 = groupIndexToAddress(iMin);
                while (iGroupIndexToAddress3 < iGroupIndexToAddress4) {
                    int[] iArr2 = this.groups;
                    int i10 = (iGroupIndexToAddress3 * 5) + 4;
                    int i11 = iArr2[i10];
                    if (!(i11 < 0)) {
                        Utf8.composeRuntimeError("Unexpected anchor value, expected a negative anchor".toString());
                        throw null;
                    }
                    iArr2[i10] = i11 + length + 1;
                    iGroupIndexToAddress3++;
                    if (iGroupIndexToAddress3 == this.groupGapStart) {
                        iGroupIndexToAddress3 += this.groupGapLen;
                    }
                }
            }
            this.slotsGapOwner = iMin;
        }
        this.slotsGapStart = i;
    }

    public final void moveTo(Anchor anchor, SlotWriter slotWriter) {
        Utf8.runtimeCheck(slotWriter.insertCount > 0);
        Utf8.runtimeCheck(this.insertCount == 0);
        Utf8.runtimeCheck(anchor.getValid());
        int iAnchorIndex = anchorIndex(anchor) + 1;
        int i = this.currentGroup;
        Utf8.runtimeCheck(i <= iAnchorIndex && iAnchorIndex < this.currentGroupEnd);
        int iParent = parent(iAnchorIndex);
        int iGroupSize = groupSize(iAnchorIndex);
        int iAccess$nodeCount = isNode(iAnchorIndex) ? 1 : _UtilKt.access$nodeCount(this.groups, groupIndexToAddress(iAnchorIndex));
        Alignment.Companion.access$moveGroup(this, iAnchorIndex, slotWriter, false, false);
        updateContainsMark(iParent);
        boolean z = iAccess$nodeCount > 0;
        while (iParent >= i) {
            int iGroupIndexToAddress = groupIndexToAddress(iParent);
            int[] iArr = this.groups;
            _UtilKt.access$updateGroupSize(iArr, iGroupIndexToAddress, _UtilKt.access$groupSize(iArr, iGroupIndexToAddress) - iGroupSize);
            if (z) {
                if (_UtilKt.access$isNode(this.groups, iGroupIndexToAddress)) {
                    z = false;
                } else {
                    int[] iArr2 = this.groups;
                    _UtilKt.access$updateNodeCount(iArr2, iGroupIndexToAddress, _UtilKt.access$nodeCount(iArr2, iGroupIndexToAddress) - iAccess$nodeCount);
                }
            }
            iParent = parent(iParent);
        }
        if (z) {
            Utf8.runtimeCheck(this.nodeCount >= iAccess$nodeCount);
            this.nodeCount -= iAccess$nodeCount;
        }
    }

    public final Object node(int i) {
        int iGroupIndexToAddress = groupIndexToAddress(i);
        if (_UtilKt.access$isNode(this.groups, iGroupIndexToAddress)) {
            return this.slots[dataIndexToDataAddress(dataIndex(this.groups, iGroupIndexToAddress))];
        }
        return null;
    }

    public final int parent(int i) {
        return parent(this.groups, i);
    }

    public final void recalculateMarks() {
        boolean z;
        CertificatePinner.Builder builder = this.pendingRecalculateMarks;
        if (builder != null) {
            while (!builder.pins.isEmpty()) {
                int iTakeMax = builder.takeMax();
                int iGroupIndexToAddress = groupIndexToAddress(iTakeMax);
                int iGroupSize = iTakeMax + 1;
                int iGroupSize2 = groupSize(iTakeMax) + iTakeMax;
                while (true) {
                    if (iGroupSize >= iGroupSize2) {
                        z = false;
                        break;
                    }
                    if ((this.groups[(groupIndexToAddress(iGroupSize) * 5) + 1] & 201326592) != 0) {
                        z = true;
                        break;
                    }
                    iGroupSize += groupSize(iGroupSize);
                }
                if (_UtilKt.access$containsMark(this.groups, iGroupIndexToAddress) != z) {
                    int[] iArr = this.groups;
                    int i = (iGroupIndexToAddress * 5) + 1;
                    if (z) {
                        iArr[i] = iArr[i] | 67108864;
                    } else {
                        iArr[i] = iArr[i] & (-67108865);
                    }
                    int iParent = parent(iTakeMax);
                    if (iParent >= 0) {
                        builder.add(iParent);
                    }
                }
            }
        }
    }

    public final boolean removeGroup() {
        if (!(this.insertCount == 0)) {
            Utf8.composeRuntimeError("Cannot remove group while inserting".toString());
            throw null;
        }
        int i = this.currentGroup;
        int i2 = this.currentSlot;
        int iSkipGroup = skipGroup();
        CertificatePinner.Builder builder = this.pendingRecalculateMarks;
        if (builder != null) {
            while (true) {
                List list = builder.pins;
                if (!(!list.isEmpty()) || ((Number) CollectionsKt___CollectionsKt.first(list)).intValue() < i) {
                    break;
                }
                builder.takeMax();
            }
        }
        boolean zRemoveGroups = removeGroups(i, this.currentGroup - i);
        removeSlots(i2, this.currentSlot - i2, i - 1);
        this.currentGroup = i;
        this.currentSlot = i2;
        this.nodeCount -= iSkipGroup;
        return zRemoveGroups;
    }

    public final boolean removeGroups(int i, int i2) {
        boolean z;
        boolean z2 = false;
        if (i2 <= 0) {
            return false;
        }
        ArrayList arrayList = this.anchors;
        moveGroupGapTo(i);
        if (!arrayList.isEmpty()) {
            int i3 = i2 + i;
            int iAccess$locationOf = _UtilKt.access$locationOf(this.anchors, i3, (this.groups.length / 5) - this.groupGapLen);
            if (iAccess$locationOf >= this.anchors.size()) {
                iAccess$locationOf--;
            }
            int i4 = iAccess$locationOf + 1;
            int i5 = 0;
            while (iAccess$locationOf >= 0) {
                Anchor anchor = (Anchor) this.anchors.get(iAccess$locationOf);
                int iAnchorIndex = anchorIndex(anchor);
                if (iAnchorIndex < i) {
                    break;
                }
                if (iAnchorIndex < i3) {
                    anchor.location = Integer.MIN_VALUE;
                    if (i5 == 0) {
                        i5 = iAccess$locationOf + 1;
                    }
                    i4 = iAccess$locationOf;
                }
                iAccess$locationOf--;
            }
            z = i4 < i5;
            if (z) {
                this.anchors.subList(i4, i5).clear();
            }
        } else {
            z = false;
        }
        this.groupGapStart = i;
        this.groupGapLen += i2;
        int i6 = this.slotsGapOwner;
        if (i6 > i) {
            this.slotsGapOwner = Math.max(i, i6 - i2);
        }
        int i7 = this.currentGroupEnd;
        if (i7 >= this.groupGapStart) {
            this.currentGroupEnd = i7 - i2;
        }
        int i8 = this.parent;
        if (i8 >= 0 && _UtilKt.access$containsMark(this.groups, groupIndexToAddress(i8))) {
            z2 = true;
        }
        if (z2) {
            updateContainsMark(this.parent);
        }
        return z;
    }

    public final void removeSlots(int i, int i2, int i3) {
        if (i2 > 0) {
            int i4 = this.slotsGapLen;
            int i5 = i + i2;
            moveSlotGapTo(i5, i3);
            this.slotsGapStart = i;
            this.slotsGapLen = i4 + i2;
            Arrays.fill(this.slots, i, i5, (Object) null);
            int i6 = this.currentSlotEnd;
            if (i6 >= i) {
                this.currentSlotEnd = i6 - i2;
            }
        }
    }

    public final Object set(int i, Object obj) {
        int iSlotIndex = slotIndex(this.groups, groupIndexToAddress(this.currentGroup));
        int i2 = iSlotIndex + i;
        if (!(i2 >= iSlotIndex && i2 < dataIndex(this.groups, groupIndexToAddress(this.currentGroup + 1)))) {
            StringBuilder sbM1m = _BOUNDARY$$ExternalSyntheticOutline0.m1m("Write to an invalid slot index ", i, " for group ");
            sbM1m.append(this.currentGroup);
            Utf8.composeRuntimeError(sbM1m.toString().toString());
            throw null;
        }
        int iDataIndexToDataAddress = dataIndexToDataAddress(i2);
        Object[] objArr = this.slots;
        Object obj2 = objArr[iDataIndexToDataAddress];
        objArr[iDataIndexToDataAddress] = obj;
        return obj2;
    }

    public final int skipGroup() {
        int iGroupIndexToAddress = groupIndexToAddress(this.currentGroup);
        int iAccess$groupSize = _UtilKt.access$groupSize(this.groups, iGroupIndexToAddress) + this.currentGroup;
        this.currentGroup = iAccess$groupSize;
        this.currentSlot = dataIndex(this.groups, groupIndexToAddress(iAccess$groupSize));
        if (_UtilKt.access$isNode(this.groups, iGroupIndexToAddress)) {
            return 1;
        }
        return _UtilKt.access$nodeCount(this.groups, iGroupIndexToAddress);
    }

    public final void skipToGroupEnd() {
        int i = this.currentGroupEnd;
        this.currentGroup = i;
        this.currentSlot = dataIndex(this.groups, groupIndexToAddress(i));
    }

    public final Object slot(int i, int i2) {
        int iSlotIndex = slotIndex(this.groups, groupIndexToAddress(i));
        int i3 = i2 + iSlotIndex;
        if (iSlotIndex <= i3 && i3 < dataIndex(this.groups, groupIndexToAddress(i + 1))) {
            return this.slots[dataIndexToDataAddress(i3)];
        }
        return Alignment.Companion.Empty;
    }

    public final int slotIndex(int[] iArr, int i) {
        if (i >= this.groups.length / 5) {
            return this.slots.length - this.slotsGapLen;
        }
        int iAccess$slotAnchor = _UtilKt.access$slotAnchor(iArr, i);
        return iAccess$slotAnchor < 0 ? (this.slots.length - this.slotsGapLen) + iAccess$slotAnchor + 1 : iAccess$slotAnchor;
    }

    public final void startGroup() {
        if (!(this.insertCount == 0)) {
            Utf8.composeRuntimeError("Key must be supplied when inserting".toString());
            throw null;
        }
        ArtificialStackFrames artificialStackFrames = Alignment.Companion.Empty;
        startGroup(0, artificialStackFrames, artificialStackFrames, false);
    }

    public final String toString() {
        return "SlotWriter(current = " + this.currentGroup + " end=" + this.currentGroupEnd + " size = " + getSize$runtime_release() + " gap=" + this.groupGapStart + '-' + (this.groupGapStart + this.groupGapLen) + ')';
    }

    public final void update(Object obj) {
        if (this.insertCount > 0) {
            insertSlots(1, this.parent);
        }
        Object[] objArr = this.slots;
        int i = this.currentSlot;
        this.currentSlot = i + 1;
        Object obj2 = objArr[dataIndexToDataAddress(i)];
        int i2 = this.currentSlot;
        if (i2 <= this.currentSlotEnd) {
            this.slots[dataIndexToDataAddress(i2 - 1)] = obj;
        } else {
            Utf8.composeRuntimeError("Writing to an invalid slot".toString());
            throw null;
        }
    }

    public final void updateAux(Object obj) {
        int iGroupIndexToAddress = groupIndexToAddress(this.currentGroup);
        if (_UtilKt.access$hasAux(this.groups, iGroupIndexToAddress)) {
            this.slots[dataIndexToDataAddress(auxIndex(this.groups, iGroupIndexToAddress))] = obj;
        } else {
            Utf8.composeRuntimeError("Updating the data of a group that was not created with a data slot".toString());
            throw null;
        }
    }

    public final void updateContainsMark(int i) {
        if (i >= 0) {
            CertificatePinner.Builder builder = this.pendingRecalculateMarks;
            if (builder == null) {
                builder = new CertificatePinner.Builder();
                this.pendingRecalculateMarks = builder;
            }
            builder.add(i);
        }
    }

    public final void updateNodeOfGroup(int i, Object obj) {
        int iGroupIndexToAddress = groupIndexToAddress(i);
        int[] iArr = this.groups;
        if (iGroupIndexToAddress < iArr.length && _UtilKt.access$isNode(iArr, iGroupIndexToAddress)) {
            this.slots[dataIndexToDataAddress(dataIndex(this.groups, iGroupIndexToAddress))] = obj;
            return;
        }
        Utf8.composeRuntimeError(("Updating the node of a group at " + i + " that was not created with as a node group").toString());
        throw null;
    }

    public final int parent(int[] iArr, int i) {
        int i2 = iArr[(groupIndexToAddress(i) * 5) + 2];
        return i2 > -2 ? i2 : getSize$runtime_release() + i2 + 2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void startGroup(int i, Object obj, Object obj2, boolean z) {
        int iAccess$groupSize;
        byte b = this.insertCount > 0;
        this.nodeCountStack.push(this.nodeCount);
        ArtificialStackFrames artificialStackFrames = Alignment.Companion.Empty;
        if (b == true) {
            insertGroups(1);
            int i2 = this.currentGroup;
            int iGroupIndexToAddress = groupIndexToAddress(i2);
            int i3 = obj != artificialStackFrames ? 1 : 0;
            int i4 = (z || obj2 == artificialStackFrames) ? 0 : 1;
            int[] iArr = this.groups;
            int i5 = this.parent;
            int i6 = this.currentSlot;
            int i7 = z ? 1073741824 : 0;
            int i8 = i3 != 0 ? 536870912 : 0;
            int i9 = i4 != 0 ? 268435456 : 0;
            int i10 = iGroupIndexToAddress * 5;
            iArr[i10 + 0] = i;
            iArr[i10 + 1] = i7 | i8 | i9;
            iArr[i10 + 2] = i5;
            iArr[i10 + 3] = 0;
            iArr[i10 + 4] = i6;
            this.currentSlotEnd = i6;
            int i11 = (z ? 1 : 0) + i3 + i4;
            if (i11 > 0) {
                insertSlots(i11, i2);
                Object[] objArr = this.slots;
                int i12 = this.currentSlot;
                if (z) {
                    objArr[i12] = obj2;
                    i12++;
                }
                if (i3 != 0) {
                    objArr[i12] = obj;
                    i12++;
                }
                if (i4 != 0) {
                    objArr[i12] = obj2;
                    i12++;
                }
                this.currentSlot = i12;
            }
            this.nodeCount = 0;
            iAccess$groupSize = i2 + 1;
            this.parent = i2;
            this.currentGroup = iAccess$groupSize;
        } else {
            this.startStack.push(this.parent);
            this.endStack.push(((this.groups.length / 5) - this.groupGapLen) - this.currentGroupEnd);
            int i13 = this.currentGroup;
            int iGroupIndexToAddress2 = groupIndexToAddress(i13);
            if (!UnsignedKt.areEqual(obj2, artificialStackFrames)) {
                if (z) {
                    updateNodeOfGroup(this.currentGroup, obj2);
                } else {
                    updateAux(obj2);
                }
            }
            this.currentSlot = slotIndex(this.groups, iGroupIndexToAddress2);
            this.currentSlotEnd = dataIndex(this.groups, groupIndexToAddress(this.currentGroup + 1));
            this.nodeCount = _UtilKt.access$nodeCount(this.groups, iGroupIndexToAddress2);
            this.parent = i13;
            this.currentGroup = i13 + 1;
            iAccess$groupSize = i13 + _UtilKt.access$groupSize(this.groups, iGroupIndexToAddress2);
        }
        this.currentGroupEnd = iAccess$groupSize;
    }
}
