package androidx.compose.runtime;

import androidx.compose.runtime.CompositionImpl;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import okio.Utf8;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class ComposerImpl$start$2 extends Lambda implements Function3 {
    public final /* synthetic */ int $currentRelativePosition;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ComposerImpl$start$2(int i, int i2) {
        super(3);
        this.$r8$classId = i2;
        this.$currentRelativePosition = i;
    }

    @Override // kotlin.jvm.functions.Function3
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        Unit unit = Unit.INSTANCE;
        switch (this.$r8$classId) {
            case 0:
                invoke((Applier) obj, (SlotWriter) obj2, (CompositionImpl.RememberEventDispatcher) obj3);
                break;
            case 1:
                invoke((Applier) obj, (SlotWriter) obj2, (CompositionImpl.RememberEventDispatcher) obj3);
                break;
            default:
                invoke((Applier) obj, (SlotWriter) obj2, (CompositionImpl.RememberEventDispatcher) obj3);
                break;
        }
        return unit;
    }

    public final void invoke(Applier applier, SlotWriter slotWriter, CompositionImpl.RememberEventDispatcher rememberEventDispatcher) {
        Anchor anchor;
        int iAnchorIndex;
        int i = this.$r8$classId;
        int i2 = this.$currentRelativePosition;
        switch (i) {
            case 0:
                if (!(slotWriter.insertCount == 0)) {
                    Utf8.composeRuntimeError("Cannot move a group while inserting".toString());
                    throw null;
                }
                if (!(i2 >= 0)) {
                    Utf8.composeRuntimeError("Parameter offset is out of bounds".toString());
                    throw null;
                }
                if (i2 == 0) {
                    return;
                }
                int i3 = slotWriter.currentGroup;
                int i4 = slotWriter.parent;
                int i5 = slotWriter.currentGroupEnd;
                int iAccess$groupSize = i3;
                while (i2 > 0) {
                    iAccess$groupSize += _UtilKt.access$groupSize(slotWriter.groups, slotWriter.groupIndexToAddress(iAccess$groupSize));
                    if (!(iAccess$groupSize <= i5)) {
                        Utf8.composeRuntimeError("Parameter offset is out of bounds".toString());
                        throw null;
                    }
                    i2--;
                }
                int iAccess$groupSize2 = _UtilKt.access$groupSize(slotWriter.groups, slotWriter.groupIndexToAddress(iAccess$groupSize));
                int i6 = slotWriter.currentSlot;
                int iDataIndex = slotWriter.dataIndex(slotWriter.groups, slotWriter.groupIndexToAddress(iAccess$groupSize));
                int i7 = iAccess$groupSize + iAccess$groupSize2;
                int iDataIndex2 = slotWriter.dataIndex(slotWriter.groups, slotWriter.groupIndexToAddress(i7));
                int i8 = iDataIndex2 - iDataIndex;
                slotWriter.insertSlots(i8, Math.max(slotWriter.currentGroup - 1, 0));
                slotWriter.insertGroups(iAccess$groupSize2);
                int[] iArr = slotWriter.groups;
                int iGroupIndexToAddress = slotWriter.groupIndexToAddress(i7) * 5;
                System.arraycopy(iArr, iGroupIndexToAddress, iArr, slotWriter.groupIndexToAddress(i3) * 5, ((iAccess$groupSize2 * 5) + iGroupIndexToAddress) - iGroupIndexToAddress);
                if (i8 > 0) {
                    Object[] objArr = slotWriter.slots;
                    int iDataIndexToDataAddress = slotWriter.dataIndexToDataAddress(iDataIndex + i8);
                    System.arraycopy(objArr, iDataIndexToDataAddress, objArr, i6, slotWriter.dataIndexToDataAddress(iDataIndex2 + i8) - iDataIndexToDataAddress);
                }
                int i9 = iDataIndex + i8;
                int i10 = i9 - i6;
                int i11 = slotWriter.slotsGapStart;
                int i12 = slotWriter.slotsGapLen;
                int length = slotWriter.slots.length;
                int i13 = slotWriter.slotsGapOwner;
                int i14 = i3 + iAccess$groupSize2;
                int i15 = i3;
                while (i15 < i14) {
                    int iGroupIndexToAddress2 = slotWriter.groupIndexToAddress(i15);
                    int i16 = i14;
                    int iDataIndex3 = slotWriter.dataIndex(iArr, iGroupIndexToAddress2) - i10;
                    int i17 = i10;
                    if (iDataIndex3 > (i13 < iGroupIndexToAddress2 ? 0 : i11)) {
                        iDataIndex3 = -(((length - i12) - iDataIndex3) + 1);
                    }
                    int i18 = slotWriter.slotsGapStart;
                    int i19 = i11;
                    int i20 = slotWriter.slotsGapLen;
                    int i21 = i12;
                    int length2 = slotWriter.slots.length;
                    if (iDataIndex3 > i18) {
                        iDataIndex3 = -(((length2 - i20) - iDataIndex3) + 1);
                    }
                    iArr[(iGroupIndexToAddress2 * 5) + 4] = iDataIndex3;
                    i15++;
                    i10 = i17;
                    i14 = i16;
                    i11 = i19;
                    i12 = i21;
                }
                int i22 = iAccess$groupSize2 + i7;
                int size$runtime_release = slotWriter.getSize$runtime_release();
                int iAccess$locationOf = _UtilKt.access$locationOf(slotWriter.anchors, i7, size$runtime_release);
                ArrayList arrayList = new ArrayList();
                if (iAccess$locationOf >= 0) {
                    while (iAccess$locationOf < slotWriter.anchors.size() && (iAnchorIndex = slotWriter.anchorIndex((anchor = (Anchor) slotWriter.anchors.get(iAccess$locationOf)))) >= i7 && iAnchorIndex < i22) {
                        arrayList.add(anchor);
                        slotWriter.anchors.remove(iAccess$locationOf);
                    }
                }
                int i23 = i3 - i7;
                int size = arrayList.size();
                for (int i24 = 0; i24 < size; i24++) {
                    Anchor anchor2 = (Anchor) arrayList.get(i24);
                    int iAnchorIndex2 = slotWriter.anchorIndex(anchor2) + i23;
                    if (iAnchorIndex2 >= slotWriter.groupGapStart) {
                        anchor2.location = -(size$runtime_release - iAnchorIndex2);
                    } else {
                        anchor2.location = iAnchorIndex2;
                    }
                    slotWriter.anchors.add(_UtilKt.access$locationOf(slotWriter.anchors, iAnchorIndex2, size$runtime_release), anchor2);
                }
                if (!(!slotWriter.removeGroups(i7, iAccess$groupSize2))) {
                    Utf8.composeRuntimeError("Unexpectedly removed anchors".toString());
                    throw null;
                }
                slotWriter.fixParentAnchorsFor(i4, slotWriter.currentGroupEnd, i3);
                if (i8 > 0) {
                    slotWriter.removeSlots(i9, i8, i7 - 1);
                    return;
                }
                return;
            case 1:
                slotWriter.advanceBy(i2);
                return;
            default:
                for (int i25 = 0; i25 < i2; i25++) {
                    applier.up();
                }
                return;
        }
    }
}
