package com.github.kr328.clash.app;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScopeImpl;
import androidx.compose.material3.ShapesKt$LocalShapes$1;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import com.github.kr328.clash.app.main.MainPageKt;
import com.github.kr328.clash.app.window.layout.AppLayout;
import com.github.kr328.clash.app.window.overlays.OverlaysHostKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import okio.Okio;
import okio._UtilKt;
import rikka.sui.Sui;

/* JADX INFO: renamed from: com.github.kr328.clash.app.ComposableSingletons$AppKt$lambda-1$1$1, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public final class ComposableSingletons$AppKt$lambda1$1$1 extends Lambda implements Function2 {
    public final /* synthetic */ AppLayout $layout;
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ BoxWithConstraintsScopeImpl $this_BoxWithConstraints;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ComposableSingletons$AppKt$lambda1$1$1(BoxWithConstraintsScopeImpl boxWithConstraintsScopeImpl, AppLayout appLayout, int i) {
        super(2);
        this.$r8$classId = i;
        this.$this_BoxWithConstraints = boxWithConstraintsScopeImpl;
        this.$layout = appLayout;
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
        int i2 = this.$r8$classId;
        int i3 = 1;
        AppLayout appLayout = this.$layout;
        BoxWithConstraintsScopeImpl boxWithConstraintsScopeImpl = this.$this_BoxWithConstraints;
        switch (i2) {
            case 0:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl = (ComposerImpl) composer;
                    if (composerImpl.getSkipping()) {
                        composerImpl.skipToGroupEnd();
                        return;
                    }
                }
                OverlaysHostKt.OverlaysHost(Okio.composableLambda(composer, -384507167, new ComposableSingletons$AppKt$lambda1$1$1(boxWithConstraintsScopeImpl, appLayout, i3)), composer, 6);
                return;
            default:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl2 = (ComposerImpl) composer;
                    if (composerImpl2.getSkipping()) {
                        composerImpl2.skipToGroupEnd();
                        return;
                    }
                }
                Dp dp = new Dp(boxWithConstraintsScopeImpl.m51getMaxWidthD9Ej5fM() - appLayout.maxWidth);
                Dp dp2 = new Dp(0);
                if (dp.compareTo(dp2) < 0) {
                    dp = dp2;
                }
                Modifier modifierM679paddingVpY3zN4$default = Sui.m679paddingVpY3zN4$default(Modifier.Companion.$$INSTANCE, dp.value / 2, 0.0f, 2);
                ComposerImpl composerImpl3 = (ComposerImpl) composer;
                composerImpl3.startReplaceableGroup(733328855);
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.Companion.TopStart, false, composerImpl3);
                composerImpl3.startReplaceableGroup(-1323940314);
                Density density = (Density) composerImpl3.consume(CompositionLocalsKt.LocalDensity);
                LayoutDirection layoutDirection = (LayoutDirection) composerImpl3.consume(CompositionLocalsKt.LocalLayoutDirection);
                ViewConfiguration viewConfiguration = (ViewConfiguration) composerImpl3.consume(CompositionLocalsKt.LocalViewConfiguration);
                ComposeUiNode.Companion.getClass();
                ShapesKt$LocalShapes$1 shapesKt$LocalShapes$1 = ComposeUiNode.Companion.Constructor;
                ComposableLambdaImpl composableLambdaImplMaterializerOf = LayoutKt.materializerOf(modifierM679paddingVpY3zN4$default);
                if (composerImpl3.applier instanceof Applier) {
                    composerImpl3.startReusableNode();
                    if (composerImpl3.inserting) {
                        composerImpl3.createNode(shapesKt$LocalShapes$1);
                    } else {
                        composerImpl3.useNode();
                    }
                    composerImpl3.reusing = false;
                    _UtilKt.m659setimpl(composerImpl3, measurePolicyRememberBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                    _UtilKt.m659setimpl(composerImpl3, density, ComposeUiNode.Companion.SetDensity);
                    _UtilKt.m659setimpl(composerImpl3, layoutDirection, ComposeUiNode.Companion.SetLayoutDirection);
                    _BOUNDARY$$ExternalSyntheticOutline0.m(0, composableLambdaImplMaterializerOf, _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl3, viewConfiguration, ComposeUiNode.Companion.SetViewConfiguration, composerImpl3), composerImpl3, 2058660585);
                    MainPageKt.MainPage(composerImpl3, 0);
                    composerImpl3.end(false);
                    composerImpl3.end(true);
                    composerImpl3.end(false);
                    composerImpl3.end(false);
                    return;
                }
                _UtilKt.invalidApplier();
                throw null;
        }
    }
}
