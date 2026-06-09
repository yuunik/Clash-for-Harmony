package androidx.compose.animation.core;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.unit.DpOffset;
import androidx.compose.ui.unit.IntOffset;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.MapsKt___MapsJvmKt;

/* JADX INFO: loaded from: classes.dex */
public abstract class VisibilityThresholdsKt {
    public static final Map visibilityThresholdMap;

    static {
        Float fValueOf = Float.valueOf(0.5f);
        TwoWayConverterImpl twoWayConverterImpl = VectorConvertersKt.IntToVector;
        Float fValueOf2 = Float.valueOf(1.0f);
        int i = IntOffset.$r8$clinit;
        int i2 = Size.$r8$clinit;
        int i3 = Offset.$r8$clinit;
        TwoWayConverterImpl twoWayConverterImpl2 = VectorConvertersKt.DpToVector;
        Float fValueOf3 = Float.valueOf(0.1f);
        int i4 = DpOffset.$r8$clinit;
        visibilityThresholdMap = MapsKt___MapsJvmKt.mapOf(new Pair(twoWayConverterImpl, fValueOf2), new Pair(VectorConvertersKt.IntSizeToVector, fValueOf2), new Pair(VectorConvertersKt.IntOffsetToVector, fValueOf2), new Pair(VectorConvertersKt.FloatToVector, Float.valueOf(0.01f)), new Pair(VectorConvertersKt.RectToVector, fValueOf), new Pair(VectorConvertersKt.SizeToVector, fValueOf), new Pair(VectorConvertersKt.OffsetToVector, fValueOf), new Pair(twoWayConverterImpl2, fValueOf3), new Pair(VectorConvertersKt.DpOffsetToVector, fValueOf3));
    }
}
