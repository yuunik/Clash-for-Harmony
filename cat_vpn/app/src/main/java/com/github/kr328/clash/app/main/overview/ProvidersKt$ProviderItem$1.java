package com.github.kr328.clash.app.main.overview;

import _COROUTINE.ArtificialStackFrames;
import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import android.content.res.Resources;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.ShapesKt$LocalShapes$1;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.CombinedModifier;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import com.github.kr328.clash.R;
import com.github.kr328.clash.app.api.Providers$Provider;
import com.github.kr328.clash.app.api.Vehicle$Type;
import com.github.kr328.clash.i18n.FormatterKt$DefaultFormatter$1;
import com.github.kr328.clash.i18n.I18nImpl;
import j$.time.LocalDateTime;
import j$.time.ZoneId;
import j$.time.format.DateTimeFormatter;
import j$.time.format.FormatStyle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.datetime.Instant;
import okio.Utf8;
import okio._UtilKt;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class ProvidersKt$ProviderItem$1 extends Lambda implements Function2 {
    public final /* synthetic */ int $$dirty;
    public final /* synthetic */ Function0 $onUpdate;
    public final /* synthetic */ Providers$Provider $provider;
    public final /* synthetic */ int $r8$classId = 0;
    public final /* synthetic */ boolean $updating;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProvidersKt$ProviderItem$1(Providers$Provider providers$Provider, boolean z, Function0 function0, int i) {
        super(2);
        this.$provider = providers$Provider;
        this.$updating = z;
        this.$onUpdate = function0;
        this.$$dirty = i;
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
    public ProvidersKt$ProviderItem$1(Function0 function0, boolean z, Providers$Provider providers$Provider, int i) {
        super(2);
        this.$onUpdate = function0;
        this.$updating = z;
        this.$provider = providers$Provider;
        this.$$dirty = i;
    }

    public final void invoke(Composer composer, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        int i2 = this.$r8$classId;
        int i3 = this.$$dirty;
        boolean z4 = this.$updating;
        Providers$Provider providers$Provider = this.$provider;
        switch (i2) {
            case 0:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl = (ComposerImpl) composer;
                    if (composerImpl.getSkipping()) {
                        composerImpl.skipToGroupEnd();
                        return;
                    }
                }
                Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                Modifier modifierM678paddingVpY3zN4 = Sui.m678paddingVpY3zN4(SizeKt.FillWholeMaxWidth, 15, 10);
                BiasAlignment.Vertical vertical = Alignment.Companion.CenterVertically;
                Function0 function0 = this.$onUpdate;
                ComposerImpl composerImpl2 = (ComposerImpl) composer;
                composerImpl2.startReplaceableGroup(693286680);
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.Start, vertical, composerImpl2);
                composerImpl2.startReplaceableGroup(-1323940314);
                StaticProvidableCompositionLocal staticProvidableCompositionLocal = CompositionLocalsKt.LocalDensity;
                Density density = (Density) composerImpl2.consume(staticProvidableCompositionLocal);
                StaticProvidableCompositionLocal staticProvidableCompositionLocal2 = CompositionLocalsKt.LocalLayoutDirection;
                LayoutDirection layoutDirection = (LayoutDirection) composerImpl2.consume(staticProvidableCompositionLocal2);
                StaticProvidableCompositionLocal staticProvidableCompositionLocal3 = CompositionLocalsKt.LocalViewConfiguration;
                ViewConfiguration viewConfiguration = (ViewConfiguration) composerImpl2.consume(staticProvidableCompositionLocal3);
                ComposeUiNode.Companion.getClass();
                ShapesKt$LocalShapes$1 shapesKt$LocalShapes$1 = ComposeUiNode.Companion.Constructor;
                ComposableLambdaImpl composableLambdaImplMaterializerOf = LayoutKt.materializerOf(modifierM678paddingVpY3zN4);
                boolean z5 = composerImpl2.applier instanceof Applier;
                if (!z5) {
                    _UtilKt.invalidApplier();
                    throw null;
                }
                composerImpl2.startReusableNode();
                if (composerImpl2.inserting) {
                    composerImpl2.createNode(shapesKt$LocalShapes$1);
                } else {
                    composerImpl2.useNode();
                }
                composerImpl2.reusing = false;
                CombinedModifier.AnonymousClass1 anonymousClass1 = ComposeUiNode.Companion.SetMeasurePolicy;
                _UtilKt.m659setimpl(composerImpl2, measurePolicyRowMeasurePolicy, anonymousClass1);
                CombinedModifier.AnonymousClass1 anonymousClass12 = ComposeUiNode.Companion.SetDensity;
                _UtilKt.m659setimpl(composerImpl2, density, anonymousClass12);
                CombinedModifier.AnonymousClass1 anonymousClass13 = ComposeUiNode.Companion.SetLayoutDirection;
                _UtilKt.m659setimpl(composerImpl2, layoutDirection, anonymousClass13);
                CombinedModifier.AnonymousClass1 anonymousClass14 = ComposeUiNode.Companion.SetViewConfiguration;
                _BOUNDARY$$ExternalSyntheticOutline0.m(0, composableLambdaImplMaterializerOf, _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl2, viewConfiguration, anonymousClass14, composerImpl2), composerImpl2, 2058660585);
                Modifier modifierWeight$default = RowScope.weight$default(RowScopeInstance.INSTANCE, companion);
                composerImpl2.startReplaceableGroup(-483455358);
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.Start, composerImpl2);
                composerImpl2.startReplaceableGroup(-1323940314);
                Density density2 = (Density) composerImpl2.consume(staticProvidableCompositionLocal);
                LayoutDirection layoutDirection2 = (LayoutDirection) composerImpl2.consume(staticProvidableCompositionLocal2);
                ViewConfiguration viewConfiguration2 = (ViewConfiguration) composerImpl2.consume(staticProvidableCompositionLocal3);
                ComposableLambdaImpl composableLambdaImplMaterializerOf2 = LayoutKt.materializerOf(modifierWeight$default);
                if (z5) {
                    composerImpl2.startReusableNode();
                    if (composerImpl2.inserting) {
                        composerImpl2.createNode(shapesKt$LocalShapes$1);
                    } else {
                        composerImpl2.useNode();
                    }
                    composerImpl2.reusing = false;
                    _BOUNDARY$$ExternalSyntheticOutline0.m(0, composableLambdaImplMaterializerOf2, _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl2, measurePolicyColumnMeasurePolicy, anonymousClass1, composerImpl2, density2, anonymousClass12, composerImpl2, layoutDirection2, anonymousClass13, composerImpl2, viewConfiguration2, anonymousClass14, composerImpl2), composerImpl2, 2058660585);
                    String string = providers$Provider.type.toString();
                    StaticProvidableCompositionLocal staticProvidableCompositionLocal4 = TypographyKt.LocalTypography;
                    TextKt.m161TextfLXpl1I(string, null, ((ColorScheme) composerImpl2.consume(ColorSchemeKt.LocalColorScheme)).m124getPrimary0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, ((Typography) composerImpl2.consume(staticProvidableCompositionLocal4)).labelMedium, composerImpl2, 0, 0, 32762);
                    TextKt.m161TextfLXpl1I(providers$Provider.name, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composerImpl2, 0, 0, 65534);
                    composerImpl2.startReplaceableGroup(-1697437543);
                    Instant instant = providers$Provider.updatedAt;
                    if (instant != null) {
                        composerImpl2.startReplaceableGroup(1157296644);
                        boolean zChanged = composerImpl2.changed(instant);
                        Object objNextSlot = composerImpl2.nextSlot();
                        ArtificialStackFrames artificialStackFrames = Alignment.Companion.Empty;
                        if (zChanged || objNextSlot == artificialStackFrames) {
                            objNextSlot = DateTimeFormatter.ofLocalizedDateTime(FormatStyle.MEDIUM).format(LocalDateTime.ofInstant(instant.value, ZoneId.systemDefault()));
                            composerImpl2.updateValue(objNextSlot);
                        }
                        composerImpl2.end(false);
                        String str = (String) objNextSlot;
                        I18nImpl t = com.github.kr328.clash.app.text.TextKt.getT(composerImpl2);
                        composerImpl2.startReplaceableGroup(-761413562);
                        FormatterKt$DefaultFormatter$1 formatterKt$DefaultFormatter$1 = FormatterKt$DefaultFormatter$1.INSTANCE;
                        boolean zM = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl2, 1230975085, 1618982084, t) | composerImpl2.changed(formatterKt$DefaultFormatter$1) | composerImpl2.changed(str);
                        Object objNextSlot2 = composerImpl2.nextSlot();
                        if (zM || objNextSlot2 == artificialStackFrames) {
                            Resources resources = t.RES;
                            objNextSlot2 = formatterKt$DefaultFormatter$1.format(_BOUNDARY$$ExternalSyntheticOutline0.m(resources, 0), resources.getString(R.string.i18n_overview_statistics_providers_updated_at), new Object[]{str});
                            composerImpl2.updateValue(objNextSlot2);
                            z3 = false;
                        } else {
                            z3 = false;
                        }
                        composerImpl2.end(z3);
                        composerImpl2.end(z3);
                        composerImpl2.end(z3);
                        TextKt.m161TextfLXpl1I((String) objNextSlot2, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, ((Typography) composerImpl2.consume(staticProvidableCompositionLocal4)).bodySmall, composerImpl2, 0, 0, 32766);
                    }
                    _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl2, false, false, true, false);
                    composerImpl2.end(false);
                    composerImpl2.startReplaceableGroup(-1420406540);
                    if (providers$Provider.vehicleType == Vehicle$Type.HTTP) {
                        Modifier modifierM58size3ABfNKs = SizeKt.m58size3ABfNKs(companion, 28);
                        MeasurePolicy measurePolicyM = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl2, 733328855, Alignment.Companion.Center, false, composerImpl2, -1323940314);
                        Density density3 = (Density) composerImpl2.consume(staticProvidableCompositionLocal);
                        LayoutDirection layoutDirection3 = (LayoutDirection) composerImpl2.consume(staticProvidableCompositionLocal2);
                        ViewConfiguration viewConfiguration3 = (ViewConfiguration) composerImpl2.consume(staticProvidableCompositionLocal3);
                        ComposableLambdaImpl composableLambdaImplMaterializerOf3 = LayoutKt.materializerOf(modifierM58size3ABfNKs);
                        if (z5) {
                            composerImpl2.startReusableNode();
                            if (composerImpl2.inserting) {
                                composerImpl2.createNode(shapesKt$LocalShapes$1);
                            } else {
                                composerImpl2.useNode();
                            }
                            z = false;
                            composerImpl2.reusing = false;
                            _BOUNDARY$$ExternalSyntheticOutline0.m(0, composableLambdaImplMaterializerOf3, _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl2, measurePolicyM, anonymousClass1, composerImpl2, density3, anonymousClass12, composerImpl2, layoutDirection3, anonymousClass13, composerImpl2, viewConfiguration3, anonymousClass14, composerImpl2), composerImpl2, 2058660585);
                            if (z4) {
                                composerImpl2.startReplaceableGroup(-1002431096);
                                ProgressIndicatorKt.m141CircularProgressIndicatoraMcp0Q(SizeKt.m58size3ABfNKs(companion, 24), 0L, 0.0f, composerImpl2, 6, 6);
                            } else {
                                composerImpl2.startReplaceableGroup(-1002430868);
                                _UtilKt.IconButton(function0, null, false, null, null, ComposableSingletons$ProvidersKt.f49lambda1, composerImpl2, (i3 & 14) | 196608, 30);
                            }
                            z2 = true;
                            _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl2, false, false, true, false);
                            composerImpl2.end(false);
                        } else {
                            _UtilKt.invalidApplier();
                            throw null;
                        }
                    } else {
                        z = false;
                        z2 = true;
                    }
                    _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl2, z, z, z2, z);
                    composerImpl2.end(z);
                    return;
                }
                _UtilKt.invalidApplier();
                throw null;
            default:
                Utf8.access$ProviderItem(this.$onUpdate, z4, providers$Provider, composer, _UtilKt.updateChangedFlags(i3 | 1));
                return;
        }
    }
}
