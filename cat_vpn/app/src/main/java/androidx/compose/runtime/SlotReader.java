package androidx.compose.runtime;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import androidx.compose.ui.Alignment;
import java.util.ArrayList;
import okio.Utf8;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class SlotReader {
    public boolean closed;
    public int currentEnd;
    public int currentGroup;
    public int currentSlot;
    public int currentSlotEnd;
    public int emptyCount;
    public final int[] groups;
    public final int groupsSize;
    public int parent;
    public final Object[] slots;
    public final int slotsSize;
    public final SlotTable table;

    public SlotReader(SlotTable slotTable) {
        this.table = slotTable;
        this.groups = slotTable.groups;
        int i = slotTable.groupsSize;
        this.groupsSize = i;
        this.slots = slotTable.slots;
        this.slotsSize = slotTable.slotsSize;
        this.currentEnd = i;
        this.parent = -1;
    }

    public final Anchor anchor(int i) {
        ArrayList arrayList = this.table.anchors;
        int iSearch = _UtilKt.search(arrayList, i, this.groupsSize);
        if (iSearch >= 0) {
            return (Anchor) arrayList.get(iSearch);
        }
        Anchor anchor = new Anchor(i);
        arrayList.add(-(iSearch + 1), anchor);
        return anchor;
    }

    public final Object aux(int[] iArr, int i) {
        int iCountOneBits;
        if (!_UtilKt.access$hasAux(iArr, i)) {
            return Alignment.Companion.Empty;
        }
        int i2 = i * 5;
        if (i2 >= iArr.length) {
            iCountOneBits = iArr.length;
        } else {
            iCountOneBits = _UtilKt.countOneBits(iArr[i2 + 1] >> 29) + iArr[i2 + 4];
        }
        return this.slots[iCountOneBits];
    }

    public final void close() {
        this.closed = true;
        SlotTable slotTable = this.table;
        slotTable.getClass();
        int i = slotTable.readers;
        if (i > 0) {
            slotTable.readers = i - 1;
        } else {
            Utf8.composeRuntimeError("Unexpected reader close()".toString());
            throw null;
        }
    }

    public final void endGroup() {
        if (this.emptyCount == 0) {
            if (!(this.currentGroup == this.currentEnd)) {
                Utf8.composeRuntimeError("endGroup() not called at the end of a group".toString());
                throw null;
            }
            int i = (this.parent * 5) + 2;
            int[] iArr = this.groups;
            int i2 = iArr[i];
            this.parent = i2;
            this.currentEnd = i2 < 0 ? this.groupsSize : i2 + iArr[(i2 * 5) + 3];
        }
    }

    public final Object getGroupAux() {
        int i = this.currentGroup;
        if (i < this.currentEnd) {
            return aux(this.groups, i);
        }
        return 0;
    }

    public final int getGroupKey() {
        int i = this.currentGroup;
        if (i >= this.currentEnd) {
            return 0;
        }
        return this.groups[i * 5];
    }

    public final Object groupGet(int i, int i2) {
        int[] iArr = this.groups;
        int iAccess$slotAnchor = _UtilKt.access$slotAnchor(iArr, i);
        int i3 = i + 1;
        int i4 = iAccess$slotAnchor + i2;
        return i4 < (i3 < this.groupsSize ? iArr[(i3 * 5) + 4] : this.slotsSize) ? this.slots[i4] : Alignment.Companion.Empty;
    }

    public final int groupSize(int i) {
        return _UtilKt.access$groupSize(this.groups, i);
    }

    public final boolean isNode(int i) {
        return _UtilKt.access$isNode(this.groups, i);
    }

    public final Object node(int i) {
        int[] iArr = this.groups;
        if (!_UtilKt.access$isNode(iArr, i)) {
            return null;
        }
        if (!_UtilKt.access$isNode(iArr, i)) {
            return Alignment.Companion.Empty;
        }
        return this.slots[iArr[(i * 5) + 4]];
    }

    public final int nodeCount(int i) {
        return _UtilKt.access$nodeCount(this.groups, i);
    }

    public final Object objectKey(int[] iArr, int i) {
        int i2 = i * 5;
        int i3 = iArr[i2 + 1];
        if ((536870912 & i3) != 0) {
            return this.slots[_UtilKt.countOneBits(i3 >> 30) + iArr[i2 + 4]];
        }
        return null;
    }

    public final int parent(int i) {
        return this.groups[(i * 5) + 2];
    }

    public final void reposition(int i) {
        if (!(this.emptyCount == 0)) {
            Utf8.composeRuntimeError("Cannot reposition while in an empty region".toString());
            throw null;
        }
        this.currentGroup = i;
        int[] iArr = this.groups;
        int i2 = this.groupsSize;
        int i3 = i < i2 ? iArr[(i * 5) + 2] : -1;
        this.parent = i3;
        if (i3 < 0) {
            this.currentEnd = i2;
        } else {
            this.currentEnd = _UtilKt.access$groupSize(iArr, i3) + i3;
        }
        this.currentSlot = 0;
        this.currentSlotEnd = 0;
    }

    public final int skipGroup() {
        if (!(this.emptyCount == 0)) {
            Utf8.composeRuntimeError("Cannot skip while in an empty region".toString());
            throw null;
        }
        int i = this.currentGroup;
        int[] iArr = this.groups;
        int iAccess$nodeCount = _UtilKt.access$isNode(iArr, i) ? 1 : _UtilKt.access$nodeCount(iArr, this.currentGroup);
        int i2 = this.currentGroup;
        this.currentGroup = iArr[(i2 * 5) + 3] + i2;
        return iAccess$nodeCount;
    }

    public final void skipToGroupEnd() {
        if (this.emptyCount == 0) {
            this.currentGroup = this.currentEnd;
        } else {
            Utf8.composeRuntimeError("Cannot skip the enclosing group while in an empty region".toString());
            throw null;
        }
    }

    public final void startGroup() {
        if (this.emptyCount <= 0) {
            int i = this.currentGroup;
            int[] iArr = this.groups;
            if (!(iArr[(i * 5) + 2] == this.parent)) {
                throw new IllegalArgumentException("Invalid slot table detected".toString());
            }
            this.parent = i;
            this.currentEnd = iArr[(i * 5) + 3] + i;
            int i2 = i + 1;
            this.currentGroup = i2;
            this.currentSlot = _UtilKt.access$slotAnchor(iArr, i);
            this.currentSlotEnd = i >= this.groupsSize - 1 ? this.slotsSize : iArr[(i2 * 5) + 4];
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SlotReader(current=");
        sb.append(this.currentGroup);
        sb.append(", key=");
        sb.append(getGroupKey());
        sb.append(", parent=");
        sb.append(this.parent);
        sb.append(", end=");
        return _BOUNDARY$$ExternalSyntheticOutline0.m(sb, this.currentEnd, ')');
    }
}
