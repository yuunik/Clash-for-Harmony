package com.github.kr328.clash.app.component;

import _COROUTINE.ArtificialStackFrames;
import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import android.content.Context;
import androidx.compose.foundation.MagnifierKt$magnifier$4$2$1;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.FillModifier;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.ShapesKt$LocalShapes$1;
import androidx.compose.material3.SnackbarHostState;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.ActualKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.ComposedModifierKt$materialize$result$1;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import com.github.kr328.clash.MainActivity;
import com.github.kr328.clash.R;
import com.github.kr328.clash.VpnService$createTun$1$1;
import com.github.kr328.clash.app.api.Listeners$Listener;
import com.github.kr328.clash.app.main.overview.ComposableSingletons$ProvidersKt;
import com.github.kr328.clash.app.main.overview.ProvidersViewModel;
import com.github.kr328.clash.app.main.profiles.editor.EditorKt$ProfileEditor$2;
import com.github.kr328.clash.app.main.settings.ComposableSingletons$InboundsKt;
import com.github.kr328.clash.app.main.settings.ComposableSingletons$NetworkKt$lambda32$1$1$3;
import com.github.kr328.clash.app.main.settings.preference.SelectorKt$Selector$4$1$scope$1;
import com.github.kr328.clash.app.main.settings.preference.UniqueListKt$UniqueList$3$3$1$1$3$1$1$scope$1;
import com.github.kr328.clash.app.pref.ColorMode;
import com.github.kr328.clash.app.pref.PropertiesKt;
import com.github.kr328.clash.app.shell.BugReporter;
import com.github.kr328.clash.app.text.TextKt;
import com.github.kr328.clash.app.vm.ViewModelContext;
import com.github.kr328.clash.app.window.insets.InsetsKt;
import com.github.kr328.clash.app.window.insets.LayoutInsets;
import com.github.kr328.clash.app.window.snackbar.SnackbarKt;
import com.github.kr328.clash.i18n.I18nImpl;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;
import okio.Okio;
import okio.Utf8;
import okio._UtilKt;
import rikka.sui.Sui;

