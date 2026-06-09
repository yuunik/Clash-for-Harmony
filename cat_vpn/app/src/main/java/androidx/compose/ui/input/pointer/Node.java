package androidx.compose.ui.input.pointer;

import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.node.BackwardsCompatNode;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.node.PointerInputModifierNode;
import com.github.kr328.clash.misc.BugReportBuilder;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class Node extends NodeParent {
    public NodeCoordinator coordinates;
    public PointerEvent pointerEvent;
    public final PointerInputModifierNode pointerInputNode;
    public boolean wasIn;
    public final MutableVector pointerIds = new MutableVector(new PointerId[16]);
    public final LinkedHashMap relevantChanges = new LinkedHashMap();
    public boolean isIn = true;
    public boolean hasExited = true;

    public Node(PointerInputModifierNode pointerInputModifierNode) {
        this.pointerInputNode = pointerInputModifierNode;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x01f7 A[EDGE_INSN: B:105:0x01f7->B:106:0x01f8 BREAK  A[LOOP:4: B:99:0x01d9->B:103:0x01f2]] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01b2  */
    @Override // androidx.compose.ui.input.pointer.NodeParent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean buildCache(java.util.Map r34, androidx.compose.ui.layout.LayoutCoordinates r35, com.github.kr328.clash.misc.BugReportBuilder r36, boolean r37) {
        /*
            Method dump skipped, instruction units count: 513
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.input.pointer.Node.buildCache(java.util.Map, androidx.compose.ui.layout.LayoutCoordinates, com.github.kr328.clash.misc.BugReportBuilder, boolean):boolean");
    }

    @Override // androidx.compose.ui.input.pointer.NodeParent
    public final void cleanUpHits(BugReportBuilder bugReportBuilder) {
        super.cleanUpHits(bugReportBuilder);
        PointerEvent pointerEvent = this.pointerEvent;
        if (pointerEvent == null) {
            return;
        }
        this.wasIn = this.isIn;
        List list = pointerEvent.changes;
        int size = list.size();
        int i = 0;
        while (true) {
            boolean z = true;
            if (i >= size) {
                break;
            }
            PointerInputChange pointerInputChange = (PointerInputChange) list.get(i);
            boolean z2 = pointerInputChange.pressed;
            long j = pointerInputChange.id;
            if (z2 || (bugReportBuilder.m546issuesEnterExitEvent0FcD4WY(j) && this.isIn)) {
                z = false;
            }
            if (z) {
                this.pointerIds.remove(new PointerId(j));
            }
            i++;
        }
        this.isIn = false;
        this.hasExited = pointerEvent.type == 5;
    }

    @Override // androidx.compose.ui.input.pointer.NodeParent
    public final void dispatchCancel() {
        MutableVector mutableVector = this.children;
        int i = mutableVector.size;
        int i2 = 0;
        boolean z = true;
        if (i > 0) {
            Object[] objArr = mutableVector.content;
            int i3 = 0;
            do {
                ((Node) objArr[i3]).dispatchCancel();
                i3++;
            } while (i3 < i);
        }
        SuspendingPointerInputFilter suspendingPointerInputFilter = (SuspendingPointerInputFilter) ((PointerInputModifier) ((BackwardsCompatNode) this.pointerInputNode).element);
        PointerEvent pointerEvent = suspendingPointerInputFilter.lastPointerEvent;
        if (pointerEvent == null) {
            return;
        }
        List list = pointerEvent.changes;
        int size = list.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size) {
                break;
            }
            if (!(!((PointerInputChange) list.get(i4)).pressed)) {
                z = false;
                break;
            }
            i4++;
        }
        if (z) {
            return;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size2 = list.size();
        while (i2 < size2) {
            PointerInputChange pointerInputChange = (PointerInputChange) list.get(i2);
            long j = pointerInputChange.id;
            long j2 = pointerInputChange.position;
            long j3 = pointerInputChange.uptimeMillis;
            Float f = pointerInputChange._pressure;
            float fFloatValue = f != null ? f.floatValue() : 0.0f;
            long j4 = pointerInputChange.position;
            long j5 = pointerInputChange.uptimeMillis;
            boolean z2 = pointerInputChange.pressed;
            arrayList.add(new PointerInputChange(j, j3, j2, false, fFloatValue, j5, j4, z2, z2, 1, Offset.Zero));
            i2++;
            suspendingPointerInputFilter = suspendingPointerInputFilter;
        }
        SuspendingPointerInputFilter suspendingPointerInputFilter2 = suspendingPointerInputFilter;
        PointerEvent pointerEvent2 = new PointerEvent(arrayList, null);
        suspendingPointerInputFilter2.currentEvent = pointerEvent2;
        suspendingPointerInputFilter2.dispatchPointerEvent(pointerEvent2, PointerEventPass.Initial);
        suspendingPointerInputFilter2.dispatchPointerEvent(pointerEvent2, PointerEventPass.Main);
        suspendingPointerInputFilter2.dispatchPointerEvent(pointerEvent2, PointerEventPass.Final);
        suspendingPointerInputFilter2.lastPointerEvent = null;
    }

    @Override // androidx.compose.ui.input.pointer.NodeParent
    public final boolean dispatchFinalEventPass(BugReportBuilder bugReportBuilder) {
        MutableVector mutableVector;
        int i;
        LinkedHashMap linkedHashMap = this.relevantChanges;
        boolean z = false;
        int i2 = 0;
        z = false;
        if (!linkedHashMap.isEmpty()) {
            PointerInputModifierNode pointerInputModifierNode = this.pointerInputNode;
            if (Sui.isAttached(pointerInputModifierNode)) {
                ((BackwardsCompatNode) pointerInputModifierNode).m350onPointerEventH0pRuoY(this.pointerEvent, PointerEventPass.Final, this.coordinates.measuredSize);
                if (Sui.isAttached(pointerInputModifierNode) && (i = (mutableVector = this.children).size) > 0) {
                    Object[] objArr = mutableVector.content;
                    do {
                        ((Node) objArr[i2]).dispatchFinalEventPass(bugReportBuilder);
                        i2++;
                    } while (i2 < i);
                }
                z = true;
            }
        }
        cleanUpHits(bugReportBuilder);
        linkedHashMap.clear();
        this.coordinates = null;
        return z;
    }

    @Override // androidx.compose.ui.input.pointer.NodeParent
    public final boolean dispatchMainEventPass(Map map, LayoutCoordinates layoutCoordinates, BugReportBuilder bugReportBuilder, boolean z) {
        MutableVector mutableVector;
        int i;
        LinkedHashMap linkedHashMap = this.relevantChanges;
        int i2 = 0;
        if (linkedHashMap.isEmpty()) {
            return false;
        }
        PointerInputModifierNode pointerInputModifierNode = this.pointerInputNode;
        if (!Sui.isAttached(pointerInputModifierNode)) {
            return false;
        }
        PointerEvent pointerEvent = this.pointerEvent;
        long j = this.coordinates.measuredSize;
        BackwardsCompatNode backwardsCompatNode = (BackwardsCompatNode) pointerInputModifierNode;
        backwardsCompatNode.m350onPointerEventH0pRuoY(pointerEvent, PointerEventPass.Initial, j);
        if (Sui.isAttached(pointerInputModifierNode) && (i = (mutableVector = this.children).size) > 0) {
            Object[] objArr = mutableVector.content;
            do {
                ((Node) objArr[i2]).dispatchMainEventPass(linkedHashMap, this.coordinates, bugReportBuilder, z);
                i2++;
            } while (i2 < i);
        }
        if (Sui.isAttached(pointerInputModifierNode)) {
            backwardsCompatNode.m350onPointerEventH0pRuoY(pointerEvent, PointerEventPass.Main, j);
        }
        return true;
    }

    public final String toString() {
        return "Node(pointerInputFilter=" + this.pointerInputNode + ", children=" + this.children + ", pointerIds=" + this.pointerIds + ')';
    }
}
