package com.github.kr328.clash.app.main.settings;

import _COROUTINE.ArtificialStackFrames;
import androidx.compose.foundation.MagnifierKt$magnifier$4$4$1;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.ShapesKt$LocalShapes$1;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.startup.StartupException;
import com.github.kr328.clash.R;
import com.github.kr328.clash.app.component.PagerState;
import com.github.kr328.clash.app.main.settings.preference.ValuesKt;
import com.github.kr328.clash.app.window.insets.InsetsKt;
import com.github.kr328.clash.app.window.insets.LayoutInsets;
import com.github.kr328.clash.i18n.I18nImpl;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import okio.Okio;
import okio.Utf8;
import okio._UtilKt;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class SettingsKt$SettingsBody$3 extends Lambda implements Function2 {
    public final /* synthetic */ MutableState $configuring$delegate;
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ State $vm$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingsKt$SettingsBody$3(MutableState mutableState, MutableState mutableState2) {
        super(2);
        this.$r8$classId = 2;
        this.$vm$delegate = mutableState;
        this.$configuring$delegate = mutableState2;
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SettingsKt$SettingsBody$3(MutableState mutableState, State state, int i) {
        super(2);
        this.$r8$classId = i;
        this.$configuring$delegate = mutableState;
        this.$vm$delegate = state;
    }

    public final void invoke(Composer composer, int i) {
        String strM607appimpl;
        String str;
        int i2;
        ArtificialStackFrames artificialStackFrames = Alignment.Companion.Empty;
        int i3 = this.$r8$classId;
        State state = this.$vm$delegate;
        MutableState mutableState = this.$configuring$delegate;
        switch (i3) {
            case 0:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl = (ComposerImpl) composer;
                    if (composerImpl.getSkipping()) {
                        composerImpl.skipToGroupEnd();
                        return;
                    }
                }
                ComposerImpl composerImpl2 = (ComposerImpl) composer;
                LayoutInsets layoutInsets = (LayoutInsets) composerImpl2.consume(InsetsKt.LocalLayoutInsets);
                Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                Modifier modifierPadding = Sui.padding(companion, layoutInsets.withoutHorizontal().asPaddingValues(composer));
                composerImpl2.startReplaceableGroup(-483455358);
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.Start, composer);
                composerImpl2.startReplaceableGroup(-1323940314);
                Density density = (Density) composerImpl2.consume(CompositionLocalsKt.LocalDensity);
                LayoutDirection layoutDirection = (LayoutDirection) composerImpl2.consume(CompositionLocalsKt.LocalLayoutDirection);
                ViewConfiguration viewConfiguration = (ViewConfiguration) composerImpl2.consume(CompositionLocalsKt.LocalViewConfiguration);
                ComposeUiNode.Companion.getClass();
                ShapesKt$LocalShapes$1 shapesKt$LocalShapes$1 = ComposeUiNode.Companion.Constructor;
                ComposableLambdaImpl composableLambdaImplMaterializerOf = LayoutKt.materializerOf(modifierPadding);
                if (!(composerImpl2.applier instanceof Applier)) {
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
                _UtilKt.m659setimpl(composer, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                _UtilKt.m659setimpl(composer, density, ComposeUiNode.Companion.SetDensity);
                _UtilKt.m659setimpl(composer, layoutDirection, ComposeUiNode.Companion.SetLayoutDirection);
                _UtilKt.m659setimpl(composer, viewConfiguration, ComposeUiNode.Companion.SetViewConfiguration);
                composerImpl2.enableReusing();
                composableLambdaImplMaterializerOf.invoke((Object) new SkippableUpdater(composer), (Object) composer, (Object) 0);
                composerImpl2.startReplaceableGroup(2058660585);
                switch ((Category) mutableState.getValue()) {
                    case None:
                        composerImpl2.startReplaceableGroup(-1365004058);
                        composerImpl2.end(false);
                        strM607appimpl = "";
                        str = strM607appimpl;
                        ComposerImpl composerImpl3 = (ComposerImpl) composer;
                        TextKt.m161TextfLXpl1I(str, Sui.m679paddingVpY3zN4$default(Sui.padding(Sui.padding(companion, layoutInsets.withoutVertical().asPaddingValues(composer)), ValuesKt.PreferencePadding), 0.0f, 12, 1), ((ColorScheme) composerImpl3.consume(ColorSchemeKt.LocalColorScheme)).m124getPrimary0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, ((Typography) composerImpl3.consume(TypographyKt.LocalTypography)).titleMedium, composer, 0, 0, 32760);
                        InsetsKt.UseInsets(new Function1() { // from class: com.github.kr328.clash.app.main.settings.SettingsKt$SettingsBody$3$1$1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ((LayoutInsets) obj).withoutVertical();
                            }
                        }, Okio.composableLambda(composer, 1552691943, new SettingsKt$SettingsBody$3(mutableState, state, 1)), composer, 54);
                        composerImpl2.end(false);
                        composerImpl2.end(true);
                        composerImpl2.end(false);
                        composerImpl2.end(false);
                        return;
                    case Launching:
                        composerImpl2.startReplaceableGroup(-1152410972);
                        I18nImpl t = com.github.kr328.clash.app.text.TextKt.getT(composer);
                        composerImpl2.startReplaceableGroup(-1043912317);
                        composerImpl2.startReplaceableGroup(1157296644);
                        boolean zChanged = composerImpl2.changed(t);
                        Object objNextSlot = composerImpl2.nextSlot();
                        if (zChanged || objNextSlot == artificialStackFrames) {
                            objNextSlot = t.RES.getString(R.string.i18n_settings_launching_name);
                            composerImpl2.updateValue(objNextSlot);
                        }
                        composerImpl2.end(false);
                        composerImpl2.end(false);
                        composerImpl2.end(false);
                        str = (String) objNextSlot;
                        ComposerImpl composerImpl32 = (ComposerImpl) composer;
                        TextKt.m161TextfLXpl1I(str, Sui.m679paddingVpY3zN4$default(Sui.padding(Sui.padding(companion, layoutInsets.withoutVertical().asPaddingValues(composer)), ValuesKt.PreferencePadding), 0.0f, 12, 1), ((ColorScheme) composerImpl32.consume(ColorSchemeKt.LocalColorScheme)).m124getPrimary0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, ((Typography) composerImpl32.consume(TypographyKt.LocalTypography)).titleMedium, composer, 0, 0, 32760);
                        InsetsKt.UseInsets(new Function1() { // from class: com.github.kr328.clash.app.main.settings.SettingsKt$SettingsBody$3$1$1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ((LayoutInsets) obj).withoutVertical();
                            }
                        }, Okio.composableLambda(composer, 1552691943, new SettingsKt$SettingsBody$3(mutableState, state, 1)), composer, 54);
                        composerImpl2.end(false);
                        composerImpl2.end(true);
                        composerImpl2.end(false);
                        composerImpl2.end(false);
                        return;
                    case App:
                        composerImpl2.startReplaceableGroup(-1152410893);
                        strM607appimpl = Okio.m607appimpl(com.github.kr328.clash.app.text.TextKt.getT(composer), composer);
                        composerImpl2.end(false);
                        str = strM607appimpl;
                        ComposerImpl composerImpl322 = (ComposerImpl) composer;
                        TextKt.m161TextfLXpl1I(str, Sui.m679paddingVpY3zN4$default(Sui.padding(Sui.padding(companion, layoutInsets.withoutVertical().asPaddingValues(composer)), ValuesKt.PreferencePadding), 0.0f, 12, 1), ((ColorScheme) composerImpl322.consume(ColorSchemeKt.LocalColorScheme)).m124getPrimary0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, ((Typography) composerImpl322.consume(TypographyKt.LocalTypography)).titleMedium, composer, 0, 0, 32760);
                        InsetsKt.UseInsets(new Function1() { // from class: com.github.kr328.clash.app.main.settings.SettingsKt$SettingsBody$3$1$1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ((LayoutInsets) obj).withoutVertical();
                            }
                        }, Okio.composableLambda(composer, 1552691943, new SettingsKt$SettingsBody$3(mutableState, state, 1)), composer, 54);
                        composerImpl2.end(false);
                        composerImpl2.end(true);
                        composerImpl2.end(false);
                        composerImpl2.end(false);
                        return;
                    case Inbounds:
                        composerImpl2.startReplaceableGroup(-1152410810);
                        strM607appimpl = Okio.m616inboundsimpl(com.github.kr328.clash.app.text.TextKt.getT(composer), composer);
                        composerImpl2.end(false);
                        str = strM607appimpl;
                        ComposerImpl composerImpl3222 = (ComposerImpl) composer;
                        TextKt.m161TextfLXpl1I(str, Sui.m679paddingVpY3zN4$default(Sui.padding(Sui.padding(companion, layoutInsets.withoutVertical().asPaddingValues(composer)), ValuesKt.PreferencePadding), 0.0f, 12, 1), ((ColorScheme) composerImpl3222.consume(ColorSchemeKt.LocalColorScheme)).m124getPrimary0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, ((Typography) composerImpl3222.consume(TypographyKt.LocalTypography)).titleMedium, composer, 0, 0, 32760);
                        InsetsKt.UseInsets(new Function1() { // from class: com.github.kr328.clash.app.main.settings.SettingsKt$SettingsBody$3$1$1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ((LayoutInsets) obj).withoutVertical();
                            }
                        }, Okio.composableLambda(composer, 1552691943, new SettingsKt$SettingsBody$3(mutableState, state, 1)), composer, 54);
                        composerImpl2.end(false);
                        composerImpl2.end(true);
                        composerImpl2.end(false);
                        composerImpl2.end(false);
                        return;
                    case Profiles:
                        composerImpl2.startReplaceableGroup(-1152410722);
                        strM607appimpl = Okio.m623profilesimpl(com.github.kr328.clash.app.text.TextKt.getT(composer), composer);
                        composerImpl2.end(false);
                        str = strM607appimpl;
                        ComposerImpl composerImpl32222 = (ComposerImpl) composer;
                        TextKt.m161TextfLXpl1I(str, Sui.m679paddingVpY3zN4$default(Sui.padding(Sui.padding(companion, layoutInsets.withoutVertical().asPaddingValues(composer)), ValuesKt.PreferencePadding), 0.0f, 12, 1), ((ColorScheme) composerImpl32222.consume(ColorSchemeKt.LocalColorScheme)).m124getPrimary0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, ((Typography) composerImpl32222.consume(TypographyKt.LocalTypography)).titleMedium, composer, 0, 0, 32760);
                        InsetsKt.UseInsets(new Function1() { // from class: com.github.kr328.clash.app.main.settings.SettingsKt$SettingsBody$3$1$1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ((LayoutInsets) obj).withoutVertical();
                            }
                        }, Okio.composableLambda(composer, 1552691943, new SettingsKt$SettingsBody$3(mutableState, state, 1)), composer, 54);
                        composerImpl2.end(false);
                        composerImpl2.end(true);
                        composerImpl2.end(false);
                        composerImpl2.end(false);
                        return;
                    case Network:
                        composerImpl2.startReplaceableGroup(-1152410635);
                        strM607appimpl = Okio.m619networkimpl(com.github.kr328.clash.app.text.TextKt.getT(composer), composer);
                        composerImpl2.end(false);
                        str = strM607appimpl;
                        ComposerImpl composerImpl322222 = (ComposerImpl) composer;
                        TextKt.m161TextfLXpl1I(str, Sui.m679paddingVpY3zN4$default(Sui.padding(Sui.padding(companion, layoutInsets.withoutVertical().asPaddingValues(composer)), ValuesKt.PreferencePadding), 0.0f, 12, 1), ((ColorScheme) composerImpl322222.consume(ColorSchemeKt.LocalColorScheme)).m124getPrimary0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, ((Typography) composerImpl322222.consume(TypographyKt.LocalTypography)).titleMedium, composer, 0, 0, 32760);
                        InsetsKt.UseInsets(new Function1() { // from class: com.github.kr328.clash.app.main.settings.SettingsKt$SettingsBody$3$1$1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ((LayoutInsets) obj).withoutVertical();
                            }
                        }, Okio.composableLambda(composer, 1552691943, new SettingsKt$SettingsBody$3(mutableState, state, 1)), composer, 54);
                        composerImpl2.end(false);
                        composerImpl2.end(true);
                        composerImpl2.end(false);
                        composerImpl2.end(false);
                        return;
                    case Help:
                        composerImpl2.startReplaceableGroup(-1152410552);
                        strM607appimpl = Okio.m615helpimpl(com.github.kr328.clash.app.text.TextKt.getT(composer), composer);
                        composerImpl2.end(false);
                        str = strM607appimpl;
                        ComposerImpl composerImpl3222222 = (ComposerImpl) composer;
                        TextKt.m161TextfLXpl1I(str, Sui.m679paddingVpY3zN4$default(Sui.padding(Sui.padding(companion, layoutInsets.withoutVertical().asPaddingValues(composer)), ValuesKt.PreferencePadding), 0.0f, 12, 1), ((ColorScheme) composerImpl3222222.consume(ColorSchemeKt.LocalColorScheme)).m124getPrimary0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, ((Typography) composerImpl3222222.consume(TypographyKt.LocalTypography)).titleMedium, composer, 0, 0, 32760);
                        InsetsKt.UseInsets(new Function1() { // from class: com.github.kr328.clash.app.main.settings.SettingsKt$SettingsBody$3$1$1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ((LayoutInsets) obj).withoutVertical();
                            }
                        }, Okio.composableLambda(composer, 1552691943, new SettingsKt$SettingsBody$3(mutableState, state, 1)), composer, 54);
                        composerImpl2.end(false);
                        composerImpl2.end(true);
                        composerImpl2.end(false);
                        composerImpl2.end(false);
                        return;
                    default:
                        composerImpl2.startReplaceableGroup(-1152413602);
                        composerImpl2.end(false);
                        throw new StartupException();
                }
            case 1:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl4 = (ComposerImpl) composer;
                    if (composerImpl4.getSkipping()) {
                        composerImpl4.skipToGroupEnd();
                        return;
                    }
                }
                ComposerImpl composerImpl5 = (ComposerImpl) composer;
                switch ((Category) mutableState.getValue()) {
                    case None:
                        i2 = 739118152;
                        composerImpl5.startReplaceableGroup(i2);
                        break;
                    case Launching:
                        composerImpl5.startReplaceableGroup(739117732);
                        ResultKt.Launching(_UtilKt.access$SettingsBody$lambda$0(state), composerImpl5, 8);
                        break;
                    case App:
                        composerImpl5.startReplaceableGroup(739117794);
                        ResultKt.AppProperties(_UtilKt.access$SettingsBody$lambda$0(state), composerImpl5, 8);
                        break;
                    case Inbounds:
                        composerImpl5.startReplaceableGroup(739117865);
                        _UtilKt.InboundsProperties(_UtilKt.access$SettingsBody$lambda$0(state), composerImpl5, 8);
                        break;
                    case Profiles:
                        composerImpl5.startReplaceableGroup(739117941);
                        Utf8.ProfileProperties(_UtilKt.access$SettingsBody$lambda$0(state), composerImpl5, 8);
                        break;
                    case Network:
                        composerImpl5.startReplaceableGroup(739118015);
                        Okio.NetworkProperties(_UtilKt.access$SettingsBody$lambda$0(state), composerImpl5, 8);
                        break;
                    case Help:
                        composerImpl5.startReplaceableGroup(739118086);
                        Utf8.HelpProperties(composerImpl5, 0);
                        break;
                    default:
                        i2 = 739118186;
                        composerImpl5.startReplaceableGroup(i2);
                        break;
                }
                composerImpl5.end(false);
                return;
            default:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl6 = (ComposerImpl) composer;
                    if (composerImpl6.getSkipping()) {
                        composerImpl6.skipToGroupEnd();
                        return;
                    }
                }
                ComposerImpl composerImpl7 = (ComposerImpl) composer;
                composerImpl7.startReplaceableGroup(-492369756);
                Object objNextSlot2 = composerImpl7.nextSlot();
                if (objNextSlot2 == artificialStackFrames) {
                    objNextSlot2 = new PagerState(((Category) mutableState.getValue()).ordinal());
                    composerImpl7.updateValue(objNextSlot2);
                }
                composerImpl7.end(false);
                PagerState pagerState = (PagerState) objNextSlot2;
                pagerState.currentPage$delegate.setValue(Integer.valueOf(((Category) mutableState.getValue()).ordinal() - 1));
                Orientation orientation = Orientation.Vertical;
                composerImpl7.startReplaceableGroup(1157296644);
                boolean zChanged2 = composerImpl7.changed(state);
                Object objNextSlot3 = composerImpl7.nextSlot();
                if (zChanged2 || objNextSlot3 == artificialStackFrames) {
                    objNextSlot3 = new MagnifierKt$magnifier$4$4$1(state, 9);
                    composerImpl7.updateValue(objNextSlot3);
                }
                composerImpl7.end(false);
                ResultKt.Pager(pagerState, null, orientation, (Function1) objNextSlot3, composerImpl7, 390, 2);
                return;
        }
    }
}
