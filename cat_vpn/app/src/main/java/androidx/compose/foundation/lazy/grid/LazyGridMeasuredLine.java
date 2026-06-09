package androidx.compose.foundation.lazy.grid;

import androidx.compose.ui.unit.LayoutDirection;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class LazyGridMeasuredLine {
    public final int crossAxisSpacing;
    public final int index;
    public final boolean isVertical;
    public final LazyGridMeasuredItem[] items;
    public final LayoutDirection layoutDirection;
    public final int mainAxisSize;
    public final int mainAxisSizeWithSpacings;
    public final int mainAxisSpacing;
    public final int slotsPerLine;
    public final List spans;

    public LazyGridMeasuredLine(int i, LazyGridMeasuredItem[] lazyGridMeasuredItemArr, List list, boolean z, int i2, LayoutDirection layoutDirection, int i3, int i4) {
        this.index = i;
        this.items = lazyGridMeasuredItemArr;
        this.spans = list;
        this.isVertical = z;
        this.slotsPerLine = i2;
        this.layoutDirection = layoutDirection;
        this.mainAxisSpacing = i3;
        this.crossAxisSpacing = i4;
        int iMax = 0;
        for (LazyGridMeasuredItem lazyGridMeasuredItem : lazyGridMeasuredItemArr) {
            iMax = Math.max(iMax, lazyGridMeasuredItem.mainAxisSize);
        }
        this.mainAxisSize = iMax;
        int i5 = iMax + this.mainAxisSpacing;
        this.mainAxisSizeWithSpacings = i5 >= 0 ? i5 : 0;
    }

    public final ArrayList position(int i, int i2, int i3) {
        LazyGridMeasuredItem[] lazyGridMeasuredItemArr = this.items;
        ArrayList arrayList = new ArrayList(lazyGridMeasuredItemArr.length);
        int length = lazyGridMeasuredItemArr.length;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (i4 < length) {
            LazyGridMeasuredItem lazyGridMeasuredItem = lazyGridMeasuredItemArr[i4];
            int i8 = i5 + 1;
            int i9 = (int) ((GridItemSpan) this.spans.get(i5)).packedValue;
            int i10 = this.layoutDirection == LayoutDirection.Rtl ? (this.slotsPerLine - i6) - i9 : i6;
            int i11 = this.index;
            boolean z = this.isVertical;
            LazyGridPositionedItem lazyGridPositionedItemPosition = lazyGridMeasuredItem.position(i, i7, i2, i3, z ? i11 : i10, z ? i10 : i11);
            i7 += lazyGridMeasuredItem.crossAxisSize + this.crossAxisSpacing;
            i6 += i9;
            arrayList.add(lazyGridPositionedItemPosition);
            i4++;
            i5 = i8;
        }
        return arrayList;
    }
}
