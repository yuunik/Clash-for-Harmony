package androidx.compose.foundation.lazy;

import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.IntOffset;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.collections.EmptyMap;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
public final class LazyListItemPlacementAnimator {
    public int firstVisibleIndex;
    public final boolean isVertical;
    public final CoroutineScope scope;
    public final LinkedHashMap keyToItemInfoMap = new LinkedHashMap();
    public Map keyToIndexMap = EmptyMap.INSTANCE;
    public final LinkedHashSet movingAwayKeys = new LinkedHashSet();
    public final ArrayList movingInFromStartBound = new ArrayList();
    public final ArrayList movingInFromEndBound = new ArrayList();
    public final ArrayList movingAwayToStartBound = new ArrayList();
    public final ArrayList movingAwayToEndBound = new ArrayList();

    public LazyListItemPlacementAnimator(CoroutineScope coroutineScope, boolean z) {
        this.scope = coroutineScope;
        this.isVertical = z;
    }

    public final ItemInfo createItemInfo(LazyListPositionedItem lazyListPositionedItem, int i) {
        int i2;
        int i3;
        int i4;
        ItemInfo itemInfo = new ItemInfo();
        int i5 = 0;
        long jM64getOffsetBjo55l4 = lazyListPositionedItem.m64getOffsetBjo55l4(0);
        if (this.isVertical) {
            i2 = i;
            i3 = 1;
            i4 = 0;
        } else {
            i2 = 0;
            i3 = 2;
            i4 = i;
        }
        long jM462copyiSbpLlY$default = IntOffset.m462copyiSbpLlY$default(i4, i2, i3, jM64getOffsetBjo55l4);
        List list = lazyListPositionedItem.wrappers;
        int size = list.size();
        while (i5 < size) {
            long jM64getOffsetBjo55l42 = lazyListPositionedItem.m64getOffsetBjo55l4(i5);
            long jIntOffset = ResultKt.IntOffset(((int) (jM64getOffsetBjo55l42 >> 32)) - ((int) (jM64getOffsetBjo55l4 >> 32)), IntOffset.m464getYimpl(jM64getOffsetBjo55l42) - IntOffset.m464getYimpl(jM64getOffsetBjo55l4));
            ArrayList arrayList = itemInfo.placeables;
            long j = jM64getOffsetBjo55l4;
            long jIntOffset2 = ResultKt.IntOffset(((int) (jM462copyiSbpLlY$default >> 32)) + ((int) (jIntOffset >> 32)), IntOffset.m464getYimpl(jIntOffset) + IntOffset.m464getYimpl(jM462copyiSbpLlY$default));
            Placeable placeable = ((LazyListPlaceableWrapper) list.get(i5)).placeable;
            arrayList.add(new PlaceableInfo(lazyListPositionedItem.isVertical ? placeable.height : placeable.width, jIntOffset2));
            i5++;
            jM64getOffsetBjo55l4 = j;
        }
        return itemInfo;
    }

    /* JADX INFO: renamed from: getMainAxis--gyyYBs, reason: not valid java name */
    public final int m63getMainAxisgyyYBs(long j) {
        if (this.isVertical) {
            return IntOffset.m464getYimpl(j);
        }
        int i = IntOffset.$r8$clinit;
        return (int) (j >> 32);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00d2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void startAnimationsIfNeeded(androidx.compose.foundation.lazy.LazyListPositionedItem r17, androidx.compose.foundation.lazy.ItemInfo r18) {
        /*
            Method dump skipped, instruction units count: 224
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.LazyListItemPlacementAnimator.startAnimationsIfNeeded(androidx.compose.foundation.lazy.LazyListPositionedItem, androidx.compose.foundation.lazy.ItemInfo):void");
    }
}