/* JADX INFO: renamed from: com.github.kr328.clash.app.component.ComposableSingletons$PopupsKt$lambda-3$1, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public final class ComposableSingletons$PopupsKt$lambda3$1 extends Lambda implements Function3 {
    public final /* synthetic */ int $r8$classId;
    public static final ComposableSingletons$PopupsKt$lambda3$1 INSTANCE = new ComposableSingletons$PopupsKt$lambda3$1(0);
    public static final ComposableSingletons$PopupsKt$lambda3$1 INSTANCE$1 = new ComposableSingletons$PopupsKt$lambda3$1(1);
    public static final ComposableSingletons$PopupsKt$lambda3$1 INSTANCE$2 = new ComposableSingletons$PopupsKt$lambda3$1(2);
    public static final ComposableSingletons$PopupsKt$lambda3$1 INSTANCE$3 = new ComposableSingletons$PopupsKt$lambda3$1(3);
    public static final ComposableSingletons$PopupsKt$lambda3$1 INSTANCE$4 = new ComposableSingletons$PopupsKt$lambda3$1(4);
    public static final ComposableSingletons$PopupsKt$lambda3$1 INSTANCE$5 = new ComposableSingletons$PopupsKt$lambda3$1(5);
    public static final ComposableSingletons$PopupsKt$lambda3$1 INSTANCE$6 = new ComposableSingletons$PopupsKt$lambda3$1(6);
    public static final ComposableSingletons$PopupsKt$lambda3$1 INSTANCE$7 = new ComposableSingletons$PopupsKt$lambda3$1(7);
    public static final ComposableSingletons$PopupsKt$lambda3$1 INSTANCE$8 = new ComposableSingletons$PopupsKt$lambda3$1(8);
    public static final ComposableSingletons$PopupsKt$lambda3$1 INSTANCE$9 = new ComposableSingletons$PopupsKt$lambda3$1(9);
    public static final ComposableSingletons$PopupsKt$lambda3$1 INSTANCE$10 = new ComposableSingletons$PopupsKt$lambda3$1(10);
    public static final ComposableSingletons$PopupsKt$lambda3$1 INSTANCE$11 = new ComposableSingletons$PopupsKt$lambda3$1(11);
    public static final ComposableSingletons$PopupsKt$lambda3$1 INSTANCE$12 = new ComposableSingletons$PopupsKt$lambda3$1(12);
    public static final ComposableSingletons$PopupsKt$lambda3$1 INSTANCE$13 = new ComposableSingletons$PopupsKt$lambda3$1(13);
    public static final ComposableSingletons$PopupsKt$lambda3$1 INSTANCE$14 = new ComposableSingletons$PopupsKt$lambda3$1(14);
    public static final ComposableSingletons$PopupsKt$lambda3$1 INSTANCE$15 = new ComposableSingletons$PopupsKt$lambda3$1(15);
    public static final ComposableSingletons$PopupsKt$lambda3$1 INSTANCE$16 = new ComposableSingletons$PopupsKt$lambda3$1(16);
    public static final ComposableSingletons$PopupsKt$lambda3$1 INSTANCE$17 = new ComposableSingletons$PopupsKt$lambda3$1(17);
    public static final ComposableSingletons$PopupsKt$lambda3$1 INSTANCE$18 = new ComposableSingletons$PopupsKt$lambda3$1(18);
    public static final ComposableSingletons$PopupsKt$lambda3$1 INSTANCE$19 = new ComposableSingletons$PopupsKt$lambda3$1(19);
    public static final ComposableSingletons$PopupsKt$lambda3$1 INSTANCE$20 = new ComposableSingletons$PopupsKt$lambda3$1(20);
    public static final ComposableSingletons$PopupsKt$lambda3$1 INSTANCE$21 = new ComposableSingletons$PopupsKt$lambda3$1(21);
    public static final ComposableSingletons$PopupsKt$lambda3$1 INSTANCE$22 = new ComposableSingletons$PopupsKt$lambda3$1(22);
    public static final ComposableSingletons$PopupsKt$lambda3$1 INSTANCE$23 = new ComposableSingletons$PopupsKt$lambda3$1(23);
    public static final ComposableSingletons$PopupsKt$lambda3$1 INSTANCE$24 = new ComposableSingletons$PopupsKt$lambda3$1(24);
    public static final ComposableSingletons$PopupsKt$lambda3$1 INSTANCE$25 = new ComposableSingletons$PopupsKt$lambda3$1(25);
    public static final ComposableSingletons$PopupsKt$lambda3$1 INSTANCE$26 = new ComposableSingletons$PopupsKt$lambda3$1(26);
    public static final ComposableSingletons$PopupsKt$lambda3$1 INSTANCE$27 = new ComposableSingletons$PopupsKt$lambda3$1(27);
    public static final ComposableSingletons$PopupsKt$lambda3$1 INSTANCE$28 = new ComposableSingletons$PopupsKt$lambda3$1(28);
    public static final ComposableSingletons$PopupsKt$lambda3$1 INSTANCE$29 = new ComposableSingletons$PopupsKt$lambda3$1(29);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ComposableSingletons$PopupsKt$lambda3$1(int i) {
        super(3);
        this.$r8$classId = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x042b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0290  */
    @Override // kotlin.jvm.functions.Function3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invoke(java.lang.Object r59, java.lang.Object r60, java.lang.Object r61) {
        /*
            Method dump skipped, instruction units count: 1548
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.app.component.ComposableSingletons$PopupsKt$lambda3$1.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public final void invoke$1(Composer composer, int i) {
        ArtificialStackFrames artificialStackFrames = Alignment.Companion.Empty;
        switch (this.$r8$classId) {
            case 0:
                if ((i & 81) == 16) {
                    ComposerImpl composerImpl = (ComposerImpl) composer;
                    if (composerImpl.getSkipping()) {
                        composerImpl.skipToGroupEnd();
                    }
                }
                I18nImpl t = TextKt.getT(composer);
                ComposerImpl composerImpl2 = (ComposerImpl) composer;
                boolean zM = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl2, -488130435, 1157296644, t);
                Object objNextSlot = composerImpl2.nextSlot();
                if (zM || objNextSlot == artificialStackFrames) {
                    objNextSlot = t.RES.getString(R.string.i18n_components_popups_ok);
                    composerImpl2.updateValue(objNextSlot);
                }
                composerImpl2.end(false);
                composerImpl2.end(false);
                androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, 0, 0, 65534);
                break;
            case 1:
                if ((i & 81) == 16) {
                    ComposerImpl composerImpl3 = (ComposerImpl) composer;
                    if (composerImpl3.getSkipping()) {
                        composerImpl3.skipToGroupEnd();
                    }
                }
                I18nImpl t2 = TextKt.getT(composer);
                ComposerImpl composerImpl4 = (ComposerImpl) composer;
                boolean zM2 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl4, 299598668, 1157296644, t2);
                Object objNextSlot2 = composerImpl4.nextSlot();
                if (zM2 || objNextSlot2 == artificialStackFrames) {
                    objNextSlot2 = t2.RES.getString(R.string.i18n_components_bug_report_create);
                    composerImpl4.updateValue(objNextSlot2);
                }
                composerImpl4.end(false);
                composerImpl4.end(false);
                androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot2, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, 0, 0, 65534);
                break;
            case 2:
                if ((i & 81) == 16) {
                    ComposerImpl composerImpl5 = (ComposerImpl) composer;
                    if (composerImpl5.getSkipping()) {
                        composerImpl5.skipToGroupEnd();
                    }
                }
                I18nImpl t3 = TextKt.getT(composer);
                ComposerImpl composerImpl6 = (ComposerImpl) composer;
                boolean zM3 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl6, -945465603, 1157296644, t3);
                Object objNextSlot3 = composerImpl6.nextSlot();
                if (zM3 || objNextSlot3 == artificialStackFrames) {
                    objNextSlot3 = t3.RES.getString(R.string.i18n_components_bug_report_create_without_encrypt);
                    composerImpl6.updateValue(objNextSlot3);
                }
                composerImpl6.end(false);
                composerImpl6.end(false);
                androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot3, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, 0, 0, 65534);
                break;
            case 3:
            case 4:
            case 7:
            case 11:
            case 12:
            case 13:
            default:
                if ((i & 81) == 16) {
                    ComposerImpl composerImpl7 = (ComposerImpl) composer;
                    if (composerImpl7.getSkipping()) {
                        composerImpl7.skipToGroupEnd();
                    }
                }
                I18nImpl t4 = TextKt.getT(composer);
                ComposerImpl composerImpl8 = (ComposerImpl) composer;
                boolean zM4 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl8, 469856105, 1157296644, t4);
                Object objNextSlot4 = composerImpl8.nextSlot();
                if (zM4 || objNextSlot4 == artificialStackFrames) {
                    objNextSlot4 = t4.RES.getString(R.string.i18n_profiles_edit_profile_ok);
                    composerImpl8.updateValue(objNextSlot4);
                }
                composerImpl8.end(false);
                composerImpl8.end(false);
                androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot4, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, 0, 0, 65534);
                break;
            case 5:
                if ((i & 81) == 16) {
                    ComposerImpl composerImpl9 = (ComposerImpl) composer;
                    if (composerImpl9.getSkipping()) {
                        composerImpl9.skipToGroupEnd();
                    }
                }
                I18nImpl t5 = TextKt.getT(composer);
                ComposerImpl composerImpl10 = (ComposerImpl) composer;
                boolean zM5 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl10, 1611268713, 1157296644, t5);
                Object objNextSlot5 = composerImpl10.nextSlot();
                if (zM5 || objNextSlot5 == artificialStackFrames) {
                    objNextSlot5 = t5.RES.getString(R.string.i18n_overview_statistics_actions_manage_providers);
                    composerImpl10.updateValue(objNextSlot5);
                }
                composerImpl10.end(false);
                composerImpl10.end(false);
                androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot5, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, 0, 0, 65534);
                break;
            case 6:
                if ((i & 81) == 16) {
                    ComposerImpl composerImpl11 = (ComposerImpl) composer;
                    if (composerImpl11.getSkipping()) {
                        composerImpl11.skipToGroupEnd();
                    }
                }
                I18nImpl t6 = TextKt.getT(composer);
                ComposerImpl composerImpl12 = (ComposerImpl) composer;
                boolean zM6 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl12, -229237962, 1157296644, t6);
                Object objNextSlot6 = composerImpl12.nextSlot();
                if (zM6 || objNextSlot6 == artificialStackFrames) {
                    objNextSlot6 = t6.RES.getString(R.string.i18n_overview_statistics_actions_clear_statistics);
                    composerImpl12.updateValue(objNextSlot6);
                }
                composerImpl12.end(false);
                composerImpl12.end(false);
                androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot6, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, 0, 0, 65534);
                break;
            case 8:
                if ((i & 81) == 16) {
                    ComposerImpl composerImpl13 = (ComposerImpl) composer;
                    if (composerImpl13.getSkipping()) {
                        composerImpl13.skipToGroupEnd();
                    }
                }
                IconKt.m137Iconww6aTOc(_UtilKt.getAdd(), Okio.m620new_profileimpl(TextKt.getT(composer), composer), (Modifier) null, 0L, composer, 0, 12);
                Sui.Spacer(SizeKt.m60width3ABfNKs(Modifier.Companion.$$INSTANCE, 4), composer, 6);
                androidx.compose.material3.TextKt.m161TextfLXpl1I(Okio.m620new_profileimpl(TextKt.getT(composer), composer), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, 0, 0, 65534);
                break;
            case 9:
                if ((i & 81) == 16) {
                    ComposerImpl composerImpl14 = (ComposerImpl) composer;
                    if (composerImpl14.getSkipping()) {
                        composerImpl14.skipToGroupEnd();
                    }
                }
                I18nImpl t7 = TextKt.getT(composer);
                ComposerImpl composerImpl15 = (ComposerImpl) composer;
                boolean zM7 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl15, 407956767, 1157296644, t7);
                Object objNextSlot7 = composerImpl15.nextSlot();
                if (zM7 || objNextSlot7 == artificialStackFrames) {
                    objNextSlot7 = t7.RES.getString(R.string.i18n_profiles_create_profile_submit);
                    composerImpl15.updateValue(objNextSlot7);
                }
                composerImpl15.end(false);
                composerImpl15.end(false);
                androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot7, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, 0, 0, 65534);
                break;
            case 10:
                if ((i & 81) == 16) {
                    ComposerImpl composerImpl16 = (ComposerImpl) composer;
                    if (composerImpl16.getSkipping()) {
                        composerImpl16.skipToGroupEnd();
                    }
                }
                I18nImpl t8 = TextKt.getT(composer);
                ComposerImpl composerImpl17 = (ComposerImpl) composer;
                boolean zM8 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl17, -1772025731, 1157296644, t8);
                Object objNextSlot8 = composerImpl17.nextSlot();
                if (zM8 || objNextSlot8 == artificialStackFrames) {
                    objNextSlot8 = t8.RES.getString(R.string.i18n_profiles_create_profile_cancel);
                    composerImpl17.updateValue(objNextSlot8);
                }
                composerImpl17.end(false);
                composerImpl17.end(false);
                androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot8, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, 0, 0, 65534);
                break;
            case 14:
                if ((i & 81) == 16) {
                    ComposerImpl composerImpl18 = (ComposerImpl) composer;
                    if (composerImpl18.getSkipping()) {
                        composerImpl18.skipToGroupEnd();
                    }
                }
                I18nImpl t9 = TextKt.getT(composer);
                ComposerImpl composerImpl19 = (ComposerImpl) composer;
                boolean zM9 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl19, -389650962, 1157296644, t9);
                Object objNextSlot9 = composerImpl19.nextSlot();
                if (zM9 || objNextSlot9 == artificialStackFrames) {
                    objNextSlot9 = t9.RES.getString(R.string.i18n_profiles_edit_profile_commit);
                    composerImpl19.updateValue(objNextSlot9);
                }
                composerImpl19.end(false);
                composerImpl19.end(false);
                androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot9, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, 0, 0, 65534);
                break;
            case 15:
                if ((i & 81) == 16) {
                    ComposerImpl composerImpl20 = (ComposerImpl) composer;
                    if (composerImpl20.getSkipping()) {
                        composerImpl20.skipToGroupEnd();
                    }
                }
                androidx.compose.material3.TextKt.m161TextfLXpl1I(Utf8.m629cancelimpl(TextKt.getT(composer), composer), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, 0, 0, 65534);
                break;
            case 16:
                if ((i & 81) == 16) {
                    ComposerImpl composerImpl21 = (ComposerImpl) composer;
                    if (composerImpl21.getSkipping()) {
                        composerImpl21.skipToGroupEnd();
                    }
                }
                I18nImpl t10 = TextKt.getT(composer);
                ComposerImpl composerImpl22 = (ComposerImpl) composer;
                boolean zM10 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl22, 81666536, 1157296644, t10);
                Object objNextSlot10 = composerImpl22.nextSlot();
                if (zM10 || objNextSlot10 == artificialStackFrames) {
                    objNextSlot10 = t10.RES.getString(R.string.i18n_profiles_edit_profile_save);
                    composerImpl22.updateValue(objNextSlot10);
                }
                composerImpl22.end(false);
                composerImpl22.end(false);
                androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot10, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, 0, 0, 65534);
                break;
            case 17:
                if ((i & 81) == 16) {
                    ComposerImpl composerImpl23 = (ComposerImpl) composer;
                    if (composerImpl23.getSkipping()) {
                        composerImpl23.skipToGroupEnd();
                    }
                }
                androidx.compose.material3.TextKt.m161TextfLXpl1I(Utf8.m629cancelimpl(TextKt.getT(composer), composer), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, 0, 0, 65534);
                break;
        }
    }

    public final void invoke$2(Composer composer, int i) {
        ComposerImpl composerImpl;
        switch (this.$r8$classId) {
            case 3:
                if ((i & 81) == 16) {
                    ComposerImpl composerImpl2 = (ComposerImpl) composer;
                    if (composerImpl2.getSkipping()) {
                        composerImpl2.skipToGroupEnd();
                        return;
                    }
                }
                FillModifier fillModifier = SizeKt.FillWholeMaxWidth;
                BiasAlignment.Horizontal horizontal = Alignment.Companion.CenterHorizontally;
                ComposerImpl composerImpl3 = (ComposerImpl) composer;
                composerImpl3.startReplaceableGroup(-483455358);
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.Top, horizontal, composerImpl3);
                composerImpl3.startReplaceableGroup(-1323940314);
                Density density = (Density) composerImpl3.consume(CompositionLocalsKt.LocalDensity);
                LayoutDirection layoutDirection = (LayoutDirection) composerImpl3.consume(CompositionLocalsKt.LocalLayoutDirection);
                ViewConfiguration viewConfiguration = (ViewConfiguration) composerImpl3.consume(CompositionLocalsKt.LocalViewConfiguration);
                ComposeUiNode.Companion.getClass();
                ShapesKt$LocalShapes$1 shapesKt$LocalShapes$1 = ComposeUiNode.Companion.Constructor;
                ComposableLambdaImpl composableLambdaImplMaterializerOf = LayoutKt.materializerOf(fillModifier);
                if (!(composerImpl3.applier instanceof Applier)) {
                    _UtilKt.invalidApplier();
                    throw null;
                }
                composerImpl3.startReusableNode();
                if (composerImpl3.inserting) {
                    composerImpl3.createNode(shapesKt$LocalShapes$1);
                } else {
                    composerImpl3.useNode();
                }
                composerImpl3.reusing = false;
                _UtilKt.m659setimpl(composerImpl3, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                _UtilKt.m659setimpl(composerImpl3, density, ComposeUiNode.Companion.SetDensity);
                _UtilKt.m659setimpl(composerImpl3, layoutDirection, ComposeUiNode.Companion.SetLayoutDirection);
                _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl3, viewConfiguration, ComposeUiNode.Companion.SetViewConfiguration, composerImpl3, composableLambdaImplMaterializerOf, composerImpl3, 0, 2058660585);
                composerImpl3.startReplaceableGroup(-1737093905);
                Context context = (Context) composerImpl3.consume(AndroidCompositionLocals_androidKt.LocalContext);
                composerImpl3.startReplaceableGroup(1157296644);
                boolean zChanged = composerImpl3.changed(context);
                Object objNextSlot = composerImpl3.nextSlot();
                ArtificialStackFrames artificialStackFrames = Alignment.Companion.Empty;
                if (zChanged || objNextSlot == artificialStackFrames) {
                    objNextSlot = new BugReporter(context);
                    composerImpl3.updateValue(objNextSlot);
                }
                composerImpl3.end(false);
                final BugReporter bugReporter = (BugReporter) objNextSlot;
                composerImpl3.end(false);
                composerImpl3.startReplaceableGroup(773894976);
                composerImpl3.startReplaceableGroup(-492369756);
                Object objNextSlot2 = composerImpl3.nextSlot();
                if (objNextSlot2 == artificialStackFrames) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(UnsignedKt.createCompositionCoroutineScope(composerImpl3));
                    composerImpl3.updateValue(compositionScopedCoroutineScopeCanceller);
                    objNextSlot2 = compositionScopedCoroutineScopeCanceller;
                }
                composerImpl3.end(false);
                final CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objNextSlot2).coroutineScope;
                composerImpl3.end(false);
                final SnackbarHostState snackbarHostState = (SnackbarHostState) composerImpl3.consume(SnackbarKt.LocalSnackbarHost);
                composerImpl3.startReplaceableGroup(-492369756);
                Object objNextSlot3 = composerImpl3.nextSlot();
                if (objNextSlot3 == artificialStackFrames) {
                    objNextSlot3 = _UtilKt.mutableStateOf$default(Boolean.FALSE);
                    composerImpl3.updateValue(objNextSlot3);
                }
                composerImpl3.end(false);
                final MutableState mutableState = (MutableState) objNextSlot3;
                composerImpl3.startReplaceableGroup(791973761);
                if (((Boolean) mutableState.getValue()).booleanValue()) {
                    _UtilKt.ProgressPopup(null, ComposableSingletons$PopupsKt.f23lambda5, null, ComposableSingletons$PopupsKt.f24lambda6, composerImpl3, 3120, 5);
                }
                composerImpl3.end(false);
                final int i2 = 0;
                ActualKt.Button(new Function0() { // from class: com.github.kr328.clash.app.component.ComposableSingletons$PopupsKt$lambda-9$1$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final /* bridge */ /* synthetic */ Object invoke() {
                        Unit unit = Unit.INSTANCE;
                        switch (i2) {
                            case 0:
                                m520invoke();
                                break;
                            default:
                                m520invoke();
                                break;
                        }
                        return unit;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m520invoke() {
                        SnackbarHostState snackbarHostState2 = snackbarHostState;
                        BugReporter bugReporter2 = bugReporter;
                        MutableState mutableState2 = mutableState;
                        int i3 = i2;
                        CoroutineScope coroutineScope2 = coroutineScope;
                        switch (i3) {
                            case 0:
                                Sui.launch$default(coroutineScope2, null, 0, new ComposableSingletons$PopupsKt$lambda9$1$1$save$1(bugReporter2, true, snackbarHostState2, mutableState2, null), 3);
                                break;
                            default:
                                Sui.launch$default(coroutineScope2, null, 0, new ComposableSingletons$PopupsKt$lambda9$1$1$save$1(bugReporter2, false, snackbarHostState2, mutableState2, null), 3);
                                break;
                        }
                    }
                }, null, false, null, null, null, null, null, null, ComposableSingletons$PopupsKt.f25lambda7, composerImpl3, 805306368, 510);
                final int i3 = 1;
                ActualKt.TextButton(new Function0() { // from class: com.github.kr328.clash.app.component.ComposableSingletons$PopupsKt$lambda-9$1$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final /* bridge */ /* synthetic */ Object invoke() {
                        Unit unit = Unit.INSTANCE;
                        switch (i3) {
                            case 0:
                                m520invoke();
                                break;
                            default:
                                m520invoke();
                                break;
                        }
                        return unit;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m520invoke() {
                        SnackbarHostState snackbarHostState2 = snackbarHostState;
                        BugReporter bugReporter2 = bugReporter;
                        MutableState mutableState2 = mutableState;
                        int i32 = i3;
                        CoroutineScope coroutineScope2 = coroutineScope;
                        switch (i32) {
                            case 0:
                                Sui.launch$default(coroutineScope2, null, 0, new ComposableSingletons$PopupsKt$lambda9$1$1$save$1(bugReporter2, true, snackbarHostState2, mutableState2, null), 3);
                                break;
                            default:
                                Sui.launch$default(coroutineScope2, null, 0, new ComposableSingletons$PopupsKt$lambda9$1$1$save$1(bugReporter2, false, snackbarHostState2, mutableState2, null), 3);
                                break;
                        }
                    }
                }, null, false, null, null, null, null, null, null, ComposableSingletons$PopupsKt.f26lambda8, composerImpl3, 805306368, 510);
                _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl3, false, true, false, false);
                return;
            default:
                if ((i & 81) == 16) {
                    ComposerImpl composerImpl4 = (ComposerImpl) composer;
                    if (composerImpl4.getSkipping()) {
                        composerImpl4.skipToGroupEnd();
                        return;
                    }
                }
                MutableState mutableStateCreateViewModel = Utf8.createViewModel(new Function1() { // from class: com.github.kr328.clash.app.main.overview.ComposableSingletons$ProvidersKt$lambda-4$1$model$2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return new ProvidersViewModel((ViewModelContext) obj);
                    }
                }, composer);
                List list = (List) _UtilKt.collectAsState(((ProvidersViewModel) mutableStateCreateViewModel.getValue()).providers, null, composer).getValue();
                if (list != null) {
                    ComposerImpl composerImpl5 = (ComposerImpl) composer;
                    if (!list.isEmpty()) {
                        composerImpl5.startReplaceableGroup(-2023885604);
                        Okio.LazyColumn(SizeKt.FillWholeMaxSize, null, ((LayoutInsets) composerImpl5.consume(InsetsKt.LocalLayoutInsets)).asPaddingValues(composerImpl5), false, null, null, null, false, new MainActivity.AnonymousClass2.AnonymousClass1(list, 5, mutableStateCreateViewModel), composerImpl5, 6, 250);
                        composerImpl = composerImpl5;
                    } else {
                        composerImpl5.startReplaceableGroup(-2023884924);
                        FillModifier fillModifier2 = SizeKt.FillWholeMaxSize;
                        MeasurePolicy measurePolicyM = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl5, 733328855, Alignment.Companion.Center, false, composerImpl5, -1323940314);
                        Density density2 = (Density) composerImpl5.consume(CompositionLocalsKt.LocalDensity);
                        LayoutDirection layoutDirection2 = (LayoutDirection) composerImpl5.consume(CompositionLocalsKt.LocalLayoutDirection);
                        ViewConfiguration viewConfiguration2 = (ViewConfiguration) composerImpl5.consume(CompositionLocalsKt.LocalViewConfiguration);
                        ComposeUiNode.Companion.getClass();
                        ShapesKt$LocalShapes$1 shapesKt$LocalShapes$12 = ComposeUiNode.Companion.Constructor;
                        ComposableLambdaImpl composableLambdaImplMaterializerOf2 = LayoutKt.materializerOf(fillModifier2);
                        if (!(composerImpl5.applier instanceof Applier)) {
                            _UtilKt.invalidApplier();
                            throw null;
                        }
                        composerImpl5.startReusableNode();
                        if (composerImpl5.inserting) {
                            composerImpl5.createNode(shapesKt$LocalShapes$12);
                        } else {
                            composerImpl5.useNode();
                        }
                        composerImpl5.reusing = false;
                        _UtilKt.m659setimpl(composerImpl5, measurePolicyM, ComposeUiNode.Companion.SetMeasurePolicy);
                        _UtilKt.m659setimpl(composerImpl5, density2, ComposeUiNode.Companion.SetDensity);
                        _UtilKt.m659setimpl(composerImpl5, layoutDirection2, ComposeUiNode.Companion.SetLayoutDirection);
                        composerImpl = composerImpl5;
                        _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl5, viewConfiguration2, ComposeUiNode.Companion.SetViewConfiguration, composerImpl5, composableLambdaImplMaterializerOf2, composerImpl, 0, 2058660585);
                        ResultKt.Warning(null, ComposableSingletons$ProvidersKt.f51lambda3, composerImpl, 48, 1);
                        composerImpl.end(false);
                        composerImpl.end(true);
                        composerImpl.end(false);
                        composerImpl.end(false);
                    }
                    composerImpl.end(false);
                    return;
                }
                return;
        }
    }

    public final void invoke(int i, Composer composer, String str) {
        int i2;
        Composer composer2;
        String str2;
        int i3;
        int i4;
        switch (this.$r8$classId) {
            case 7:
                if ((i & 14) == 0) {
                    composer2 = composer;
                    str2 = str;
                    i3 = i | (((ComposerImpl) composer2).changed(str2) ? 4 : 2);
                } else {
                    composer2 = composer;
                    str2 = str;
                    i3 = i;
                }
                if ((i3 & 91) == 18) {
                    ComposerImpl composerImpl = (ComposerImpl) composer2;
                    if (composerImpl.getSkipping()) {
                        composerImpl.skipToGroupEnd();
                    }
                }
                ResultKt.Warning(SizeKt.FillWholeMaxWidth, Okio.composableLambda(composer2, 191041129, new EditorKt$ProfileEditor$2.AnonymousClass5(str2, 1)), composer2, 54, 0);
                break;
            case 27:
                if ((i & 14) == 0) {
                    i4 = i | (((ComposerImpl) composer).changed(str) ? 4 : 2);
                } else {
                    i4 = i;
                }
                if ((i4 & 91) == 18) {
                    ComposerImpl composerImpl2 = (ComposerImpl) composer;
                    if (composerImpl2.getSkipping()) {
                        composerImpl2.skipToGroupEnd();
                    }
                }
                androidx.compose.material3.TextKt.m161TextfLXpl1I(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, i4 & 14, 0, 65534);
                break;
            default:
                if ((i & 14) == 0) {
                    i2 = i | (((ComposerImpl) composer).changed(str) ? 4 : 2);
                } else {
                    i2 = i;
                }
                if ((i2 & 91) == 18) {
                    ComposerImpl composerImpl3 = (ComposerImpl) composer;
                    if (composerImpl3.getSkipping()) {
                        composerImpl3.skipToGroupEnd();
                    }
                }
                androidx.compose.material3.TextKt.m161TextfLXpl1I(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, i2 & 14, 0, 65534);
                break;
        }
    }

    public final void invoke(Composer composer) {
        switch (this.$r8$classId) {
            case 11:
                I18nImpl t = TextKt.getT(composer);
                ComposerImpl composerImpl = (ComposerImpl) composer;
                boolean zM = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, -890954432, 1157296644, t);
                Object objNextSlot = composerImpl.nextSlot();
                if (zM || objNextSlot == Alignment.Companion.Empty) {
                    objNextSlot = t.RES.getString(R.string.i18n_profiles_create_profile_select_profile_type);
                    composerImpl.updateValue(objNextSlot);
                }
                composerImpl.end(false);
                composerImpl.end(false);
                androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, ((Typography) composerImpl.consume(TypographyKt.LocalTypography)).titleSmall, composer, 0, 0, 32766);
                return;
            default:
                ComposerImpl composerImpl2 = (ComposerImpl) composer;
                composerImpl2.startReplaceableGroup(-483455358);
                Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.Start, composerImpl2);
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
                    _BOUNDARY$$ExternalSyntheticOutline0.m(0, composableLambdaImplMaterializerOf, _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl2, viewConfiguration, ComposeUiNode.Companion.SetViewConfiguration, composerImpl2), composerImpl2, 2058660585);
                    Sui.Spacer(SizeKt.m57height3ABfNKs(companion, 5), composerImpl2, 6);
                    String strM624type_local_noteimpl = Okio.m624type_local_noteimpl(TextKt.getT(composerImpl2), composerImpl2);
                    StaticProvidableCompositionLocal staticProvidableCompositionLocal = TypographyKt.LocalTypography;
                    androidx.compose.material3.TextKt.m161TextfLXpl1I(strM624type_local_noteimpl, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, ((Typography) composerImpl2.consume(staticProvidableCompositionLocal)).bodyMedium, composerImpl2, 0, 0, 32766);
                    Sui.Spacer(SizeKt.m57height3ABfNKs(companion, 2), composerImpl2, 6);
                    androidx.compose.material3.TextKt.m161TextfLXpl1I(Okio.m625type_remote_noteimpl(TextKt.getT(composerImpl2), composerImpl2), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, ((Typography) composerImpl2.consume(staticProvidableCompositionLocal)).bodyMedium, composerImpl2, 0, 0, 32766);
                    _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl2, false, true, false, false);
                    return;
                }
                _UtilKt.invalidApplier();
                throw null;
        }
    }

    public final void invoke(SelectorKt$Selector$4$1$scope$1 selectorKt$Selector$4$1$scope$1, Composer composer, int i) {
        switch (this.$r8$classId) {
            case 20:
                if ((i & 14) == 0) {
                    i |= ((ComposerImpl) composer).changed(selectorKt$Selector$4$1$scope$1) ? 4 : 2;
                }
                if ((i & 91) == 18) {
                    ComposerImpl composerImpl = (ComposerImpl) composer;
                    if (composerImpl.getSkipping()) {
                        composerImpl.skipToGroupEnd();
                    }
                }
                for (ColorMode colorMode : PropertiesKt.PropColorMode.values) {
                    selectorKt$Selector$4$1$scope$1.Item(colorMode, Okio.composableLambda(composer, 109379687, new ComposedModifierKt$materialize$result$1(12, colorMode)), composer, ((i << 6) & 896) | 48);
                }
                break;
            case 21:
            default:
                if ((i & 14) == 0) {
                    i |= ((ComposerImpl) composer).changed(selectorKt$Selector$4$1$scope$1) ? 4 : 2;
                }
                if ((i & 91) == 18) {
                    ComposerImpl composerImpl2 = (ComposerImpl) composer;
                    if (composerImpl2.getSkipping()) {
                        composerImpl2.skipToGroupEnd();
                    }
                }
                int i2 = ((i << 6) & 896) | 54;
                selectorKt$Selector$4$1$scope$1.Item(Listeners$Listener.Config.VPN.AccessControlConfig.Mode.AllowAll, ComposableSingletons$InboundsKt.f102lambda14, composer, i2);
                selectorKt$Selector$4$1$scope$1.Item(Listeners$Listener.Config.VPN.AccessControlConfig.Mode.AllowPackages, ComposableSingletons$InboundsKt.f103lambda15, composer, i2);
                selectorKt$Selector$4$1$scope$1.Item(Listeners$Listener.Config.VPN.AccessControlConfig.Mode.DisallowPackages, ComposableSingletons$InboundsKt.f104lambda16, composer, i2);
                break;
            case 22:
                if ((i & 14) == 0) {
                    i |= ((ComposerImpl) composer).changed(selectorKt$Selector$4$1$scope$1) ? 4 : 2;
                }
                if ((i & 91) == 18) {
                    ComposerImpl composerImpl3 = (ComposerImpl) composer;
                    if (composerImpl3.getSkipping()) {
                        composerImpl3.skipToGroupEnd();
                    }
                }
                int i3 = ((i << 6) & 896) | 54;
                selectorKt$Selector$4$1$scope$1.Item(Listeners$Listener.Config.VPN.RouteMode.AsDefault, ComposableSingletons$InboundsKt.f142lambda9, composer, i3);
                selectorKt$Selector$4$1$scope$1.Item(Listeners$Listener.Config.VPN.RouteMode.ExcludesPrivate, ComposableSingletons$InboundsKt.f98lambda10, composer, i3);
                selectorKt$Selector$4$1$scope$1.Item(Listeners$Listener.Config.VPN.RouteMode.None, ComposableSingletons$InboundsKt.f99lambda11, composer, i3);
                break;
        }
    }

    public final void invoke(UniqueListKt$UniqueList$3$3$1$1$3$1$1$scope$1 uniqueListKt$UniqueList$3$3$1$1$3$1$1$scope$1, Composer composer, int i) {
        int i2;
        int i3;
        int i4;
        VpnService$createTun$1$1 vpnService$createTun$1$1 = VpnService$createTun$1$1.INSTANCE$28;
        switch (this.$r8$classId) {
            case 24:
                if ((i & 14) == 0) {
                    i3 = i | (((ComposerImpl) composer).changed(uniqueListKt$UniqueList$3$3$1$1$3$1$1$scope$1) ? 4 : 2);
                } else {
                    i3 = i;
                }
                if ((i3 & 91) == 18) {
                    ComposerImpl composerImpl = (ComposerImpl) composer;
                    if (composerImpl.getSkipping()) {
                        composerImpl.skipToGroupEnd();
                        return;
                    }
                }
                ComposerImpl composerImpl2 = (ComposerImpl) composer;
                composerImpl2.startReplaceableGroup(-492369756);
                Object objNextSlot = composerImpl2.nextSlot();
                ArtificialStackFrames artificialStackFrames = Alignment.Companion.Empty;
                if (objNextSlot == artificialStackFrames) {
                    objNextSlot = _UtilKt.mutableStateOf$default("");
                    composerImpl2.updateValue(objNextSlot);
                }
                composerImpl2.end(false);
                MutableState mutableState = (MutableState) objNextSlot;
                composerImpl2.startReplaceableGroup(-492369756);
                Object objNextSlot2 = composerImpl2.nextSlot();
                if (objNextSlot2 == artificialStackFrames) {
                    objNextSlot2 = _UtilKt.mutableStateOf$default("");
                    composerImpl2.updateValue(objNextSlot2);
                }
                composerImpl2.end(false);
                MutableState mutableState2 = (MutableState) objNextSlot2;
                BiasAlignment.Vertical vertical = Alignment.Companion.CenterVertically;
                composerImpl2.startReplaceableGroup(693286680);
                Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.Start, vertical, composerImpl2);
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
                    _UtilKt.m659setimpl(composerImpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                    _UtilKt.m659setimpl(composerImpl2, density, ComposeUiNode.Companion.SetDensity);
                    _UtilKt.m659setimpl(composerImpl2, layoutDirection, ComposeUiNode.Companion.SetLayoutDirection);
                    _BOUNDARY$$ExternalSyntheticOutline0.m(0, composableLambdaImplMaterializerOf, _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl2, viewConfiguration, ComposeUiNode.Companion.SetViewConfiguration, composerImpl2), composerImpl2, 2058660585);
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    String str = (String) mutableState.getValue();
                    composerImpl2.startReplaceableGroup(1157296644);
                    boolean zChanged = composerImpl2.changed(mutableState);
                    Object objNextSlot3 = composerImpl2.nextSlot();
                    if (zChanged || objNextSlot3 == artificialStackFrames) {
                        objNextSlot3 = new MagnifierKt$magnifier$4$2$1(mutableState, 6);
                        composerImpl2.updateValue(objNextSlot3);
                    }
                    composerImpl2.end(false);
                    OutlinedTextFieldKt.OutlinedTextField(str, (Function1) objNextSlot3, RowScope.weight$default(rowScopeInstance, companion), false, false, null, null, null, null, null, null, StringsKt__StringsKt.isBlank((String) mutableState.getValue()), null, null, null, false, 0, null, null, null, composerImpl2, 0, 0, 1046520);
                    Sui.Spacer(SizeKt.m60width3ABfNKs(companion, 2), composerImpl2, 6);
                    String str2 = (String) mutableState2.getValue();
                    composerImpl2.startReplaceableGroup(1157296644);
                    boolean zChanged2 = composerImpl2.changed(mutableState2);
                    Object objNextSlot4 = composerImpl2.nextSlot();
                    if (zChanged2 || objNextSlot4 == artificialStackFrames) {
                        objNextSlot4 = new MagnifierKt$magnifier$4$2$1(mutableState2, 7);
                        composerImpl2.updateValue(objNextSlot4);
                    }
                    composerImpl2.end(false);
                    OutlinedTextFieldKt.OutlinedTextField(str2, (Function1) objNextSlot4, RowScope.weight$default(rowScopeInstance, companion), false, false, null, null, null, null, null, null, StringsKt__StringsKt.isBlank((String) mutableState2.getValue()), null, null, null, false, 0, null, null, null, composerImpl2, 0, 0, 1046520);
                    _UtilKt.IconButton(new ComposableSingletons$NetworkKt$lambda32$1$1$3(uniqueListKt$UniqueList$3$3$1$1$3$1$1$scope$1, mutableState, mutableState2, 1), null, false, null, null, ComposableSingletons$InboundsKt.f115lambda26, composerImpl2, 196608, 30);
                    _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl2, false, true, false, false);
                    return;
                }
                _UtilKt.invalidApplier();
                throw null;
            case 25:
            default:
                if ((i & 14) == 0) {
                    i2 = i | (((ComposerImpl) composer).changed(uniqueListKt$UniqueList$3$3$1$1$3$1$1$scope$1) ? 4 : 2);
                } else {
                    i2 = i;
                }
                if ((i2 & 91) == 18) {
                    ComposerImpl composerImpl3 = (ComposerImpl) composer;
                    if (composerImpl3.getSkipping()) {
                        composerImpl3.skipToGroupEnd();
                        return;
                    }
                }
                ActualKt.BasicUniqueListEditor(uniqueListKt$UniqueList$3$3$1$1$3$1$1$scope$1, ComposableSingletons$InboundsKt.f138lambda5, vpnService$createTun$1$1, new Function1() { // from class: com.github.kr328.clash.app.main.settings.ComposableSingletons$InboundsKt$lambda-6$1$1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return (String) obj;
                    }
                }, composer, (i2 & 14) | 3504, 0);
                return;
            case 26:
                if ((i & 14) == 0) {
                    i4 = i | (((ComposerImpl) composer).changed(uniqueListKt$UniqueList$3$3$1$1$3$1$1$scope$1) ? 4 : 2);
                } else {
                    i4 = i;
                }
                if ((i4 & 91) == 18) {
                    ComposerImpl composerImpl4 = (ComposerImpl) composer;
                    if (composerImpl4.getSkipping()) {
                        composerImpl4.skipToGroupEnd();
                        return;
                    }
                }
                ActualKt.BasicUniqueListEditor(uniqueListKt$UniqueList$3$3$1$1$3$1$1$scope$1, ComposableSingletons$InboundsKt.f122lambda32, vpnService$createTun$1$1, new Function1() { // from class: com.github.kr328.clash.app.main.settings.ComposableSingletons$InboundsKt$lambda-33$1$1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return (String) obj;
                    }
                }, composer, (i4 & 14) | 3504, 0);
                return;
        }
    }
}
