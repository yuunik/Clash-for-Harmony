package androidx.compose.animation.core;

import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.foundation.MagnifierKt$magnifier$1;

/* JADX INFO: loaded from: classes.dex */
public abstract class VectorConvertersKt {
    public static final TwoWayConverterImpl FloatToVector = new TwoWayConverterImpl(EnterExitTransitionKt.AnonymousClass1.INSTANCE$19, EnterExitTransitionKt.AnonymousClass1.INSTANCE$20);
    public static final TwoWayConverterImpl IntToVector = new TwoWayConverterImpl(EnterExitTransitionKt.AnonymousClass1.INSTANCE$25, EnterExitTransitionKt.AnonymousClass1.INSTANCE$26);
    public static final TwoWayConverterImpl DpToVector = new TwoWayConverterImpl(EnterExitTransitionKt.AnonymousClass1.INSTANCE$17, EnterExitTransitionKt.AnonymousClass1.INSTANCE$18);
    public static final TwoWayConverterImpl DpOffsetToVector = new TwoWayConverterImpl(EnterExitTransitionKt.AnonymousClass1.INSTANCE$15, EnterExitTransitionKt.AnonymousClass1.INSTANCE$16);
    public static final TwoWayConverterImpl SizeToVector = new TwoWayConverterImpl(MagnifierKt$magnifier$1.INSTANCE$2, MagnifierKt$magnifier$1.INSTANCE$3);
    public static final TwoWayConverterImpl OffsetToVector = new TwoWayConverterImpl(EnterExitTransitionKt.AnonymousClass1.INSTANCE$27, EnterExitTransitionKt.AnonymousClass1.INSTANCE$28);
    public static final TwoWayConverterImpl IntOffsetToVector = new TwoWayConverterImpl(EnterExitTransitionKt.AnonymousClass1.INSTANCE$21, EnterExitTransitionKt.AnonymousClass1.INSTANCE$22);
    public static final TwoWayConverterImpl IntSizeToVector = new TwoWayConverterImpl(EnterExitTransitionKt.AnonymousClass1.INSTANCE$23, EnterExitTransitionKt.AnonymousClass1.INSTANCE$24);
    public static final TwoWayConverterImpl RectToVector = new TwoWayConverterImpl(EnterExitTransitionKt.AnonymousClass1.INSTANCE$29, MagnifierKt$magnifier$1.INSTANCE$1);
}
