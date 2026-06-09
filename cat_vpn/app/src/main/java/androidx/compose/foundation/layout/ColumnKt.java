package androidx.compose.foundation.layout;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.layout.MeasurePolicy;
import com.github.kr328.clash.app.main.MainPageKt;
import kotlin.UnsignedKt;

/* JADX INFO: loaded from: classes.dex */
public abstract class ColumnKt {
    public static final RowColumnImplKt$rowColumnMeasurePolicy$1 DefaultColumnMeasurePolicy;

    static {
        Arrangement$End$1 arrangement$End$1 = Arrangement.Start;
        DefaultColumnMeasurePolicy = new RowColumnImplKt$rowColumnMeasurePolicy$1(2, RowKt$DefaultRowMeasurePolicy$1.INSTANCE$1, 0, new CrossAxisAlignment$VerticalCrossAxisAlignment(Alignment.Companion.Start));
    }

    public static final MeasurePolicy columnMeasurePolicy(Arrangement.Vertical vertical, BiasAlignment.Horizontal horizontal, Composer composer) {
        MeasurePolicy measurePolicy;
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startReplaceableGroup(1089876336);
        if (UnsignedKt.areEqual(vertical, Arrangement.Top) && UnsignedKt.areEqual(horizontal, Alignment.Companion.Start)) {
            measurePolicy = DefaultColumnMeasurePolicy;
        } else {
            composerImpl.startReplaceableGroup(511388516);
            boolean zChanged = composerImpl.changed(vertical) | composerImpl.changed(horizontal);
            Object objNextSlot = composerImpl.nextSlot();
            if (zChanged || objNextSlot == Alignment.Companion.Empty) {
                RowColumnImplKt$rowColumnMeasurePolicy$1 rowColumnImplKt$rowColumnMeasurePolicy$1 = new RowColumnImplKt$rowColumnMeasurePolicy$1(2, new MainPageKt.AnonymousClass1.AnonymousClass2.C00181(1, vertical), vertical.mo46getSpacingD9Ej5fM(), new CrossAxisAlignment$VerticalCrossAxisAlignment(horizontal));
                composerImpl.updateValue(rowColumnImplKt$rowColumnMeasurePolicy$1);
                objNextSlot = rowColumnImplKt$rowColumnMeasurePolicy$1;
            }
            composerImpl.end(false);
            measurePolicy = (MeasurePolicy) objNextSlot;
        }
        composerImpl.end(false);
        return measurePolicy;
    }
}
