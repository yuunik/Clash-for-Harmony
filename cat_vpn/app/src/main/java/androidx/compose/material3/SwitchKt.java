package androidx.compose.material3;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.animation.core.VectorizedSpringSpec;
import androidx.compose.foundation.IndicationKt;
import androidx.compose.foundation.gestures.UpdatableAnimationState;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.foundation.layout.BoxChildData;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.OffsetPxModifier;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SizeModifier;
import androidx.compose.material.ripple.RippleKt;
import androidx.compose.material3.tokens.SwitchTokens;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.State;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.ActualKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.CombinedModifier;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.AndroidImageBitmap;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScopeKt$asDrawTransform$1;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.Fill;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import com.github.kr328.clash.app.main.settings.preference.ScreenKt$Screen$1$1$scope$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;
import okio.Okio;
import okio._UtilKt;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public abstract class SwitchKt {
    public static final TweenSpec AnimationSpec;
    public static final float SwitchHeight;
    public static final float SwitchWidth;
    public static final float ThumbDiameter;
    public static final float ThumbPathLength;
    public static final float UncheckedThumbDiameter;

    /* JADX INFO: renamed from: androidx.compose.material3.SwitchKt$Switch$3, reason: invalid class name */
    public final class AnonymousClass3 extends Lambda implements Function1 {
        public final /* synthetic */ Object $offset;
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ Object $scope;
        public final /* synthetic */ float $targetValue;

        /* JADX INFO: renamed from: androidx.compose.material3.SwitchKt$Switch$3$1, reason: invalid class name */
        public final class AnonymousClass1 extends SuspendLambda implements Function2 {
            public final /* synthetic */ Animatable $offset;
            public final /* synthetic */ float $targetValue;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(Animatable animatable, float f, Continuation continuation) {
                super(2, continuation);
                this.$offset = animatable;
                this.$targetValue = f;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.$offset, this.$targetValue, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Float f = new Float(this.$targetValue);
                    TweenSpec tweenSpec = SwitchKt.AnimationSpec;
                    this.label = 1;
                    if (Animatable.animateTo$default(this.$offset, f, tweenSpec, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass3(float f, AndroidImageBitmap androidImageBitmap, ColorFilter colorFilter) {
            super(1);
            this.$r8$classId = 3;
            this.$targetValue = f;
            this.$offset = androidImageBitmap;
            this.$scope = colorFilter;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Unit unit = Unit.INSTANCE;
            int i = this.$r8$classId;
            Object obj2 = this.$scope;
            float f = this.$targetValue;
            Object obj3 = this.$offset;
            switch (i) {
                case 0:
                    Animatable animatable = (Animatable) obj3;
                    if (!(((Number) animatable.targetValue$delegate.getValue()).floatValue() == f)) {
                        Sui.launch$default((CoroutineScope) obj2, null, 0, new AnonymousClass1(animatable, f, null), 3);
                    }
                    return new SwitchKt$Switch$3$invoke$$inlined$onDispose$1(0);
                case 1:
                default:
                    LayoutNodeDrawScope layoutNodeDrawScope = (LayoutNodeDrawScope) ((ContentDrawScope) obj);
                    layoutNodeDrawScope.drawContent();
                    CanvasDrawScope$drawContext$1 canvasDrawScope$drawContext$1 = layoutNodeDrawScope.canvasDrawScope.drawContext;
                    long jM304getSizeNHjbRc = canvasDrawScope$drawContext$1.m304getSizeNHjbRc();
                    canvasDrawScope$drawContext$1.getCanvas().save();
                    CanvasDrawScopeKt$asDrawTransform$1 canvasDrawScopeKt$asDrawTransform$1 = canvasDrawScope$drawContext$1.transform;
                    canvasDrawScopeKt$asDrawTransform$1.$this_asDrawTransform.getCanvas().translate(f, 0.0f);
                    long j = Offset.Zero;
                    Canvas canvas = canvasDrawScopeKt$asDrawTransform$1.$this_asDrawTransform.getCanvas();
                    canvas.translate(Offset.m203getXimpl(j), Offset.m204getYimpl(j));
                    canvas.rotate();
                    canvas.translate(-Offset.m203getXimpl(j), -Offset.m204getYimpl(j));
                    layoutNodeDrawScope.mo295drawImagegbVJVH8((AndroidImageBitmap) obj3, Offset.Zero, 1.0f, Fill.INSTANCE, (ColorFilter) obj2, 3);
                    canvasDrawScope$drawContext$1.getCanvas().restore();
                    canvasDrawScope$drawContext$1.m305setSizeuvyYCjk(jM304getSizeNHjbRc);
                    return unit;
                case 2:
                    long jLongValue = ((Number) obj).longValue();
                    UpdatableAnimationState updatableAnimationState = (UpdatableAnimationState) obj3;
                    if (updatableAnimationState.lastFrameTime == Long.MIN_VALUE) {
                        updatableAnimationState.lastFrameTime = jLongValue;
                    }
                    float f2 = updatableAnimationState.value;
                    AnimationVector1D animationVector1D = new AnimationVector1D(f2);
                    long durationNanos = f == 0.0f ? UpdatableAnimationState.RebasableAnimationSpec.getDurationNanos(new AnimationVector1D(f2), UpdatableAnimationState.ZeroVector, updatableAnimationState.lastVelocity) : ResultKt.roundToLong((jLongValue - updatableAnimationState.lastFrameTime) / f);
                    VectorizedSpringSpec vectorizedSpringSpec = UpdatableAnimationState.RebasableAnimationSpec;
                    AnimationVector1D animationVector1D2 = UpdatableAnimationState.ZeroVector;
                    long j2 = durationNanos;
                    float f3 = ((AnimationVector1D) vectorizedSpringSpec.getValueFromNanos(j2, animationVector1D, animationVector1D2, updatableAnimationState.lastVelocity)).value;
                    updatableAnimationState.lastVelocity = (AnimationVector1D) vectorizedSpringSpec.getVelocityFromNanos(j2, animationVector1D, animationVector1D2, updatableAnimationState.lastVelocity);
                    updatableAnimationState.lastFrameTime = jLongValue;
                    float f4 = updatableAnimationState.value - f3;
                    updatableAnimationState.value = f3;
                    ((Function1) obj2).invoke(Float.valueOf(f4));
                    return unit;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass3(Object obj, float f, Object obj2, int i) {
            super(1);
            this.$r8$classId = i;
            this.$offset = obj;
            this.$targetValue = f;
            this.$scope = obj2;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.material3.SwitchKt$Switch$5, reason: invalid class name */
    public final class AnonymousClass5 extends Lambda implements Function2 {
        public final /* synthetic */ int $$changed;
        public final /* synthetic */ int $$default;
        public final /* synthetic */ boolean $checked;
        public final /* synthetic */ Object $colors;
        public final /* synthetic */ boolean $enabled;
        public final /* synthetic */ Object $interactionSource;
        public final /* synthetic */ Modifier $modifier;
        public final /* synthetic */ Function1 $onCheckedChange;
        public final /* synthetic */ int $r8$classId = 1;
        public final /* synthetic */ Function2 $thumbContent;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass5(ScreenKt$Screen$1$1$scope$1 screenKt$Screen$1$1$scope$1, boolean z, Function1 function1, Function2 function2, Function2 function22, Modifier modifier, boolean z2, int i, int i2) {
            super(2);
            this.$colors = screenKt$Screen$1$1$scope$1;
            this.$checked = z;
            this.$onCheckedChange = function1;
            this.$thumbContent = function2;
            this.$interactionSource = function22;
            this.$modifier = modifier;
            this.$enabled = z2;
            this.$$changed = i;
            this.$$default = i2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            Unit unit = Unit.INSTANCE;
            switch (this.$r8$classId) {
                case 0:
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    break;
                default:
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    break;
            }
            return unit;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass5(boolean z, Function1 function1, Modifier modifier, Function2 function2, boolean z2, SwitchColors switchColors, MutableInteractionSourceImpl mutableInteractionSourceImpl, int i, int i2) {
            super(2);
            this.$checked = z;
            this.$onCheckedChange = function1;
            this.$modifier = modifier;
            this.$thumbContent = function2;
            this.$enabled = z2;
            this.$colors = switchColors;
            this.$interactionSource = mutableInteractionSourceImpl;
            this.$$changed = i;
            this.$$default = i2;
        }

        public final void invoke(Composer composer, int i) {
            int i2 = this.$r8$classId;
            int i3 = this.$$changed;
            Object obj = this.$interactionSource;
            Object obj2 = this.$colors;
            switch (i2) {
                case 0:
                    SwitchKt.Switch(this.$checked, this.$onCheckedChange, this.$modifier, this.$thumbContent, this.$enabled, (SwitchColors) obj2, (MutableInteractionSourceImpl) obj, composer, i3 | 1, this.$$default);
                    break;
                default:
                    ActualKt.Switch((ScreenKt$Screen$1$1$scope$1) obj2, this.$checked, this.$onCheckedChange, this.$thumbContent, (Function2) obj, this.$modifier, this.$enabled, composer, _UtilKt.updateChangedFlags(i3 | 1), this.$$default);
                    break;
            }
        }
    }

    static {
        float f = SwitchTokens.SelectedHandleWidth;
        ThumbDiameter = f;
        UncheckedThumbDiameter = SwitchTokens.UnselectedHandleWidth;
        float f2 = SwitchTokens.TrackWidth;
        SwitchWidth = f2;
        float f3 = SwitchTokens.TrackHeight;
        SwitchHeight = f3;
        ThumbPathLength = (f2 - f) - ((f3 - f) / 2);
        AnimationSpec = new TweenSpec(100, (Easing) null, 6);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x043f  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0450  */
    /* JADX WARN: Removed duplicated region for block: B:149:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0118  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void Switch(boolean r51, kotlin.jvm.functions.Function1 r52, androidx.compose.ui.Modifier r53, kotlin.jvm.functions.Function2 r54, boolean r55, androidx.compose.material3.SwitchColors r56, androidx.compose.foundation.interaction.MutableInteractionSourceImpl r57, androidx.compose.runtime.Composer r58, int r59, int r60) {
        /*
            Method dump skipped, instruction units count: 1108
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SwitchKt.Switch(boolean, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function2, boolean, androidx.compose.material3.SwitchColors, androidx.compose.foundation.interaction.MutableInteractionSourceImpl, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX INFO: renamed from: SwitchImpl-0DmnUew, reason: not valid java name */
    public static final void m153SwitchImpl0DmnUew(final BoxScope boxScope, final boolean z, final boolean z2, final SwitchColors switchColors, final State state, final Function2 function2, final InteractionSource interactionSource, final Shape shape, final float f, final float f2, final float f3, Composer composer, final int i, final int i2) {
        int i3;
        int i4;
        float fFloatValue;
        boolean z3;
        boolean z4;
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(-1968109941);
        if ((i & 14) == 0) {
            i3 = (composerImpl.changed(boxScope) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 112) == 0) {
            i3 |= composerImpl.changed(z) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i3 |= composerImpl.changed(z2) ? 256 : 128;
        }
        if ((i & 7168) == 0) {
            i3 |= composerImpl.changed(switchColors) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i3 |= composerImpl.changed(state) ? 16384 : 8192;
        }
        if ((458752 & i) == 0) {
            i3 |= composerImpl.changed(function2) ? 131072 : 65536;
        }
        if ((3670016 & i) == 0) {
            i3 |= composerImpl.changed(interactionSource) ? 1048576 : 524288;
        }
        if ((29360128 & i) == 0) {
            i3 |= composerImpl.changed(shape) ? 8388608 : 4194304;
        }
        if ((234881024 & i) == 0) {
            i3 |= composerImpl.changed(f) ? 67108864 : 33554432;
        }
        if ((1879048192 & i) == 0) {
            i3 |= composerImpl.changed(f2) ? 536870912 : 268435456;
        }
        if ((i2 & 14) == 0) {
            i4 = i2 | (composerImpl.changed(f3) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((1533916891 & i3) == 306783378 && (i4 & 11) == 2 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            switchColors.getClass();
            composerImpl.startReplaceableGroup(961511844);
            MutableState mutableStateRememberUpdatedState = _UtilKt.rememberUpdatedState(new Color(z2 ? z ? switchColors.checkedTrackColor : switchColors.uncheckedTrackColor : z ? switchColors.disabledCheckedTrackColor : switchColors.disabledUncheckedTrackColor), composerImpl);
            composerImpl.end(false);
            MutableState mutableStateCollectIsPressedAsState = ResultKt.collectIsPressedAsState(interactionSource, composerImpl, (i3 >> 18) & 14);
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = CompositionLocalsKt.LocalDensity;
            float fMo32toDpu2uoSUM = ((Boolean) mutableStateCollectIsPressedAsState.getValue()).booleanValue() ? SwitchTokens.PressedHandleWidth : (((((Density) composerImpl.consume(staticProvidableCompositionLocal)).mo32toDpu2uoSUM(((Number) state.getValue()).floatValue()) - f2) / (f3 - f2)) * (ThumbDiameter - f)) + f;
            composerImpl.startReplaceableGroup(-993794194);
            if (((Boolean) mutableStateCollectIsPressedAsState.getValue()).booleanValue()) {
                Density density = (Density) composerImpl.consume(staticProvidableCompositionLocal);
                float f4 = SwitchTokens.PressedHandleWidth;
                fFloatValue = density.mo36toPx0680j_4(z ? ThumbPathLength - SwitchTokens.TrackOutlineWidth : SwitchTokens.TrackOutlineWidth);
            } else {
                fFloatValue = ((Number) state.getValue()).floatValue();
            }
            composerImpl.end(false);
            Shape shape2 = ShapesKt.toShape(SwitchTokens.TrackShape, composerImpl);
            BiasAlignment biasAlignment = Alignment.Companion.Center;
            Modifier modifierM57height3ABfNKs = SizeKt.m57height3ABfNKs(SizeKt.m60width3ABfNKs(boxScope.align(), SwitchWidth), SwitchHeight);
            float f5 = SwitchTokens.TrackOutlineWidth;
            composerImpl.startReplaceableGroup(462653665);
            int i5 = i3;
            MutableState mutableStateRememberUpdatedState2 = _UtilKt.rememberUpdatedState(new Color(z2 ? z ? switchColors.checkedBorderColor : switchColors.uncheckedBorderColor : z ? switchColors.disabledCheckedBorderColor : switchColors.disabledUncheckedBorderColor), composerImpl);
            composerImpl.end(false);
            Modifier modifierM608backgroundbw27NRU = Okio.m608backgroundbw27NRU(ActualKt.m167borderxT4_qwU(modifierM57height3ABfNKs, f5, ((Color) mutableStateRememberUpdatedState2.getValue()).value, shape2), ((Color) mutableStateRememberUpdatedState.getValue()).value, shape2);
            composerImpl.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.Companion.TopStart, false, composerImpl);
            composerImpl.startReplaceableGroup(-1323940314);
            Density density2 = (Density) composerImpl.consume(staticProvidableCompositionLocal);
            StaticProvidableCompositionLocal staticProvidableCompositionLocal2 = CompositionLocalsKt.LocalLayoutDirection;
            LayoutDirection layoutDirection = (LayoutDirection) composerImpl.consume(staticProvidableCompositionLocal2);
            StaticProvidableCompositionLocal staticProvidableCompositionLocal3 = CompositionLocalsKt.LocalViewConfiguration;
            ViewConfiguration viewConfiguration = (ViewConfiguration) composerImpl.consume(staticProvidableCompositionLocal3);
            ComposeUiNode.Companion.getClass();
            ShapesKt$LocalShapes$1 shapesKt$LocalShapes$1 = ComposeUiNode.Companion.Constructor;
            ComposableLambdaImpl composableLambdaImplMaterializerOf = LayoutKt.materializerOf(modifierM608backgroundbw27NRU);
            boolean z5 = composerImpl.applier instanceof Applier;
            if (!z5) {
                _UtilKt.invalidApplier();
                throw null;
            }
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(shapesKt$LocalShapes$1);
            } else {
                composerImpl.useNode();
            }
            composerImpl.reusing = false;
            CombinedModifier.AnonymousClass1 anonymousClass1 = ComposeUiNode.Companion.SetMeasurePolicy;
            _UtilKt.m659setimpl(composerImpl, measurePolicyRememberBoxMeasurePolicy, anonymousClass1);
            CombinedModifier.AnonymousClass1 anonymousClass12 = ComposeUiNode.Companion.SetDensity;
            _UtilKt.m659setimpl(composerImpl, density2, anonymousClass12);
            CombinedModifier.AnonymousClass1 anonymousClass13 = ComposeUiNode.Companion.SetLayoutDirection;
            _UtilKt.m659setimpl(composerImpl, layoutDirection, anonymousClass13);
            CombinedModifier.AnonymousClass1 anonymousClass14 = ComposeUiNode.Companion.SetViewConfiguration;
            _BOUNDARY$$ExternalSyntheticOutline0.m(0, composableLambdaImplMaterializerOf, _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, viewConfiguration, anonymousClass14, composerImpl), composerImpl, 2058660585, -2137368960);
            composerImpl.startReplaceableGroup(968687813);
            composerImpl.startReplaceableGroup(-1539933265);
            MutableState mutableStateRememberUpdatedState3 = _UtilKt.rememberUpdatedState(new Color(z2 ? z ? switchColors.checkedThumbColor : switchColors.uncheckedThumbColor : z ? switchColors.disabledCheckedThumbColor : switchColors.disabledUncheckedThumbColor), composerImpl);
            composerImpl.end(false);
            long j = ((Color) mutableStateRememberUpdatedState3.getValue()).value;
            BoxChildData boxChildData = new BoxChildData(Alignment.Companion.CenterStart);
            Float fValueOf = Float.valueOf(fFloatValue);
            composerImpl.startReplaceableGroup(1157296644);
            boolean zChanged = composerImpl.changed(fValueOf);
            Object objNextSlot = composerImpl.nextSlot();
            if (zChanged || objNextSlot == Alignment.Companion.Empty) {
                z3 = false;
                objNextSlot = new SwitchKt$SwitchImpl$1$1$1(fFloatValue, 0 == true ? 1 : 0);
                composerImpl.updateValue(objNextSlot);
            } else {
                z3 = false;
            }
            composerImpl.end(z3);
            Modifier modifierM608backgroundbw27NRU2 = Okio.m608backgroundbw27NRU(IndicationKt.indication(boxChildData.then(new OffsetPxModifier((Function1) objNextSlot)), interactionSource, RippleKt.m103rememberRipple9IZ8Weo(SwitchTokens.StateLayerSize / 2, composerImpl, 54, 4)).then(new SizeModifier(fMo32toDpu2uoSUM, fMo32toDpu2uoSUM, fMo32toDpu2uoSUM, fMo32toDpu2uoSUM, false)), j, shape);
            composerImpl.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = BoxKt.rememberBoxMeasurePolicy(biasAlignment, false, composerImpl);
            composerImpl.startReplaceableGroup(-1323940314);
            Density density3 = (Density) composerImpl.consume(staticProvidableCompositionLocal);
            LayoutDirection layoutDirection2 = (LayoutDirection) composerImpl.consume(staticProvidableCompositionLocal2);
            ViewConfiguration viewConfiguration2 = (ViewConfiguration) composerImpl.consume(staticProvidableCompositionLocal3);
            ComposableLambdaImpl composableLambdaImplMaterializerOf2 = LayoutKt.materializerOf(modifierM608backgroundbw27NRU2);
            if (!z5) {
                _UtilKt.invalidApplier();
                throw null;
            }
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(shapesKt$LocalShapes$1);
            } else {
                composerImpl.useNode();
            }
            composerImpl.reusing = false;
            _BOUNDARY$$ExternalSyntheticOutline0.m(0, composableLambdaImplMaterializerOf2, _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, measurePolicyRememberBoxMeasurePolicy2, anonymousClass1, composerImpl, density3, anonymousClass12, composerImpl, layoutDirection2, anonymousClass13, composerImpl, viewConfiguration2, anonymousClass14, composerImpl), composerImpl, 2058660585, -2137368960);
            composerImpl.startReplaceableGroup(881862015);
            if (function2 != null) {
                composerImpl.startReplaceableGroup(-153383122);
                MutableState mutableStateRememberUpdatedState4 = _UtilKt.rememberUpdatedState(new Color(z2 ? z ? switchColors.checkedIconColor : switchColors.uncheckedIconColor : z ? switchColors.disabledCheckedIconColor : switchColors.disabledUncheckedIconColor), composerImpl);
                z4 = false;
                composerImpl.end(false);
                _UtilKt.CompositionLocalProvider(new ProvidedValue[]{ContentColorKt.LocalContentColor.provides(mutableStateRememberUpdatedState4.getValue())}, function2, composerImpl, ((i5 >> 12) & 112) | 8);
            } else {
                z4 = false;
            }
            _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, z4, z4, z4, true);
            _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, z4, z4, z4, z4);
            _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, z4, true, z4, z4);
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: androidx.compose.material3.SwitchKt$SwitchImpl$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((Number) obj2).intValue();
                SwitchKt.m153SwitchImpl0DmnUew(boxScope, z, z2, switchColors, state, function2, interactionSource, shape, f, f2, f3, (Composer) obj, i | 1, i2);
                return Unit.INSTANCE;
            }
        };
    }
}
