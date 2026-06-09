package androidx.compose.material3;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.semantics.SemanticsModifierCore;
import androidx.compose.ui.text.SaversKt$ColorSaver$2;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import okio.Okio;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class NavigationBarKt$NavigationBarItem$styledIcon$1 extends Lambda implements Function2 {
    public final /* synthetic */ int $$dirty;
    public final /* synthetic */ boolean $alwaysShowLabel;
    public final /* synthetic */ Object $colors;
    public final /* synthetic */ Function2 $icon;
    public final /* synthetic */ Function2 $label;
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ boolean $selected;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ NavigationBarKt$NavigationBarItem$styledIcon$1(Object obj, boolean z, int i, Function2 function2, boolean z2, Function2 function22, int i2) {
        super(2);
        this.$r8$classId = i2;
        this.$colors = obj;
        this.$selected = z;
        this.$$dirty = i;
        this.$label = function2;
        this.$alwaysShowLabel = z2;
        this.$icon = function22;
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

    public final void invoke(Composer composer, int i) {
        boolean z;
        boolean z2;
        BiasAlignment biasAlignment = Alignment.Companion.TopStart;
        SaversKt$ColorSaver$2 saversKt$ColorSaver$2 = SaversKt$ColorSaver$2.INSTANCE$3;
        Modifier semanticsModifierCore = Modifier.Companion.$$INSTANCE;
        int i2 = this.$r8$classId;
        Function2 function2 = this.$icon;
        int i3 = this.$$dirty;
        boolean z3 = this.$alwaysShowLabel;
        Function2 function22 = this.$label;
        boolean z4 = this.$selected;
        Object obj = this.$colors;
        switch (i2) {
            case 0:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl = (ComposerImpl) composer;
                    if (composerImpl.getSkipping()) {
                        composerImpl.skipToGroupEnd();
                        return;
                    }
                }
                NavigationBarItemColors navigationBarItemColors = (NavigationBarItemColors) obj;
                navigationBarItemColors.getClass();
                ComposerImpl composerImpl2 = (ComposerImpl) composer;
                composerImpl2.startReplaceableGroup(-1510597389);
                State stateM4animateColorAsStateKTwxG1Y = SingleValueAnimationKt.m4animateColorAsStateKTwxG1Y(z4 ? navigationBarItemColors.selectedIconColor : navigationBarItemColors.unselectedIconColor, Okio.tween$default(100, null, 6), composerImpl2, 48);
                composerImpl2.end(false);
                if (function22 != null && (z3 || z4)) {
                    z2 = false;
                    semanticsModifierCore = new SemanticsModifierCore(false, true, new Function1() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledIcon$1.1
                        @Override // kotlin.jvm.functions.Function1
                        public final /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            return Unit.INSTANCE;
                        }
                    }, saversKt$ColorSaver$2);
                } else {
                    z2 = false;
                }
                composerImpl2.startReplaceableGroup(733328855);
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(biasAlignment, z2, composer);
                composerImpl2.startReplaceableGroup(-1323940314);
                Density density = (Density) composerImpl2.consume(CompositionLocalsKt.LocalDensity);
                LayoutDirection layoutDirection = (LayoutDirection) composerImpl2.consume(CompositionLocalsKt.LocalLayoutDirection);
                ViewConfiguration viewConfiguration = (ViewConfiguration) composerImpl2.consume(CompositionLocalsKt.LocalViewConfiguration);
                ComposeUiNode.Companion.getClass();
                ShapesKt$LocalShapes$1 shapesKt$LocalShapes$1 = ComposeUiNode.Companion.Constructor;
                ComposableLambdaImpl composableLambdaImplMaterializerOf = LayoutKt.materializerOf(semanticsModifierCore);
                if (composerImpl2.applier instanceof Applier) {
                    composerImpl2.startReusableNode();
                    if (composerImpl2.inserting) {
                        composerImpl2.createNode(shapesKt$LocalShapes$1);
                    } else {
                        composerImpl2.useNode();
                    }
                    composerImpl2.reusing = false;
                    _UtilKt.m659setimpl(composer, measurePolicyRememberBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                    _UtilKt.m659setimpl(composer, density, ComposeUiNode.Companion.SetDensity);
                    _UtilKt.m659setimpl(composer, layoutDirection, ComposeUiNode.Companion.SetLayoutDirection);
                    _UtilKt.m659setimpl(composer, viewConfiguration, ComposeUiNode.Companion.SetViewConfiguration);
                    composerImpl2.enableReusing();
                    composableLambdaImplMaterializerOf.invoke((Object) new SkippableUpdater(composer), (Object) composer, (Object) 0);
                    composerImpl2.startReplaceableGroup(2058660585);
                    composerImpl2.startReplaceableGroup(-2137368960);
                    composerImpl2.startReplaceableGroup(2060475106);
                    _UtilKt.CompositionLocalProvider(new ProvidedValue[]{_BOUNDARY$$ExternalSyntheticOutline0.m(((Color) stateM4animateColorAsStateKTwxG1Y.getValue()).value, ContentColorKt.LocalContentColor)}, function2, composer, ((i3 >> 6) & 112) | 8);
                    composerImpl2.end(false);
                    composerImpl2.end(false);
                    composerImpl2.end(false);
                    composerImpl2.end(true);
                    composerImpl2.end(false);
                    composerImpl2.end(false);
                    return;
                }
                _UtilKt.invalidApplier();
                throw null;
            default:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl3 = (ComposerImpl) composer;
                    if (composerImpl3.getSkipping()) {
                        composerImpl3.skipToGroupEnd();
                        return;
                    }
                }
                NavigationRailItemColors navigationRailItemColors = (NavigationRailItemColors) obj;
                navigationRailItemColors.getClass();
                ComposerImpl composerImpl4 = (ComposerImpl) composer;
                composerImpl4.startReplaceableGroup(665215869);
                State stateM4animateColorAsStateKTwxG1Y2 = SingleValueAnimationKt.m4animateColorAsStateKTwxG1Y(z4 ? navigationRailItemColors.selectedIconColor : navigationRailItemColors.unselectedIconColor, Okio.tween$default(150, null, 6), composerImpl4, 48);
                composerImpl4.end(false);
                if (function22 != null && (z3 || z4)) {
                    z = false;
                    semanticsModifierCore = new SemanticsModifierCore(false, true, new Function1() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledIcon$1$1
                        @Override // kotlin.jvm.functions.Function1
                        public final /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            return Unit.INSTANCE;
                        }
                    }, saversKt$ColorSaver$2);
                } else {
                    z = false;
                }
                composerImpl4.startReplaceableGroup(733328855);
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = BoxKt.rememberBoxMeasurePolicy(biasAlignment, z, composer);
                composerImpl4.startReplaceableGroup(-1323940314);
                Density density2 = (Density) composerImpl4.consume(CompositionLocalsKt.LocalDensity);
                LayoutDirection layoutDirection2 = (LayoutDirection) composerImpl4.consume(CompositionLocalsKt.LocalLayoutDirection);
                ViewConfiguration viewConfiguration2 = (ViewConfiguration) composerImpl4.consume(CompositionLocalsKt.LocalViewConfiguration);
                ComposeUiNode.Companion.getClass();
                ShapesKt$LocalShapes$1 shapesKt$LocalShapes$12 = ComposeUiNode.Companion.Constructor;
                ComposableLambdaImpl composableLambdaImplMaterializerOf2 = LayoutKt.materializerOf(semanticsModifierCore);
                if (composerImpl4.applier instanceof Applier) {
                    composerImpl4.startReusableNode();
                    if (composerImpl4.inserting) {
                        composerImpl4.createNode(shapesKt$LocalShapes$12);
                    } else {
                        composerImpl4.useNode();
                    }
                    composerImpl4.reusing = false;
                    _UtilKt.m659setimpl(composer, measurePolicyRememberBoxMeasurePolicy2, ComposeUiNode.Companion.SetMeasurePolicy);
                    _UtilKt.m659setimpl(composer, density2, ComposeUiNode.Companion.SetDensity);
                    _UtilKt.m659setimpl(composer, layoutDirection2, ComposeUiNode.Companion.SetLayoutDirection);
                    _UtilKt.m659setimpl(composer, viewConfiguration2, ComposeUiNode.Companion.SetViewConfiguration);
                    composerImpl4.enableReusing();
                    composableLambdaImplMaterializerOf2.invoke((Object) new SkippableUpdater(composer), (Object) composer, (Object) 0);
                    composerImpl4.startReplaceableGroup(2058660585);
                    composerImpl4.startReplaceableGroup(-2137368960);
                    composerImpl4.startReplaceableGroup(-1892243397);
                    _UtilKt.CompositionLocalProvider(new ProvidedValue[]{_BOUNDARY$$ExternalSyntheticOutline0.m(((Color) stateM4animateColorAsStateKTwxG1Y2.getValue()).value, ContentColorKt.LocalContentColor)}, function2, composer, ((i3 >> 3) & 112) | 8);
                    composerImpl4.end(false);
                    composerImpl4.end(false);
                    composerImpl4.end(false);
                    composerImpl4.end(true);
                    composerImpl4.end(false);
                    composerImpl4.end(false);
                    return;
                }
                _UtilKt.invalidApplier();
                throw null;
        }
    }
}
