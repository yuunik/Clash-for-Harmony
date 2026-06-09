package com.github.kr328.clash.app.main;

import _COROUTINE.ArtificialStackFrames;
import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.DynamicProvidableCompositionLocal;
import androidx.compose.runtime.State;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.window.AndroidPopup_androidKt;
import com.github.kr328.clash.R;
import com.github.kr328.clash.app.api.Connections$Count;
import com.github.kr328.clash.app.api.Transmit$Bytes;
import com.github.kr328.clash.app.main.proxy.vm.DataViewModel;
import com.github.kr328.clash.app.pref.ColorMode;
import com.github.kr328.clash.app.util.SizeKt;
import com.github.kr328.clash.i18n.I18nImpl;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import okio.Okio;
import okio.Utf8;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class MainPageKt$MainPage$2$1$1$1$1 extends Lambda implements Function2 {
    public final /* synthetic */ State $proxyData$delegate;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MainPageKt$MainPage$2$1$1$1$1(State state, int i) {
        super(2);
        this.$r8$classId = i;
        this.$proxyData$delegate = state;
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
            default:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
        }
        return unit;
    }

    public final void invoke(Composer composer, int i) {
        Composer composer2;
        String str;
        String str2;
        String str3;
        String str4;
        ComposerImpl composerImpl;
        ComposerImpl composerImpl2;
        String str5;
        ComposerImpl composerImpl3;
        ArtificialStackFrames artificialStackFrames = Alignment.Companion.Empty;
        int i2 = this.$r8$classId;
        State state = this.$proxyData$delegate;
        switch (i2) {
            case 0:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl4 = (ComposerImpl) composer;
                    if (composerImpl4.getSkipping()) {
                        composerImpl4.skipToGroupEnd();
                    }
                }
                Okio.ProxyBody((DataViewModel) state.getValue(), composer, 8);
                break;
            case 1:
                if ((i & 11) == 2) {
                    composer2 = composer;
                    ComposerImpl composerImpl5 = (ComposerImpl) composer2;
                    if (composerImpl5.getSkipping()) {
                        composerImpl5.skipToGroupEnd();
                    }
                } else {
                    composer2 = composer;
                }
                DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal = AndroidPopup_androidKt.LocalPopupTestTag;
                ((Function2) state.getValue()).invoke(composer2, 0);
                break;
            case 2:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl6 = (ComposerImpl) composer;
                    if (composerImpl6.getSkipping()) {
                        composerImpl6.skipToGroupEnd();
                    }
                    break;
                }
                long j = ((Connections$Count) state.getValue()).now;
                if (j == 0) {
                    str2 = "0";
                } else {
                    if (j > 0) {
                        str = Long.toString(j, 10);
                    } else {
                        char[] cArr = new char[64];
                        long j2 = (j >>> 1) / ((long) 5);
                        long j3 = 10;
                        char cForDigit = Character.forDigit((int) (j - (j2 * j3)), 10);
                        int i3 = 63;
                        cArr[63] = cForDigit;
                        while (j2 > 0) {
                            i3--;
                            cArr[i3] = Character.forDigit((int) (j2 % j3), 10);
                            j2 /= j3;
                        }
                        str = new String(cArr, i3, 64 - i3);
                    }
                    str2 = str;
                }
                TextKt.m161TextfLXpl1I(str2, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, 0, 0, 65534);
                break;
            case 3:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl7 = (ComposerImpl) composer;
                    if (composerImpl7.getSkipping()) {
                        composerImpl7.skipToGroupEnd();
                    }
                    break;
                }
                long j4 = ((Connections$Count) state.getValue()).history;
                if (j4 == 0) {
                    str4 = "0";
                } else {
                    if (j4 > 0) {
                        str3 = Long.toString(j4, 10);
                    } else {
                        char[] cArr2 = new char[64];
                        long j5 = (j4 >>> 1) / ((long) 5);
                        long j6 = 10;
                        cArr2[63] = Character.forDigit((int) (j4 - (j5 * j6)), 10);
                        int i4 = 63;
                        while (j5 > 0) {
                            i4--;
                            cArr2[i4] = Character.forDigit((int) (j5 % j6), 10);
                            j5 /= j6;
                        }
                        str3 = new String(cArr2, i4, 64 - i4);
                    }
                    str4 = str3;
                }
                TextKt.m161TextfLXpl1I(str4, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, 0, 0, 65534);
                break;
            case 4:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl8 = (ComposerImpl) composer;
                    if (composerImpl8.getSkipping()) {
                        composerImpl8.skipToGroupEnd();
                    }
                }
                TextKt.m160Text4IGK_g(SizeKt.m540formatSizev3sQxsQ(((Transmit$Bytes) state.getValue()).directUp, false, composer), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, null, composer, 0, 0, 131070);
                break;
            case 5:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl9 = (ComposerImpl) composer;
                    if (composerImpl9.getSkipping()) {
                        composerImpl9.skipToGroupEnd();
                    }
                }
                TextKt.m160Text4IGK_g(SizeKt.m540formatSizev3sQxsQ(((Transmit$Bytes) state.getValue()).directDown, false, composer), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, null, composer, 0, 0, 131070);
                break;
            case 6:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl10 = (ComposerImpl) composer;
                    if (composerImpl10.getSkipping()) {
                        composerImpl10.skipToGroupEnd();
                    }
                }
                TextKt.m160Text4IGK_g(SizeKt.m540formatSizev3sQxsQ(((Transmit$Bytes) state.getValue()).proxyUp, false, composer), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, null, composer, 0, 0, 131070);
                break;
            case 7:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl11 = (ComposerImpl) composer;
                    if (composerImpl11.getSkipping()) {
                        composerImpl11.skipToGroupEnd();
                    }
                }
                TextKt.m160Text4IGK_g(SizeKt.m540formatSizev3sQxsQ(((Transmit$Bytes) state.getValue()).proxyDown, false, composer), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, null, composer, 0, 0, 131070);
                break;
            case 8:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl12 = (ComposerImpl) composer;
                    if (composerImpl12.getSkipping()) {
                        composerImpl12.skipToGroupEnd();
                    }
                }
                if (((Boolean) state.getValue()).booleanValue()) {
                    composerImpl = (ComposerImpl) composer;
                    I18nImpl i18nImplM = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, -1581656115, composerImpl, -1751093847, 1157296644);
                    boolean zChanged = composerImpl.changed(i18nImplM);
                    Object objNextSlot = composerImpl.nextSlot();
                    if (zChanged || objNextSlot == artificialStackFrames) {
                        objNextSlot = i18nImplM.RES.getString(R.string.i18n_settings_app_app_auto_start_summary_enabled);
                        composerImpl.updateValue(objNextSlot);
                    }
                    composerImpl.end(false);
                    composerImpl.end(false);
                    TextKt.m161TextfLXpl1I((String) objNextSlot, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composerImpl, 0, 0, 65534);
                } else {
                    composerImpl = (ComposerImpl) composer;
                    I18nImpl i18nImplM2 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, -1581656008, composerImpl, -1752563726, 1157296644);
                    boolean zChanged2 = composerImpl.changed(i18nImplM2);
                    Object objNextSlot2 = composerImpl.nextSlot();
                    if (zChanged2 || objNextSlot2 == artificialStackFrames) {
                        objNextSlot2 = i18nImplM2.RES.getString(R.string.i18n_settings_app_app_auto_start_summary_disabled);
                        composerImpl.updateValue(objNextSlot2);
                    }
                    composerImpl.end(false);
                    composerImpl.end(false);
                    TextKt.m161TextfLXpl1I((String) objNextSlot2, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composerImpl, 0, 0, 65534);
                }
                composerImpl.end(false);
                break;
            case 9:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl13 = (ComposerImpl) composer;
                    if (composerImpl13.getSkipping()) {
                        composerImpl13.skipToGroupEnd();
                    }
                }
                int iOrdinal = ((ColorMode) state.getValue()).ordinal();
                if (iOrdinal == 0) {
                    composerImpl2 = (ComposerImpl) composer;
                    I18nImpl i18nImplM3 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl2, -1581655370, composerImpl2, -2046469411, 1157296644);
                    boolean zChanged3 = composerImpl2.changed(i18nImplM3);
                    Object objNextSlot3 = composerImpl2.nextSlot();
                    if (zChanged3 || objNextSlot3 == artificialStackFrames) {
                        objNextSlot3 = i18nImplM3.RES.getString(R.string.i18n_settings_app_ui_ui_mode_auto_desc);
                        composerImpl2.updateValue(objNextSlot3);
                    }
                    composerImpl2.end(false);
                    str5 = (String) objNextSlot3;
                    composerImpl2.end(false);
                } else if (iOrdinal == 1) {
                    composerImpl2 = (ComposerImpl) composer;
                    I18nImpl i18nImplM4 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl2, -1581655283, composerImpl2, 1776777628, 1157296644);
                    boolean zChanged4 = composerImpl2.changed(i18nImplM4);
                    Object objNextSlot4 = composerImpl2.nextSlot();
                    if (zChanged4 || objNextSlot4 == artificialStackFrames) {
                        objNextSlot4 = i18nImplM4.RES.getString(R.string.i18n_settings_app_ui_ui_mode_light_desc);
                        composerImpl2.updateValue(objNextSlot4);
                    }
                    composerImpl2.end(false);
                    str5 = (String) objNextSlot4;
                    composerImpl2.end(false);
                } else if (iOrdinal == 2) {
                    composerImpl2 = (ComposerImpl) composer;
                    I18nImpl i18nImplM5 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl2, -1581655196, composerImpl2, -1736607562, 1157296644);
                    boolean zChanged5 = composerImpl2.changed(i18nImplM5);
                    Object objNextSlot5 = composerImpl2.nextSlot();
                    if (zChanged5 || objNextSlot5 == artificialStackFrames) {
                        objNextSlot5 = i18nImplM5.RES.getString(R.string.i18n_settings_app_ui_ui_mode_dark_desc);
                        composerImpl2.updateValue(objNextSlot5);
                    }
                    composerImpl2.end(false);
                    str5 = (String) objNextSlot5;
                    composerImpl2.end(false);
                } else {
                    composerImpl3 = (ComposerImpl) composer;
                    composerImpl3.startReplaceableGroup(-1581655131);
                    composerImpl3.end(false);
                }
                composerImpl3 = composerImpl2;
                TextKt.m161TextfLXpl1I(str5, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composerImpl3, 0, 0, 65534);
                composerImpl3.end(false);
                break;
            case 10:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl14 = (ComposerImpl) composer;
                    if (composerImpl14.getSkipping()) {
                        composerImpl14.skipToGroupEnd();
                    }
                }
                ResultKt.Launching(_UtilKt.access$SettingsBody$lambda$0(state), composer, 8);
                break;
            case 11:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl15 = (ComposerImpl) composer;
                    if (composerImpl15.getSkipping()) {
                        composerImpl15.skipToGroupEnd();
                    }
                }
                ResultKt.AppProperties(_UtilKt.access$SettingsBody$lambda$0(state), composer, 8);
                break;
            case 12:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl16 = (ComposerImpl) composer;
                    if (composerImpl16.getSkipping()) {
                        composerImpl16.skipToGroupEnd();
                    }
                }
                _UtilKt.InboundsProperties(_UtilKt.access$SettingsBody$lambda$0(state), composer, 8);
                break;
            case 13:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl17 = (ComposerImpl) composer;
                    if (composerImpl17.getSkipping()) {
                        composerImpl17.skipToGroupEnd();
                    }
                }
                Utf8.ProfileProperties(_UtilKt.access$SettingsBody$lambda$0(state), composer, 8);
                break;
            default:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl18 = (ComposerImpl) composer;
                    if (composerImpl18.getSkipping()) {
                        composerImpl18.skipToGroupEnd();
                    }
                }
                Okio.NetworkProperties(_UtilKt.access$SettingsBody$lambda$0(state), composer, 8);
                break;
        }
    }
}
