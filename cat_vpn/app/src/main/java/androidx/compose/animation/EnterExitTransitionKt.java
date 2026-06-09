package androidx.compose.animation;

import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.AnimationVector2D;
import androidx.compose.animation.core.AnimationVector4D;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.animation.core.TwoWayConverterImpl;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.animation.core.VisibilityThresholdsKt;
import androidx.compose.foundation.MagnifierKt$magnifier$4;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.ui.ActualKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.TransformOrigin;
import androidx.compose.ui.graphics.colorspace.ColorSpace;
import androidx.compose.ui.graphics.colorspace.ColorSpaces;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpOffset;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.internal.ExceptionsConstructorKt$safeCtor$1;
import okio.Okio;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public abstract class EnterExitTransitionKt {
    public static final ParcelableSnapshotMutableState DefaultAlpha;
    public static final SpringSpec DefaultAlphaAndScaleSpring;
    public static final SpringSpec DefaultOffsetAnimationSpec;
    public static final SpringSpec DefaultSizeAnimationSpec;
    public static final TwoWayConverterImpl TransformOriginVectorConverter;

    static {
        AnonymousClass1 anonymousClass1 = AnonymousClass1.INSTANCE$3;
        AnonymousClass1 anonymousClass12 = AnonymousClass1.INSTANCE$4;
        TwoWayConverterImpl twoWayConverterImpl = VectorConvertersKt.FloatToVector;
        TransformOriginVectorConverter = new TwoWayConverterImpl(anonymousClass1, anonymousClass12);
        DefaultAlpha = _UtilKt.mutableStateOf$default(Float.valueOf(1.0f));
        DefaultAlphaAndScaleSpring = Okio.spring$default(400.0f, null, 5);
        int i = IntOffset.$r8$clinit;
        Map map = VisibilityThresholdsKt.visibilityThresholdMap;
        DefaultOffsetAnimationSpec = Okio.spring$default(400.0f, new IntOffset(ResultKt.IntOffset(1, 1)), 1);
        DefaultSizeAnimationSpec = Okio.spring$default(400.0f, new IntSize(UnsignedKt.IntSize(1, 1)), 1);
    }

    public static final EnterTransitionImpl expandIn(FiniteAnimationSpec finiteAnimationSpec, Alignment alignment, Function1 function1, boolean z) {
        return new EnterTransitionImpl(new TransitionData(null, 0 == true ? 1 : 0, new ChangeSize(finiteAnimationSpec, alignment, function1, z), 11));
    }

    public static EnterTransitionImpl expandIn$default(BiasAlignment biasAlignment, int i) {
        SpringSpec springSpecSpring$default;
        if ((i & 1) != 0) {
            Map map = VisibilityThresholdsKt.visibilityThresholdMap;
            springSpecSpring$default = Okio.spring$default(400.0f, new IntSize(UnsignedKt.IntSize(1, 1)), 1);
        } else {
            springSpecSpring$default = null;
        }
        if ((i & 2) != 0) {
            biasAlignment = Alignment.Companion.BottomEnd;
        }
        return expandIn(springSpecSpring$default, biasAlignment, (i & 8) != 0 ? AnonymousClass1.INSTANCE : null, (i & 4) != 0);
    }

    public static EnterTransitionImpl expandVertically$default() {
        Map map = VisibilityThresholdsKt.visibilityThresholdMap;
        SpringSpec springSpecSpring$default = Okio.spring$default(400.0f, new IntSize(UnsignedKt.IntSize(1, 1)), 1);
        BiasAlignment.Vertical vertical = Alignment.Companion.Bottom;
        return expandIn(springSpecSpring$default, UnsignedKt.areEqual(vertical, Alignment.Companion.Top) ? Alignment.Companion.TopCenter : UnsignedKt.areEqual(vertical, vertical) ? Alignment.Companion.BottomCenter : Alignment.Companion.Center, new ExceptionsConstructorKt$safeCtor$1(2, AnonymousClass1.INSTANCE$6), true);
    }

    public static EnterTransitionImpl fadeIn$default() {
        return new EnterTransitionImpl(new TransitionData(new Fade(0.0f, Okio.spring$default(400.0f, null, 5)), null, 0 == true ? 1 : 0, 14));
    }

    public static ExitTransitionImpl fadeOut$default() {
        return new ExitTransitionImpl(new TransitionData(new Fade(0.0f, Okio.spring$default(400.0f, null, 5)), null, 0 == true ? 1 : 0, 14));
    }

    public static final ExitTransitionImpl shrinkOut(FiniteAnimationSpec finiteAnimationSpec, Alignment alignment, Function1 function1, boolean z) {
        return new ExitTransitionImpl(new TransitionData(null, 0 == true ? 1 : 0, new ChangeSize(finiteAnimationSpec, alignment, function1, z), 11));
    }

    public static ExitTransitionImpl shrinkOut$default(BiasAlignment biasAlignment, int i) {
        SpringSpec springSpecSpring$default;
        if ((i & 1) != 0) {
            Map map = VisibilityThresholdsKt.visibilityThresholdMap;
            springSpecSpring$default = Okio.spring$default(400.0f, new IntSize(UnsignedKt.IntSize(1, 1)), 1);
        } else {
            springSpecSpring$default = null;
        }
        if ((i & 2) != 0) {
            biasAlignment = Alignment.Companion.BottomEnd;
        }
        return shrinkOut(springSpecSpring$default, biasAlignment, (i & 8) != 0 ? AnonymousClass1.INSTANCE$8 : null, (i & 4) != 0);
    }

    public static ExitTransitionImpl shrinkVertically$default() {
        Map map = VisibilityThresholdsKt.visibilityThresholdMap;
        SpringSpec springSpecSpring$default = Okio.spring$default(400.0f, new IntSize(UnsignedKt.IntSize(1, 1)), 1);
        BiasAlignment.Vertical vertical = Alignment.Companion.Bottom;
        return shrinkOut(springSpecSpring$default, UnsignedKt.areEqual(vertical, Alignment.Companion.Top) ? Alignment.Companion.TopCenter : UnsignedKt.areEqual(vertical, vertical) ? Alignment.Companion.BottomCenter : Alignment.Companion.Center, new ExceptionsConstructorKt$safeCtor$1(4, AnonymousClass1.INSTANCE$9), true);
    }

    /* JADX INFO: renamed from: androidx.compose.animation.EnterExitTransitionKt$expandIn$1, reason: invalid class name */
    public final class AnonymousClass1 extends Lambda implements Function1 {
        public final /* synthetic */ int $r8$classId;
        public static final AnonymousClass1 INSTANCE$1 = new AnonymousClass1(1);
        public static final AnonymousClass1 INSTANCE$2 = new AnonymousClass1(2);
        public static final AnonymousClass1 INSTANCE$3 = new AnonymousClass1(3);
        public static final AnonymousClass1 INSTANCE$4 = new AnonymousClass1(4);
        public static final AnonymousClass1 INSTANCE$5 = new AnonymousClass1(5);
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1(0);
        public static final AnonymousClass1 INSTANCE$6 = new AnonymousClass1(6);
        public static final AnonymousClass1 INSTANCE$7 = new AnonymousClass1(7);
        public static final AnonymousClass1 INSTANCE$8 = new AnonymousClass1(8);
        public static final AnonymousClass1 INSTANCE$9 = new AnonymousClass1(9);
        public static final AnonymousClass1 INSTANCE$10 = new AnonymousClass1(10);
        public static final AnonymousClass1 INSTANCE$11 = new AnonymousClass1(11);
        public static final AnonymousClass1 INSTANCE$12 = new AnonymousClass1(12);
        public static final AnonymousClass1 INSTANCE$15 = new AnonymousClass1(15);
        public static final AnonymousClass1 INSTANCE$16 = new AnonymousClass1(16);
        public static final AnonymousClass1 INSTANCE$17 = new AnonymousClass1(17);
        public static final AnonymousClass1 INSTANCE$18 = new AnonymousClass1(18);
        public static final AnonymousClass1 INSTANCE$19 = new AnonymousClass1(19);
        public static final AnonymousClass1 INSTANCE$20 = new AnonymousClass1(20);
        public static final AnonymousClass1 INSTANCE$21 = new AnonymousClass1(21);
        public static final AnonymousClass1 INSTANCE$22 = new AnonymousClass1(22);
        public static final AnonymousClass1 INSTANCE$23 = new AnonymousClass1(23);
        public static final AnonymousClass1 INSTANCE$24 = new AnonymousClass1(24);
        public static final AnonymousClass1 INSTANCE$25 = new AnonymousClass1(25);
        public static final AnonymousClass1 INSTANCE$26 = new AnonymousClass1(26);
        public static final AnonymousClass1 INSTANCE$27 = new AnonymousClass1(27);
        public static final AnonymousClass1 INSTANCE$28 = new AnonymousClass1(28);
        public static final AnonymousClass1 INSTANCE$29 = new AnonymousClass1(29);

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass1(int i) {
            super(1);
            this.$r8$classId = i;
        }

        public final Integer invoke(int i) {
            switch (this.$r8$classId) {
                case 5:
                case 6:
                case 7:
                case 9:
                    return 0;
                case 8:
                default:
                    return Integer.valueOf((-i) / 2);
                case 10:
                    return Integer.valueOf((-i) / 2);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            long jIntSize;
            long jIntSize2;
            Unit unit = Unit.INSTANCE;
            int i = this.$r8$classId;
            int i2 = 1;
            switch (i) {
                case 0:
                    long j = ((IntSize) obj).packedValue;
                    switch (i) {
                        case 0:
                            jIntSize = UnsignedKt.IntSize(0, 0);
                            break;
                        default:
                            jIntSize = UnsignedKt.IntSize(0, 0);
                            break;
                    }
                    return new IntSize(jIntSize);
                case 1:
                    long j2 = ((Color) obj).value;
                    long jM250convertvNxB06k = Color.m250convertvNxB06k(j2, ColorSpaces.CieXyz);
                    float fM257getRedimpl = Color.m257getRedimpl(jM250convertvNxB06k);
                    float fM256getGreenimpl = Color.m256getGreenimpl(jM250convertvNxB06k);
                    float fM254getBlueimpl = Color.m254getBlueimpl(jM250convertvNxB06k);
                    float[] fArr = ActualKt.M1;
                    double d = 0.33333334f;
                    return new AnimationVector4D(Color.m253getAlphaimpl(j2), (float) Math.pow(ActualKt.access$multiplyColumn(0, fM257getRedimpl, fM256getGreenimpl, fM254getBlueimpl, fArr), d), (float) Math.pow(ActualKt.access$multiplyColumn(1, fM257getRedimpl, fM256getGreenimpl, fM254getBlueimpl, fArr), d), (float) Math.pow(ActualKt.access$multiplyColumn(2, fM257getRedimpl, fM256getGreenimpl, fM254getBlueimpl, fArr), d));
                case 2:
                    AnonymousClass1 anonymousClass1 = INSTANCE$1;
                    MagnifierKt$magnifier$4.AnonymousClass3 anonymousClass3 = new MagnifierKt$magnifier$4.AnonymousClass3(i2, (ColorSpace) obj);
                    TwoWayConverterImpl twoWayConverterImpl = VectorConvertersKt.FloatToVector;
                    return new TwoWayConverterImpl(anonymousClass1, anonymousClass3);
                case 3:
                    long j3 = ((TransformOrigin) obj).packedValue;
                    return new AnimationVector2D(Float.intBitsToFloat((int) (j3 >> 32)), TransformOrigin.m281getPivotFractionYimpl(j3));
                case 4:
                    AnimationVector2D animationVector2D = (AnimationVector2D) obj;
                    return new TransformOrigin((((long) Float.floatToIntBits(animationVector2D.v1)) << 32) | (4294967295L & ((long) Float.floatToIntBits(animationVector2D.v2))));
                case 5:
                    return invoke(((Number) obj).intValue());
                case 6:
                    return invoke(((Number) obj).intValue());
                case 7:
                    return invoke(((Number) obj).intValue());
                case 8:
                    long j4 = ((IntSize) obj).packedValue;
                    switch (i) {
                        case 0:
                            jIntSize2 = UnsignedKt.IntSize(0, 0);
                            break;
                        default:
                            jIntSize2 = UnsignedKt.IntSize(0, 0);
                            break;
                    }
                    return new IntSize(jIntSize2);
                case 9:
                    return invoke(((Number) obj).intValue());
                case 10:
                    return invoke(((Number) obj).intValue());
                case 11:
                    return invoke(((Number) obj).intValue());
                case 12:
                    return EnterExitTransitionKt.DefaultOffsetAnimationSpec;
                case 13:
                    return unit;
                case 14:
                    return unit;
                case 15:
                    long j5 = ((DpOffset) obj).packedValue;
                    return new AnimationVector2D(DpOffset.m457getXD9Ej5fM(j5), DpOffset.m458getYD9Ej5fM(j5));
                case 16:
                    AnimationVector2D animationVector2D2 = (AnimationVector2D) obj;
                    return new DpOffset(_UtilKt.m645DpOffsetYgX7TsA(animationVector2D2.v1, animationVector2D2.v2));
                case 17:
                    return new AnimationVector1D(((Dp) obj).value);
                case 18:
                    return new Dp(((AnimationVector1D) obj).value);
                case 19:
                    return new AnimationVector1D(((Number) obj).floatValue());
                case 20:
                    return Float.valueOf(((AnimationVector1D) obj).value);
                case 21:
                    long j6 = ((IntOffset) obj).packedValue;
                    return new AnimationVector2D((int) (j6 >> 32), IntOffset.m464getYimpl(j6));
                case 22:
                    AnimationVector2D animationVector2D3 = (AnimationVector2D) obj;
                    return new IntOffset(ResultKt.IntOffset(ResultKt.roundToInt(animationVector2D3.v1), ResultKt.roundToInt(animationVector2D3.v2)));
                case 23:
                    long j7 = ((IntSize) obj).packedValue;
                    return new AnimationVector2D((int) (j7 >> 32), IntSize.m468getHeightimpl(j7));
                case 24:
                    AnimationVector2D animationVector2D4 = (AnimationVector2D) obj;
                    return new IntSize(UnsignedKt.IntSize(ResultKt.roundToInt(animationVector2D4.v1), ResultKt.roundToInt(animationVector2D4.v2)));
                case 25:
                    return new AnimationVector1D(((Number) obj).intValue());
                case 26:
                    return Integer.valueOf((int) ((AnimationVector1D) obj).value);
                case 27:
                    long j8 = ((Offset) obj).packedValue;
                    return new AnimationVector2D(Offset.m203getXimpl(j8), Offset.m204getYimpl(j8));
                case 28:
                    AnimationVector2D animationVector2D5 = (AnimationVector2D) obj;
                    return new Offset(ActualKt.Offset(animationVector2D5.v1, animationVector2D5.v2));
                default:
                    Rect rect = (Rect) obj;
                    return new AnimationVector4D(rect.left, rect.top, rect.right, rect.bottom);
            }
        }
    }
}
