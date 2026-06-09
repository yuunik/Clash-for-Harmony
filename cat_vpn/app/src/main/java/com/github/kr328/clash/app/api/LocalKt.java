package com.github.kr328.clash.app.api;

import _COROUTINE.ArtificialStackFrames;
import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import androidx.compose.foundation.CanvasKt$Canvas$1;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.FillModifier;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.ContentColorKt;
import androidx.compose.material3.Shapes;
import androidx.compose.material3.ShapesKt;
import androidx.compose.material3.ShapesKt$LocalShapes$1;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.DynamicProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import com.github.kr328.clash.Clash;
import com.github.kr328.clash.MainApp;
import com.github.kr328.clash.app.api.client.Client;
import com.github.kr328.clash.app.api.client.Http;
import com.github.kr328.clash.app.component.PopupsKt$ErrorPopup$1;
import com.github.kr328.clash.app.window.insets.InsetsKt;
import com.github.kr328.clash.app.window.insets.LayoutInsets;
import com.github.kr328.clash.app.window.layout.AppLayout;
import com.github.kr328.clash.app.window.layout.AppLayoutKt;
import com.github.kr328.clash.app.window.snackbar.SnackbarKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobImpl;
import okhttp3.HttpUrl;
import okio.Okio;
import okio._UtilKt;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public abstract class LocalKt {
    public static final DynamicProvidableCompositionLocal LocalAPI = _UtilKt.compositionLocalOf$default(LocalKt$LocalAPI$1.INSTANCE);

    public static final void WithAPI(Client client, Function2 function2, Composer composer, int i) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(-1464998180);
        composerImpl.startReplaceableGroup(773894976);
        composerImpl.startReplaceableGroup(-492369756);
        Object objNextSlot = composerImpl.nextSlot();
        ArtificialStackFrames artificialStackFrames = Alignment.Companion.Empty;
        if (objNextSlot == artificialStackFrames) {
            CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(UnsignedKt.createCompositionCoroutineScope(composerImpl));
            composerImpl.updateValue(compositionScopedCoroutineScopeCanceller);
            objNextSlot = compositionScopedCoroutineScopeCanceller;
        }
        int i2 = 0;
        composerImpl.end(false);
        CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objNextSlot).coroutineScope;
        composerImpl.end(false);
        composerImpl.startReplaceableGroup(1157296644);
        boolean zChanged = composerImpl.changed(client);
        Object objNextSlot2 = composerImpl.nextSlot();
        if (zChanged || objNextSlot2 == artificialStackFrames) {
            objNextSlot2 = UnsignedKt.CoroutineScope(coroutineScope.getCoroutineContext().plus(new JobImpl(Sui.getJob(coroutineScope.getCoroutineContext()))));
            composerImpl.updateValue(objNextSlot2);
        }
        composerImpl.end(false);
        CoroutineScope coroutineScope2 = (CoroutineScope) objNextSlot2;
        UnsignedKt.DisposableEffect(coroutineScope2, new Clash.AnonymousClass1.C00151.C00161(15, coroutineScope2), composerImpl);
        composerImpl.startReplaceableGroup(511388516);
        boolean zChanged2 = composerImpl.changed(client) | composerImpl.changed(coroutineScope2);
        Object objNextSlot3 = composerImpl.nextSlot();
        if (zChanged2 || objNextSlot3 == artificialStackFrames) {
            HttpUrl.Builder builder = new HttpUrl.Builder();
            builder.parse$okhttp(null, "http://0.0.0.0");
            Http http = new Http(builder.build(), client);
            HttpUrl.Builder builder2 = new HttpUrl.Builder();
            builder2.parse$okhttp(null, "http://0.0.0.0");
            objNextSlot3 = new API(coroutineScope2, http, new Http(builder2.build(), client));
            composerImpl.updateValue(objNextSlot3);
        }
        composerImpl.end(false);
        _UtilKt.CompositionLocalProvider(new ProvidedValue[]{LocalAPI.provides((API) objNextSlot3)}, Okio.composableLambda(composerImpl, -1737504228, new AnonymousClass2(function2, i, i2)), composerImpl, 56);
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new CanvasKt$Canvas$1(client, function2, i, 14);
    }

    /* JADX INFO: renamed from: com.github.kr328.clash.app.api.LocalKt$WithAPI$2, reason: invalid class name */
    public final class AnonymousClass2 extends Lambda implements Function2 {
        public final /* synthetic */ int $$dirty;
        public final /* synthetic */ Function2 $block;
        public final /* synthetic */ int $r8$classId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass2(Function2 function2, int i, int i2) {
            super(2);
            this.$r8$classId = i2;
            this.$block = function2;
            this.$$dirty = i;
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
                case 16:
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    break;
                case 17:
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    break;
                case 18:
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    break;
                case 19:
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    break;
                case 20:
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    break;
                case 21:
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    break;
                case 22:
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    break;
                case 23:
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    break;
                case 24:
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    break;
                case 25:
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    break;
                case 26:
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    break;
                case 27:
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    break;
                case 28:
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    break;
                default:
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    break;
            }
            return unit;
        }

        public final void invoke(Composer composer, int i) {
            Pair pair;
            int i2 = this.$r8$classId;
            int i3 = 27;
            int i4 = 1;
            int i5 = 14;
            Function2 function2 = this.$block;
            int i6 = this.$$dirty;
            int i7 = 2;
            switch (i2) {
                case 0:
                    if ((i & 11) == 2) {
                        ComposerImpl composerImpl = (ComposerImpl) composer;
                        if (composerImpl.getSkipping()) {
                            composerImpl.skipToGroupEnd();
                            return;
                        }
                    }
                    function2.invoke(composer, Integer.valueOf((i6 >> 3) & 14));
                    return;
                case 1:
                    if ((i & 11) == 2) {
                        ComposerImpl composerImpl2 = (ComposerImpl) composer;
                        if (composerImpl2.getSkipping()) {
                            composerImpl2.skipToGroupEnd();
                            return;
                        }
                    }
                    Modifier modifierLayoutId = LayoutKt.layoutId("Container");
                    ComposerImpl composerImpl3 = (ComposerImpl) composer;
                    composerImpl3.startReplaceableGroup(733328855);
                    MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.Companion.TopStart, true, composer);
                    composerImpl3.startReplaceableGroup(-1323940314);
                    Density density = (Density) composerImpl3.consume(CompositionLocalsKt.LocalDensity);
                    LayoutDirection layoutDirection = (LayoutDirection) composerImpl3.consume(CompositionLocalsKt.LocalLayoutDirection);
                    ViewConfiguration viewConfiguration = (ViewConfiguration) composerImpl3.consume(CompositionLocalsKt.LocalViewConfiguration);
                    ComposeUiNode.Companion.getClass();
                    ShapesKt$LocalShapes$1 shapesKt$LocalShapes$1 = ComposeUiNode.Companion.Constructor;
                    ComposableLambdaImpl composableLambdaImplMaterializerOf = LayoutKt.materializerOf(modifierLayoutId);
                    if (composerImpl3.applier instanceof Applier) {
                        composerImpl3.startReusableNode();
                        if (composerImpl3.inserting) {
                            composerImpl3.createNode(shapesKt$LocalShapes$1);
                        } else {
                            composerImpl3.useNode();
                        }
                        composerImpl3.reusing = false;
                        _UtilKt.m659setimpl(composer, measurePolicyRememberBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                        _UtilKt.m659setimpl(composer, density, ComposeUiNode.Companion.SetDensity);
                        _UtilKt.m659setimpl(composer, layoutDirection, ComposeUiNode.Companion.SetLayoutDirection);
                        _UtilKt.m659setimpl(composer, viewConfiguration, ComposeUiNode.Companion.SetViewConfiguration);
                        composerImpl3.enableReusing();
                        composableLambdaImplMaterializerOf.invoke((Object) new SkippableUpdater(composer), (Object) composer, (Object) 0);
                        composerImpl3.startReplaceableGroup(2058660585);
                        composerImpl3.startReplaceableGroup(-2137368960);
                        composerImpl3.startReplaceableGroup(1634460887);
                        function2.invoke(composer, Integer.valueOf((i6 >> 15) & 14));
                        composerImpl3.end(false);
                        composerImpl3.end(false);
                        _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl3, false, true, false, false);
                        return;
                    }
                    _UtilKt.invalidApplier();
                    throw null;
                case 2:
                    if ((i & 11) == 2) {
                        ComposerImpl composerImpl4 = (ComposerImpl) composer;
                        if (composerImpl4.getSkipping()) {
                            composerImpl4.skipToGroupEnd();
                            return;
                        }
                    }
                    function2.invoke(composer, Integer.valueOf(i6 & 14));
                    return;
                case 3:
                    if ((i & 11) == 2) {
                        ComposerImpl composerImpl5 = (ComposerImpl) composer;
                        if (composerImpl5.getSkipping()) {
                            composerImpl5.skipToGroupEnd();
                            return;
                        }
                    }
                    _UtilKt.CompositionLocalProvider(new ProvidedValue[]{_BOUNDARY$$ExternalSyntheticOutline0.m(((ColorScheme) ((ComposerImpl) composer).consume(ColorSchemeKt.LocalColorScheme)).m124getPrimary0d7_KjU(), ContentColorKt.LocalContentColor)}, Okio.composableLambda(composer, 1081557258, new AnonymousClass2(function2, i6, i7)), composer, 56);
                    return;
                case 4:
                    if ((i & 11) == 2) {
                        ComposerImpl composerImpl6 = (ComposerImpl) composer;
                        if (composerImpl6.getSkipping()) {
                            composerImpl6.skipToGroupEnd();
                            return;
                        }
                    }
                    function2.invoke(composer, Integer.valueOf(i6 & 14));
                    return;
                case 5:
                    if ((i & 11) == 2) {
                        ComposerImpl composerImpl7 = (ComposerImpl) composer;
                        if (composerImpl7.getSkipping()) {
                            composerImpl7.skipToGroupEnd();
                            return;
                        }
                    }
                    _UtilKt.CompositionLocalProvider(new ProvidedValue[]{_BOUNDARY$$ExternalSyntheticOutline0.m(((ColorScheme) ((ComposerImpl) composer).consume(ColorSchemeKt.LocalColorScheme)).m124getPrimary0d7_KjU(), ContentColorKt.LocalContentColor)}, Okio.composableLambda(composer, -300100835, new AnonymousClass2(function2, i6, 4)), composer, 56);
                    return;
                case 6:
                    if ((i & 11) == 2) {
                        ComposerImpl composerImpl8 = (ComposerImpl) composer;
                        if (composerImpl8.getSkipping()) {
                            composerImpl8.skipToGroupEnd();
                            return;
                        }
                    }
                    function2.invoke(composer, Integer.valueOf((i6 >> 3) & 14));
                    return;
                case 7:
                    if ((i & 11) == 2) {
                        ComposerImpl composerImpl9 = (ComposerImpl) composer;
                        if (composerImpl9.getSkipping()) {
                            composerImpl9.skipToGroupEnd();
                            return;
                        }
                    }
                    function2.invoke(composer, Integer.valueOf((i6 >> 6) & 14));
                    return;
                case 8:
                    if ((i & 11) == 2) {
                        ComposerImpl composerImpl10 = (ComposerImpl) composer;
                        if (composerImpl10.getSkipping()) {
                            composerImpl10.skipToGroupEnd();
                            return;
                        }
                    }
                    function2.invoke(composer, Integer.valueOf((i6 >> 3) & 14));
                    return;
                case 9:
                    if ((i & 11) == 2) {
                        ComposerImpl composerImpl11 = (ComposerImpl) composer;
                        if (composerImpl11.getSkipping()) {
                            composerImpl11.skipToGroupEnd();
                            return;
                        }
                    }
                    TextKt.ProvideTextStyle(((Typography) ((ComposerImpl) composer).consume(TypographyKt.LocalTypography)).bodyMedium, Okio.composableLambda(composer, 1806848413, new AnonymousClass2(function2, i6, 8)), composer, 48);
                    return;
                case 10:
                    if ((i & 11) == 2) {
                        ComposerImpl composerImpl12 = (ComposerImpl) composer;
                        if (composerImpl12.getSkipping()) {
                            composerImpl12.skipToGroupEnd();
                            return;
                        }
                    }
                    function2.invoke(composer, Integer.valueOf((i6 >> 3) & 14));
                    return;
                case 11:
                    if ((i & 11) == 2) {
                        ComposerImpl composerImpl13 = (ComposerImpl) composer;
                        if (composerImpl13.getSkipping()) {
                            composerImpl13.skipToGroupEnd();
                            return;
                        }
                    }
                    function2.invoke(composer, Integer.valueOf(i6 & 14));
                    return;
                case 12:
                    if ((i & 11) == 2) {
                        ComposerImpl composerImpl14 = (ComposerImpl) composer;
                        if (composerImpl14.getSkipping()) {
                            composerImpl14.skipToGroupEnd();
                            return;
                        }
                    }
                    function2.invoke(composer, Integer.valueOf(i6 & 14));
                    return;
                case 13:
                    if ((i & 11) == 2) {
                        ComposerImpl composerImpl15 = (ComposerImpl) composer;
                        if (composerImpl15.getSkipping()) {
                            composerImpl15.skipToGroupEnd();
                            return;
                        }
                    }
                    function2.invoke(composer, Integer.valueOf((i6 >> 3) & 14));
                    return;
                case 14:
                    if ((i & 11) == 2) {
                        ComposerImpl composerImpl16 = (ComposerImpl) composer;
                        if (composerImpl16.getSkipping()) {
                            composerImpl16.skipToGroupEnd();
                            return;
                        }
                    }
                    function2.invoke(composer, Integer.valueOf((i6 >> 3) & 14));
                    return;
                case 15:
                    if ((i & 11) == 2) {
                        ComposerImpl composerImpl17 = (ComposerImpl) composer;
                        if (composerImpl17.getSkipping()) {
                            composerImpl17.skipToGroupEnd();
                            return;
                        }
                    }
                    _UtilKt.CompositionLocalProvider(new ProvidedValue[]{_BOUNDARY$$ExternalSyntheticOutline0.m(((ColorScheme) ((ComposerImpl) composer).consume(ColorSchemeKt.LocalColorScheme)).m124getPrimary0d7_KjU(), ContentColorKt.LocalContentColor)}, Okio.composableLambda(composer, -1557618621, new AnonymousClass2(function2, i6, i5)), composer, 56);
                    return;
                case 16:
                    if ((i & 11) == 2) {
                        ComposerImpl composerImpl18 = (ComposerImpl) composer;
                        if (composerImpl18.getSkipping()) {
                            composerImpl18.skipToGroupEnd();
                            return;
                        }
                    }
                    function2.invoke(composer, Integer.valueOf((i6 >> 3) & 14));
                    return;
                case 17:
                    if ((i & 11) == 2) {
                        ComposerImpl composerImpl19 = (ComposerImpl) composer;
                        if (composerImpl19.getSkipping()) {
                            composerImpl19.skipToGroupEnd();
                            return;
                        }
                    }
                    function2.invoke(composer, Integer.valueOf((i6 >> 6) & 14));
                    return;
                case 18:
                    if ((i & 11) == 2) {
                        ComposerImpl composerImpl20 = (ComposerImpl) composer;
                        if (composerImpl20.getSkipping()) {
                            composerImpl20.skipToGroupEnd();
                            return;
                        }
                    }
                    function2.invoke(composer, Integer.valueOf((i6 >> 3) & 14));
                    return;
                case 19:
                    if ((i & 11) == 2) {
                        ComposerImpl composerImpl21 = (ComposerImpl) composer;
                        if (composerImpl21.getSkipping()) {
                            composerImpl21.skipToGroupEnd();
                            return;
                        }
                    }
                    function2.invoke(composer, Integer.valueOf((i6 >> 27) & 14));
                    return;
                case 20:
                    if ((i & 11) == 2) {
                        ComposerImpl composerImpl22 = (ComposerImpl) composer;
                        if (composerImpl22.getSkipping()) {
                            composerImpl22.skipToGroupEnd();
                            return;
                        }
                    }
                    function2.invoke(composer, Integer.valueOf((i6 >> 3) & 14));
                    return;
                case 21:
                    if ((i & 11) == 2) {
                        ComposerImpl composerImpl23 = (ComposerImpl) composer;
                        if (composerImpl23.getSkipping()) {
                            composerImpl23.skipToGroupEnd();
                            return;
                        }
                    }
                    function2.invoke(composer, Integer.valueOf((i6 >> 3) & 14));
                    return;
                case 22:
                    if ((i & 11) == 2) {
                        ComposerImpl composerImpl24 = (ComposerImpl) composer;
                        if (composerImpl24.getSkipping()) {
                            composerImpl24.skipToGroupEnd();
                            return;
                        }
                    }
                    function2.invoke(composer, Integer.valueOf((i6 >> 3) & 14));
                    return;
                case 23:
                    if ((i & 11) == 2) {
                        ComposerImpl composerImpl25 = (ComposerImpl) composer;
                        if (composerImpl25.getSkipping()) {
                            composerImpl25.skipToGroupEnd();
                            return;
                        }
                    }
                    function2.invoke(composer, Integer.valueOf((i6 >> 3) & 14));
                    return;
                case 24:
                    if ((i & 11) == 2) {
                        ComposerImpl composerImpl26 = (ComposerImpl) composer;
                        if (composerImpl26.getSkipping()) {
                            composerImpl26.skipToGroupEnd();
                            return;
                        }
                    }
                    SnackbarKt.BottomSnackbarHost(Okio.composableLambda(composer, 38400537, new AnonymousClass2(function2, i6, 23)), composer, 6);
                    return;
                case 25:
                    if ((i & 11) == 2) {
                        ComposerImpl composerImpl27 = (ComposerImpl) composer;
                        if (composerImpl27.getSkipping()) {
                            composerImpl27.skipToGroupEnd();
                            return;
                        }
                    }
                    InsetsKt.UseInsets(LayoutInsets.Zero, Okio.composableLambda(composer, 300686814, new AnonymousClass2(function2, i6, 24)), composer, 54);
                    return;
                case 26:
                    if ((i & 11) == 2) {
                        ComposerImpl composerImpl28 = (ComposerImpl) composer;
                        if (composerImpl28.getSkipping()) {
                            composerImpl28.skipToGroupEnd();
                            return;
                        }
                    }
                    Sui.BoxWithConstraints(null, null, false, Okio.composableLambda(composer, 1821787144, new PopupsKt$ErrorPopup$1.AnonymousClass2(function2, i6, i7)), composer, 3072, 7);
                    return;
                case 27:
                    if ((i & 11) == 2) {
                        ComposerImpl composerImpl29 = (ComposerImpl) composer;
                        if (composerImpl29.getSkipping()) {
                            composerImpl29.skipToGroupEnd();
                            return;
                        }
                    }
                    function2.invoke(composer, Integer.valueOf((i6 >> 3) & 14));
                    return;
                case 28:
                    if ((i & 11) == 2) {
                        ComposerImpl composerImpl30 = (ComposerImpl) composer;
                        if (composerImpl30.getSkipping()) {
                            composerImpl30.skipToGroupEnd();
                            return;
                        }
                    }
                    SnackbarKt.BottomSnackbarHost(Okio.composableLambda(composer, 1315764435, new AnonymousClass2(function2, i6, i3)), composer, 6);
                    return;
                default:
                    if ((i & 11) == 2) {
                        ComposerImpl composerImpl31 = (ComposerImpl) composer;
                        if (composerImpl31.getSkipping()) {
                            composerImpl31.skipToGroupEnd();
                            return;
                        }
                    }
                    DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal = AppLayoutKt.LocalAppLayout;
                    ComposerImpl composerImpl32 = (ComposerImpl) composer;
                    Object objConsume = composerImpl32.consume(dynamicProvidableCompositionLocal);
                    AppLayout appLayout = AppLayout.Small;
                    if (objConsume == appLayout) {
                        composerImpl32.startReplaceableGroup(796106111);
                        FillModifier fillModifier = SizeKt.FillWholeMaxSize;
                        LayoutInsets layoutInsets = LayoutInsets.Zero;
                        pair = new Pair(fillModifier, MainApp.Companion.getCurrent(composer));
                    } else {
                        composerImpl32.startReplaceableGroup(796106187);
                        Modifier modifierM60width3ABfNKs = SizeKt.m60width3ABfNKs(SizeKt.FillWholeMaxHeight, 450);
                        LayoutInsets layoutInsets2 = LayoutInsets.Zero;
                        pair = new Pair(Sui.m677padding3ABfNKs(Sui.padding(modifierM60width3ABfNKs, MainApp.Companion.getCurrent(composer).asPaddingValues(composer)), 15), LayoutInsets.Zero);
                    }
                    composerImpl32.end(false);
                    Modifier modifier = (Modifier) pair.first;
                    LayoutInsets layoutInsets3 = (LayoutInsets) pair.second;
                    float f = 2;
                    composerImpl32.startReplaceableGroup(796106532);
                    Shape shape = composerImpl32.consume(dynamicProvidableCompositionLocal) == appLayout ? Matrix.RectangleShape : ((Shapes) composerImpl32.consume(ShapesKt.LocalShapes)).medium;
                    composerImpl32.end(false);
                    SurfaceKt.m150SurfaceT9BRK9s(modifier, shape, 0L, 0L, 0.0f, f, Okio.composableLambda(composer, -936051577, new InsetsKt.AnonymousClass1(layoutInsets3, function2, i6, i4)), composer, 12779520, 92);
                    return;
            }
        }
    }
}
