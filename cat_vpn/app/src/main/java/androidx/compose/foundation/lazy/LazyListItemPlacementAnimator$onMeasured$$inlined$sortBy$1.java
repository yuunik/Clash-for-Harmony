package androidx.compose.foundation.lazy;

import androidx.compose.foundation.lazy.grid.LazyGridPositionedItem;
import java.util.Comparator;
import java.util.Map;
import kotlin.UnsignedKt;

/* JADX INFO: loaded from: classes.dex */
public final class LazyListItemPlacementAnimator$onMeasured$$inlined$sortBy$1 implements Comparator {
    public final /* synthetic */ Map $previousKeyToIndexMap$inlined;
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ LazyListItemPlacementAnimator$onMeasured$$inlined$sortBy$1(Map map, int i) {
        this.$r8$classId = i;
        this.$previousKeyToIndexMap$inlined = map;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i = this.$r8$classId;
        Map map = this.$previousKeyToIndexMap$inlined;
        switch (i) {
            case 0:
                return UnsignedKt.compareValues((Integer) map.get(((LazyListPositionedItem) obj).key), (Integer) map.get(((LazyListPositionedItem) obj2).key));
            case 1:
                return UnsignedKt.compareValues((Integer) map.get(((LazyListPositionedItem) obj2).key), (Integer) map.get(((LazyListPositionedItem) obj).key));
            case 2:
                return UnsignedKt.compareValues((Integer) map.get(((LazyGridPositionedItem) obj).key), (Integer) map.get(((LazyGridPositionedItem) obj2).key));
            default:
                return UnsignedKt.compareValues((Integer) map.get(((LazyGridPositionedItem) obj2).key), (Integer) map.get(((LazyGridPositionedItem) obj).key));
        }
    }
}
