package com.github.kr328.clash.app;

import androidx.compose.runtime.Composer;
import com.github.kr328.clash.app.main.MainPageKt;
import com.github.kr328.clash.app.window.insets.InsetsControllerKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import okio.Okio;
import okio.Utf8;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class AppKt$App$2 extends Lambda implements Function2 {
    public final /* synthetic */ int $$changed;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ AppKt$App$2(int i, int i2) {
        super(2);
        this.$r8$classId = i2;
        this.$$changed = i;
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
            default:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
        }
        return unit;
    }

    public final void invoke(Composer composer, int i) throws Throwable {
        int i2 = this.$r8$classId;
        int i3 = this.$$changed;
        switch (i2) {
            case 0:
                UnsignedKt.App(composer, _UtilKt.updateChangedFlags(i3 | 1));
                break;
            case 1:
                MainPageKt.MainPage(composer, _UtilKt.updateChangedFlags(i3 | 1));
                break;
            case 2:
                ResultKt.AppBanner(composer, _UtilKt.updateChangedFlags(i3 | 1));
                break;
            case 3:
                Okio.OverviewBody(composer, _UtilKt.updateChangedFlags(i3 | 1));
                break;
            case 4:
                ResultKt.ProfileMeasurer(composer, _UtilKt.updateChangedFlags(i3 | 1));
                break;
            case 5:
                Okio.ProfilesBody(composer, _UtilKt.updateChangedFlags(i3 | 1));
                break;
            case 6:
                Utf8.VisibleEmptyHeader(composer, _UtilKt.updateChangedFlags(i3 | 1));
                break;
            case 7:
                _UtilKt.VisibleEmptyProxy(composer, _UtilKt.updateChangedFlags(i3 | 1));
                break;
            case 8:
                Utf8.HelpProperties(composer, _UtilKt.updateChangedFlags(i3 | 1));
                break;
            case 9:
                _UtilKt.SettingsBody(composer, _UtilKt.updateChangedFlags(i3 | 1));
                break;
            default:
                InsetsControllerKt.acquireDrawingUnderInsets(composer, _UtilKt.updateChangedFlags(i3 | 1));
                break;
        }
    }
}
