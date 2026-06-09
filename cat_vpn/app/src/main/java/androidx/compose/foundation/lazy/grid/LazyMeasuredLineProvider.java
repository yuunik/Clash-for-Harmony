package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider;
import java.util.List;
import okhttp3.TlsVersion;

/* JADX INFO: loaded from: classes.dex */
public final class LazyMeasuredLineProvider {
    public final int crossAxisSpacing;
    public final int gridItemsCount;
    public final boolean isVertical;
    public final LazyMeasuredItemProvider measuredItemProvider;
    public final LazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredLineProvider$1 measuredLineFactory;
    public final List slotSizesSums;
    public final int spaceBetweenLines;
    public final LazyGridSpanLayoutProvider spanLayoutProvider;

    public LazyMeasuredLineProvider(boolean z, List list, int i, int i2, int i3, LazyMeasuredItemProvider lazyMeasuredItemProvider, LazyGridSpanLayoutProvider lazyGridSpanLayoutProvider, LazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredLineProvider$1 lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredLineProvider$1) {
        this.isVertical = z;
        this.slotSizesSums = list;
        this.crossAxisSpacing = i;
        this.gridItemsCount = i2;
        this.spaceBetweenLines = i3;
        this.measuredItemProvider = lazyMeasuredItemProvider;
        this.spanLayoutProvider = lazyGridSpanLayoutProvider;
        this.measuredLineFactory = lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredLineProvider$1;
    }

    /* JADX INFO: renamed from: childConstraints-JhjzzOo$foundation_release, reason: not valid java name */
    public final long m73childConstraintsJhjzzOo$foundation_release(int i, int i2) {
        List list = this.slotSizesSums;
        int iIntValue = ((i2 - 1) * this.crossAxisSpacing) + (((Number) list.get((i + i2) - 1)).intValue() - (i == 0 ? 0 : ((Number) list.get(i - 1)).intValue()));
        int i3 = iIntValue >= 0 ? iIntValue : 0;
        return this.isVertical ? TlsVersion.Companion.m593fixedWidthOenEA2s(i3) : TlsVersion.Companion.m592fixedHeightOenEA2s(i3);
    }

    /* JADX INFO: renamed from: getAndMeasure-bKFJvoY, reason: not valid java name */
    public final LazyGridMeasuredLine m74getAndMeasurebKFJvoY(int i) {
        LazyGridSpanLayoutProvider.LineConfiguration lineConfiguration = this.spanLayoutProvider.getLineConfiguration(i);
        List list = lineConfiguration.spans;
        int size = list.size();
        int i2 = lineConfiguration.firstItemIndex;
        int i3 = (size == 0 || i2 + size == this.gridItemsCount) ? 0 : this.spaceBetweenLines;
        LazyGridMeasuredItem[] lazyGridMeasuredItemArr = new LazyGridMeasuredItem[size];
        int i4 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            int i6 = (int) ((GridItemSpan) list.get(i5)).packedValue;
            long jM73childConstraintsJhjzzOo$foundation_release = m73childConstraintsJhjzzOo$foundation_release(i4, i6);
            i4 += i6;
            lazyGridMeasuredItemArr[i5] = this.measuredItemProvider.m72getAndMeasureednRnyU(i2 + i5, i3, jM73childConstraintsJhjzzOo$foundation_release);
        }
        List list2 = lineConfiguration.spans;
        LazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredLineProvider$1 lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredLineProvider$1 = this.measuredLineFactory;
        return new LazyGridMeasuredLine(i, lazyGridMeasuredItemArr, list2, lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredLineProvider$1.$isVertical, lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredLineProvider$1.$resolvedSlotSizesSums.size(), lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredLineProvider$1.$this_null.subcomposeMeasureScope.layoutDirection, i3, lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredLineProvider$1.$spaceBetweenSlots);
    }
}
