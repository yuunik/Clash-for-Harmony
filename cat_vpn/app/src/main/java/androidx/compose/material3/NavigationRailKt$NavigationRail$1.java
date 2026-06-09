package androidx.compose.material3;

import _COROUTINE.ArtificialStackFrames;
import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.foundation.MagnifierKt$magnifier$1;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.Arrangement$End$1;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FillModifier;
import androidx.compose.foundation.layout.InsetsPaddingModifier;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SizeModifier;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsPaddingKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory;
import androidx.compose.foundation.lazy.layout.LazyLayoutKt$LazyLayout$1;
import androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState;
import androidx.compose.foundation.lazy.layout.LazySaveableStateHolder;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.material3.tokens.NavigationRailTokens;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.saveable.SaveableStateHolderImpl;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.ActualKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.SubcomposeLayoutState;
import androidx.compose.ui.modifier.ProvidableModifierLocal;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.Owner;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.platform.AndroidUriHandler;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.UriHandler;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import com.github.kr328.clash.app.api.Listeners$Listener;
import com.github.kr328.clash.app.api.Listeners$Type;
import com.github.kr328.clash.app.main.overview.ViewModel;
import com.github.kr328.clash.app.main.profiles.editor.AutoUpdateExpr;
import com.github.kr328.clash.app.main.settings.preference.ComposableSingletons$UniqueListKt;
import com.github.kr328.clash.app.main.settings.preference.ScreenKt$Screen$1$1$scope$1;
import java.util.Map;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import okhttp3.CertificatePinner$check$1;
import okio.Okio;
import okio._UtilKt;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class NavigationRailKt$NavigationRail$1 extends Lambda implements Function2 {
    public final /* synthetic */ int $$dirty;
    public final /* synthetic */ Object $content;
    public final /* synthetic */ Object $header;
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object $windowInsets;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavigationRailKt$NavigationRail$1(WindowInsets windowInsets, Function3 function3, int i, Function3 function32) {
        super(2);
        this.$r8$classId = 0;
        this.$windowInsets = windowInsets;
        this.$header = function3;
        this.$$dirty = i;
        this.$content = function32;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        Unit unit = Unit.INSTANCE;
        switch (this.$r8$classId) {
            case 0:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            case 1:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            case 2:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            case 3:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            case 4:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            case 5:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            case 6:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            case 7:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            case 8:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            case 9:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            case 10:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            case 11:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            case 12:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            case 13:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            case 14:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            case 15:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            default:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
        }
        return unit;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavigationRailKt$NavigationRail$1(NavigationRailItemColors navigationRailItemColors, int i, Shape shape, State state) {
        super(2);
        this.$r8$classId = 5;
        this.$windowInsets = navigationRailItemColors;
        this.$$dirty = i;
        this.$header = shape;
        this.$content = state;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavigationRailKt$NavigationRail$1(ScreenKt$Screen$1$1$scope$1 screenKt$Screen$1$1$scope$1, Function2 function2, Function3 function3, int i) {
        super(2);
        this.$r8$classId = 14;
        this.$windowInsets = screenKt$Screen$1$1$scope$1;
        this.$content = function2;
        this.$header = function3;
        this.$$dirty = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ NavigationRailKt$NavigationRail$1(Object obj, Object obj2, Object obj3, int i, int i2) {
        super(2);
        this.$r8$classId = i2;
        this.$windowInsets = obj;
        this.$header = obj2;
        this.$content = obj3;
        this.$$dirty = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavigationRailKt$NavigationRail$1(Function3 function3, int i, PaddingValuesImpl paddingValuesImpl) {
        super(2);
        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
        this.$r8$classId = 15;
        this.$header = function3;
        this.$$dirty = i;
        this.$windowInsets = columnScopeInstance;
        this.$content = paddingValuesImpl;
    }

    public final void invoke(Composer composer, int i) {
        ArtificialStackFrames artificialStackFrames = Alignment.Companion.Empty;
        int i2 = 14;
        int i3 = this.$r8$classId;
        int i4 = this.$$dirty;
        Object obj = this.$content;
        Object obj2 = this.$header;
        Object obj3 = this.$windowInsets;
        switch (i3) {
            case 0:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl = (ComposerImpl) composer;
                    if (composerImpl.getSkipping()) {
                        composerImpl.skipToGroupEnd();
                        return;
                    }
                }
                Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                FillModifier fillModifier = SizeKt.FillWholeMaxHeight;
                ProvidableModifierLocal providableModifierLocal = WindowInsetsPaddingKt.ModifierLocalConsumedWindowInsets;
                Modifier modifierThen = fillModifier.then(new InsetsPaddingModifier((WindowInsets) obj3)).then(new SizeModifier((2 & 1) != 0 ? Float.NaN : NavigationRailTokens.ContainerWidth, 0.0f, (2 & 2) != 0 ? Float.NaN : 0.0f, 0.0f, 10));
                float f = NavigationRailKt.NavigationRailVerticalPadding;
                Modifier modifierSemantics = ResultKt.semantics(Sui.m679paddingVpY3zN4$default(modifierThen, 0.0f, f, 1), false, MagnifierKt$magnifier$1.INSTANCE$19);
                BiasAlignment.Horizontal horizontal = Alignment.Companion.CenterHorizontally;
                Arrangement$End$1 arrangement$End$1 = Arrangement.Start;
                Arrangement.SpacedAligned spacedAligned = new Arrangement.SpacedAligned(f);
                Function3 function3 = (Function3) obj2;
                Function3 function32 = (Function3) obj;
                ComposerImpl composerImpl2 = (ComposerImpl) composer;
                composerImpl2.startReplaceableGroup(-483455358);
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(spacedAligned, horizontal, composer);
                composerImpl2.startReplaceableGroup(-1323940314);
                Density density = (Density) composerImpl2.consume(CompositionLocalsKt.LocalDensity);
                LayoutDirection layoutDirection = (LayoutDirection) composerImpl2.consume(CompositionLocalsKt.LocalLayoutDirection);
                ViewConfiguration viewConfiguration = (ViewConfiguration) composerImpl2.consume(CompositionLocalsKt.LocalViewConfiguration);
                ComposeUiNode.Companion.getClass();
                ShapesKt$LocalShapes$1 shapesKt$LocalShapes$1 = ComposeUiNode.Companion.Constructor;
                ComposableLambdaImpl composableLambdaImplMaterializerOf = LayoutKt.materializerOf(modifierSemantics);
                if (composerImpl2.applier instanceof Applier) {
                    composerImpl2.startReusableNode();
                    if (composerImpl2.inserting) {
                        composerImpl2.createNode(shapesKt$LocalShapes$1);
                    } else {
                        composerImpl2.useNode();
                    }
                    composerImpl2.reusing = false;
                    _UtilKt.m659setimpl(composer, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                    _UtilKt.m659setimpl(composer, density, ComposeUiNode.Companion.SetDensity);
                    _UtilKt.m659setimpl(composer, layoutDirection, ComposeUiNode.Companion.SetLayoutDirection);
                    _UtilKt.m659setimpl(composer, viewConfiguration, ComposeUiNode.Companion.SetViewConfiguration);
                    composerImpl2.enableReusing();
                    composableLambdaImplMaterializerOf.invoke((Object) new SkippableUpdater(composer), (Object) composer, (Object) 0);
                    composerImpl2.startReplaceableGroup(2058660585);
                    composerImpl2.startReplaceableGroup(-1163856341);
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    composerImpl2.startReplaceableGroup(-1267890579);
                    composerImpl2.startReplaceableGroup(716053607);
                    if (function3 != null) {
                        function3.invoke(columnScopeInstance, composer, Integer.valueOf(((i4 >> 6) & 112) | 6));
                        Sui.Spacer(SizeKt.m57height3ABfNKs(companion, NavigationRailKt.NavigationRailHeaderPadding), composer, 6);
                    }
                    composerImpl2.end(false);
                    function32.invoke(columnScopeInstance, composer, Integer.valueOf(((i4 >> 12) & 112) | 6));
                    composerImpl2.end(false);
                    _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl2, false, false, true, false);
                    composerImpl2.end(false);
                    return;
                }
                _UtilKt.invalidApplier();
                throw null;
            case 1:
                ActualKt.PressedInteractionSourceDisposableEffect((MutableInteractionSourceImpl) obj3, (MutableState) obj2, (Map) obj, composer, _UtilKt.updateChangedFlags(i4 | 1));
                return;
            case 2:
                ResultKt.LazyLayoutPrefetcher((LazyLayoutPrefetchState) obj3, (LazyLayoutItemContentFactory) obj2, (SubcomposeLayoutState) obj, composer, _UtilKt.updateChangedFlags(i4 | 1));
                return;
            case 3:
                ((LazySaveableStateHolder) obj3).SaveableStateProvider(obj2, (Function2) obj, composer, _UtilKt.updateChangedFlags(i4 | 1));
                return;
            case 4:
                _UtilKt.CoreTextFieldRootBox((Modifier) obj3, (TextFieldSelectionManager) obj2, (Function2) obj, composer, _UtilKt.updateChangedFlags(i4 | 1));
                return;
            case 5:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl3 = (ComposerImpl) composer;
                    if (composerImpl3.getSkipping()) {
                        composerImpl3.skipToGroupEnd();
                        return;
                    }
                }
                Modifier modifierLayoutId = LayoutKt.layoutId("indicator");
                NavigationRailItemColors navigationRailItemColors = (NavigationRailItemColors) obj3;
                navigationRailItemColors.getClass();
                ComposerImpl composerImpl4 = (ComposerImpl) composer;
                composerImpl4.startReplaceableGroup(618271448);
                composerImpl4.end(false);
                float fFloatValue = ((Number) ((State) obj).getValue()).floatValue();
                long j = navigationRailItemColors.selectedIndicatorColor;
                BoxKt.Box(Okio.m608backgroundbw27NRU(modifierLayoutId, Matrix.Color(Color.m257getRedimpl(j), Color.m256getGreenimpl(j), Color.m254getBlueimpl(j), fFloatValue, Color.m255getColorSpaceimpl(j)), (Shape) obj2), composer, 0);
                return;
            case 6:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl5 = (ComposerImpl) composer;
                    if (composerImpl5.getSkipping()) {
                        composerImpl5.skipToGroupEnd();
                        return;
                    }
                }
                Modifier modifierLayoutId2 = LayoutKt.layoutId("Container");
                float f2 = OutlinedTextFieldKt.OutlinedTextFieldInnerPadding;
                Modifier modifierDrawWithContent = ClipKt.drawWithContent(modifierLayoutId2, new OutlinedTextFieldKt$outlineCutout$1(((Size) ((MutableState) obj3).getValue()).packedValue, (PaddingValuesImpl) obj2));
                Function2 function2 = (Function2) obj;
                ComposerImpl composerImpl6 = (ComposerImpl) composer;
                composerImpl6.startReplaceableGroup(733328855);
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.Companion.TopStart, true, composer);
                composerImpl6.startReplaceableGroup(-1323940314);
                Density density2 = (Density) composerImpl6.consume(CompositionLocalsKt.LocalDensity);
                LayoutDirection layoutDirection2 = (LayoutDirection) composerImpl6.consume(CompositionLocalsKt.LocalLayoutDirection);
                ViewConfiguration viewConfiguration2 = (ViewConfiguration) composerImpl6.consume(CompositionLocalsKt.LocalViewConfiguration);
                ComposeUiNode.Companion.getClass();
                ShapesKt$LocalShapes$1 shapesKt$LocalShapes$12 = ComposeUiNode.Companion.Constructor;
                ComposableLambdaImpl composableLambdaImplMaterializerOf2 = LayoutKt.materializerOf(modifierDrawWithContent);
                if (composerImpl6.applier instanceof Applier) {
                    composerImpl6.startReusableNode();
                    if (composerImpl6.inserting) {
                        composerImpl6.createNode(shapesKt$LocalShapes$12);
                    } else {
                        composerImpl6.useNode();
                    }
                    composerImpl6.reusing = false;
                    _UtilKt.m659setimpl(composer, measurePolicyRememberBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                    _UtilKt.m659setimpl(composer, density2, ComposeUiNode.Companion.SetDensity);
                    _UtilKt.m659setimpl(composer, layoutDirection2, ComposeUiNode.Companion.SetLayoutDirection);
                    _UtilKt.m659setimpl(composer, viewConfiguration2, ComposeUiNode.Companion.SetViewConfiguration);
                    composerImpl6.enableReusing();
                    composableLambdaImplMaterializerOf2.invoke((Object) new SkippableUpdater(composer), (Object) composer, (Object) 0);
                    composerImpl6.startReplaceableGroup(2058660585);
                    composerImpl6.startReplaceableGroup(-2137368960);
                    composerImpl6.startReplaceableGroup(1492929242);
                    function2.invoke(composer, Integer.valueOf((i4 >> 15) & 14));
                    composerImpl6.end(false);
                    composerImpl6.end(false);
                    _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl6, false, true, false, false);
                    return;
                }
                _UtilKt.invalidApplier();
                throw null;
            case 7:
                ((ComposableLambdaImpl) obj3).invoke(obj2, obj, composer, i4 | 1);
                return;
            case 8:
                ((SaveableStateHolderImpl) obj3).SaveableStateProvider(obj2, (Function2) obj, composer, _UtilKt.updateChangedFlags(i4 | 1));
                return;
            case 9:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl7 = (ComposerImpl) composer;
                    if (composerImpl7.getSkipping()) {
                        composerImpl7.skipToGroupEnd();
                        return;
                    }
                }
                CompositionLocalsKt.ProvideCommonCompositionLocals((AndroidComposeView) obj3, (AndroidUriHandler) obj2, (Function2) obj, composer, ((i4 << 3) & 896) | 72);
                return;
            case 10:
                CompositionLocalsKt.ProvideCommonCompositionLocals((Owner) obj3, (UriHandler) obj2, (Function2) obj, composer, _UtilKt.updateChangedFlags(i4 | 1));
                return;
            case 11:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl8 = (ComposerImpl) composer;
                    if (composerImpl8.getSkipping()) {
                        composerImpl8.skipToGroupEnd();
                        return;
                    }
                }
                ComposerImpl composerImpl9 = (ComposerImpl) composer;
                composerImpl9.startReplaceableGroup(-492369756);
                Object objNextSlot = composerImpl9.nextSlot();
                if (objNextSlot == artificialStackFrames) {
                    objNextSlot = _UtilKt.mutableStateOf$default(Boolean.FALSE);
                    composerImpl9.updateValue(objNextSlot);
                }
                composerImpl9.end(false);
                MutableState mutableState = (MutableState) objNextSlot;
                Okio.Crossfade(Boolean.valueOf(((Boolean) mutableState.getValue()).booleanValue()), (Modifier) null, (FiniteAnimationSpec) null, (String) null, Okio.composableLambda(composerImpl9, -1917658050, new LazyLayoutKt$LazyLayout$1(mutableState, (Set) obj3, (Function1) obj2, (Function1) obj, this.$$dirty)), composerImpl9, 24576, 14);
                return;
            case 12:
                ResultKt.access$Listener((ViewModel) obj3, (Listeners$Type) obj2, (Listeners$Listener) obj, composer, _UtilKt.updateChangedFlags(i4 | 1));
                return;
            case 13:
                Okio.AutoUpdatePage((Function0) obj3, (Function1) obj2, (AutoUpdateExpr) obj, composer, _UtilKt.updateChangedFlags(i4 | 1));
                return;
            case 14:
                ActualKt.Category((ScreenKt$Screen$1$1$scope$1) obj3, (Function2) obj, (Function3) obj2, composer, _UtilKt.updateChangedFlags(i4 | 1));
                return;
            case 15:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl10 = (ComposerImpl) composer;
                    if (composerImpl10.getSkipping()) {
                        composerImpl10.skipToGroupEnd();
                        return;
                    }
                }
                ((Function3) obj2).invoke(new ScreenKt$Screen$1$1$scope$1((ColumnScope) obj3, (PaddingValuesImpl) obj), composer, Integer.valueOf(i4 & 112));
                return;
            default:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl11 = (ComposerImpl) composer;
                    if (composerImpl11.getSkipping()) {
                        composerImpl11.skipToGroupEnd();
                        return;
                    }
                }
                Function1 function1 = (Function1) obj3;
                SnapshotStateList snapshotStateList = (SnapshotStateList) obj2;
                MutableState mutableState2 = (MutableState) obj;
                ComposerImpl composerImpl12 = (ComposerImpl) composer;
                composerImpl12.startReplaceableGroup(1618982084);
                boolean zChanged = composerImpl12.changed(function1) | composerImpl12.changed(snapshotStateList) | composerImpl12.changed(mutableState2);
                Object objNextSlot2 = composerImpl12.nextSlot();
                if (zChanged || objNextSlot2 == artificialStackFrames) {
                    objNextSlot2 = new CertificatePinner$check$1(function1, snapshotStateList, mutableState2, i2);
                    composerImpl12.updateValue(objNextSlot2);
                }
                composerImpl12.end(false);
                ActualKt.TextButton((Function0) objNextSlot2, null, false, null, null, null, null, null, null, ComposableSingletons$UniqueListKt.f196lambda2, composerImpl12, 805306368, 510);
                return;
        }
    }
}
