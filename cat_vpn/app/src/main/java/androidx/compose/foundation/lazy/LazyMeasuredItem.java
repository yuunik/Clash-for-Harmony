package androidx.compose.foundation.lazy;

import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;

/* JADX INFO: loaded from: classes.dex */
public final class LazyMeasuredItem {
    public final int afterContentPadding;
    public final int beforeContentPadding;
    public final int crossAxisSize;
    public final Alignment.Horizontal horizontalAlignment;
    public final int index;
    public final boolean isVertical;
    public final Object key;
    public final LayoutDirection layoutDirection;
    public final List placeables;
    public final LazyListItemPlacementAnimator placementAnimator;
    public final boolean reverseLayout;
    public final int size;
    public final int sizeWithSpacings;
    public final int spacing;
    public final Alignment.Vertical verticalAlignment;
    public final long visualOffset;

    public LazyMeasuredItem(int i, List list, boolean z, Alignment.Horizontal horizontal, Alignment.Vertical vertical, LayoutDirection layoutDirection, boolean z2, int i2, int i3, LazyListItemPlacementAnimator lazyListItemPlacementAnimator, int i4, long j, Object obj) {
        this.index = i;
        this.placeables = list;
        this.isVertical = z;
        this.horizontalAlignment = horizontal;
        this.verticalAlignment = vertical;
        this.layoutDirection = layoutDirection;
        this.reverseLayout = z2;
        this.beforeContentPadding = i2;
        this.afterContentPadding = i3;
        this.placementAnimator = lazyListItemPlacementAnimator;
        this.spacing = i4;
        this.visualOffset = j;
        this.key = obj;
        int size = list.size();
        int i5 = 0;
        int iMax = 0;
        for (int i6 = 0; i6 < size; i6++) {
            Placeable placeable = (Placeable) list.get(i6);
            boolean z3 = this.isVertical;
            i5 += z3 ? placeable.height : placeable.width;
            iMax = Math.max(iMax, !z3 ? placeable.height : placeable.width);
        }
        this.size = i5;
        int i7 = i5 + this.spacing;
        this.sizeWithSpacings = i7 >= 0 ? i7 : 0;
        this.crossAxisSize = iMax;
    }

    public final LazyListPositionedItem position(int i, int i2, int i3) {
        long jIntOffset;
        ArrayList arrayList = new ArrayList();
        boolean z = this.isVertical;
        int i4 = z ? i3 : i2;
        List list = this.placeables;
        int size = list.size();
        int i5 = i;
        for (int i6 = 0; i6 < size; i6++) {
            Placeable placeable = (Placeable) list.get(i6);
            if (z) {
                Alignment.Horizontal horizontal = this.horizontalAlignment;
                if (horizontal == null) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                jIntOffset = ResultKt.IntOffset(((BiasAlignment.Horizontal) horizontal).align(placeable.width, i2, this.layoutDirection), i5);
            } else {
                Alignment.Vertical vertical = this.verticalAlignment;
                if (vertical == null) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                jIntOffset = ResultKt.IntOffset(i5, ResultKt.roundToInt((1 + ((BiasAlignment.Vertical) vertical).bias) * ((i3 - placeable.height) / 2.0f)));
            }
            i5 += z ? placeable.height : placeable.width;
            arrayList.add(new LazyListPlaceableWrapper(jIntOffset, placeable));
        }
        return new LazyListPositionedItem(i, this.index, this.key, this.size, -this.beforeContentPadding, i4 + this.afterContentPadding, this.isVertical, arrayList, this.placementAnimator, this.visualOffset, this.reverseLayout, i4);
    }
}
