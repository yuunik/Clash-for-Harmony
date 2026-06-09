package androidx.compose.ui.layout;

import _COROUTINE.ArtificialStackFrames;
import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimationVector2D;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.foundation.MagnifierKt$magnifier$4$4$1;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.Arrangement$Center$1;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.relocation.AndroidBringIntoViewParent;
import androidx.compose.foundation.relocation.BringIntoViewRequester;
import androidx.compose.foundation.relocation.BringIntoViewRequesterImpl;
import androidx.compose.foundation.relocation.BringIntoViewRequesterModifier;
import androidx.compose.foundation.relocation.BringIntoViewResponder;
import androidx.compose.foundation.relocation.BringIntoViewResponderModifier;
import androidx.compose.foundation.text.TextFieldDelegateKt;
import androidx.compose.foundation.text.TextFieldSize;
import androidx.compose.foundation.text.selection.SelectionMagnifierKt;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.Shapes;
import androidx.compose.material3.ShapesKt;
import androidx.compose.material3.ShapesKt$LocalShapes$1;
import androidx.compose.material3.SnackbarHostKt$SnackbarHost$2;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.ComposerImpl$recordInsert$1;
import androidx.compose.runtime.Latch$await$2$2;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.State;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.ActualKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.CombinedModifier;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.graphics.vector.VectorKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.InnerNodeCoordinator;
import androidx.compose.ui.node.LayoutNode$_foldedChildren$1;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontFamilyResolverImpl;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.startup.StartupException;
import com.github.kr328.clash.R;
import com.github.kr328.clash.app.component.WarningKt$Warning$2;
import com.github.kr328.clash.app.main.LayoutKt$MainPageLayout$1$3$1;
import com.github.kr328.clash.app.main.overview.ComposableSingletons$StatusKt;
import com.github.kr328.clash.app.main.profiles.editor.AutoUpdateExpr;
import com.github.kr328.clash.app.main.profiles.editor.AutoUpdateState;
import com.github.kr328.clash.app.main.settings.AppKt$AppProperties$1;
import com.github.kr328.clash.app.pref.LaunchMode;
import com.github.kr328.clash.app.window.overlays.OverlayState;
import com.github.kr328.clash.i18n.I18nImpl;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import okhttp3.CertificatePinner;
import okhttp3.Handshake;
import okio.Okio;
import okio.Utf8;
import okio._UtilKt;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public abstract class LayoutKt {
    public static final long ScaleFactor(float f, float f2) {
        long jFloatToIntBits = (((long) Float.floatToIntBits(f2)) & 4294967295L) | (Float.floatToIntBits(f) << 32);
        int i = ScaleFactor.$r8$clinit;
        return jFloatToIntBits;
    }

    public static final void SubcomposeLayout(Modifier modifier, Function2 function2, Composer composer, int i, int i2) {
        int i3;
        Modifier modifier2;
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(-1298353104);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 14) == 0) {
            i3 = (composerImpl.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 112) == 0) {
            i3 |= composerImpl.changedInstance(function2) ? 32 : 16;
        }
        if ((i3 & 91) == 18 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
            modifier2 = modifier;
        } else {
            Modifier modifier3 = i4 != 0 ? Modifier.Companion.$$INSTANCE : modifier;
            composerImpl.startReplaceableGroup(-492369756);
            Object objNextSlot = composerImpl.nextSlot();
            if (objNextSlot == Alignment.Companion.Empty) {
                objNextSlot = new SubcomposeLayoutState(Alignment.Companion.INSTANCE$5);
                composerImpl.updateValue(objNextSlot);
            }
            composerImpl.end(false);
            int i5 = i3 << 3;
            int i6 = (i5 & 112) | 8 | (i5 & 896);
            modifier2 = modifier3;
            SubcomposeLayout((SubcomposeLayoutState) objNextSlot, modifier2, function2, composerImpl, i6, 0);
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new WarningKt$Warning$2(modifier2, function2, i, i2, 2);
    }

    public static final Rect boundsInParent(InnerNodeCoordinator innerNodeCoordinator) {
        NodeCoordinator parentLayoutCoordinates = innerNodeCoordinator.getParentLayoutCoordinates();
        if (parentLayoutCoordinates != null) {
            return parentLayoutCoordinates.localBoundingBoxOf(innerNodeCoordinator, true);
        }
        long j = innerNodeCoordinator.measuredSize;
        return new Rect(0.0f, 0.0f, (int) (j >> 32), IntSize.m468getHeightimpl(j));
    }

    public static final Rect boundsInWindow(LayoutCoordinates layoutCoordinates) {
        LayoutCoordinates layoutCoordinatesFindRootCoordinates = findRootCoordinates(layoutCoordinates);
        Rect rectLocalBoundingBoxOf = findRootCoordinates(layoutCoordinates).localBoundingBoxOf(layoutCoordinates, true);
        float fMo335getSizeYbymL2g = (int) (layoutCoordinatesFindRootCoordinates.mo335getSizeYbymL2g() >> 32);
        float fM468getHeightimpl = IntSize.m468getHeightimpl(layoutCoordinatesFindRootCoordinates.mo335getSizeYbymL2g());
        float fCoerceIn = Utf8.coerceIn(rectLocalBoundingBoxOf.left, 0.0f, fMo335getSizeYbymL2g);
        float fCoerceIn2 = Utf8.coerceIn(rectLocalBoundingBoxOf.top, 0.0f, fM468getHeightimpl);
        float fCoerceIn3 = Utf8.coerceIn(rectLocalBoundingBoxOf.right, 0.0f, fMo335getSizeYbymL2g);
        float fCoerceIn4 = Utf8.coerceIn(rectLocalBoundingBoxOf.bottom, 0.0f, fM468getHeightimpl);
        if (!(fCoerceIn == fCoerceIn3)) {
            if (!(fCoerceIn2 == fCoerceIn4)) {
                long jMo338localToWindowMKHz9U = layoutCoordinatesFindRootCoordinates.mo338localToWindowMKHz9U(ActualKt.Offset(fCoerceIn, fCoerceIn2));
                long jMo338localToWindowMKHz9U2 = layoutCoordinatesFindRootCoordinates.mo338localToWindowMKHz9U(ActualKt.Offset(fCoerceIn3, fCoerceIn2));
                long jMo338localToWindowMKHz9U3 = layoutCoordinatesFindRootCoordinates.mo338localToWindowMKHz9U(ActualKt.Offset(fCoerceIn3, fCoerceIn4));
                long jMo338localToWindowMKHz9U4 = layoutCoordinatesFindRootCoordinates.mo338localToWindowMKHz9U(ActualKt.Offset(fCoerceIn, fCoerceIn4));
                float fM203getXimpl = Offset.m203getXimpl(jMo338localToWindowMKHz9U);
                float[] fArr = {Offset.m203getXimpl(jMo338localToWindowMKHz9U2), Offset.m203getXimpl(jMo338localToWindowMKHz9U4), Offset.m203getXimpl(jMo338localToWindowMKHz9U3)};
                for (int i = 0; i < 3; i++) {
                    fM203getXimpl = Math.min(fM203getXimpl, fArr[i]);
                }
                float fM204getYimpl = Offset.m204getYimpl(jMo338localToWindowMKHz9U);
                float[] fArr2 = {Offset.m204getYimpl(jMo338localToWindowMKHz9U2), Offset.m204getYimpl(jMo338localToWindowMKHz9U4), Offset.m204getYimpl(jMo338localToWindowMKHz9U3)};
                for (int i2 = 0; i2 < 3; i2++) {
                    fM204getYimpl = Math.min(fM204getYimpl, fArr2[i2]);
                }
                float fM203getXimpl2 = Offset.m203getXimpl(jMo338localToWindowMKHz9U);
                float[] fArr3 = {Offset.m203getXimpl(jMo338localToWindowMKHz9U2), Offset.m203getXimpl(jMo338localToWindowMKHz9U4), Offset.m203getXimpl(jMo338localToWindowMKHz9U3)};
                for (int i3 = 0; i3 < 3; i3++) {
                    fM203getXimpl2 = Math.max(fM203getXimpl2, fArr3[i3]);
                }
                float fM204getYimpl2 = Offset.m204getYimpl(jMo338localToWindowMKHz9U);
                float[] fArr4 = {Offset.m204getYimpl(jMo338localToWindowMKHz9U2), Offset.m204getYimpl(jMo338localToWindowMKHz9U4), Offset.m204getYimpl(jMo338localToWindowMKHz9U3)};
                for (int i4 = 0; i4 < 3; i4++) {
                    fM204getYimpl2 = Math.max(fM204getYimpl2, fArr4[i4]);
                }
                return new Rect(fM203getXimpl, fM204getYimpl, fM203getXimpl2, fM204getYimpl2);
            }
        }
        return Rect.Zero;
    }

    public static final LayoutCoordinates findRootCoordinates(LayoutCoordinates layoutCoordinates) {
        while (true) {
            NodeCoordinator parentLayoutCoordinates = layoutCoordinates.getParentLayoutCoordinates();
            if (parentLayoutCoordinates == null) {
                break;
            }
            layoutCoordinates = parentLayoutCoordinates;
        }
        NodeCoordinator nodeCoordinator = layoutCoordinates instanceof NodeCoordinator ? (NodeCoordinator) layoutCoordinates : null;
        if (nodeCoordinator == null) {
            return layoutCoordinates;
        }
        while (true) {
            NodeCoordinator nodeCoordinator2 = nodeCoordinator.wrappedBy;
            if (nodeCoordinator2 == null) {
                return nodeCoordinator;
            }
            nodeCoordinator = nodeCoordinator2;
        }
    }

    public static final Object getLayoutId(Measurable measurable) {
        Object parentData = measurable.getParentData();
        LayoutIdParentData layoutIdParentData = parentData instanceof LayoutIdParentData ? (LayoutIdParentData) parentData : null;
        if (layoutIdParentData != null) {
            return ((LayoutIdModifier) layoutIdParentData).layoutId;
        }
        return null;
    }

    public static final Modifier layout(Modifier modifier, Function3 function3) {
        return modifier.then(new LayoutModifierElement(function3));
    }

    public static final Modifier layoutId(String str) {
        return new LayoutIdModifierElement(str);
    }

    public static final ComposableLambdaImpl materializerOf(Modifier modifier) {
        return Okio.composableLambdaInstance(new AnonymousClass1(0, modifier), true, -1586257396);
    }

    public static final Modifier onGloballyPositioned(Modifier modifier, Function1 function1) {
        return modifier.then(new OnGloballyPositionedModifierImpl(function1));
    }

    public static final Modifier onSizeChanged(Modifier modifier, Function1 function1) {
        return modifier.then(new OnSizeChangedModifier(function1));
    }

    /* JADX INFO: renamed from: times-UQTWf7w, reason: not valid java name */
    public static final long m340timesUQTWf7w(long j, long j2) {
        float fM214getWidthimpl = Size.m214getWidthimpl(j);
        long j3 = ScaleFactor.Unspecified;
        if (!(j2 != j3)) {
            throw new IllegalStateException("ScaleFactor is unspecified".toString());
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32)) * fM214getWidthimpl;
        float fM212getHeightimpl = Size.m212getHeightimpl(j);
        if (j2 != j3) {
            return _UtilKt.Size(fIntBitsToFloat, Float.intBitsToFloat((int) (j2 & 4294967295L)) * fM212getHeightimpl);
        }
        throw new IllegalStateException("ScaleFactor is unspecified".toString());
    }

    public static final void SubcomposeLayout(SubcomposeLayoutState subcomposeLayoutState, Modifier modifier, Function2 function2, Composer composer, int i, int i2) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(-511989831);
        if ((i2 & 2) != 0) {
            modifier = Modifier.Companion.$$INSTANCE;
        }
        Modifier modifier2 = modifier;
        ComposerImpl.CompositionContextImpl compositionContextImplRememberCompositionContext = _UtilKt.rememberCompositionContext(composerImpl);
        Modifier modifierMaterialize = _UtilKt.materialize(composerImpl, modifier2);
        Density density = (Density) composerImpl.consume(CompositionLocalsKt.LocalDensity);
        LayoutDirection layoutDirection = (LayoutDirection) composerImpl.consume(CompositionLocalsKt.LocalLayoutDirection);
        ViewConfiguration viewConfiguration = (ViewConfiguration) composerImpl.consume(CompositionLocalsKt.LocalViewConfiguration);
        ShapesKt$LocalShapes$1 shapesKt$LocalShapes$1 = ShapesKt$LocalShapes$1.INSTANCE$28;
        composerImpl.startReplaceableGroup(1886828752);
        if (composerImpl.applier instanceof Applier) {
            composerImpl.m162startBaiHCIY(null, 125, null, 1);
            composerImpl.nodeExpected = true;
            int i3 = 5;
            if (composerImpl.inserting) {
                composerImpl.createNode(new Handshake.AnonymousClass2(shapesKt$LocalShapes$1, i3));
            } else {
                composerImpl.useNode();
            }
            _UtilKt.m659setimpl(composerImpl, subcomposeLayoutState, subcomposeLayoutState.setRoot);
            _UtilKt.m659setimpl(composerImpl, compositionContextImplRememberCompositionContext, subcomposeLayoutState.setCompositionContext);
            _UtilKt.m659setimpl(composerImpl, function2, subcomposeLayoutState.setMeasurePolicy);
            ComposeUiNode.Companion.getClass();
            _UtilKt.m659setimpl(composerImpl, density, ComposeUiNode.Companion.SetDensity);
            _UtilKt.m659setimpl(composerImpl, layoutDirection, ComposeUiNode.Companion.SetLayoutDirection);
            _UtilKt.m659setimpl(composerImpl, viewConfiguration, ComposeUiNode.Companion.SetViewConfiguration);
            _UtilKt.m659setimpl(composerImpl, modifierMaterialize, ComposeUiNode.Companion.SetModifier);
            composerImpl.end(true);
            composerImpl.end(false);
            composerImpl.startReplaceableGroup(-607848778);
            if (!composerImpl.getSkipping()) {
                UnsignedKt.SideEffect(new LayoutNode$_foldedChildren$1(18, subcomposeLayoutState), composerImpl);
            }
            composerImpl.end(false);
            MutableState mutableStateRememberUpdatedState = _UtilKt.rememberUpdatedState(subcomposeLayoutState, composerImpl);
            Unit unit = Unit.INSTANCE;
            composerImpl.startReplaceableGroup(1157296644);
            boolean zChanged = composerImpl.changed(mutableStateRememberUpdatedState);
            Object objNextSlot = composerImpl.nextSlot();
            if (zChanged || objNextSlot == Alignment.Companion.Empty) {
                objNextSlot = new MagnifierKt$magnifier$4$4$1(mutableStateRememberUpdatedState, i3);
                composerImpl.updateValue(objNextSlot);
            }
            composerImpl.end(false);
            UnsignedKt.DisposableEffect(unit, (Function1) objNextSlot, composerImpl);
            RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
            if (recomposeScopeImplEndRestartGroup == null) {
                return;
            }
            recomposeScopeImplEndRestartGroup.block = new SnackbarHostKt$SnackbarHost$2(subcomposeLayoutState, modifier2, function2, i, i2, 3);
            return;
        }
        _UtilKt.invalidApplier();
        throw null;
    }

    /* JADX INFO: renamed from: androidx.compose.ui.layout.LayoutKt$materializerOf$1, reason: invalid class name */
    public final class AnonymousClass1 extends Lambda implements Function3 {
        public final /* synthetic */ Object $modifier;
        public final /* synthetic */ int $r8$classId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass1(int i, Object obj) {
            super(3);
            this.$r8$classId = i;
            this.$modifier = obj;
        }

        public static final void invoke$lambda$5$lambda$4$ModeItem(AutoUpdateState autoUpdateState, String str, AutoUpdateExpr.Mode mode, Composer composer) {
            Pair pair;
            boolean z;
            ComposerImpl composerImpl = (ComposerImpl) composer;
            composerImpl.startReplaceableGroup(688633254);
            if (autoUpdateState.getMode() == mode) {
                composerImpl.startReplaceableGroup(-1850683499);
                StaticProvidableCompositionLocal staticProvidableCompositionLocal = ColorSchemeKt.LocalColorScheme;
                pair = new Pair(new Color(((ColorScheme) composerImpl.consume(staticProvidableCompositionLocal)).m126getSecondary0d7_KjU()), new Color(((ColorScheme) composerImpl.consume(staticProvidableCompositionLocal)).m118getOnSecondary0d7_KjU()));
            } else {
                composerImpl.startReplaceableGroup(-1850683369);
                StaticProvidableCompositionLocal staticProvidableCompositionLocal2 = ColorSchemeKt.LocalColorScheme;
                pair = new Pair(new Color(((ColorScheme) composerImpl.consume(staticProvidableCompositionLocal2)).m128getSurface0d7_KjU()), new Color(((ColorScheme) composerImpl.consume(staticProvidableCompositionLocal2)).m120getOnSurface0d7_KjU()));
            }
            composerImpl.end(false);
            long j = ((Color) pair.first).value;
            long j2 = ((Color) pair.second).value;
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            Modifier modifierM609backgroundbw27NRU$default = Okio.m609backgroundbw27NRU$default(ClipKt.clip(Sui.m679paddingVpY3zN4$default(SizeKt.FillWholeMaxWidth, 0.0f, 5, 1), ((Shapes) composerImpl.consume(ShapesKt.LocalShapes)).medium), ((Color) SingleValueAnimationKt.m5animateColorAsStateeuL9pac(j, null, null, composerImpl, 0, 14).getValue()).value);
            composerImpl.startReplaceableGroup(511388516);
            boolean zChanged = composerImpl.changed(autoUpdateState) | composerImpl.changed(mode);
            Object objNextSlot = composerImpl.nextSlot();
            if (zChanged || objNextSlot == Alignment.Companion.Empty) {
                objNextSlot = new NodeCoordinator.AnonymousClass1(autoUpdateState, 17, mode);
                composerImpl.updateValue(objNextSlot);
            }
            composerImpl.end(false);
            Modifier modifierM678paddingVpY3zN4 = Sui.m678paddingVpY3zN4(ActualKt.m169clickableXHw0xAI$default(modifierM609backgroundbw27NRU$default, false, null, (Function0) objNextSlot, 7), 10, 15);
            Arrangement$Center$1 arrangement$Center$1 = Arrangement.SpaceBetween;
            BiasAlignment.Vertical vertical = Alignment.Companion.CenterVertically;
            composerImpl.startReplaceableGroup(693286680);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement$Center$1, vertical, composerImpl);
            composerImpl.startReplaceableGroup(-1323940314);
            StaticProvidableCompositionLocal staticProvidableCompositionLocal3 = CompositionLocalsKt.LocalDensity;
            Density density = (Density) composerImpl.consume(staticProvidableCompositionLocal3);
            StaticProvidableCompositionLocal staticProvidableCompositionLocal4 = CompositionLocalsKt.LocalLayoutDirection;
            LayoutDirection layoutDirection = (LayoutDirection) composerImpl.consume(staticProvidableCompositionLocal4);
            StaticProvidableCompositionLocal staticProvidableCompositionLocal5 = CompositionLocalsKt.LocalViewConfiguration;
            ViewConfiguration viewConfiguration = (ViewConfiguration) composerImpl.consume(staticProvidableCompositionLocal5);
            ComposeUiNode.Companion.getClass();
            ShapesKt$LocalShapes$1 shapesKt$LocalShapes$1 = ComposeUiNode.Companion.Constructor;
            ComposableLambdaImpl composableLambdaImplMaterializerOf = LayoutKt.materializerOf(modifierM678paddingVpY3zN4);
            boolean z2 = composerImpl.applier instanceof Applier;
            if (!z2) {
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
            _UtilKt.m659setimpl(composerImpl, measurePolicyRowMeasurePolicy, anonymousClass1);
            CombinedModifier.AnonymousClass1 anonymousClass12 = ComposeUiNode.Companion.SetDensity;
            _UtilKt.m659setimpl(composerImpl, density, anonymousClass12);
            CombinedModifier.AnonymousClass1 anonymousClass13 = ComposeUiNode.Companion.SetLayoutDirection;
            _UtilKt.m659setimpl(composerImpl, layoutDirection, anonymousClass13);
            CombinedModifier.AnonymousClass1 anonymousClass14 = ComposeUiNode.Companion.SetViewConfiguration;
            _BOUNDARY$$ExternalSyntheticOutline0.m(0, composableLambdaImplMaterializerOf, _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, viewConfiguration, anonymousClass14, composerImpl), composerImpl, 2058660585);
            TextKt.m161TextfLXpl1I(str, null, ((Color) SingleValueAnimationKt.m5animateColorAsStateeuL9pac(j2, null, null, composerImpl, 0, 14).getValue()).value, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, ((Typography) composerImpl.consume(TypographyKt.LocalTypography)).labelLarge, composerImpl, 0, 0, 32762);
            composerImpl.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.Companion.TopStart, false, composerImpl);
            composerImpl.startReplaceableGroup(-1323940314);
            Density density2 = (Density) composerImpl.consume(staticProvidableCompositionLocal3);
            LayoutDirection layoutDirection2 = (LayoutDirection) composerImpl.consume(staticProvidableCompositionLocal4);
            ViewConfiguration viewConfiguration2 = (ViewConfiguration) composerImpl.consume(staticProvidableCompositionLocal5);
            ComposableLambdaImpl composableLambdaImplMaterializerOf2 = LayoutKt.materializerOf(companion);
            if (!z2) {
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
            _BOUNDARY$$ExternalSyntheticOutline0.m(0, composableLambdaImplMaterializerOf2, _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, measurePolicyRememberBoxMeasurePolicy, anonymousClass1, composerImpl, density2, anonymousClass12, composerImpl, layoutDirection2, anonymousClass13, composerImpl, viewConfiguration2, anonymousClass14, composerImpl), composerImpl, 2058660585, 730302370);
            if (autoUpdateState.getMode() == mode) {
                z = false;
                IconKt.m137Iconww6aTOc(Utf8.getCheck(), str, (Modifier) null, j2, composerImpl, 0, 4);
            } else {
                z = false;
            }
            _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, z, z, true, z);
            _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, z, z, true, z);
            composerImpl.end(z);
            composerImpl.end(z);
        }

        public final Modifier invoke(Modifier modifier, Composer composer) {
            LayoutDirection layoutDirection;
            ArtificialStackFrames artificialStackFrames = Alignment.Companion.Empty;
            int i = this.$r8$classId;
            Object obj = this.$modifier;
            switch (i) {
                case 2:
                    ComposerImpl composerImpl = (ComposerImpl) composer;
                    composerImpl.startReplaceableGroup(-992853993);
                    AndroidBringIntoViewParent androidBringIntoViewParentRememberDefaultBringIntoViewParent = ResultKt.rememberDefaultBringIntoViewParent(composerImpl);
                    composerImpl.startReplaceableGroup(1157296644);
                    boolean zChanged = composerImpl.changed(androidBringIntoViewParentRememberDefaultBringIntoViewParent);
                    Object objNextSlot = composerImpl.nextSlot();
                    if (zChanged || objNextSlot == artificialStackFrames) {
                        objNextSlot = new BringIntoViewRequesterModifier(androidBringIntoViewParentRememberDefaultBringIntoViewParent);
                        composerImpl.updateValue(objNextSlot);
                    }
                    composerImpl.end(false);
                    BringIntoViewRequesterModifier bringIntoViewRequesterModifier = (BringIntoViewRequesterModifier) objNextSlot;
                    BringIntoViewRequester bringIntoViewRequester = (BringIntoViewRequester) obj;
                    if (bringIntoViewRequester instanceof BringIntoViewRequesterImpl) {
                        UnsignedKt.DisposableEffect(bringIntoViewRequester, new Latch$await$2$2(bringIntoViewRequester, 13, bringIntoViewRequesterModifier), composerImpl);
                    }
                    composerImpl.end(false);
                    return bringIntoViewRequesterModifier;
                case 3:
                    ComposerImpl composerImpl2 = (ComposerImpl) composer;
                    composerImpl2.startReplaceableGroup(-852052847);
                    AndroidBringIntoViewParent androidBringIntoViewParentRememberDefaultBringIntoViewParent2 = ResultKt.rememberDefaultBringIntoViewParent(composerImpl2);
                    composerImpl2.startReplaceableGroup(1157296644);
                    boolean zChanged2 = composerImpl2.changed(androidBringIntoViewParentRememberDefaultBringIntoViewParent2);
                    Object objNextSlot2 = composerImpl2.nextSlot();
                    if (zChanged2 || objNextSlot2 == artificialStackFrames) {
                        objNextSlot2 = new BringIntoViewResponderModifier(androidBringIntoViewParentRememberDefaultBringIntoViewParent2);
                        composerImpl2.updateValue(objNextSlot2);
                    }
                    composerImpl2.end(false);
                    BringIntoViewResponderModifier bringIntoViewResponderModifier = (BringIntoViewResponderModifier) objNextSlot2;
                    bringIntoViewResponderModifier.responder = (BringIntoViewResponder) obj;
                    composerImpl2.end(false);
                    return bringIntoViewResponderModifier;
                case 4:
                default:
                    ComposerImpl composerImpl3 = (ComposerImpl) composer;
                    composerImpl3.startReplaceableGroup(1980580247);
                    Density density = (Density) composerImpl3.consume(CompositionLocalsKt.LocalDensity);
                    composerImpl3.startReplaceableGroup(-492369756);
                    Object objNextSlot3 = composerImpl3.nextSlot();
                    if (objNextSlot3 == artificialStackFrames) {
                        objNextSlot3 = _UtilKt.mutableStateOf$default(new IntSize(0L));
                        composerImpl3.updateValue(objNextSlot3);
                    }
                    composerImpl3.end(false);
                    MutableState mutableState = (MutableState) objNextSlot3;
                    NodeCoordinator.AnonymousClass1 anonymousClass1 = new NodeCoordinator.AnonymousClass1((TextFieldSelectionManager) obj, 6, mutableState);
                    composerImpl3.startReplaceableGroup(511388516);
                    boolean zChanged3 = composerImpl3.changed(mutableState) | composerImpl3.changed(density);
                    Object objNextSlot4 = composerImpl3.nextSlot();
                    if (zChanged3 || objNextSlot4 == artificialStackFrames) {
                        objNextSlot4 = new LayoutKt$MainPageLayout$1$3$1(density, mutableState, 2);
                        composerImpl3.updateValue(objNextSlot4);
                    }
                    composerImpl3.end(false);
                    AnimationVector2D animationVector2D = SelectionMagnifierKt.UnspecifiedAnimationVector2D;
                    Modifier modifierComposed$default = _UtilKt.composed$default(modifier, new ComposerImpl$recordInsert$1(anonymousClass1, 4, (Function1) objNextSlot4));
                    composerImpl3.end(false);
                    return modifierComposed$default;
                case 5:
                    ComposerImpl composerImpl4 = (ComposerImpl) composer;
                    composerImpl4.startReplaceableGroup(1582736677);
                    Density density2 = (Density) composerImpl4.consume(CompositionLocalsKt.LocalDensity);
                    FontFamily.Resolver resolver = (FontFamily.Resolver) composerImpl4.consume(CompositionLocalsKt.LocalFontFamilyResolver);
                    LayoutDirection layoutDirection2 = (LayoutDirection) composerImpl4.consume(CompositionLocalsKt.LocalLayoutDirection);
                    TextStyle textStyle = (TextStyle) obj;
                    composerImpl4.startReplaceableGroup(511388516);
                    boolean zChanged4 = composerImpl4.changed(textStyle) | composerImpl4.changed(layoutDirection2);
                    Object objNextSlot5 = composerImpl4.nextSlot();
                    if (zChanged4 || objNextSlot5 == artificialStackFrames) {
                        objNextSlot5 = _UtilKt.resolveDefaults(textStyle, layoutDirection2);
                        composerImpl4.updateValue(objNextSlot5);
                    }
                    composerImpl4.end(false);
                    TextStyle textStyle2 = (TextStyle) objNextSlot5;
                    composerImpl4.startReplaceableGroup(511388516);
                    boolean zChanged5 = composerImpl4.changed(resolver) | composerImpl4.changed(textStyle2);
                    Object objNextSlot6 = composerImpl4.nextSlot();
                    if (zChanged5 || objNextSlot6 == artificialStackFrames) {
                        SpanStyle spanStyle = textStyle2.spanStyle;
                        FontFamily fontFamily = spanStyle.fontFamily;
                        FontWeight fontWeight = spanStyle.fontWeight;
                        if (fontWeight == null) {
                            fontWeight = FontWeight.Normal;
                        }
                        FontStyle fontStyle = spanStyle.fontStyle;
                        int i2 = fontStyle != null ? fontStyle.value : 0;
                        FontSynthesis fontSynthesis = spanStyle.fontSynthesis;
                        objNextSlot6 = ((FontFamilyResolverImpl) resolver).m434resolveDPcqOEQ(fontFamily, fontWeight, i2, fontSynthesis != null ? fontSynthesis.value : 1);
                        composerImpl4.updateValue(objNextSlot6);
                    }
                    composerImpl4.end(false);
                    State state = (State) objNextSlot6;
                    composerImpl4.startReplaceableGroup(-492369756);
                    Object objNextSlot7 = composerImpl4.nextSlot();
                    if (objNextSlot7 == artificialStackFrames) {
                        layoutDirection = layoutDirection2;
                        objNextSlot7 = new TextFieldSize(layoutDirection2, density2, resolver, textStyle, state.getValue());
                        composerImpl4.updateValue(objNextSlot7);
                    } else {
                        layoutDirection = layoutDirection2;
                    }
                    composerImpl4.end(false);
                    TextFieldSize textFieldSize = (TextFieldSize) objNextSlot7;
                    Object value = state.getValue();
                    if (layoutDirection != textFieldSize.layoutDirection || !UnsignedKt.areEqual(density2, textFieldSize.density) || !UnsignedKt.areEqual(resolver, textFieldSize.fontFamilyResolver) || !UnsignedKt.areEqual(textStyle2, textFieldSize.resolvedStyle) || !UnsignedKt.areEqual(value, textFieldSize.typeface)) {
                        textFieldSize.layoutDirection = layoutDirection;
                        textFieldSize.density = density2;
                        textFieldSize.fontFamilyResolver = resolver;
                        textFieldSize.resolvedStyle = textStyle2;
                        textFieldSize.typeface = value;
                        textFieldSize.minSize = TextFieldDelegateKt.computeSizeForDefaultText(textStyle2, density2, resolver, TextFieldDelegateKt.EmptyTextReplacement, 1);
                    }
                    Modifier modifierLayout = LayoutKt.layout(Modifier.Companion.$$INSTANCE, new AnonymousClass1(4, textFieldSize));
                    composerImpl4.end(false);
                    return modifierLayout;
            }
        }

        public final void invoke$1(Composer composer, int i) {
            ComposerImpl composerImpl;
            String str;
            ComposerImpl composerImpl2;
            Pair pair;
            ArtificialStackFrames artificialStackFrames = Alignment.Companion.Empty;
            int i2 = this.$r8$classId;
            Object obj = this.$modifier;
            switch (i2) {
                case 10:
                    if ((i & 81) == 16) {
                        ComposerImpl composerImpl3 = (ComposerImpl) composer;
                        if (composerImpl3.getSkipping()) {
                            composerImpl3.skipToGroupEnd();
                            return;
                        }
                    }
                    int iOrdinal = ((LaunchMode) obj).ordinal();
                    if (iOrdinal == 0) {
                        composerImpl2 = (ComposerImpl) composer;
                        I18nImpl i18nImplM = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl2, -527684221, composerImpl2, 8263134, 1157296644);
                        boolean zChanged = composerImpl2.changed(i18nImplM);
                        Object objNextSlot = composerImpl2.nextSlot();
                        if (zChanged || objNextSlot == artificialStackFrames) {
                            objNextSlot = i18nImplM.RES.getString(R.string.i18n_settings_categories_launch_mode_basic_name);
                            composerImpl2.updateValue(objNextSlot);
                        }
                        composerImpl2.end(false);
                        String str2 = (String) objNextSlot;
                        composerImpl2.end(false);
                        I18nImpl t = com.github.kr328.clash.app.text.TextKt.getT(composerImpl2);
                        composerImpl2.startReplaceableGroup(371244696);
                        composerImpl2.startReplaceableGroup(1157296644);
                        boolean zChanged2 = composerImpl2.changed(t);
                        Object objNextSlot2 = composerImpl2.nextSlot();
                        if (zChanged2 || objNextSlot2 == artificialStackFrames) {
                            objNextSlot2 = t.RES.getString(R.string.i18n_settings_categories_launch_mode_basic_desc);
                            composerImpl2.updateValue(objNextSlot2);
                        }
                        composerImpl2.end(false);
                        composerImpl2.end(false);
                        pair = new Pair(str2, (String) objNextSlot2);
                    } else if (iOrdinal == 1) {
                        composerImpl2 = (ComposerImpl) composer;
                        I18nImpl i18nImplM2 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl2, -527684059, composerImpl2, -1651168177, 1157296644);
                        boolean zChanged3 = composerImpl2.changed(i18nImplM2);
                        Object objNextSlot3 = composerImpl2.nextSlot();
                        if (zChanged3 || objNextSlot3 == artificialStackFrames) {
                            objNextSlot3 = i18nImplM2.RES.getString(R.string.i18n_settings_categories_launch_mode_run_as_name);
                            composerImpl2.updateValue(objNextSlot3);
                        }
                        composerImpl2.end(false);
                        String str3 = (String) objNextSlot3;
                        composerImpl2.end(false);
                        I18nImpl t2 = com.github.kr328.clash.app.text.TextKt.getT(composerImpl2);
                        composerImpl2.startReplaceableGroup(-1288186615);
                        composerImpl2.startReplaceableGroup(1157296644);
                        boolean zChanged4 = composerImpl2.changed(t2);
                        Object objNextSlot4 = composerImpl2.nextSlot();
                        if (zChanged4 || objNextSlot4 == artificialStackFrames) {
                            objNextSlot4 = t2.RES.getString(R.string.i18n_settings_categories_launch_mode_run_as_desc);
                            composerImpl2.updateValue(objNextSlot4);
                        }
                        composerImpl2.end(false);
                        composerImpl2.end(false);
                        pair = new Pair(str3, (String) objNextSlot4);
                    } else {
                        if (iOrdinal != 2) {
                            ComposerImpl composerImpl4 = (ComposerImpl) composer;
                            composerImpl4.startReplaceableGroup(-527688275);
                            composerImpl4.end(false);
                            throw new StartupException();
                        }
                        composerImpl2 = (ComposerImpl) composer;
                        I18nImpl i18nImplM3 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl2, -527683893, composerImpl2, -1061016813, 1157296644);
                        boolean zChanged5 = composerImpl2.changed(i18nImplM3);
                        Object objNextSlot5 = composerImpl2.nextSlot();
                        if (zChanged5 || objNextSlot5 == artificialStackFrames) {
                            objNextSlot5 = i18nImplM3.RES.getString(R.string.i18n_settings_categories_launch_mode_shizuku_name);
                            composerImpl2.updateValue(objNextSlot5);
                        }
                        composerImpl2.end(false);
                        String str4 = (String) objNextSlot5;
                        composerImpl2.end(false);
                        I18nImpl t3 = com.github.kr328.clash.app.text.TextKt.getT(composerImpl2);
                        composerImpl2.startReplaceableGroup(-128086707);
                        composerImpl2.startReplaceableGroup(1157296644);
                        boolean zChanged6 = composerImpl2.changed(t3);
                        Object objNextSlot6 = composerImpl2.nextSlot();
                        if (zChanged6 || objNextSlot6 == artificialStackFrames) {
                            objNextSlot6 = t3.RES.getString(R.string.i18n_settings_categories_launch_mode_shizuku_desc);
                            composerImpl2.updateValue(objNextSlot6);
                        }
                        composerImpl2.end(false);
                        composerImpl2.end(false);
                        pair = new Pair(str4, (String) objNextSlot6);
                    }
                    composerImpl2.end(false);
                    String str5 = (String) pair.first;
                    String str6 = (String) pair.second;
                    ImageVector imageVectorBuild = _UtilKt._tag;
                    if (imageVectorBuild == null) {
                        ImageVector.Builder builder = new ImageVector.Builder("Outlined.Tag", 24.0f, 24.0f, 24.0f, 24.0f);
                        int i3 = VectorKt.$r8$clinit;
                        SolidColor solidColor = new SolidColor(Color.Black);
                        CertificatePinner.Builder builder2 = new CertificatePinner.Builder(0);
                        builder2.moveTo(20.0f, 10.0f);
                        builder2.verticalLineTo(8.0f);
                        builder2.horizontalLineToRelative(-4.0f);
                        builder2.verticalLineTo(4.0f);
                        builder2.horizontalLineToRelative(-2.0f);
                        builder2.verticalLineToRelative(4.0f);
                        builder2.horizontalLineToRelative(-4.0f);
                        builder2.verticalLineTo(4.0f);
                        builder2.horizontalLineTo(8.0f);
                        builder2.verticalLineToRelative(4.0f);
                        builder2.horizontalLineTo(4.0f);
                        builder2.verticalLineToRelative(2.0f);
                        builder2.horizontalLineToRelative(4.0f);
                        builder2.verticalLineToRelative(4.0f);
                        builder2.horizontalLineTo(4.0f);
                        builder2.verticalLineToRelative(2.0f);
                        builder2.horizontalLineToRelative(4.0f);
                        builder2.verticalLineToRelative(4.0f);
                        builder2.horizontalLineToRelative(2.0f);
                        builder2.verticalLineToRelative(-4.0f);
                        builder2.horizontalLineToRelative(4.0f);
                        builder2.verticalLineToRelative(4.0f);
                        builder2.horizontalLineToRelative(2.0f);
                        builder2.verticalLineToRelative(-4.0f);
                        builder2.horizontalLineToRelative(4.0f);
                        builder2.verticalLineToRelative(-2.0f);
                        builder2.horizontalLineToRelative(-4.0f);
                        builder2.verticalLineToRelative(-4.0f);
                        builder2.horizontalLineTo(20.0f);
                        builder2.close();
                        builder2.moveTo(14.0f, 14.0f);
                        builder2.horizontalLineToRelative(-4.0f);
                        builder2.verticalLineToRelative(-4.0f);
                        builder2.horizontalLineToRelative(4.0f);
                        builder2.verticalLineTo(14.0f);
                        builder2.close();
                        ImageVector.Builder.m323addPathoIyEayM$default(builder, builder2.pins, 0, solidColor, 1.0f, 2, 1.0f);
                        imageVectorBuild = builder.build();
                        _UtilKt._tag = imageVectorBuild;
                    }
                    Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                    IconKt.m137Iconww6aTOc(imageVectorBuild, str5, SizeKt.m58size3ABfNKs(companion, 24), 0L, composer, 384, 8);
                    Sui.Spacer(SizeKt.m60width3ABfNKs(companion, 20), composer, 6);
                    ComposerImpl composerImpl5 = (ComposerImpl) composer;
                    composerImpl5.startReplaceableGroup(-483455358);
                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.Start, composerImpl5);
                    composerImpl5.startReplaceableGroup(-1323940314);
                    Density density = (Density) composerImpl5.consume(CompositionLocalsKt.LocalDensity);
                    LayoutDirection layoutDirection = (LayoutDirection) composerImpl5.consume(CompositionLocalsKt.LocalLayoutDirection);
                    ViewConfiguration viewConfiguration = (ViewConfiguration) composerImpl5.consume(CompositionLocalsKt.LocalViewConfiguration);
                    ComposeUiNode.Companion.getClass();
                    ShapesKt$LocalShapes$1 shapesKt$LocalShapes$1 = ComposeUiNode.Companion.Constructor;
                    ComposableLambdaImpl composableLambdaImplMaterializerOf = LayoutKt.materializerOf(companion);
                    if (!(composerImpl5.applier instanceof Applier)) {
                        _UtilKt.invalidApplier();
                        throw null;
                    }
                    composerImpl5.startReusableNode();
                    if (composerImpl5.inserting) {
                        composerImpl5.createNode(shapesKt$LocalShapes$1);
                    } else {
                        composerImpl5.useNode();
                    }
                    composerImpl5.reusing = false;
                    _UtilKt.m659setimpl(composerImpl5, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                    _UtilKt.m659setimpl(composerImpl5, density, ComposeUiNode.Companion.SetDensity);
                    _UtilKt.m659setimpl(composerImpl5, layoutDirection, ComposeUiNode.Companion.SetLayoutDirection);
                    _BOUNDARY$$ExternalSyntheticOutline0.m(0, composableLambdaImplMaterializerOf, _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl5, viewConfiguration, ComposeUiNode.Companion.SetViewConfiguration, composerImpl5), composerImpl5, 2058660585);
                    StaticProvidableCompositionLocal staticProvidableCompositionLocal = TypographyKt.LocalTypography;
                    TextKt.m161TextfLXpl1I(str5, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, ((Typography) composerImpl5.consume(staticProvidableCompositionLocal)).bodyLarge, composerImpl5, 0, 0, 32766);
                    Sui.Spacer(SizeKt.m57height3ABfNKs(companion, 2), composerImpl5, 6);
                    TextKt.m161TextfLXpl1I(str6, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, ((Typography) composerImpl5.consume(staticProvidableCompositionLocal)).bodyMedium, composerImpl5, 0, 0, 32766);
                    _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl5, false, true, false, false);
                    return;
                default:
                    if ((i & 81) == 16) {
                        ComposerImpl composerImpl6 = (ComposerImpl) composer;
                        if (composerImpl6.getSkipping()) {
                            composerImpl6.skipToGroupEnd();
                            return;
                        }
                    }
                    if (AppKt$AppProperties$1.invoke$lambda$0$1((State) obj)) {
                        composerImpl = (ComposerImpl) composer;
                        I18nImpl i18nImplM4 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, -1975349081, composerImpl, 1169614389, 1157296644);
                        boolean zChanged7 = composerImpl.changed(i18nImplM4);
                        Object objNextSlot7 = composerImpl.nextSlot();
                        if (zChanged7 || objNextSlot7 == artificialStackFrames) {
                            objNextSlot7 = i18nImplM4.RES.getString(R.string.i18n_settings_launching_runas_managing_uninstall);
                            composerImpl.updateValue(objNextSlot7);
                        }
                        composerImpl.end(false);
                        str = (String) objNextSlot7;
                        composerImpl.end(false);
                    } else {
                        composerImpl = (ComposerImpl) composer;
                        I18nImpl i18nImplM5 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, -1975348976, composerImpl, 442818478, 1157296644);
                        boolean zChanged8 = composerImpl.changed(i18nImplM5);
                        Object objNextSlot8 = composerImpl.nextSlot();
                        if (zChanged8 || objNextSlot8 == artificialStackFrames) {
                            objNextSlot8 = i18nImplM5.RES.getString(R.string.i18n_settings_launching_runas_managing_install);
                            composerImpl.updateValue(objNextSlot8);
                        }
                        composerImpl.end(false);
                        str = (String) objNextSlot8;
                        composerImpl.end(false);
                    }
                    composerImpl.end(false);
                    TextKt.m161TextfLXpl1I(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, 0, 0, 65534);
                    return;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:82:0x032e  */
        /* JADX WARN: Removed duplicated region for block: B:88:0x03ba  */
        @Override // kotlin.jvm.functions.Function3
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invoke(java.lang.Object r48, java.lang.Object r49, java.lang.Object r50) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 1278
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.layout.LayoutKt.AnonymousClass1.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
        }

        public final void invoke(Composer composer) {
            int i = this.$r8$classId;
            Object obj = this.$modifier;
            switch (i) {
                case 7:
                    String str = (String) obj;
                    ComposerImpl composerImpl = (ComposerImpl) composer;
                    composerImpl.startReplaceableGroup(-483455358);
                    Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.Start, composerImpl);
                    composerImpl.startReplaceableGroup(-1323940314);
                    Density density = (Density) composerImpl.consume(CompositionLocalsKt.LocalDensity);
                    LayoutDirection layoutDirection = (LayoutDirection) composerImpl.consume(CompositionLocalsKt.LocalLayoutDirection);
                    ViewConfiguration viewConfiguration = (ViewConfiguration) composerImpl.consume(CompositionLocalsKt.LocalViewConfiguration);
                    ComposeUiNode.Companion.getClass();
                    ShapesKt$LocalShapes$1 shapesKt$LocalShapes$1 = ComposeUiNode.Companion.Constructor;
                    ComposableLambdaImpl composableLambdaImplMaterializerOf = LayoutKt.materializerOf(companion);
                    if (composerImpl.applier instanceof Applier) {
                        composerImpl.startReusableNode();
                        if (composerImpl.inserting) {
                            composerImpl.createNode(shapesKt$LocalShapes$1);
                        } else {
                            composerImpl.useNode();
                        }
                        composerImpl.reusing = false;
                        _UtilKt.m659setimpl(composerImpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                        _UtilKt.m659setimpl(composerImpl, density, ComposeUiNode.Companion.SetDensity);
                        _UtilKt.m659setimpl(composerImpl, layoutDirection, ComposeUiNode.Companion.SetLayoutDirection);
                        _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, viewConfiguration, ComposeUiNode.Companion.SetViewConfiguration, composerImpl, composableLambdaImplMaterializerOf, composerImpl, 0, 2058660585);
                        Sui.Spacer(SizeKt.m57height3ABfNKs(companion, 10), composerImpl, 6);
                        Okio.Crossfade(str, (Modifier) null, (FiniteAnimationSpec) null, (String) null, ComposableSingletons$StatusKt.f56lambda1, composerImpl, 24576, 14);
                        _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, false, true, false, false);
                        return;
                    }
                    _UtilKt.invalidApplier();
                    throw null;
                default:
                    ((OverlayState) obj).content.invoke(composer, 0);
                    return;
            }
        }
    }
}
