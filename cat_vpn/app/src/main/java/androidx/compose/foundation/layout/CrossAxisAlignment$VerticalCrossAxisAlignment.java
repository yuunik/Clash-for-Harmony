package androidx.compose.foundation.layout;

import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.ResultKt;

/* JADX INFO: loaded from: classes.dex */
public final class CrossAxisAlignment$VerticalCrossAxisAlignment extends ResultKt {
    public final /* synthetic */ int $r8$classId = 1;
    public final Object vertical;

    public CrossAxisAlignment$VerticalCrossAxisAlignment(Alignment.Horizontal horizontal) {
        this.vertical = horizontal;
    }

    @Override // kotlin.ResultKt
    public final int align$foundation_layout_release(int i, LayoutDirection layoutDirection) {
        int i2 = this.$r8$classId;
        Object obj = this.vertical;
        switch (i2) {
            case 0:
                return ResultKt.roundToInt((1 + ((BiasAlignment.Vertical) ((Alignment.Vertical) obj)).bias) * ((i - 0) / 2.0f));
            default:
                return ((BiasAlignment.Horizontal) ((Alignment.Horizontal) obj)).align(0, i, layoutDirection);
        }
    }

    public CrossAxisAlignment$VerticalCrossAxisAlignment(Alignment.Vertical vertical) {
        this.vertical = vertical;
    }
}
