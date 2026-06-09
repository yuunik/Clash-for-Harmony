package com.github.kr328.clash.app.main.overview;

import _COROUTINE.ArtificialStackFrames;
import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.ShapesKt$LocalShapes$1;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.ActualKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.CombinedModifier;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.graphics.vector.VectorKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import com.github.kr328.clash.R;
import com.github.kr328.clash.app.AppKt$App$1$1;
import com.github.kr328.clash.app.api.Connections$Count;
import com.github.kr328.clash.app.api.Network$FakeIP;
import com.github.kr328.clash.app.api.Transmit$Bytes;
import com.github.kr328.clash.app.main.MainPageKt$MainPage$2$1$1$1$1;
import com.github.kr328.clash.i18n.I18nImpl;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.flow.ChannelFlowBuilder;
import okhttp3.CertificatePinner;
import okio.Okio;
import okio.Utf8;
import okio._UtilKt;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class TrafficsKt$Traffics$1 extends Lambda implements Function2 {
    public final /* synthetic */ ViewModel $model;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TrafficsKt$Traffics$1(ViewModel viewModel, int i) {
        super(2);
        this.$r8$classId = i;
        this.$model = viewModel;
    }

    public static final void invoke$lambda$4$Indicator(ImageVector imageVector, String str, long j, Composer composer, int i) {
        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startReplaceableGroup(-668796990);
        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
        Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, companion);
        composerImpl.startReplaceableGroup(-483455358);
        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.Start, composerImpl);
        composerImpl.startReplaceableGroup(-1323940314);
        StaticProvidableCompositionLocal staticProvidableCompositionLocal = CompositionLocalsKt.LocalDensity;
        Density density = (Density) composerImpl.consume(staticProvidableCompositionLocal);
        StaticProvidableCompositionLocal staticProvidableCompositionLocal2 = CompositionLocalsKt.LocalLayoutDirection;
        LayoutDirection layoutDirection = (LayoutDirection) composerImpl.consume(staticProvidableCompositionLocal2);
        StaticProvidableCompositionLocal staticProvidableCompositionLocal3 = CompositionLocalsKt.LocalViewConfiguration;
        ViewConfiguration viewConfiguration = (ViewConfiguration) composerImpl.consume(staticProvidableCompositionLocal3);
        ComposeUiNode.Companion.getClass();
        ShapesKt$LocalShapes$1 shapesKt$LocalShapes$1 = ComposeUiNode.Companion.Constructor;
        ComposableLambdaImpl composableLambdaImplMaterializerOf = LayoutKt.materializerOf(modifierWeight$default);
        boolean z = composerImpl.applier instanceof Applier;
        if (!z) {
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
        _UtilKt.m659setimpl(composerImpl, measurePolicyColumnMeasurePolicy, anonymousClass1);
        CombinedModifier.AnonymousClass1 anonymousClass12 = ComposeUiNode.Companion.SetDensity;
        _UtilKt.m659setimpl(composerImpl, density, anonymousClass12);
        CombinedModifier.AnonymousClass1 anonymousClass13 = ComposeUiNode.Companion.SetLayoutDirection;
        _UtilKt.m659setimpl(composerImpl, layoutDirection, anonymousClass13);
        CombinedModifier.AnonymousClass1 anonymousClass14 = ComposeUiNode.Companion.SetViewConfiguration;
        _BOUNDARY$$ExternalSyntheticOutline0.m(0, composableLambdaImplMaterializerOf, _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, viewConfiguration, anonymousClass14, composerImpl), composerImpl, 2058660585);
        BiasAlignment.Vertical vertical = Alignment.Companion.CenterVertically;
        composerImpl.startReplaceableGroup(693286680);
        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.Start, vertical, composerImpl);
        composerImpl.startReplaceableGroup(-1323940314);
        Density density2 = (Density) composerImpl.consume(staticProvidableCompositionLocal);
        LayoutDirection layoutDirection2 = (LayoutDirection) composerImpl.consume(staticProvidableCompositionLocal2);
        ViewConfiguration viewConfiguration2 = (ViewConfiguration) composerImpl.consume(staticProvidableCompositionLocal3);
        ComposableLambdaImpl composableLambdaImplMaterializerOf2 = LayoutKt.materializerOf(companion);
        if (!z) {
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
        _BOUNDARY$$ExternalSyntheticOutline0.m(0, composableLambdaImplMaterializerOf2, _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, measurePolicyRowMeasurePolicy, anonymousClass1, composerImpl, density2, anonymousClass12, composerImpl, layoutDirection2, anonymousClass13, composerImpl, viewConfiguration2, anonymousClass14, composerImpl), composerImpl, 2058660585);
        Modifier modifierM58size3ABfNKs = SizeKt.m58size3ABfNKs(companion, 16);
        StaticProvidableCompositionLocal staticProvidableCompositionLocal4 = ColorSchemeKt.LocalColorScheme;
        int i2 = i >> 3;
        IconKt.m137Iconww6aTOc(imageVector, str, modifierM58size3ABfNKs, ((ColorScheme) composerImpl.consume(staticProvidableCompositionLocal4)).m124getPrimary0d7_KjU(), composerImpl, (i2 & 14) | 384 | (i2 & 112), 0);
        TextKt.m161TextfLXpl1I(str, null, ((ColorScheme) composerImpl.consume(staticProvidableCompositionLocal4)).m124getPrimary0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, ((Typography) composerImpl.consume(TypographyKt.LocalTypography)).labelSmall, composerImpl, (i >> 6) & 14, 0, 32762);
        _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, false, true, false, false);
        TextKt.m160Text4IGK_g(com.github.kr328.clash.app.util.SizeKt.m540formatSizev3sQxsQ(j, true, composerImpl), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, null, composerImpl, 0, 0, 131070);
        _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, false, true, false, false);
        composerImpl.end(false);
    }

    public static final void invoke$lambda$4$TrafficLine(long j, long j2, String str, Composer composer) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startReplaceableGroup(1110324185);
        composerImpl.startReplaceableGroup(693286680);
        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.Start, Alignment.Companion.Top, composerImpl);
        composerImpl.startReplaceableGroup(-1323940314);
        Density density = (Density) composerImpl.consume(CompositionLocalsKt.LocalDensity);
        LayoutDirection layoutDirection = (LayoutDirection) composerImpl.consume(CompositionLocalsKt.LocalLayoutDirection);
        ViewConfiguration viewConfiguration = (ViewConfiguration) composerImpl.consume(CompositionLocalsKt.LocalViewConfiguration);
        ComposeUiNode.Companion.getClass();
        ShapesKt$LocalShapes$1 shapesKt$LocalShapes$1 = ComposeUiNode.Companion.Constructor;
        ComposableLambdaImpl composableLambdaImplMaterializerOf = LayoutKt.materializerOf(companion);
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
        _UtilKt.m659setimpl(composerImpl, measurePolicyRowMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
        _UtilKt.m659setimpl(composerImpl, density, ComposeUiNode.Companion.SetDensity);
        _UtilKt.m659setimpl(composerImpl, layoutDirection, ComposeUiNode.Companion.SetLayoutDirection);
        _BOUNDARY$$ExternalSyntheticOutline0.m(0, composableLambdaImplMaterializerOf, _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, viewConfiguration, ComposeUiNode.Companion.SetViewConfiguration, composerImpl), composerImpl, 2058660585);
        ImageVector imageVectorBuild = ActualKt._arrowUpward;
        if (imageVectorBuild == null) {
            ImageVector.Builder builder = new ImageVector.Builder("Outlined.ArrowUpward", 24.0f, 24.0f, 24.0f, 24.0f);
            int i = VectorKt.$r8$clinit;
            SolidColor solidColor = new SolidColor(Color.Black);
            CertificatePinner.Builder builder2 = new CertificatePinner.Builder(0);
            builder2.moveTo(4.0f, 12.0f);
            builder2.lineToRelative(1.41f, 1.41f);
            builder2.lineTo(11.0f, 7.83f);
            builder2.verticalLineTo(20.0f);
            builder2.horizontalLineToRelative(2.0f);
            builder2.verticalLineTo(7.83f);
            builder2.lineToRelative(5.58f, 5.59f);
            builder2.lineTo(20.0f, 12.0f);
            builder2.lineToRelative(-8.0f, -8.0f);
            builder2.lineToRelative(-8.0f, 8.0f);
            builder2.close();
            ImageVector.Builder.m323addPathoIyEayM$default(builder, builder2.pins, 0, solidColor, 1.0f, 2, 1.0f);
            imageVectorBuild = builder.build();
            ActualKt._arrowUpward = imageVectorBuild;
        }
        invoke$lambda$4$Indicator(imageVectorBuild, str, j, composerImpl, 6);
        ImageVector imageVectorBuild2 = Sui._arrowDownward;
        if (imageVectorBuild2 == null) {
            ImageVector.Builder builder3 = new ImageVector.Builder("Outlined.ArrowDownward", 24.0f, 24.0f, 24.0f, 24.0f);
            int i2 = VectorKt.$r8$clinit;
            SolidColor solidColor2 = new SolidColor(Color.Black);
            CertificatePinner.Builder builder4 = new CertificatePinner.Builder(0);
            builder4.moveTo(20.0f, 12.0f);
            builder4.lineToRelative(-1.41f, -1.41f);
            builder4.lineTo(13.0f, 16.17f);
            builder4.verticalLineTo(4.0f);
            builder4.horizontalLineToRelative(-2.0f);
            builder4.verticalLineToRelative(12.17f);
            builder4.lineToRelative(-5.58f, -5.59f);
            builder4.lineTo(4.0f, 12.0f);
            builder4.lineToRelative(8.0f, 8.0f);
            builder4.lineToRelative(8.0f, -8.0f);
            builder4.close();
            ImageVector.Builder.m323addPathoIyEayM$default(builder3, builder4.pins, 0, solidColor2, 1.0f, 2, 1.0f);
            imageVectorBuild2 = builder3.build();
            Sui._arrowDownward = imageVectorBuild2;
        }
        invoke$lambda$4$Indicator(imageVectorBuild2, str, j2, composerImpl, 6);
        _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, false, true, false, false);
        composerImpl.end(false);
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
            default:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
        }
        return unit;
    }

    public final void invoke(Composer composer, int i) {
        ArtificialStackFrames artificialStackFrames = Alignment.Companion.Empty;
        Transmit$Bytes transmit$Bytes = Transmit$Bytes.Zero;
        BiasAlignment.Horizontal horizontal = Alignment.Companion.Start;
        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
        int i2 = this.$r8$classId;
        ViewModel viewModel = this.$model;
        switch (i2) {
            case 0:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl = (ComposerImpl) composer;
                    if (composerImpl.getSkipping()) {
                        composerImpl.skipToGroupEnd();
                        return;
                    }
                }
                ComposerImpl composerImpl2 = (ComposerImpl) composer;
                composerImpl2.startReplaceableGroup(-483455358);
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.Top, horizontal, composerImpl2);
                composerImpl2.startReplaceableGroup(-1323940314);
                Density density = (Density) composerImpl2.consume(CompositionLocalsKt.LocalDensity);
                LayoutDirection layoutDirection = (LayoutDirection) composerImpl2.consume(CompositionLocalsKt.LocalLayoutDirection);
                ViewConfiguration viewConfiguration = (ViewConfiguration) composerImpl2.consume(CompositionLocalsKt.LocalViewConfiguration);
                ComposeUiNode.Companion.getClass();
                ShapesKt$LocalShapes$1 shapesKt$LocalShapes$1 = ComposeUiNode.Companion.Constructor;
                ComposableLambdaImpl composableLambdaImplMaterializerOf = LayoutKt.materializerOf(companion);
                if (composerImpl2.applier instanceof Applier) {
                    composerImpl2.startReusableNode();
                    if (composerImpl2.inserting) {
                        composerImpl2.createNode(shapesKt$LocalShapes$1);
                    } else {
                        composerImpl2.useNode();
                    }
                    composerImpl2.reusing = false;
                    _UtilKt.m659setimpl(composerImpl2, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                    _UtilKt.m659setimpl(composerImpl2, density, ComposeUiNode.Companion.SetDensity);
                    _UtilKt.m659setimpl(composerImpl2, layoutDirection, ComposeUiNode.Companion.SetLayoutDirection);
                    _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl2, viewConfiguration, ComposeUiNode.Companion.SetViewConfiguration, composerImpl2, composableLambdaImplMaterializerOf, composerImpl2, 0, 2058660585);
                    ChannelFlowBuilder channelFlowBuilder = viewModel.traffic;
                    Transmit$Bytes.Companion.getClass();
                    MutableState mutableStateCollectAsStateOnVisible = ResultKt.collectAsStateOnVisible(channelFlowBuilder, transmit$Bytes, null, composerImpl2, 2);
                    long j = ((Transmit$Bytes) mutableStateCollectAsStateOnVisible.getValue()).directUp;
                    long j2 = ((Transmit$Bytes) mutableStateCollectAsStateOnVisible.getValue()).directDown;
                    I18nImpl i18nImplM = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl2, 401263245, 1157296644);
                    boolean zChanged = composerImpl2.changed(i18nImplM);
                    Object objNextSlot = composerImpl2.nextSlot();
                    if (zChanged || objNextSlot == artificialStackFrames) {
                        objNextSlot = i18nImplM.RES.getString(R.string.i18n_overview_traffic_direct);
                        composerImpl2.updateValue(objNextSlot);
                    }
                    composerImpl2.end(false);
                    composerImpl2.end(false);
                    invoke$lambda$4$TrafficLine(j, j2, (String) objNextSlot, composerImpl2);
                    Sui.Spacer(SizeKt.m57height3ABfNKs(companion, 10), composerImpl2, 6);
                    long j3 = ((Transmit$Bytes) mutableStateCollectAsStateOnVisible.getValue()).proxyUp;
                    long j4 = ((Transmit$Bytes) mutableStateCollectAsStateOnVisible.getValue()).proxyDown;
                    I18nImpl i18nImplM2 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl2, -980367100, 1157296644);
                    boolean zChanged2 = composerImpl2.changed(i18nImplM2);
                    Object objNextSlot2 = composerImpl2.nextSlot();
                    if (zChanged2 || objNextSlot2 == artificialStackFrames) {
                        objNextSlot2 = i18nImplM2.RES.getString(R.string.i18n_overview_traffic_proxy);
                        composerImpl2.updateValue(objNextSlot2);
                    }
                    composerImpl2.end(false);
                    composerImpl2.end(false);
                    invoke$lambda$4$TrafficLine(j3, j4, (String) objNextSlot2, composerImpl2);
                    _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl2, false, true, false, false);
                    return;
                }
                _UtilKt.invalidApplier();
                throw null;
            case 1:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl3 = (ComposerImpl) composer;
                    if (composerImpl3.getSkipping()) {
                        composerImpl3.skipToGroupEnd();
                        return;
                    }
                }
                Network$FakeIP network$FakeIP = (Network$FakeIP) ResultKt.collectAsStateOnVisible(viewModel.fakeIP, null, null, composer, 2).getValue();
                ResultKt.access$BooleanText(network$FakeIP != null ? network$FakeIP.enabled : false, composer, 0);
                return;
            default:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl4 = (ComposerImpl) composer;
                    if (composerImpl4.getSkipping()) {
                        composerImpl4.skipToGroupEnd();
                        return;
                    }
                }
                ComposerImpl composerImpl5 = (ComposerImpl) composer;
                composerImpl5.startReplaceableGroup(-483455358);
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.Top, horizontal, composerImpl5);
                composerImpl5.startReplaceableGroup(-1323940314);
                Density density2 = (Density) composerImpl5.consume(CompositionLocalsKt.LocalDensity);
                LayoutDirection layoutDirection2 = (LayoutDirection) composerImpl5.consume(CompositionLocalsKt.LocalLayoutDirection);
                ViewConfiguration viewConfiguration2 = (ViewConfiguration) composerImpl5.consume(CompositionLocalsKt.LocalViewConfiguration);
                ComposeUiNode.Companion.getClass();
                ShapesKt$LocalShapes$1 shapesKt$LocalShapes$12 = ComposeUiNode.Companion.Constructor;
                ComposableLambdaImpl composableLambdaImplMaterializerOf2 = LayoutKt.materializerOf(companion);
                if (composerImpl5.applier instanceof Applier) {
                    composerImpl5.startReusableNode();
                    if (composerImpl5.inserting) {
                        composerImpl5.createNode(shapesKt$LocalShapes$12);
                    } else {
                        composerImpl5.useNode();
                    }
                    composerImpl5.reusing = false;
                    _UtilKt.m659setimpl(composerImpl5, measurePolicyColumnMeasurePolicy2, ComposeUiNode.Companion.SetMeasurePolicy);
                    _UtilKt.m659setimpl(composerImpl5, density2, ComposeUiNode.Companion.SetDensity);
                    _UtilKt.m659setimpl(composerImpl5, layoutDirection2, ComposeUiNode.Companion.SetLayoutDirection);
                    _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl5, viewConfiguration2, ComposeUiNode.Companion.SetViewConfiguration, composerImpl5, composableLambdaImplMaterializerOf2, composerImpl5, 0, 2058660585);
                    ChannelFlowBuilder channelFlowBuilder2 = viewModel.connections;
                    Connections$Count.Companion.getClass();
                    MutableState mutableStateCollectAsStateOnVisible2 = ResultKt.collectAsStateOnVisible(channelFlowBuilder2, Connections$Count.Zero, null, composerImpl5, 2);
                    I18nImpl i18nImplM3 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl5, -1209465128, 1157296644);
                    boolean zChanged3 = composerImpl5.changed(i18nImplM3);
                    Object objNextSlot3 = composerImpl5.nextSlot();
                    if (zChanged3 || objNextSlot3 == artificialStackFrames) {
                        objNextSlot3 = i18nImplM3.RES.getString(R.string.i18n_overview_statistics_fields_connected);
                        composerImpl5.updateValue(objNextSlot3);
                    }
                    composerImpl5.end(false);
                    composerImpl5.end(false);
                    _UtilKt.access$StatisticLine((String) objNextSlot3, Okio.composableLambda(composerImpl5, 1074534044, new MainPageKt$MainPage$2$1$1$1$1(mutableStateCollectAsStateOnVisible2, 2)), composerImpl5, 48);
                    I18nImpl t = com.github.kr328.clash.app.text.TextKt.getT(composerImpl5);
                    composerImpl5.startReplaceableGroup(-1649073327);
                    composerImpl5.startReplaceableGroup(1157296644);
                    boolean zChanged4 = composerImpl5.changed(t);
                    Object objNextSlot4 = composerImpl5.nextSlot();
                    if (zChanged4 || objNextSlot4 == artificialStackFrames) {
                        objNextSlot4 = t.RES.getString(R.string.i18n_overview_statistics_fields_relayed);
                        composerImpl5.updateValue(objNextSlot4);
                    }
                    composerImpl5.end(false);
                    composerImpl5.end(false);
                    _UtilKt.access$StatisticLine((String) objNextSlot4, Okio.composableLambda(composerImpl5, 1651058707, new MainPageKt$MainPage$2$1$1$1$1(mutableStateCollectAsStateOnVisible2, 3)), composerImpl5, 48);
                    ChannelFlowBuilder channelFlowBuilder3 = viewModel.bandwidth;
                    Transmit$Bytes.Companion.getClass();
                    MutableState mutableStateCollectAsStateOnVisible3 = ResultKt.collectAsStateOnVisible(channelFlowBuilder3, transmit$Bytes, null, composerImpl5, 2);
                    I18nImpl i18nImplM4 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl5, -1863738613, 1157296644);
                    boolean zChanged5 = composerImpl5.changed(i18nImplM4);
                    Object objNextSlot5 = composerImpl5.nextSlot();
                    if (zChanged5 || objNextSlot5 == artificialStackFrames) {
                        objNextSlot5 = i18nImplM4.RES.getString(R.string.i18n_overview_statistics_fields_direct_uploaded);
                        composerImpl5.updateValue(objNextSlot5);
                    }
                    composerImpl5.end(false);
                    composerImpl5.end(false);
                    _UtilKt.access$StatisticLine((String) objNextSlot5, Okio.composableLambda(composerImpl5, 610766868, new MainPageKt$MainPage$2$1$1$1$1(mutableStateCollectAsStateOnVisible3, 4)), composerImpl5, 48);
                    I18nImpl t2 = com.github.kr328.clash.app.text.TextKt.getT(composerImpl5);
                    composerImpl5.startReplaceableGroup(-769203932);
                    composerImpl5.startReplaceableGroup(1157296644);
                    boolean zChanged6 = composerImpl5.changed(t2);
                    Object objNextSlot6 = composerImpl5.nextSlot();
                    if (zChanged6 || objNextSlot6 == artificialStackFrames) {
                        objNextSlot6 = t2.RES.getString(R.string.i18n_overview_statistics_fields_direct_downloaded);
                        composerImpl5.updateValue(objNextSlot6);
                    }
                    composerImpl5.end(false);
                    composerImpl5.end(false);
                    _UtilKt.access$StatisticLine((String) objNextSlot6, Okio.composableLambda(composerImpl5, -429524971, new MainPageKt$MainPage$2$1$1$1$1(mutableStateCollectAsStateOnVisible3, 5)), composerImpl5, 48);
                    I18nImpl t3 = com.github.kr328.clash.app.text.TextKt.getT(composerImpl5);
                    composerImpl5.startReplaceableGroup(-1822228364);
                    composerImpl5.startReplaceableGroup(1157296644);
                    boolean zChanged7 = composerImpl5.changed(t3);
                    Object objNextSlot7 = composerImpl5.nextSlot();
                    if (zChanged7 || objNextSlot7 == artificialStackFrames) {
                        objNextSlot7 = t3.RES.getString(R.string.i18n_overview_statistics_fields_proxy_uploaded);
                        composerImpl5.updateValue(objNextSlot7);
                    }
                    composerImpl5.end(false);
                    composerImpl5.end(false);
                    _UtilKt.access$StatisticLine((String) objNextSlot7, Okio.composableLambda(composerImpl5, -1469816810, new MainPageKt$MainPage$2$1$1$1$1(mutableStateCollectAsStateOnVisible3, 6)), composerImpl5, 48);
                    I18nImpl t4 = com.github.kr328.clash.app.text.TextKt.getT(composerImpl5);
                    composerImpl5.startReplaceableGroup(467439693);
                    composerImpl5.startReplaceableGroup(1157296644);
                    boolean zChanged8 = composerImpl5.changed(t4);
                    Object objNextSlot8 = composerImpl5.nextSlot();
                    if (zChanged8 || objNextSlot8 == artificialStackFrames) {
                        objNextSlot8 = t4.RES.getString(R.string.i18n_overview_statistics_fields_proxy_downloaded);
                        composerImpl5.updateValue(objNextSlot8);
                    }
                    composerImpl5.end(false);
                    composerImpl5.end(false);
                    _UtilKt.access$StatisticLine((String) objNextSlot8, Okio.composableLambda(composerImpl5, 1784858647, new MainPageKt$MainPage$2$1$1$1$1(mutableStateCollectAsStateOnVisible3, 7)), composerImpl5, 48);
                    Sui.Spacer(SizeKt.m57height3ABfNKs(companion, 5), composerImpl5, 6);
                    composerImpl5.startReplaceableGroup(-492369756);
                    Object objNextSlot9 = composerImpl5.nextSlot();
                    if (objNextSlot9 == artificialStackFrames) {
                        objNextSlot9 = _UtilKt.mutableStateOf$default(Boolean.FALSE);
                        composerImpl5.updateValue(objNextSlot9);
                    }
                    composerImpl5.end(false);
                    MutableState mutableState = (MutableState) objNextSlot9;
                    composerImpl5.startReplaceableGroup(1157296644);
                    boolean zChanged9 = composerImpl5.changed(mutableState);
                    Object objNextSlot10 = composerImpl5.nextSlot();
                    if (zChanged9 || objNextSlot10 == artificialStackFrames) {
                        objNextSlot10 = _BOUNDARY$$ExternalSyntheticOutline0.m(mutableState, 5, composerImpl5);
                    }
                    composerImpl5.end(false);
                    ActualKt.Button((Function0) objNextSlot10, null, false, null, null, null, null, null, null, ComposableSingletons$StatisticsKt.f54lambda1, composerImpl5, 805306368, 510);
                    composerImpl5.startReplaceableGroup(1452813562);
                    if (((Boolean) mutableState.getValue()).booleanValue()) {
                        composerImpl5.startReplaceableGroup(1157296644);
                        boolean zChanged10 = composerImpl5.changed(mutableState);
                        Object objNextSlot11 = composerImpl5.nextSlot();
                        if (zChanged10 || objNextSlot11 == artificialStackFrames) {
                            objNextSlot11 = _BOUNDARY$$ExternalSyntheticOutline0.m(mutableState, 6, composerImpl5);
                        }
                        composerImpl5.end(false);
                        Utf8.ProvidersManager((Function0) objNextSlot11, composerImpl5, 0);
                    }
                    composerImpl5.end(false);
                    ActualKt.Button(new AppKt$App$1$1(5, viewModel), null, false, null, null, null, null, null, null, ComposableSingletons$StatisticsKt.f55lambda2, composerImpl5, 805306368, 510);
                    _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl5, false, true, false, false);
                    return;
                }
                _UtilKt.invalidApplier();
                throw null;
        }
    }
}
