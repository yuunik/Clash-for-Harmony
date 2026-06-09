package androidx.compose.ui.layout;

import kotlin.UnsignedKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class FixedSizeIntrinsicsPlaceable extends Placeable {
    public FixedSizeIntrinsicsPlaceable(int i, int i2, int i3) {
        if (i3 == 1) {
            m343setMeasuredSizeozmzZPI(UnsignedKt.IntSize(i, i2));
        } else if (i3 != 2) {
            m343setMeasuredSizeozmzZPI(UnsignedKt.IntSize(i, i2));
        } else {
            m343setMeasuredSizeozmzZPI(UnsignedKt.IntSize(i, i2));
        }
    }

    @Override // androidx.compose.ui.layout.Measured
    public final int get(AlignmentLine alignmentLine) {
        return Integer.MIN_VALUE;
    }

    @Override // androidx.compose.ui.layout.Placeable
    /* JADX INFO: renamed from: placeAt-f8xVGno, reason: not valid java name */
    public final void mo334placeAtf8xVGno(long j, float f, Function1 function1) {
    }
}
