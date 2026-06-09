package com.github.kr328.clash.app.main.proxy;

import _COROUTINE.ArtificialStackFrames;
import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import com.github.kr328.clash.R;
import com.github.kr328.clash.app.text.TextKt;
import com.github.kr328.clash.i18n.I18nImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import okio.Utf8;
import okio._UtilKt;
import rikka.sui.Sui;

/* JADX INFO: renamed from: com.github.kr328.clash.app.main.proxy.ComposableSingletons$ProxyKt$lambda-1$1, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public final class ComposableSingletons$ProxyKt$lambda1$1 extends Lambda implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public static final ComposableSingletons$ProxyKt$lambda1$1 INSTANCE$1 = new ComposableSingletons$ProxyKt$lambda1$1(1);
    public static final ComposableSingletons$ProxyKt$lambda1$1 INSTANCE$2 = new ComposableSingletons$ProxyKt$lambda1$1(2);
    public static final ComposableSingletons$ProxyKt$lambda1$1 INSTANCE$3 = new ComposableSingletons$ProxyKt$lambda1$1(3);
    public static final ComposableSingletons$ProxyKt$lambda1$1 INSTANCE$4 = new ComposableSingletons$ProxyKt$lambda1$1(4);
    public static final ComposableSingletons$ProxyKt$lambda1$1 INSTANCE$5 = new ComposableSingletons$ProxyKt$lambda1$1(5);
    public static final ComposableSingletons$ProxyKt$lambda1$1 INSTANCE$6 = new ComposableSingletons$ProxyKt$lambda1$1(6);
    public static final ComposableSingletons$ProxyKt$lambda1$1 INSTANCE$7 = new ComposableSingletons$ProxyKt$lambda1$1(7);
    public static final ComposableSingletons$ProxyKt$lambda1$1 INSTANCE$8 = new ComposableSingletons$ProxyKt$lambda1$1(8);
    public static final ComposableSingletons$ProxyKt$lambda1$1 INSTANCE$9 = new ComposableSingletons$ProxyKt$lambda1$1(9);
    public static final ComposableSingletons$ProxyKt$lambda1$1 INSTANCE$10 = new ComposableSingletons$ProxyKt$lambda1$1(10);
    public static final ComposableSingletons$ProxyKt$lambda1$1 INSTANCE = new ComposableSingletons$ProxyKt$lambda1$1(0);
    public static final ComposableSingletons$ProxyKt$lambda1$1 INSTANCE$11 = new ComposableSingletons$ProxyKt$lambda1$1(11);
    public static final ComposableSingletons$ProxyKt$lambda1$1 INSTANCE$12 = new ComposableSingletons$ProxyKt$lambda1$1(12);
    public static final ComposableSingletons$ProxyKt$lambda1$1 INSTANCE$13 = new ComposableSingletons$ProxyKt$lambda1$1(13);
    public static final ComposableSingletons$ProxyKt$lambda1$1 INSTANCE$14 = new ComposableSingletons$ProxyKt$lambda1$1(14);
    public static final ComposableSingletons$ProxyKt$lambda1$1 INSTANCE$15 = new ComposableSingletons$ProxyKt$lambda1$1(15);
    public static final ComposableSingletons$ProxyKt$lambda1$1 INSTANCE$16 = new ComposableSingletons$ProxyKt$lambda1$1(16);
    public static final ComposableSingletons$ProxyKt$lambda1$1 INSTANCE$17 = new ComposableSingletons$ProxyKt$lambda1$1(17);
    public static final ComposableSingletons$ProxyKt$lambda1$1 INSTANCE$18 = new ComposableSingletons$ProxyKt$lambda1$1(18);
    public static final ComposableSingletons$ProxyKt$lambda1$1 INSTANCE$19 = new ComposableSingletons$ProxyKt$lambda1$1(19);
    public static final ComposableSingletons$ProxyKt$lambda1$1 INSTANCE$20 = new ComposableSingletons$ProxyKt$lambda1$1(20);
    public static final ComposableSingletons$ProxyKt$lambda1$1 INSTANCE$21 = new ComposableSingletons$ProxyKt$lambda1$1(21);
    public static final ComposableSingletons$ProxyKt$lambda1$1 INSTANCE$22 = new ComposableSingletons$ProxyKt$lambda1$1(22);
    public static final ComposableSingletons$ProxyKt$lambda1$1 INSTANCE$23 = new ComposableSingletons$ProxyKt$lambda1$1(23);
    public static final ComposableSingletons$ProxyKt$lambda1$1 INSTANCE$24 = new ComposableSingletons$ProxyKt$lambda1$1(24);
    public static final ComposableSingletons$ProxyKt$lambda1$1 INSTANCE$25 = new ComposableSingletons$ProxyKt$lambda1$1(25);
    public static final ComposableSingletons$ProxyKt$lambda1$1 INSTANCE$26 = new ComposableSingletons$ProxyKt$lambda1$1(26);
    public static final ComposableSingletons$ProxyKt$lambda1$1 INSTANCE$27 = new ComposableSingletons$ProxyKt$lambda1$1(27);
    public static final ComposableSingletons$ProxyKt$lambda1$1 INSTANCE$28 = new ComposableSingletons$ProxyKt$lambda1$1(28);
    public static final ComposableSingletons$ProxyKt$lambda1$1 INSTANCE$29 = new ComposableSingletons$ProxyKt$lambda1$1(29);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ComposableSingletons$ProxyKt$lambda1$1(int i) {
        super(2);
        this.$r8$classId = i;
    }

    /* JADX INFO: renamed from: invoke$com$github$kr328$clash$app$main$settings$ComposableSingletons$InboundsKt$lambda-2$1, reason: not valid java name */
    private static void m527x6df0b89f(Composer composer, int i) {
        if ((i & 11) == 2) {
            ComposerImpl composerImpl = (ComposerImpl) composer;
            if (composerImpl.getSkipping()) {
                composerImpl.skipToGroupEnd();
                return;
            }
        }
        I18nImpl t = TextKt.getT(composer);
        ComposerImpl composerImpl2 = (ComposerImpl) composer;
        boolean zM = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl2, -856068340, 1157296644, t);
        Object objNextSlot = composerImpl2.nextSlot();
        if (zM || objNextSlot == Alignment.Companion.Empty) {
            objNextSlot = t.RES.getString(R.string.i18n_settings_inbounds_vpn_dns_hijack_title);
            composerImpl2.updateValue(objNextSlot);
        }
        composerImpl2.end(false);
        composerImpl2.end(false);
        androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, 0, 0, 65534);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws Throwable {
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

    public final void invoke(Composer composer, int i) throws Throwable {
        ArtificialStackFrames artificialStackFrames = Alignment.Companion.Empty;
        switch (this.$r8$classId) {
            case 0:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl = (ComposerImpl) composer;
                    if (composerImpl.getSkipping()) {
                        composerImpl.skipToGroupEnd();
                    }
                }
                Utf8.VisibleEmptyHeader(composer, 0);
                break;
            case 1:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl2 = (ComposerImpl) composer;
                    if (composerImpl2.getSkipping()) {
                        composerImpl2.skipToGroupEnd();
                    }
                }
                ProgressIndicatorKt.m142LinearProgressIndicatorRIQooxk(SizeKt.FillWholeMaxWidth, 0L, 0L, composer, 6, 6);
                break;
            case 2:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl3 = (ComposerImpl) composer;
                    if (composerImpl3.getSkipping()) {
                        composerImpl3.skipToGroupEnd();
                    }
                }
                I18nImpl t = TextKt.getT(composer);
                ComposerImpl composerImpl4 = (ComposerImpl) composer;
                boolean zM = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl4, 2066037629, 1157296644, t);
                Object objNextSlot = composerImpl4.nextSlot();
                if (zM || objNextSlot == artificialStackFrames) {
                    objNextSlot = t.RES.getString(R.string.i18n_profiles_create_profile_link);
                    composerImpl4.updateValue(objNextSlot);
                }
                composerImpl4.end(false);
                composerImpl4.end(false);
                androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, 0, 0, 65534);
                break;
            case 3:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl5 = (ComposerImpl) composer;
                    if (composerImpl5.getSkipping()) {
                        composerImpl5.skipToGroupEnd();
                    }
                }
                I18nImpl t2 = TextKt.getT(composer);
                ComposerImpl composerImpl6 = (ComposerImpl) composer;
                boolean zM2 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl6, -2035563461, 1157296644, t2);
                Object objNextSlot2 = composerImpl6.nextSlot();
                if (zM2 || objNextSlot2 == artificialStackFrames) {
                    objNextSlot2 = t2.RES.getString(R.string.i18n_profiles_create_profile_title);
                    composerImpl6.updateValue(objNextSlot2);
                }
                composerImpl6.end(false);
                composerImpl6.end(false);
                androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot2, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, 0, 0, 65534);
                break;
            case 4:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl7 = (ComposerImpl) composer;
                    if (composerImpl7.getSkipping()) {
                        composerImpl7.skipToGroupEnd();
                    }
                }
                androidx.compose.material3.TextKt.m161TextfLXpl1I(Sui.m683titleimpl(TextKt.getT(composer), composer), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, 0, 0, 65534);
                break;
            case 5:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl8 = (ComposerImpl) composer;
                    if (composerImpl8.getSkipping()) {
                        composerImpl8.skipToGroupEnd();
                    }
                }
                I18nImpl t3 = TextKt.getT(composer);
                ComposerImpl composerImpl9 = (ComposerImpl) composer;
                boolean zM3 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl9, -379023935, 1157296644, t3);
                Object objNextSlot3 = composerImpl9.nextSlot();
                if (zM3 || objNextSlot3 == artificialStackFrames) {
                    objNextSlot3 = t3.RES.getString(R.string.i18n_profiles_edit_profile_auto_update_expression);
                    composerImpl9.updateValue(objNextSlot3);
                }
                composerImpl9.end(false);
                composerImpl9.end(false);
                androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot3, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, 0, 0, 65534);
                break;
            case 6:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl10 = (ComposerImpl) composer;
                    if (composerImpl10.getSkipping()) {
                        composerImpl10.skipToGroupEnd();
                    }
                }
                I18nImpl t4 = TextKt.getT(composer);
                ComposerImpl composerImpl11 = (ComposerImpl) composer;
                boolean zM4 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl11, 1932906441, 1157296644, t4);
                Object objNextSlot4 = composerImpl11.nextSlot();
                if (zM4 || objNextSlot4 == artificialStackFrames) {
                    objNextSlot4 = t4.RES.getString(R.string.i18n_profiles_edit_profile_title);
                    composerImpl11.updateValue(objNextSlot4);
                }
                composerImpl11.end(false);
                composerImpl11.end(false);
                androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot4, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, 0, 0, 65534);
                break;
            case 7:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl12 = (ComposerImpl) composer;
                    if (composerImpl12.getSkipping()) {
                        composerImpl12.skipToGroupEnd();
                    }
                }
                I18nImpl t5 = TextKt.getT(composer);
                ComposerImpl composerImpl13 = (ComposerImpl) composer;
                boolean zM5 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl13, -1811126886, 1157296644, t5);
                Object objNextSlot5 = composerImpl13.nextSlot();
                if (zM5 || objNextSlot5 == artificialStackFrames) {
                    objNextSlot5 = t5.RES.getString(R.string.i18n_profiles_edit_profile_name);
                    composerImpl13.updateValue(objNextSlot5);
                }
                composerImpl13.end(false);
                composerImpl13.end(false);
                androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot5, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, 0, 0, 65534);
                break;
            case 8:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl14 = (ComposerImpl) composer;
                    if (composerImpl14.getSkipping()) {
                        composerImpl14.skipToGroupEnd();
                    }
                }
                I18nImpl t6 = TextKt.getT(composer);
                ComposerImpl composerImpl15 = (ComposerImpl) composer;
                boolean zM6 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl15, -1564902001, 1157296644, t6);
                Object objNextSlot6 = composerImpl15.nextSlot();
                if (zM6 || objNextSlot6 == artificialStackFrames) {
                    objNextSlot6 = t6.RES.getString(R.string.i18n_profiles_edit_profile_remote_url);
                    composerImpl15.updateValue(objNextSlot6);
                }
                composerImpl15.end(false);
                composerImpl15.end(false);
                androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot6, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, 0, 0, 65534);
                break;
            case 9:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl16 = (ComposerImpl) composer;
                    if (composerImpl16.getSkipping()) {
                        composerImpl16.skipToGroupEnd();
                    }
                }
                androidx.compose.material3.TextKt.m161TextfLXpl1I(Utf8.m642titleimpl(TextKt.getT(composer), composer), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, 0, 0, 65534);
                break;
            case 10:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl17 = (ComposerImpl) composer;
                    if (composerImpl17.getSkipping()) {
                        composerImpl17.skipToGroupEnd();
                    }
                }
                IconKt.m137Iconww6aTOc(Sui.getFlashOn(), (String) null, (Modifier) null, 0L, composer, 48, 12);
                break;
            case 11:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl18 = (ComposerImpl) composer;
                    if (composerImpl18.getSkipping()) {
                        composerImpl18.skipToGroupEnd();
                    }
                }
                _UtilKt.VisibleEmptyProxy(composer, 0);
                break;
            case 12:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl19 = (ComposerImpl) composer;
                    if (composerImpl19.getSkipping()) {
                        composerImpl19.skipToGroupEnd();
                    }
                }
                I18nImpl t7 = TextKt.getT(composer);
                ComposerImpl composerImpl20 = (ComposerImpl) composer;
                boolean zM7 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl20, 1036151837, 1157296644, t7);
                Object objNextSlot7 = composerImpl20.nextSlot();
                if (zM7 || objNextSlot7 == artificialStackFrames) {
                    objNextSlot7 = t7.RES.getString(R.string.i18n_proxy_no_group);
                    composerImpl20.updateValue(objNextSlot7);
                }
                composerImpl20.end(false);
                composerImpl20.end(false);
                androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot7, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, 0, 0, 65534);
                break;
            case 13:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl21 = (ComposerImpl) composer;
                    if (composerImpl21.getSkipping()) {
                        composerImpl21.skipToGroupEnd();
                    }
                }
                I18nImpl t8 = TextKt.getT(composer);
                ComposerImpl composerImpl22 = (ComposerImpl) composer;
                boolean zM8 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl22, -1831090892, 1157296644, t8);
                Object objNextSlot8 = composerImpl22.nextSlot();
                if (zM8 || objNextSlot8 == artificialStackFrames) {
                    objNextSlot8 = t8.RES.getString(R.string.i18n_settings_app_app_name);
                    composerImpl22.updateValue(objNextSlot8);
                }
                composerImpl22.end(false);
                composerImpl22.end(false);
                androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot8, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, 0, 0, 65534);
                break;
            case 14:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl23 = (ComposerImpl) composer;
                    if (composerImpl23.getSkipping()) {
                        composerImpl23.skipToGroupEnd();
                    }
                }
                I18nImpl t9 = TextKt.getT(composer);
                ComposerImpl composerImpl24 = (ComposerImpl) composer;
                boolean zM9 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl24, -1264919131, 1157296644, t9);
                Object objNextSlot9 = composerImpl24.nextSlot();
                if (zM9 || objNextSlot9 == artificialStackFrames) {
                    objNextSlot9 = t9.RES.getString(R.string.i18n_settings_app_app_auto_start_name);
                    composerImpl24.updateValue(objNextSlot9);
                }
                composerImpl24.end(false);
                composerImpl24.end(false);
                androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot9, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, 0, 0, 65534);
                break;
            case 15:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl25 = (ComposerImpl) composer;
                    if (composerImpl25.getSkipping()) {
                        composerImpl25.skipToGroupEnd();
                    }
                }
                I18nImpl t10 = TextKt.getT(composer);
                ComposerImpl composerImpl26 = (ComposerImpl) composer;
                boolean zM10 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl26, -697634353, 1157296644, t10);
                Object objNextSlot10 = composerImpl26.nextSlot();
                if (zM10 || objNextSlot10 == artificialStackFrames) {
                    objNextSlot10 = t10.RES.getString(R.string.i18n_settings_app_ui_name);
                    composerImpl26.updateValue(objNextSlot10);
                }
                composerImpl26.end(false);
                composerImpl26.end(false);
                androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot10, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, 0, 0, 65534);
                break;
            case 16:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl27 = (ComposerImpl) composer;
                    if (composerImpl27.getSkipping()) {
                        composerImpl27.skipToGroupEnd();
                    }
                }
                I18nImpl t11 = TextKt.getT(composer);
                ComposerImpl composerImpl28 = (ComposerImpl) composer;
                boolean zM11 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl28, -1544936972, 1157296644, t11);
                Object objNextSlot11 = composerImpl28.nextSlot();
                if (zM11 || objNextSlot11 == artificialStackFrames) {
                    objNextSlot11 = t11.RES.getString(R.string.i18n_settings_app_ui_ui_mode_name);
                    composerImpl28.updateValue(objNextSlot11);
                }
                composerImpl28.end(false);
                composerImpl28.end(false);
                androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot11, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, 0, 0, 65534);
                break;
            case 17:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl29 = (ComposerImpl) composer;
                    if (composerImpl29.getSkipping()) {
                        composerImpl29.skipToGroupEnd();
                    }
                }
                I18nImpl t12 = TextKt.getT(composer);
                ComposerImpl composerImpl30 = (ComposerImpl) composer;
                boolean zM12 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl30, 676144598, 1157296644, t12);
                Object objNextSlot12 = composerImpl30.nextSlot();
                if (zM12 || objNextSlot12 == artificialStackFrames) {
                    objNextSlot12 = t12.RES.getString(R.string.i18n_settings_help_tools_name);
                    composerImpl30.updateValue(objNextSlot12);
                }
                composerImpl30.end(false);
                composerImpl30.end(false);
                androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot12, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, 0, 0, 65534);
                break;
            case 18:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl31 = (ComposerImpl) composer;
                    if (composerImpl31.getSkipping()) {
                        composerImpl31.skipToGroupEnd();
                    }
                }
                I18nImpl t13 = TextKt.getT(composer);
                ComposerImpl composerImpl32 = (ComposerImpl) composer;
                boolean zM13 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl32, 635243147, 1157296644, t13);
                Object objNextSlot13 = composerImpl32.nextSlot();
                if (zM13 || objNextSlot13 == artificialStackFrames) {
                    objNextSlot13 = t13.RES.getString(R.string.i18n_settings_help_tools_bug_report_title);
                    composerImpl32.updateValue(objNextSlot13);
                }
                composerImpl32.end(false);
                composerImpl32.end(false);
                androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot13, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, 0, 0, 65534);
                break;
            case 19:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl33 = (ComposerImpl) composer;
                    if (composerImpl33.getSkipping()) {
                        composerImpl33.skipToGroupEnd();
                    }
                }
                I18nImpl t14 = TextKt.getT(composer);
                ComposerImpl composerImpl34 = (ComposerImpl) composer;
                boolean zM14 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl34, 1391182297, 1157296644, t14);
                Object objNextSlot14 = composerImpl34.nextSlot();
                if (zM14 || objNextSlot14 == artificialStackFrames) {
                    objNextSlot14 = t14.RES.getString(R.string.i18n_settings_help_tools_bug_report_summary);
                    composerImpl34.updateValue(objNextSlot14);
                }
                composerImpl34.end(false);
                composerImpl34.end(false);
                androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot14, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, 0, 0, 65534);
                break;
            case 20:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl35 = (ComposerImpl) composer;
                    if (composerImpl35.getSkipping()) {
                        composerImpl35.skipToGroupEnd();
                    }
                }
                I18nImpl t15 = TextKt.getT(composer);
                ComposerImpl composerImpl36 = (ComposerImpl) composer;
                boolean zM15 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl36, 841558006, 1157296644, t15);
                Object objNextSlot15 = composerImpl36.nextSlot();
                if (zM15 || objNextSlot15 == artificialStackFrames) {
                    objNextSlot15 = t15.RES.getString(R.string.i18n_settings_inbounds_vpn_name);
                    composerImpl36.updateValue(objNextSlot15);
                }
                composerImpl36.end(false);
                composerImpl36.end(false);
                androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot15, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, 0, 0, 65534);
                break;
            case 21:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl37 = (ComposerImpl) composer;
                    if (composerImpl37.getSkipping()) {
                        composerImpl37.skipToGroupEnd();
                    }
                }
                I18nImpl t16 = TextKt.getT(composer);
                ComposerImpl composerImpl38 = (ComposerImpl) composer;
                boolean zM16 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl38, -324323087, 1157296644, t16);
                Object objNextSlot16 = composerImpl38.nextSlot();
                if (zM16 || objNextSlot16 == artificialStackFrames) {
                    objNextSlot16 = t16.RES.getString(R.string.i18n_settings_inbounds_vpn_route_mode_items_exclude_private);
                    composerImpl38.updateValue(objNextSlot16);
                }
                composerImpl38.end(false);
                composerImpl38.end(false);
                androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot16, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, 0, 0, 65534);
                break;
            case 22:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl39 = (ComposerImpl) composer;
                    if (composerImpl39.getSkipping()) {
                        composerImpl39.skipToGroupEnd();
                    }
                }
                I18nImpl t17 = TextKt.getT(composer);
                ComposerImpl composerImpl40 = (ComposerImpl) composer;
                boolean zM17 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl40, 20566503, 1157296644, t17);
                Object objNextSlot17 = composerImpl40.nextSlot();
                if (zM17 || objNextSlot17 == artificialStackFrames) {
                    objNextSlot17 = t17.RES.getString(R.string.i18n_settings_inbounds_vpn_route_mode_items_none);
                    composerImpl40.updateValue(objNextSlot17);
                }
                composerImpl40.end(false);
                composerImpl40.end(false);
                androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot17, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, 0, 0, 65534);
                break;
            case 23:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl41 = (ComposerImpl) composer;
                    if (composerImpl41.getSkipping()) {
                        composerImpl41.skipToGroupEnd();
                    }
                }
                I18nImpl t18 = TextKt.getT(composer);
                ComposerImpl composerImpl42 = (ComposerImpl) composer;
                boolean zM18 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl42, -1268266689, 1157296644, t18);
                Object objNextSlot18 = composerImpl42.nextSlot();
                if (zM18 || objNextSlot18 == artificialStackFrames) {
                    objNextSlot18 = t18.RES.getString(R.string.i18n_settings_inbounds_vpn_access_control_mode_title);
                    composerImpl42.updateValue(objNextSlot18);
                }
                composerImpl42.end(false);
                composerImpl42.end(false);
                androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot18, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, 0, 0, 65534);
                break;
            case 24:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl43 = (ComposerImpl) composer;
                    if (composerImpl43.getSkipping()) {
                        composerImpl43.skipToGroupEnd();
                    }
                }
                I18nImpl t19 = TextKt.getT(composer);
                ComposerImpl composerImpl44 = (ComposerImpl) composer;
                boolean zM19 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl44, -637999858, 1157296644, t19);
                Object objNextSlot19 = composerImpl44.nextSlot();
                if (zM19 || objNextSlot19 == artificialStackFrames) {
                    objNextSlot19 = t19.RES.getString(R.string.i18n_settings_inbounds_vpn_access_control_mode_items_allow_all);
                    composerImpl44.updateValue(objNextSlot19);
                }
                composerImpl44.end(false);
                composerImpl44.end(false);
                androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot19, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, 0, 0, 65534);
                break;
            case 25:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl45 = (ComposerImpl) composer;
                    if (composerImpl45.getSkipping()) {
                        composerImpl45.skipToGroupEnd();
                    }
                }
                I18nImpl t20 = TextKt.getT(composer);
                ComposerImpl composerImpl46 = (ComposerImpl) composer;
                boolean zM20 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl46, 1112805218, 1157296644, t20);
                Object objNextSlot20 = composerImpl46.nextSlot();
                if (zM20 || objNextSlot20 == artificialStackFrames) {
                    objNextSlot20 = t20.RES.getString(R.string.i18n_settings_inbounds_vpn_access_control_mode_items_allow_packages);
                    composerImpl46.updateValue(objNextSlot20);
                }
                composerImpl46.end(false);
                composerImpl46.end(false);
                androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot20, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, 0, 0, 65534);
                break;
            case 26:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl47 = (ComposerImpl) composer;
                    if (composerImpl47.getSkipping()) {
                        composerImpl47.skipToGroupEnd();
                    }
                }
                I18nImpl t21 = TextKt.getT(composer);
                ComposerImpl composerImpl48 = (ComposerImpl) composer;
                boolean zM21 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl48, -855698284, 1157296644, t21);
                Object objNextSlot21 = composerImpl48.nextSlot();
                if (zM21 || objNextSlot21 == artificialStackFrames) {
                    objNextSlot21 = t21.RES.getString(R.string.i18n_settings_inbounds_vpn_access_control_mode_items_disallow_packages);
                    composerImpl48.updateValue(objNextSlot21);
                }
                composerImpl48.end(false);
                composerImpl48.end(false);
                androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot21, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, 0, 0, 65534);
                break;
            case 27:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl49 = (ComposerImpl) composer;
                    if (composerImpl49.getSkipping()) {
                        composerImpl49.skipToGroupEnd();
                    }
                }
                I18nImpl t22 = TextKt.getT(composer);
                ComposerImpl composerImpl50 = (ComposerImpl) composer;
                boolean zM22 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl50, 1345479433, 1157296644, t22);
                Object objNextSlot22 = composerImpl50.nextSlot();
                if (zM22 || objNextSlot22 == artificialStackFrames) {
                    objNextSlot22 = t22.RES.getString(R.string.i18n_settings_inbounds_vpn_access_control_packages_title);
                    composerImpl50.updateValue(objNextSlot22);
                }
                composerImpl50.end(false);
                composerImpl50.end(false);
                androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot22, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, 0, 0, 65534);
                break;
            case 28:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl51 = (ComposerImpl) composer;
                    if (composerImpl51.getSkipping()) {
                        composerImpl51.skipToGroupEnd();
                    }
                }
                I18nImpl t23 = TextKt.getT(composer);
                ComposerImpl composerImpl52 = (ComposerImpl) composer;
                boolean zM23 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl52, 364882411, 1157296644, t23);
                Object objNextSlot23 = composerImpl52.nextSlot();
                if (zM23 || objNextSlot23 == artificialStackFrames) {
                    objNextSlot23 = t23.RES.getString(R.string.i18n_settings_inbounds_dns_name);
                    composerImpl52.updateValue(objNextSlot23);
                }
                composerImpl52.end(false);
                composerImpl52.end(false);
                androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot23, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, 0, 0, 65534);
                break;
            default:
                m527x6df0b89f(composer, i);
                break;
        }
    }
}
