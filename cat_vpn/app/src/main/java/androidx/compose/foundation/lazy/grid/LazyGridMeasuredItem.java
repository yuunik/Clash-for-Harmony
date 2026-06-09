package androidx.compose.foundation.lazy.grid;

import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class LazyGridMeasuredItem {
    public final int afterContentPadding;
    public final int beforeContentPadding;
    public final int crossAxisSize;
    public final int index;
    public final boolean isVertical;
    public final Object key;
    public final LayoutDirection layoutDirection;
    public final int mainAxisSize;
    public final int mainAxisSizeWithSpacings;
    public final int mainAxisSpacing;
    public final List placeables;
    public final LazyGridItemPlacementAnimator placementAnimator;
    public final boolean reverseLayout;
    public final long visualOffset;

    public LazyGridMeasuredItem(int i, Object obj, boolean z, int i2, int i3, boolean z2, LayoutDirection layoutDirection, int i4, int i5, List list, LazyGridItemPlacementAnimator lazyGridItemPlacementAnimator, long j) {
        this.index = i;
        this.key = obj;
        this.isVertical = z;
        this.crossAxisSize = i2;
        this.mainAxisSpacing = i3;
        this.reverseLayout = z2;
        this.layoutDirection = layoutDirection;
        this.beforeContentPadding = i4;
        this.afterContentPadding = i5;
        this.placeables = list;
        this.placementAnimator = lazyGridItemPlacementAnimator;
        this.visualOffset = j;
        int size = list.size();
        int iMax = 0;
        for (int i6 = 0; i6 < size; i6++) {
            Placeable placeable = (Placeable) list.get(i6);
            iMax = Math.max(iMax, this.isVertical ? placeable.height : placeable.width);
        }
        this.mainAxisSize = iMax;
        int i7 = iMax + this.mainAxisSpacing;
        this.mainAxisSizeWithSpacings = i7 >= 0 ? i7 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final androidx.compose.foundation.lazy.grid.LazyGridPositionedItem position(int r23, int r24, int r25, int r26, int r27, int r28) {
        /*
            r22 = this;
            r0 = r22
            r1 = r23
            boolean r2 = r0.isVertical
            if (r2 == 0) goto Lb
            r19 = r26
            goto Ld
        Lb:
            r19 = r25
        Ld:
            if (r2 == 0) goto L12
            r3 = r25
            goto L14
        L12:
            r3 = r26
        L14:
            int r4 = r0.crossAxisSize
            if (r2 == 0) goto L22
            androidx.compose.ui.unit.LayoutDirection r5 = androidx.compose.ui.unit.LayoutDirection.Rtl
            androidx.compose.ui.unit.LayoutDirection r6 = r0.layoutDirection
            if (r6 != r5) goto L22
            int r3 = r3 - r24
            int r3 = r3 - r4
            goto L24
        L22:
            r3 = r24
        L24:
            androidx.compose.foundation.lazy.grid.LazyGridPositionedItem r21 = new androidx.compose.foundation.lazy.grid.LazyGridPositionedItem
            if (r2 == 0) goto L2d
            long r5 = kotlin.ResultKt.IntOffset(r3, r1)
            goto L31
        L2d:
            long r5 = kotlin.ResultKt.IntOffset(r1, r3)
        L31:
            int r1 = r0.index
            java.lang.Object r7 = r0.key
            int r3 = r0.mainAxisSize
            if (r2 == 0) goto L3e
            long r2 = kotlin.UnsignedKt.IntSize(r4, r3)
            goto L42
        L3e:
            long r2 = kotlin.UnsignedKt.IntSize(r3, r4)
        L42:
            r10 = r2
            int r2 = r0.beforeContentPadding
            int r12 = -r2
            int r2 = r0.afterContentPadding
            int r13 = r19 + r2
            boolean r14 = r0.isVertical
            java.util.List r15 = r0.placeables
            androidx.compose.foundation.lazy.grid.LazyGridItemPlacementAnimator r2 = r0.placementAnimator
            r16 = r2
            long r2 = r0.visualOffset
            r17 = r2
            boolean r2 = r0.reverseLayout
            r20 = r2
            r3 = r21
            r4 = r5
            r6 = r1
            r8 = r27
            r9 = r28
            r3.<init>(r4, r6, r7, r8, r9, r10, r12, r13, r14, r15, r16, r17, r19, r20)
            return r21
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem.position(int, int, int, int, int, int):androidx.compose.foundation.lazy.grid.LazyGridPositionedItem");
    }
}
