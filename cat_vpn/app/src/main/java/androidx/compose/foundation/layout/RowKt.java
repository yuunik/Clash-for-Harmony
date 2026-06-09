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
public abstract class RowKt {
    public static final RowColumnImplKt$rowColumnMeasurePolicy$1 DefaultRowMeasurePolicy;

    static {
        Arrangement$End$1 arrangement$End$1 = Arrangement.Start;
        DefaultRowMeasurePolicy = new RowColumnImplKt$rowColumnMeasurePolicy$1(1, RowKt$DefaultRowMeasurePolicy$1.INSTANCE, 0, new CrossAxisAlignment$VerticalCrossAxisAlignment(Alignment.Companion.Top));
    }

    public static final MeasurePolicy rowMeasurePolicy(Arrangement.Horizontal horizontal, BiasAlignment.Vertical vertical, Composer composer) {
        MeasurePolicy measurePolicy;
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startReplaceableGroup(-837807694);
        if (UnsignedKt.areEqual(horizontal, Arrangement.Start) && UnsignedKt.areEqual(vertical, Alignment.Companion.Top)) {
            measurePolicy = DefaultRowMeasurePolicy;
        } else {
            composerImpl.startReplaceableGroup(511388516);
            boolean zChanged = composerImpl.changed(horizontal) | composerImpl.changed(vertical);
            Object objNextSlot = composerImpl.nextSlot();
            if (zChanged || objNextSlot == Alignment.Companion.Empty) {
                RowColumnImplKt$rowColumnMeasurePolicy$1 rowColumnImplKt$rowColumnMeasurePolicy$1 = new RowColumnImplKt$rowColumnMeasurePolicy$1(1, new MainPageKt.AnonymousClass1.AnonymousClass2.C00181(2, horizontal), horizontal.mo46getSpacingD9Ej5fM(), new CrossAxisAlignment$VerticalCrossAxisAlignment(vertical));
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
