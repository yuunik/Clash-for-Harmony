package androidx.compose.foundation.lazy.grid;

import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.collections.EmptyMap;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
public final class LazyGridItemPlacementAnimator {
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

    public LazyGridItemPlacementAnimator(CoroutineScope coroutineScope, boolean z) {
        this.scope = coroutineScope;
        this.isVertical = z;
    }

    public final ItemInfo createItemInfo(LazyGridPositionedItem lazyGridPositionedItem, int i) {
        int iM464getYimpl;
        boolean z = lazyGridPositionedItem.isVertical;
        long j = lazyGridPositionedItem.size;
        int iM468getHeightimpl = z ? (int) (j >> 32) : IntSize.m468getHeightimpl(j);
        long j2 = lazyGridPositionedItem.offset;
        if (z) {
            int i2 = IntOffset.$r8$clinit;
            iM464getYimpl = (int) (j2 >> 32);
        } else {
            iM464getYimpl = IntOffset.m464getYimpl(j2);
        }
        ItemInfo itemInfo = new ItemInfo(iM468getHeightimpl, iM464getYimpl);
        long jM462copyiSbpLlY$default = this.isVertical ? IntOffset.m462copyiSbpLlY$default(0, i, 1, j2) : IntOffset.m462copyiSbpLlY$default(i, 0, 2, j2);
        List list = lazyGridPositionedItem.placeables;
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            ArrayList arrayList = itemInfo.placeables;
            Placeable placeable = (Placeable) list.get(i3);
            arrayList.add(new PlaceableInfo(z ? placeable.height : placeable.width, jM462copyiSbpLlY$default));
        }
        return itemInfo;
    }

    /* JADX INFO: renamed from: getMainAxis--gyyYBs, reason: not valid java name */
    public final int m68getMainAxisgyyYBs(long j) {
        if (this.isVertical) {
            return IntOffset.m464getYimpl(j);
        }
        int i = IntOffset.$r8$clinit;
        return (int) (j >> 32);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void startAnimationsIfNeeded(androidx.compose.foundation.lazy.grid.LazyGridPositionedItem r19, androidx.compose.foundation.lazy.grid.ItemInfo r20) {
        /*
            Method dump skipped, instruction units count: 216
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.grid.LazyGridItemPlacementAnimator.startAnimationsIfNeeded(androidx.compose.foundation.lazy.grid.LazyGridPositionedItem, androidx.compose.foundation.lazy.grid.ItemInfo):void");
    }
}
