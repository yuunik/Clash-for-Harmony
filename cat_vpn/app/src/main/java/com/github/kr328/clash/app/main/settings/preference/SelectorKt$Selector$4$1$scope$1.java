package com.github.kr328.clash.app.main.settings.preference;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.ContentColorKt;
import androidx.compose.material3.ShapesKt$LocalShapes$1;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.ActualKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import com.github.kr328.clash.app.api.LocalKt;
import kotlin.Pair;
import kotlin.UnsignedKt;
import kotlin.jvm.functions.Function1;
import okhttp3.CertificatePinner$check$1;
import okio.Okio;
import okio._UtilKt;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class SelectorKt$Selector$4$1$scope$1 {
    public final /* synthetic */ Function1 $setValue;
    public final /* synthetic */ MutableState $showSelector$delegate;
    public final /* synthetic */ Object $value;

    public SelectorKt$Selector$4$1$scope$1(Object obj, Function1 function1, MutableState mutableState) {
        this.$value = obj;
        this.$setValue = function1;
        this.$showSelector$delegate = mutableState;
    }

    public final void Item(Enum r12, ComposableLambdaImpl composableLambdaImpl, Composer composer, int i) {
        Pair pair;
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startReplaceableGroup(-143644534);
        if (UnsignedKt.areEqual(r12, this.$value)) {
            composerImpl.startReplaceableGroup(-1365480067);
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = ColorSchemeKt.LocalColorScheme;
            pair = new Pair(new Color(((ColorScheme) composerImpl.consume(staticProvidableCompositionLocal)).m124getPrimary0d7_KjU()), new Color(((ColorScheme) composerImpl.consume(staticProvidableCompositionLocal)).m116getOnPrimary0d7_KjU()));
            composerImpl.end(false);
        } else {
            composerImpl.startReplaceableGroup(-1365479933);
            Pair pair2 = new Pair(new Color(Color.Transparent), composerImpl.consume(ContentColorKt.LocalContentColor));
            composerImpl.end(false);
            pair = pair2;
        }
        long j = ((Color) pair.first).value;
        long j2 = ((Color) pair.second).value;
        Modifier modifierM678paddingVpY3zN4 = Sui.m678paddingVpY3zN4(ActualKt.m169clickableXHw0xAI$default(Okio.m609backgroundbw27NRU$default(Modifier.Companion.$$INSTANCE, ((Color) SingleValueAnimationKt.m5animateColorAsStateeuL9pac(j, null, null, composerImpl, 0, 14).getValue()).value).then(SizeKt.FillWholeMaxWidth), false, null, new CertificatePinner$check$1(this.$setValue, r12, this.$showSelector$delegate, 13), 7), 24, 15);
        composerImpl.startReplaceableGroup(733328855);
        MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.Companion.TopStart, false, composerImpl);
        composerImpl.startReplaceableGroup(-1323940314);
        Density density = (Density) composerImpl.consume(CompositionLocalsKt.LocalDensity);
        LayoutDirection layoutDirection = (LayoutDirection) composerImpl.consume(CompositionLocalsKt.LocalLayoutDirection);
        ViewConfiguration viewConfiguration = (ViewConfiguration) composerImpl.consume(CompositionLocalsKt.LocalViewConfiguration);
        ComposeUiNode.Companion.getClass();
        ShapesKt$LocalShapes$1 shapesKt$LocalShapes$1 = ComposeUiNode.Companion.Constructor;
        ComposableLambdaImpl composableLambdaImplMaterializerOf = LayoutKt.materializerOf(modifierM678paddingVpY3zN4);
        if (!(composerImpl.applier instanceof Applier)) {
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
        _UtilKt.m659setimpl(composerImpl, measurePolicyRememberBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
        _UtilKt.m659setimpl(composerImpl, density, ComposeUiNode.Companion.SetDensity);
        _UtilKt.m659setimpl(composerImpl, layoutDirection, ComposeUiNode.Companion.SetLayoutDirection);
        _BOUNDARY$$ExternalSyntheticOutline0.m(0, composableLambdaImplMaterializerOf, _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, viewConfiguration, ComposeUiNode.Companion.SetViewConfiguration, composerImpl), composerImpl, 2058660585);
        _UtilKt.CompositionLocalProvider(new ProvidedValue[]{_BOUNDARY$$ExternalSyntheticOutline0.m(j2, ContentColorKt.LocalContentColor)}, Okio.composableLambda(composerImpl, -78175536, new LocalKt.AnonymousClass2(composableLambdaImpl, i, 18)), composerImpl, 56);
        composerImpl.end(false);
        composerImpl.end(true);
        composerImpl.end(false);
        composerImpl.end(false);
        composerImpl.end(false);
    }
}
