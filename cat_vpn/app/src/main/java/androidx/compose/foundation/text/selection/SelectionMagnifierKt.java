package androidx.compose.foundation.text.selection;

import androidx.compose.animation.core.AnimationVector2D;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.animation.core.TwoWayConverterImpl;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.ui.ActualKt;
import androidx.compose.ui.focus.FocusProperties$exit$1;
import androidx.compose.ui.geometry.Offset;

/* JADX INFO: loaded from: classes.dex */
public abstract class SelectionMagnifierKt {
    public static final SpringSpec MagnifierSpringSpec;
    public static final long OffsetDisplacementThreshold;
    public static final AnimationVector2D UnspecifiedAnimationVector2D = new AnimationVector2D(Float.NaN, Float.NaN);
    public static final TwoWayConverterImpl UnspecifiedSafeOffsetVectorConverter;

    static {
        FocusProperties$exit$1 focusProperties$exit$1 = FocusProperties$exit$1.INSTANCE$6;
        FocusProperties$exit$1 focusProperties$exit$12 = FocusProperties$exit$1.INSTANCE$7;
        TwoWayConverterImpl twoWayConverterImpl = VectorConvertersKt.FloatToVector;
        UnspecifiedSafeOffsetVectorConverter = new TwoWayConverterImpl(focusProperties$exit$1, focusProperties$exit$12);
        long jOffset = ActualKt.Offset(0.01f, 0.01f);
        OffsetDisplacementThreshold = jOffset;
        MagnifierSpringSpec = new SpringSpec(new Offset(jOffset));
    }
}
