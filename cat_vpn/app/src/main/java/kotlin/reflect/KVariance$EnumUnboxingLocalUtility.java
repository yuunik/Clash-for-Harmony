package kotlin.reflect;

import _COROUTINE.ArtificialStackFrames;
import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import android.app.Activity;
import android.content.res.Resources;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.Alignment;
import com.github.kr328.clash.R;
import com.github.kr328.clash.app.api.Listeners$Listener;
import com.github.kr328.clash.app.text.TextKt;
import com.github.kr328.clash.i18n.FormatterKt$DefaultFormatter$1;
import com.github.kr328.clash.i18n.I18nImpl;
import java.util.Arrays;
import java.util.Iterator;
import java.util.ServiceConfigurationError;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.android.AndroidDispatcherFactory;
import kotlinx.coroutines.android.AndroidExceptionPreHandler;
import okio.Okio;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class KVariance$EnumUnboxingLocalUtility {
    public static /* synthetic */ char getBegin(int i) {
        if (i == 1) {
            return '{';
        }
        if (i == 2) {
            return '[';
        }
        if (i == 3) {
            return '{';
        }
        if (i == 4) {
            return '[';
        }
        throw null;
    }

    public static /* synthetic */ int getCode(int i) {
        if (i == 1) {
            return 10;
        }
        if (i == 2) {
            return 20;
        }
        if (i == 3) {
            return 45;
        }
        if (i == 4) {
            return 51;
        }
        throw null;
    }

    public static /* synthetic */ int getCode$1(int i) {
        if (i == 1) {
            return 0;
        }
        if (i == 2) {
            return 8;
        }
        if (i == 3) {
            return 99;
        }
        throw null;
    }

    public static /* synthetic */ char getEnd(int i) {
        if (i == 1) {
            return '}';
        }
        if (i == 2) {
            return ']';
        }
        if (i == 3) {
            return '}';
        }
        if (i == 4) {
            return ']';
        }
        throw null;
    }

    public static /* synthetic */ int getKeyLength(int i) {
        if (i == 1) {
            return 16;
        }
        if (i == 2) {
            return 24;
        }
        if (i == 3) {
            return 32;
        }
        throw null;
    }

    public static /* synthetic */ long getMValue(int i) {
        if (i == 1) {
            return 0L;
        }
        if (i == 2) {
            return 1L;
        }
        if (i == 3) {
            return 2L;
        }
        if (i == 4) {
            return 3L;
        }
        if (i == 5) {
            return 4L;
        }
        throw null;
    }

    public static /* synthetic */ int getMacLength(int i) {
        if (i == 1) {
            return 16;
        }
        if (i == 2) {
            return 24;
        }
        if (i == 3) {
            return 32;
        }
        throw null;
    }

    public static /* synthetic */ int getRawCode(int i) {
        if (i == 1) {
            return 1;
        }
        if (i == 2) {
            return 2;
        }
        if (i == 3) {
            return 3;
        }
        throw null;
    }

    public static /* synthetic */ int getSaltLength(int i) {
        if (i == 1) {
            return 8;
        }
        if (i == 2) {
            return 12;
        }
        if (i == 3) {
            return 16;
        }
        throw null;
    }

    public static /* synthetic */ long getValue(int i) {
        if (i == 1) {
            return 67324752L;
        }
        if (i == 2) {
            return 134695760L;
        }
        if (i == 3) {
            return 33639248L;
        }
        if (i == 4) {
            return 101010256L;
        }
        if (i == 5) {
            return 808471376L;
        }
        if (i == 6) {
            return 84233040L;
        }
        if (i == 7) {
            return 134630224L;
        }
        if (i == 8) {
            return 134695760L;
        }
        if (i == 9) {
            return 117853008L;
        }
        if (i == 10) {
            return 101075792L;
        }
        if (i == 11) {
            return 1L;
        }
        if (i == 12) {
            return 39169L;
        }
        throw null;
    }

    public static /* synthetic */ int getVersionNumber(int i) {
        if (i == 1) {
            return 1;
        }
        if (i == 2) {
            return 2;
        }
        throw null;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.github.kr328.clash.app.main.settings.InboundsKt$InboundsProperties$1$1$1$2, kotlin.jvm.internal.Lambda] */
    public static ComposableLambdaImpl m(final Listeners$Listener.Config config, final int i, Composer composer, int i2) {
        return Okio.composableLambda(composer, i2, new Function2() { // from class: com.github.kr328.clash.app.main.settings.InboundsKt$InboundsProperties$1$1$1.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            private final void invoke$com$github$kr328$clash$app$main$settings$InboundsKt$InboundsProperties$1$1$5$2(Composer composer2, int i3) {
                if ((i3 & 11) == 2) {
                    ComposerImpl composerImpl = (ComposerImpl) composer2;
                    if (composerImpl.getSkipping()) {
                        composerImpl.skipToGroupEnd();
                        return;
                    }
                }
                I18nImpl t = TextKt.getT(composer2);
                String str = ((Listeners$Listener.Config.ExternalController) config).listenAt;
                ComposerImpl composerImpl2 = (ComposerImpl) composer2;
                composerImpl2.startReplaceableGroup(728594826);
                FormatterKt$DefaultFormatter$1 formatterKt$DefaultFormatter$1 = FormatterKt$DefaultFormatter$1.INSTANCE;
                boolean zM = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl2, 1076936969, 1618982084, t) | composerImpl2.changed(formatterKt$DefaultFormatter$1) | composerImpl2.changed(str);
                Object objNextSlot = composerImpl2.nextSlot();
                if (zM || objNextSlot == Alignment.Companion.Empty) {
                    Resources resources = t.RES;
                    objNextSlot = formatterKt$DefaultFormatter$1.format(_BOUNDARY$$ExternalSyntheticOutline0.m(resources, 0), resources.getString(R.string.i18n_settings_inbounds_external_controller_listen_address_summary), new Object[]{str});
                    composerImpl2.updateValue(objNextSlot);
                }
                composerImpl2.end(false);
                composerImpl2.end(false);
                composerImpl2.end(false);
                androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer2, 0, 0, 65534);
            }

            private final void invoke$com$github$kr328$clash$app$main$settings$InboundsKt$InboundsProperties$1$1$5$4(Composer composer2, int i3) {
                ComposerImpl composerImpl;
                if ((i3 & 11) == 2) {
                    ComposerImpl composerImpl2 = (ComposerImpl) composer2;
                    if (composerImpl2.getSkipping()) {
                        composerImpl2.skipToGroupEnd();
                        return;
                    }
                }
                boolean zAreEqual = UnsignedKt.areEqual(((Listeners$Listener.Config.ExternalController) config).secret, "");
                ArtificialStackFrames artificialStackFrames = Alignment.Companion.Empty;
                if (zAreEqual) {
                    composerImpl = (ComposerImpl) composer2;
                    I18nImpl i18nImplM = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, -175769589, composerImpl, -1886285652, 1157296644);
                    boolean zChanged = composerImpl.changed(i18nImplM);
                    Object objNextSlot = composerImpl.nextSlot();
                    if (zChanged || objNextSlot == artificialStackFrames) {
                        objNextSlot = i18nImplM.RES.getString(R.string.i18n_settings_inbounds_external_controller_secret_summary_none);
                        composerImpl.updateValue(objNextSlot);
                    }
                    composerImpl.end(false);
                    composerImpl.end(false);
                    androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composerImpl, 0, 0, 65534);
                } else {
                    composerImpl = (ComposerImpl) composer2;
                    I18nImpl i18nImplM2 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, -175769444, composerImpl, -1004148376, 1157296644);
                    boolean zChanged2 = composerImpl.changed(i18nImplM2);
                    Object objNextSlot2 = composerImpl.nextSlot();
                    if (zChanged2 || objNextSlot2 == artificialStackFrames) {
                        objNextSlot2 = i18nImplM2.RES.getString(R.string.i18n_settings_inbounds_external_controller_secret_summary_some);
                        composerImpl.updateValue(objNextSlot2);
                    }
                    composerImpl.end(false);
                    composerImpl.end(false);
                    androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot2, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composerImpl, 0, 0, 65534);
                }
                composerImpl.end(false);
            }

            private final void invoke$com$github$kr328$clash$app$main$settings$InboundsKt$InboundsProperties$1$1$6$2(Composer composer2, int i3) {
                if ((i3 & 11) == 2) {
                    ComposerImpl composerImpl = (ComposerImpl) composer2;
                    if (composerImpl.getSkipping()) {
                        composerImpl.skipToGroupEnd();
                        return;
                    }
                }
                I18nImpl t = TextKt.getT(composer2);
                String str = ((Listeners$Listener.Config.Redirect) config).listenAt;
                ComposerImpl composerImpl2 = (ComposerImpl) composer2;
                composerImpl2.startReplaceableGroup(-624691361);
                FormatterKt$DefaultFormatter$1 formatterKt$DefaultFormatter$1 = FormatterKt$DefaultFormatter$1.INSTANCE;
                boolean zM = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl2, -2064399970, 1618982084, t) | composerImpl2.changed(formatterKt$DefaultFormatter$1) | composerImpl2.changed(str);
                Object objNextSlot = composerImpl2.nextSlot();
                if (zM || objNextSlot == Alignment.Companion.Empty) {
                    Resources resources = t.RES;
                    objNextSlot = formatterKt$DefaultFormatter$1.format(_BOUNDARY$$ExternalSyntheticOutline0.m(resources, 0), resources.getString(R.string.i18n_settings_inbounds_redirect_listen_address_summary), new Object[]{str});
                    composerImpl2.updateValue(objNextSlot);
                }
                composerImpl2.end(false);
                composerImpl2.end(false);
                composerImpl2.end(false);
                androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer2, 0, 0, 65534);
            }

            private final void invoke$com$github$kr328$clash$app$main$settings$InboundsKt$InboundsProperties$1$1$7$2(Composer composer2, int i3) {
                if ((i3 & 11) == 2) {
                    ComposerImpl composerImpl = (ComposerImpl) composer2;
                    if (composerImpl.getSkipping()) {
                        composerImpl.skipToGroupEnd();
                        return;
                    }
                }
                I18nImpl t = TextKt.getT(composer2);
                String str = ((Listeners$Listener.Config.TUN) config).address;
                ComposerImpl composerImpl2 = (ComposerImpl) composer2;
                composerImpl2.startReplaceableGroup(1282240721);
                FormatterKt$DefaultFormatter$1 formatterKt$DefaultFormatter$1 = FormatterKt$DefaultFormatter$1.INSTANCE;
                boolean zM = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl2, 1711930162, 1618982084, t) | composerImpl2.changed(formatterKt$DefaultFormatter$1) | composerImpl2.changed(str);
                Object objNextSlot = composerImpl2.nextSlot();
                if (zM || objNextSlot == Alignment.Companion.Empty) {
                    Resources resources = t.RES;
                    objNextSlot = formatterKt$DefaultFormatter$1.format(_BOUNDARY$$ExternalSyntheticOutline0.m(resources, 0), resources.getString(R.string.i18n_settings_inbounds_tun_device_address_summary), new Object[]{str});
                    composerImpl2.updateValue(objNextSlot);
                }
                composerImpl2.end(false);
                composerImpl2.end(false);
                composerImpl2.end(false);
                androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer2, 0, 0, 65534);
            }

            private final void invoke$com$github$kr328$clash$app$main$settings$InboundsKt$InboundsProperties$1$1$7$4(Composer composer2, int i3) {
                ComposerImpl composerImpl;
                if ((i3 & 11) == 2) {
                    ComposerImpl composerImpl2 = (ComposerImpl) composer2;
                    if (composerImpl2.getSkipping()) {
                        composerImpl2.skipToGroupEnd();
                        return;
                    }
                }
                boolean z = ((Listeners$Listener.Config.TUN) config).autoRoute;
                ArtificialStackFrames artificialStackFrames = Alignment.Companion.Empty;
                if (z) {
                    composerImpl = (ComposerImpl) composer2;
                    I18nImpl i18nImplM = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, -175767403, composerImpl, -1046961439, 1157296644);
                    boolean zChanged = composerImpl.changed(i18nImplM);
                    Object objNextSlot = composerImpl.nextSlot();
                    if (zChanged || objNextSlot == artificialStackFrames) {
                        objNextSlot = i18nImplM.RES.getString(R.string.i18n_settings_inbounds_tun_auto_route_summary_enabled);
                        composerImpl.updateValue(objNextSlot);
                    }
                    composerImpl.end(false);
                    composerImpl.end(false);
                    androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composerImpl, 0, 0, 65534);
                } else {
                    composerImpl = (ComposerImpl) composer2;
                    I18nImpl i18nImplM2 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, -175767267, composerImpl, -445319224, 1157296644);
                    boolean zChanged2 = composerImpl.changed(i18nImplM2);
                    Object objNextSlot2 = composerImpl.nextSlot();
                    if (zChanged2 || objNextSlot2 == artificialStackFrames) {
                        objNextSlot2 = i18nImplM2.RES.getString(R.string.i18n_settings_inbounds_tun_auto_route_summary_disable);
                        composerImpl.updateValue(objNextSlot2);
                    }
                    composerImpl.end(false);
                    composerImpl.end(false);
                    androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot2, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composerImpl, 0, 0, 65534);
                }
                composerImpl.end(false);
            }

            private final void invoke$com$github$kr328$clash$app$main$settings$InboundsKt$InboundsProperties$1$1$7$6(Composer composer2, int i3) {
                ComposerImpl composerImpl;
                if ((i3 & 11) == 2) {
                    ComposerImpl composerImpl2 = (ComposerImpl) composer2;
                    if (composerImpl2.getSkipping()) {
                        composerImpl2.skipToGroupEnd();
                        return;
                    }
                }
                boolean z = ((Listeners$Listener.Config.TUN) config).dnsHijack;
                ArtificialStackFrames artificialStackFrames = Alignment.Companion.Empty;
                if (z) {
                    composerImpl = (ComposerImpl) composer2;
                    I18nImpl i18nImplM = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, -175766724, composerImpl, -780537232, 1157296644);
                    boolean zChanged = composerImpl.changed(i18nImplM);
                    Object objNextSlot = composerImpl.nextSlot();
                    if (zChanged || objNextSlot == artificialStackFrames) {
                        objNextSlot = i18nImplM.RES.getString(R.string.i18n_settings_inbounds_tun_dns_hijack_summary_enabled);
                        composerImpl.updateValue(objNextSlot);
                    }
                    composerImpl.end(false);
                    composerImpl.end(false);
                    androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composerImpl, 0, 0, 65534);
                } else {
                    composerImpl = (ComposerImpl) composer2;
                    I18nImpl i18nImplM2 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, -175766588, composerImpl, -178895017, 1157296644);
                    boolean zChanged2 = composerImpl.changed(i18nImplM2);
                    Object objNextSlot2 = composerImpl.nextSlot();
                    if (zChanged2 || objNextSlot2 == artificialStackFrames) {
                        objNextSlot2 = i18nImplM2.RES.getString(R.string.i18n_settings_inbounds_tun_dns_hijack_summary_disable);
                        composerImpl.updateValue(objNextSlot2);
                    }
                    composerImpl.end(false);
                    composerImpl.end(false);
                    androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot2, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composerImpl, 0, 0, 65534);
                }
                composerImpl.end(false);
            }

            private final void invoke$com$github$kr328$clash$app$main$settings$InboundsKt$InboundsProperties$1$1$7$8(Composer composer2, int i3) {
                ComposerImpl composerImpl;
                if ((i3 & 11) == 2) {
                    ComposerImpl composerImpl2 = (ComposerImpl) composer2;
                    if (composerImpl2.getSkipping()) {
                        composerImpl2.skipToGroupEnd();
                        return;
                    }
                }
                boolean z = ((Listeners$Listener.Config.TUN) config).boost;
                ArtificialStackFrames artificialStackFrames = Alignment.Companion.Empty;
                if (z) {
                    composerImpl = (ComposerImpl) composer2;
                    I18nImpl i18nImplM = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, -175766062, composerImpl, 506420138, 1157296644);
                    boolean zChanged = composerImpl.changed(i18nImplM);
                    Object objNextSlot = composerImpl.nextSlot();
                    if (zChanged || objNextSlot == artificialStackFrames) {
                        objNextSlot = i18nImplM.RES.getString(R.string.i18n_settings_inbounds_tun_boost_summary_enabled);
                        composerImpl.updateValue(objNextSlot);
                    }
                    composerImpl.end(false);
                    composerImpl.end(false);
                    androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composerImpl, 0, 0, 65534);
                } else {
                    composerImpl = (ComposerImpl) composer2;
                    I18nImpl i18nImplM2 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, -175765931, composerImpl, -1211089903, 1157296644);
                    boolean zChanged2 = composerImpl.changed(i18nImplM2);
                    Object objNextSlot2 = composerImpl.nextSlot();
                    if (zChanged2 || objNextSlot2 == artificialStackFrames) {
                        objNextSlot2 = i18nImplM2.RES.getString(R.string.i18n_settings_inbounds_tun_boost_summary_disable);
                        composerImpl.updateValue(objNextSlot2);
                    }
                    composerImpl.end(false);
                    composerImpl.end(false);
                    androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot2, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composerImpl, 0, 0, 65534);
                }
                composerImpl.end(false);
            }

            private final void invoke$com$github$kr328$clash$app$main$settings$InboundsKt$InboundsProperties$1$1$8$2(Composer composer2, int i3) {
                if ((i3 & 11) == 2) {
                    ComposerImpl composerImpl = (ComposerImpl) composer2;
                    if (composerImpl.getSkipping()) {
                        composerImpl.skipToGroupEnd();
                        return;
                    }
                }
                I18nImpl t = TextKt.getT(composer2);
                String str = ((Listeners$Listener.Config.TransProxy) config).listenAt;
                ComposerImpl composerImpl2 = (ComposerImpl) composer2;
                composerImpl2.startReplaceableGroup(466893257);
                FormatterKt$DefaultFormatter$1 formatterKt$DefaultFormatter$1 = FormatterKt$DefaultFormatter$1.INSTANCE;
                boolean zM = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl2, -113610680, 1618982084, t) | composerImpl2.changed(formatterKt$DefaultFormatter$1) | composerImpl2.changed(str);
                Object objNextSlot = composerImpl2.nextSlot();
                if (zM || objNextSlot == Alignment.Companion.Empty) {
                    Resources resources = t.RES;
                    objNextSlot = formatterKt$DefaultFormatter$1.format(_BOUNDARY$$ExternalSyntheticOutline0.m(resources, 0), resources.getString(R.string.i18n_settings_inbounds_transproxy_listen_address_summary), new Object[]{str});
                    composerImpl2.updateValue(objNextSlot);
                }
                composerImpl2.end(false);
                composerImpl2.end(false);
                composerImpl2.end(false);
                androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer2, 0, 0, 65534);
            }

            @Override // kotlin.jvm.functions.Function2
            public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                Unit unit = Unit.INSTANCE;
                switch (i) {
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
                    default:
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        break;
                }
                return unit;
            }

            public final void invoke(Composer composer2, int i3) {
                ComposerImpl composerImpl;
                ComposerImpl composerImpl2;
                String str;
                ComposerImpl composerImpl3;
                ComposerImpl composerImpl4;
                ComposerImpl composerImpl5;
                String str2;
                ComposerImpl composerImpl6;
                ComposerImpl composerImpl7;
                ComposerImpl composerImpl8;
                ComposerImpl composerImpl9;
                FormatterKt$DefaultFormatter$1 formatterKt$DefaultFormatter$1 = FormatterKt$DefaultFormatter$1.INSTANCE;
                ArtificialStackFrames artificialStackFrames = Alignment.Companion.Empty;
                int i4 = i;
                Listeners$Listener.Config config2 = config;
                switch (i4) {
                    case 0:
                        if ((i3 & 11) == 2) {
                            ComposerImpl composerImpl10 = (ComposerImpl) composer2;
                            if (composerImpl10.getSkipping()) {
                                composerImpl10.skipToGroupEnd();
                            }
                        }
                        if (((Listeners$Listener.Config.VPN) config2).dnsHijack) {
                            composerImpl = (ComposerImpl) composer2;
                            I18nImpl i18nImplM = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, -175788156, composerImpl, -325075019, 1157296644);
                            boolean zChanged = composerImpl.changed(i18nImplM);
                            Object objNextSlot = composerImpl.nextSlot();
                            if (zChanged || objNextSlot == artificialStackFrames) {
                                objNextSlot = i18nImplM.RES.getString(R.string.i18n_settings_inbounds_vpn_dns_hijack_summary_enable);
                                composerImpl.updateValue(objNextSlot);
                            }
                            composerImpl.end(false);
                            composerImpl.end(false);
                            androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composerImpl, 0, 0, 65534);
                        } else {
                            composerImpl = (ComposerImpl) composer2;
                            I18nImpl i18nImplM2 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, -175788021, composerImpl, -579533442, 1157296644);
                            boolean zChanged2 = composerImpl.changed(i18nImplM2);
                            Object objNextSlot2 = composerImpl.nextSlot();
                            if (zChanged2 || objNextSlot2 == artificialStackFrames) {
                                objNextSlot2 = i18nImplM2.RES.getString(R.string.i18n_settings_inbounds_vpn_dns_hijack_summary_disable);
                                composerImpl.updateValue(objNextSlot2);
                            }
                            composerImpl.end(false);
                            composerImpl.end(false);
                            androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot2, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composerImpl, 0, 0, 65534);
                        }
                        composerImpl.end(false);
                        break;
                    case 1:
                        if ((i3 & 11) == 2) {
                            ComposerImpl composerImpl11 = (ComposerImpl) composer2;
                            if (composerImpl11.getSkipping()) {
                                composerImpl11.skipToGroupEnd();
                            }
                        }
                        int iOrdinal = ((Listeners$Listener.Config.VPN) config2).accessControl.mode.ordinal();
                        if (iOrdinal == 0) {
                            composerImpl2 = (ComposerImpl) composer2;
                            I18nImpl i18nImplM3 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl2, -175781995, composerImpl2, 242320692, 1157296644);
                            boolean zChanged3 = composerImpl2.changed(i18nImplM3);
                            Object objNextSlot3 = composerImpl2.nextSlot();
                            if (zChanged3 || objNextSlot3 == artificialStackFrames) {
                                objNextSlot3 = i18nImplM3.RES.getString(R.string.i18n_settings_inbounds_vpn_access_control_mode_summary_allow_all);
                                composerImpl2.updateValue(objNextSlot3);
                            }
                            composerImpl2.end(false);
                            str = (String) objNextSlot3;
                            composerImpl2.end(false);
                        } else if (iOrdinal == 1) {
                            composerImpl2 = (ComposerImpl) composer2;
                            I18nImpl i18nImplM4 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl2, -175781776, composerImpl2, -861181304, 1157296644);
                            boolean zChanged4 = composerImpl2.changed(i18nImplM4);
                            Object objNextSlot4 = composerImpl2.nextSlot();
                            if (zChanged4 || objNextSlot4 == artificialStackFrames) {
                                objNextSlot4 = i18nImplM4.RES.getString(R.string.i18n_settings_inbounds_vpn_access_control_mode_summary_allow_packages);
                                composerImpl2.updateValue(objNextSlot4);
                            }
                            composerImpl2.end(false);
                            str = (String) objNextSlot4;
                            composerImpl2.end(false);
                        } else if (iOrdinal == 2) {
                            composerImpl2 = (ComposerImpl) composer2;
                            I18nImpl i18nImplM5 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl2, -175781549, composerImpl2, 1487530810, 1157296644);
                            boolean zChanged5 = composerImpl2.changed(i18nImplM5);
                            Object objNextSlot5 = composerImpl2.nextSlot();
                            if (zChanged5 || objNextSlot5 == artificialStackFrames) {
                                objNextSlot5 = i18nImplM5.RES.getString(R.string.i18n_settings_inbounds_vpn_access_control_mode_summary_disallow_packages);
                                composerImpl2.updateValue(objNextSlot5);
                            }
                            composerImpl2.end(false);
                            str = (String) objNextSlot5;
                            composerImpl2.end(false);
                        } else {
                            composerImpl2 = (ComposerImpl) composer2;
                            composerImpl2.startReplaceableGroup(-175781438);
                            composerImpl2.end(false);
                        }
                        androidx.compose.material3.TextKt.m161TextfLXpl1I(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composerImpl2, 0, 0, 65534);
                        composerImpl2.end(false);
                        break;
                    case 2:
                        if ((i3 & 11) == 2) {
                            ComposerImpl composerImpl12 = (ComposerImpl) composer2;
                            if (composerImpl12.getSkipping()) {
                                composerImpl12.skipToGroupEnd();
                            }
                        }
                        I18nImpl t = TextKt.getT(composer2);
                        long size = ((Listeners$Listener.Config.VPN) config2).accessControl.packages.size();
                        ComposerImpl composerImpl13 = (ComposerImpl) composer2;
                        composerImpl13.startReplaceableGroup(1132787643);
                        composerImpl13.startReplaceableGroup(-1096055802);
                        Long lValueOf = Long.valueOf(size);
                        composerImpl13.startReplaceableGroup(1618982084);
                        boolean zChanged6 = composerImpl13.changed(t) | composerImpl13.changed(formatterKt$DefaultFormatter$1) | composerImpl13.changed(lValueOf);
                        Object objNextSlot6 = composerImpl13.nextSlot();
                        if (zChanged6 || objNextSlot6 == artificialStackFrames) {
                            Resources resources = t.RES;
                            objNextSlot6 = formatterKt$DefaultFormatter$1.format(_BOUNDARY$$ExternalSyntheticOutline0.m(resources, 0), resources.getString(R.string.i18n_settings_inbounds_vpn_access_control_packages_summary), new Object[]{Long.valueOf(size)});
                            composerImpl13.updateValue(objNextSlot6);
                        }
                        composerImpl13.end(false);
                        composerImpl13.end(false);
                        composerImpl13.end(false);
                        androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot6, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer2, 0, 0, 65534);
                        break;
                    case 3:
                        if ((i3 & 11) == 2) {
                            ComposerImpl composerImpl14 = (ComposerImpl) composer2;
                            if (composerImpl14.getSkipping()) {
                                composerImpl14.skipToGroupEnd();
                            }
                        }
                        if (((Listeners$Listener.Config.VPN) config2).systemProxy.enabled) {
                            composerImpl3 = (ComposerImpl) composer2;
                            I18nImpl i18nImplM6 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl3, -175786977, composerImpl3, -2129776885, 1157296644);
                            boolean zChanged7 = composerImpl3.changed(i18nImplM6);
                            Object objNextSlot7 = composerImpl3.nextSlot();
                            if (zChanged7 || objNextSlot7 == artificialStackFrames) {
                                objNextSlot7 = i18nImplM6.RES.getString(R.string.i18n_settings_inbounds_vpn_system_proxy_summary_enable);
                                composerImpl3.updateValue(objNextSlot7);
                            }
                            composerImpl3.end(false);
                            composerImpl3.end(false);
                            androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot7, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composerImpl3, 0, 0, 65534);
                        } else {
                            composerImpl3 = (ComposerImpl) composer2;
                            I18nImpl i18nImplM7 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl3, -175786832, composerImpl3, -1851185516, 1157296644);
                            boolean zChanged8 = composerImpl3.changed(i18nImplM7);
                            Object objNextSlot8 = composerImpl3.nextSlot();
                            if (zChanged8 || objNextSlot8 == artificialStackFrames) {
                                objNextSlot8 = i18nImplM7.RES.getString(R.string.i18n_settings_inbounds_vpn_system_proxy_summary_disable);
                                composerImpl3.updateValue(objNextSlot8);
                            }
                            composerImpl3.end(false);
                            composerImpl3.end(false);
                            androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot8, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composerImpl3, 0, 0, 65534);
                        }
                        composerImpl3.end(false);
                        break;
                    case 4:
                        if ((i3 & 11) == 2) {
                            ComposerImpl composerImpl15 = (ComposerImpl) composer2;
                            if (composerImpl15.getSkipping()) {
                                composerImpl15.skipToGroupEnd();
                            }
                        }
                        int size2 = ((Listeners$Listener.Config.VPN) config2).systemProxy.excludes.size();
                        if (size2 == 0) {
                            composerImpl4 = (ComposerImpl) composer2;
                            I18nImpl i18nImplM8 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl4, -175785783, composerImpl4, -1530219351, 1157296644);
                            boolean zChanged9 = composerImpl4.changed(i18nImplM8);
                            Object objNextSlot9 = composerImpl4.nextSlot();
                            if (zChanged9 || objNextSlot9 == artificialStackFrames) {
                                objNextSlot9 = i18nImplM8.RES.getString(R.string.i18n_settings_inbounds_vpn_system_proxy_excludes_summary_zero);
                                composerImpl4.updateValue(objNextSlot9);
                            }
                            composerImpl4.end(false);
                            composerImpl4.end(false);
                            androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot9, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composerImpl4, 0, 0, 65534);
                        } else if (size2 != 1) {
                            ComposerImpl composerImpl16 = (ComposerImpl) composer2;
                            composerImpl16.startReplaceableGroup(-175785557);
                            I18nImpl t2 = TextKt.getT(composerImpl16);
                            long j = size2;
                            composerImpl16.startReplaceableGroup(529387767);
                            composerImpl16.startReplaceableGroup(-437275342);
                            Long lValueOf2 = Long.valueOf(j);
                            composerImpl16.startReplaceableGroup(1618982084);
                            boolean zChanged10 = composerImpl16.changed(lValueOf2) | composerImpl16.changed(t2) | composerImpl16.changed(formatterKt$DefaultFormatter$1);
                            Object objNextSlot10 = composerImpl16.nextSlot();
                            if (zChanged10 || objNextSlot10 == artificialStackFrames) {
                                Resources resources2 = t2.RES;
                                objNextSlot10 = formatterKt$DefaultFormatter$1.format(_BOUNDARY$$ExternalSyntheticOutline0.m(resources2, 0), resources2.getString(R.string.i18n_settings_inbounds_vpn_system_proxy_excludes_summary_n), new Object[]{Long.valueOf(j)});
                                composerImpl16.updateValue(objNextSlot10);
                            }
                            composerImpl16.end(false);
                            composerImpl16.end(false);
                            composerImpl16.end(false);
                            androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot10, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composerImpl16, 0, 0, 65534);
                            composerImpl16.end(false);
                        } else {
                            composerImpl4 = (ComposerImpl) composer2;
                            I18nImpl i18nImplM9 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl4, -175785671, composerImpl4, -1012794741, 1157296644);
                            boolean zChanged11 = composerImpl4.changed(i18nImplM9);
                            Object objNextSlot11 = composerImpl4.nextSlot();
                            if (zChanged11 || objNextSlot11 == artificialStackFrames) {
                                objNextSlot11 = i18nImplM9.RES.getString(R.string.i18n_settings_inbounds_vpn_system_proxy_excludes_summary_one);
                                composerImpl4.updateValue(objNextSlot11);
                            }
                            composerImpl4.end(false);
                            composerImpl4.end(false);
                            androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot11, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composerImpl4, 0, 0, 65534);
                        }
                        composerImpl4.end(false);
                        break;
                    case 5:
                        if ((i3 & 11) == 2) {
                            ComposerImpl composerImpl17 = (ComposerImpl) composer2;
                            if (composerImpl17.getSkipping()) {
                                composerImpl17.skipToGroupEnd();
                            }
                        }
                        int iOrdinal2 = ((Listeners$Listener.Config.VPN) config2).routeMode.ordinal();
                        if (iOrdinal2 == 0) {
                            composerImpl5 = (ComposerImpl) composer2;
                            I18nImpl i18nImplM10 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl5, -175784046, composerImpl5, -225369015, 1157296644);
                            boolean zChanged12 = composerImpl5.changed(i18nImplM10);
                            Object objNextSlot12 = composerImpl5.nextSlot();
                            if (zChanged12 || objNextSlot12 == artificialStackFrames) {
                                objNextSlot12 = i18nImplM10.RES.getString(R.string.i18n_settings_inbounds_vpn_route_mode_summary_as_default);
                                composerImpl5.updateValue(objNextSlot12);
                            }
                            composerImpl5.end(false);
                            str2 = (String) objNextSlot12;
                            composerImpl5.end(false);
                        } else if (iOrdinal2 == 1) {
                            composerImpl5 = (ComposerImpl) composer2;
                            I18nImpl i18nImplM11 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl5, -175783848, composerImpl5, 1074703959, 1157296644);
                            boolean zChanged13 = composerImpl5.changed(i18nImplM11);
                            Object objNextSlot13 = composerImpl5.nextSlot();
                            if (zChanged13 || objNextSlot13 == artificialStackFrames) {
                                objNextSlot13 = i18nImplM11.RES.getString(R.string.i18n_settings_inbounds_vpn_route_mode_summary_exclude_private);
                                composerImpl5.updateValue(objNextSlot13);
                            }
                            composerImpl5.end(false);
                            str2 = (String) objNextSlot13;
                            composerImpl5.end(false);
                        } else if (iOrdinal2 == 2) {
                            composerImpl5 = (ComposerImpl) composer2;
                            I18nImpl i18nImplM12 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl5, -175783656, composerImpl5, 1801118157, 1157296644);
                            boolean zChanged14 = composerImpl5.changed(i18nImplM12);
                            Object objNextSlot14 = composerImpl5.nextSlot();
                            if (zChanged14 || objNextSlot14 == artificialStackFrames) {
                                objNextSlot14 = i18nImplM12.RES.getString(R.string.i18n_settings_inbounds_vpn_route_mode_summary_none);
                                composerImpl5.updateValue(objNextSlot14);
                            }
                            composerImpl5.end(false);
                            str2 = (String) objNextSlot14;
                            composerImpl5.end(false);
                        } else {
                            composerImpl5 = (ComposerImpl) composer2;
                            composerImpl5.startReplaceableGroup(-175783567);
                            composerImpl5.end(false);
                        }
                        androidx.compose.material3.TextKt.m161TextfLXpl1I(str2, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composerImpl5, 0, 0, 65534);
                        composerImpl5.end(false);
                        break;
                    case 6:
                        if ((i3 & 11) == 2) {
                            ComposerImpl composerImpl18 = (ComposerImpl) composer2;
                            if (composerImpl18.getSkipping()) {
                                composerImpl18.skipToGroupEnd();
                            }
                        }
                        I18nImpl t3 = TextKt.getT(composer2);
                        String str3 = ((Listeners$Listener.Config.DNS) config2).listenAt;
                        ComposerImpl composerImpl19 = (ComposerImpl) composer2;
                        composerImpl19.startReplaceableGroup(-565629220);
                        composerImpl19.startReplaceableGroup(-135939779);
                        composerImpl19.startReplaceableGroup(1618982084);
                        boolean zChanged15 = composerImpl19.changed(t3) | composerImpl19.changed(formatterKt$DefaultFormatter$1) | composerImpl19.changed(str3);
                        Object objNextSlot15 = composerImpl19.nextSlot();
                        if (zChanged15 || objNextSlot15 == artificialStackFrames) {
                            Resources resources3 = t3.RES;
                            objNextSlot15 = formatterKt$DefaultFormatter$1.format(_BOUNDARY$$ExternalSyntheticOutline0.m(resources3, 0), resources3.getString(R.string.i18n_settings_inbounds_dns_listen_address_summary), new Object[]{str3});
                            composerImpl19.updateValue(objNextSlot15);
                        }
                        composerImpl19.end(false);
                        composerImpl19.end(false);
                        composerImpl19.end(false);
                        androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot15, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer2, 0, 0, 65534);
                        break;
                    case 7:
                        if ((i3 & 11) == 2) {
                            ComposerImpl composerImpl20 = (ComposerImpl) composer2;
                            if (composerImpl20.getSkipping()) {
                                composerImpl20.skipToGroupEnd();
                            }
                        }
                        if (((Listeners$Listener.Config.DNS) config2).ipv6) {
                            composerImpl6 = (ComposerImpl) composer2;
                            I18nImpl i18nImplM13 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl6, -175777805, composerImpl6, 1325594182, 1157296644);
                            boolean zChanged16 = composerImpl6.changed(i18nImplM13);
                            Object objNextSlot16 = composerImpl6.nextSlot();
                            if (zChanged16 || objNextSlot16 == artificialStackFrames) {
                                objNextSlot16 = i18nImplM13.RES.getString(R.string.i18n_settings_inbounds_dns_ipv6_summary_enable);
                                composerImpl6.updateValue(objNextSlot16);
                            }
                            composerImpl6.end(false);
                            composerImpl6.end(false);
                            androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot16, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composerImpl6, 0, 0, 65534);
                        } else {
                            composerImpl6 = (ComposerImpl) composer2;
                            I18nImpl i18nImplM14 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl6, -175777676, composerImpl6, -337021219, 1157296644);
                            boolean zChanged17 = composerImpl6.changed(i18nImplM14);
                            Object objNextSlot17 = composerImpl6.nextSlot();
                            if (zChanged17 || objNextSlot17 == artificialStackFrames) {
                                objNextSlot17 = i18nImplM14.RES.getString(R.string.i18n_settings_inbounds_dns_ipv6_summary_disable);
                                composerImpl6.updateValue(objNextSlot17);
                            }
                            composerImpl6.end(false);
                            composerImpl6.end(false);
                            androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot17, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composerImpl6, 0, 0, 65534);
                        }
                        composerImpl6.end(false);
                        break;
                    case 8:
                        if ((i3 & 11) == 2) {
                            ComposerImpl composerImpl21 = (ComposerImpl) composer2;
                            if (composerImpl21.getSkipping()) {
                                composerImpl21.skipToGroupEnd();
                            }
                        }
                        if (((Listeners$Listener.Config.DNS) config2).useHosts) {
                            composerImpl7 = (ComposerImpl) composer2;
                            I18nImpl i18nImplM15 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl7, -175777143, composerImpl7, 475155171, 1157296644);
                            boolean zChanged18 = composerImpl7.changed(i18nImplM15);
                            Object objNextSlot18 = composerImpl7.nextSlot();
                            if (zChanged18 || objNextSlot18 == artificialStackFrames) {
                                objNextSlot18 = i18nImplM15.RES.getString(R.string.i18n_settings_inbounds_dns_use_hosts_summary_enable);
                                composerImpl7.updateValue(objNextSlot18);
                            }
                            composerImpl7.end(false);
                            composerImpl7.end(false);
                            androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot18, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composerImpl7, 0, 0, 65534);
                        } else {
                            composerImpl7 = (ComposerImpl) composer2;
                            I18nImpl i18nImplM16 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl7, -175777009, composerImpl7, -364337158, 1157296644);
                            boolean zChanged19 = composerImpl7.changed(i18nImplM16);
                            Object objNextSlot19 = composerImpl7.nextSlot();
                            if (zChanged19 || objNextSlot19 == artificialStackFrames) {
                                objNextSlot19 = i18nImplM16.RES.getString(R.string.i18n_settings_inbounds_dns_use_hosts_summary_disable);
                                composerImpl7.updateValue(objNextSlot19);
                            }
                            composerImpl7.end(false);
                            composerImpl7.end(false);
                            androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot19, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composerImpl7, 0, 0, 65534);
                        }
                        composerImpl7.end(false);
                        break;
                    case 9:
                        if ((i3 & 11) == 2) {
                            ComposerImpl composerImpl22 = (ComposerImpl) composer2;
                            if (composerImpl22.getSkipping()) {
                                composerImpl22.skipToGroupEnd();
                            }
                        }
                        I18nImpl t4 = TextKt.getT(composer2);
                        String str4 = ((Listeners$Listener.Config.HTTPSocks5) config2).listenAt;
                        ComposerImpl composerImpl23 = (ComposerImpl) composer2;
                        composerImpl23.startReplaceableGroup(1259355816);
                        composerImpl23.startReplaceableGroup(-995097655);
                        composerImpl23.startReplaceableGroup(1618982084);
                        boolean zChanged20 = composerImpl23.changed(t4) | composerImpl23.changed(formatterKt$DefaultFormatter$1) | composerImpl23.changed(str4);
                        Object objNextSlot20 = composerImpl23.nextSlot();
                        if (zChanged20 || objNextSlot20 == artificialStackFrames) {
                            Resources resources4 = t4.RES;
                            objNextSlot20 = formatterKt$DefaultFormatter$1.format(_BOUNDARY$$ExternalSyntheticOutline0.m(resources4, 0), resources4.getString(R.string.i18n_settings_inbounds_http_and_socks5_listen_address_summary), new Object[]{str4});
                            composerImpl23.updateValue(objNextSlot20);
                        }
                        composerImpl23.end(false);
                        composerImpl23.end(false);
                        composerImpl23.end(false);
                        androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot20, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer2, 0, 0, 65534);
                        break;
                    case 10:
                        if ((i3 & 11) == 2) {
                            ComposerImpl composerImpl24 = (ComposerImpl) composer2;
                            if (composerImpl24.getSkipping()) {
                                composerImpl24.skipToGroupEnd();
                            }
                        }
                        Listeners$Listener.Config.HTTPSocks5 hTTPSocks5 = (Listeners$Listener.Config.HTTPSocks5) config2;
                        if (hTTPSocks5.users.isEmpty()) {
                            composerImpl8 = (ComposerImpl) composer2;
                            I18nImpl i18nImplM17 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl8, -175775339, composerImpl8, -796716918, 1157296644);
                            boolean zChanged21 = composerImpl8.changed(i18nImplM17);
                            Object objNextSlot21 = composerImpl8.nextSlot();
                            if (zChanged21 || objNextSlot21 == artificialStackFrames) {
                                objNextSlot21 = i18nImplM17.RES.getString(R.string.i18n_settings_inbounds_http_and_socks5_users_summary_none);
                                composerImpl8.updateValue(objNextSlot21);
                            }
                            composerImpl8.end(false);
                            composerImpl8.end(false);
                            androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot21, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composerImpl8, 0, 0, 65534);
                        } else {
                            ComposerImpl composerImpl25 = (ComposerImpl) composer2;
                            composerImpl25.startReplaceableGroup(-175775199);
                            I18nImpl t5 = TextKt.getT(composerImpl25);
                            long size3 = hTTPSocks5.users.size();
                            composerImpl25.startReplaceableGroup(-1031562454);
                            composerImpl25.startReplaceableGroup(-1763876255);
                            Long lValueOf3 = Long.valueOf(size3);
                            composerImpl25.startReplaceableGroup(1618982084);
                            boolean zChanged22 = composerImpl25.changed(t5) | composerImpl25.changed(formatterKt$DefaultFormatter$1) | composerImpl25.changed(lValueOf3);
                            Object objNextSlot22 = composerImpl25.nextSlot();
                            if (zChanged22 || objNextSlot22 == artificialStackFrames) {
                                Resources resources5 = t5.RES;
                                objNextSlot22 = formatterKt$DefaultFormatter$1.format(_BOUNDARY$$ExternalSyntheticOutline0.m(resources5, 0), resources5.getString(R.string.i18n_settings_inbounds_http_and_socks5_users_summary_some), new Object[]{Long.valueOf(size3)});
                                composerImpl25.updateValue(objNextSlot22);
                            }
                            composerImpl25.end(false);
                            composerImpl25.end(false);
                            composerImpl25.end(false);
                            androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot22, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composerImpl25, 0, 0, 65534);
                            composerImpl8 = composerImpl25;
                        }
                        composerImpl8.end(false);
                        break;
                    case 11:
                        if ((i3 & 11) == 2) {
                            ComposerImpl composerImpl26 = (ComposerImpl) composer2;
                            if (composerImpl26.getSkipping()) {
                                composerImpl26.skipToGroupEnd();
                            }
                        }
                        I18nImpl t6 = TextKt.getT(composer2);
                        String str5 = ((Listeners$Listener.Config.SystemProxy) config2).listenAddr;
                        ComposerImpl composerImpl27 = (ComposerImpl) composer2;
                        composerImpl27.startReplaceableGroup(1074098);
                        composerImpl27.startReplaceableGroup(-814678765);
                        composerImpl27.startReplaceableGroup(1618982084);
                        boolean zChanged23 = composerImpl27.changed(t6) | composerImpl27.changed(formatterKt$DefaultFormatter$1) | composerImpl27.changed(str5);
                        Object objNextSlot23 = composerImpl27.nextSlot();
                        if (zChanged23 || objNextSlot23 == artificialStackFrames) {
                            Resources resources6 = t6.RES;
                            objNextSlot23 = formatterKt$DefaultFormatter$1.format(_BOUNDARY$$ExternalSyntheticOutline0.m(resources6, 0), resources6.getString(R.string.i18n_settings_inbounds_system_proxy_listen_address_summary), new Object[]{str5});
                            composerImpl27.updateValue(objNextSlot23);
                        }
                        composerImpl27.end(false);
                        composerImpl27.end(false);
                        composerImpl27.end(false);
                        androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot23, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer2, 0, 0, 65534);
                        break;
                    case 12:
                        if ((i3 & 11) == 2) {
                            ComposerImpl composerImpl28 = (ComposerImpl) composer2;
                            if (composerImpl28.getSkipping()) {
                                composerImpl28.skipToGroupEnd();
                            }
                        }
                        Listeners$Listener.Config.SystemProxy systemProxy = (Listeners$Listener.Config.SystemProxy) config2;
                        if (systemProxy.excludes.isEmpty()) {
                            composerImpl9 = (ComposerImpl) composer2;
                            I18nImpl i18nImplM18 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl9, -175771679, composerImpl9, 2040461305, 1157296644);
                            boolean zChanged24 = composerImpl9.changed(i18nImplM18);
                            Object objNextSlot24 = composerImpl9.nextSlot();
                            if (zChanged24 || objNextSlot24 == artificialStackFrames) {
                                objNextSlot24 = i18nImplM18.RES.getString(R.string.i18n_settings_inbounds_system_proxy_excludes_summary_none);
                                composerImpl9.updateValue(objNextSlot24);
                            }
                            composerImpl9.end(false);
                            composerImpl9.end(false);
                            androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot24, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composerImpl9, 0, 0, 65534);
                        } else {
                            ComposerImpl composerImpl29 = (ComposerImpl) composer2;
                            composerImpl29.startReplaceableGroup(-175771539);
                            I18nImpl t7 = TextKt.getT(composerImpl29);
                            long size4 = systemProxy.excludes.size();
                            composerImpl29.startReplaceableGroup(-944783015);
                            composerImpl29.startReplaceableGroup(2123292930);
                            Long lValueOf4 = Long.valueOf(size4);
                            composerImpl29.startReplaceableGroup(1618982084);
                            boolean zChanged25 = composerImpl29.changed(t7) | composerImpl29.changed(formatterKt$DefaultFormatter$1) | composerImpl29.changed(lValueOf4);
                            Object objNextSlot25 = composerImpl29.nextSlot();
                            if (zChanged25 || objNextSlot25 == artificialStackFrames) {
                                Resources resources7 = t7.RES;
                                objNextSlot25 = formatterKt$DefaultFormatter$1.format(_BOUNDARY$$ExternalSyntheticOutline0.m(resources7, 0), resources7.getString(R.string.i18n_settings_inbounds_system_proxy_excludes_summary_some), new Object[]{Long.valueOf(size4)});
                                composerImpl29.updateValue(objNextSlot25);
                            }
                            composerImpl29.end(false);
                            composerImpl29.end(false);
                            composerImpl29.end(false);
                            androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot25, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composerImpl29, 0, 0, 65534);
                            composerImpl9 = composerImpl29;
                        }
                        composerImpl9.end(false);
                        break;
                    case 13:
                        invoke$com$github$kr328$clash$app$main$settings$InboundsKt$InboundsProperties$1$1$5$2(composer2, i3);
                        break;
                    case 14:
                        invoke$com$github$kr328$clash$app$main$settings$InboundsKt$InboundsProperties$1$1$5$4(composer2, i3);
                        break;
                    case 15:
                        invoke$com$github$kr328$clash$app$main$settings$InboundsKt$InboundsProperties$1$1$6$2(composer2, i3);
                        break;
                    case 16:
                        invoke$com$github$kr328$clash$app$main$settings$InboundsKt$InboundsProperties$1$1$7$2(composer2, i3);
                        break;
                    case 17:
                        invoke$com$github$kr328$clash$app$main$settings$InboundsKt$InboundsProperties$1$1$7$4(composer2, i3);
                        break;
                    case 18:
                        invoke$com$github$kr328$clash$app$main$settings$InboundsKt$InboundsProperties$1$1$7$6(composer2, i3);
                        break;
                    case 19:
                        invoke$com$github$kr328$clash$app$main$settings$InboundsKt$InboundsProperties$1$1$7$8(composer2, i3);
                        break;
                    default:
                        invoke$com$github$kr328$clash$app$main$settings$InboundsKt$InboundsProperties$1$1$8$2(composer2, i3);
                        break;
                }
            }
        });
    }

    public static /* synthetic */ Iterator m$1() {
        try {
            return Arrays.asList(new AndroidDispatcherFactory()).iterator();
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }

    public static /* synthetic */ String stringValueOf(int i) {
        return i == 1 ? "INVARIANT" : i == 2 ? "IN" : i == 3 ? "OUT" : "null";
    }

    public static /* synthetic */ String stringValueOf$1(int i) {
        return i == 1 ? "NONE" : i == 2 ? "ZIP_STANDARD" : i == 3 ? "ZIP_STANDARD_VARIANT_STRONG" : i == 4 ? "AES" : "null";
    }

    /* JADX INFO: renamed from: m$1, reason: collision with other method in class */
    public static /* synthetic */ void m570m$1() {
    }

    public static /* synthetic */ Iterator m() {
        try {
            return Arrays.asList(new AndroidExceptionPreHandler()).iterator();
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }

    /* JADX INFO: renamed from: m, reason: collision with other method in class */
    public static /* synthetic */ void m569m() {
    }

    public static /* synthetic */ void m(Activity activity) {
        if (activity != null) {
            throw new ClassCastException();
        }
    }

    public static /* synthetic */ void m(Object obj) {
        throw new ClassCastException();
    }
}
