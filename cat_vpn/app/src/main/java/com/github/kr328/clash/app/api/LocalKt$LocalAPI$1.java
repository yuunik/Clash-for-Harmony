package com.github.kr328.clash.app.api;

import android.os.Looper;
import android.view.Choreographer;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.AndroidUiDispatcher;
import androidx.compose.ui.platform.AndroidUiDispatcher$Companion$Main$2$dispatcher$1;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.SpanStyleKt;
import androidx.compose.ui.text.style.ColorStyle;
import androidx.compose.ui.text.style.TextForegroundStyle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import okio._UtilKt;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class LocalKt$LocalAPI$1 extends Lambda implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public static final LocalKt$LocalAPI$1 INSTANCE$1 = new LocalKt$LocalAPI$1(1);
    public static final LocalKt$LocalAPI$1 INSTANCE$2 = new LocalKt$LocalAPI$1(2);
    public static final LocalKt$LocalAPI$1 INSTANCE$3 = new LocalKt$LocalAPI$1(3);
    public static final LocalKt$LocalAPI$1 INSTANCE$4 = new LocalKt$LocalAPI$1(4);
    public static final LocalKt$LocalAPI$1 INSTANCE$5 = new LocalKt$LocalAPI$1(5);
    public static final LocalKt$LocalAPI$1 INSTANCE$6 = new LocalKt$LocalAPI$1(6);
    public static final LocalKt$LocalAPI$1 INSTANCE$7 = new LocalKt$LocalAPI$1(7);
    public static final LocalKt$LocalAPI$1 INSTANCE$8 = new LocalKt$LocalAPI$1(8);
    public static final LocalKt$LocalAPI$1 INSTANCE$9 = new LocalKt$LocalAPI$1(9);
    public static final LocalKt$LocalAPI$1 INSTANCE$10 = new LocalKt$LocalAPI$1(10);
    public static final LocalKt$LocalAPI$1 INSTANCE$11 = new LocalKt$LocalAPI$1(11);
    public static final LocalKt$LocalAPI$1 INSTANCE$12 = new LocalKt$LocalAPI$1(12);
    public static final LocalKt$LocalAPI$1 INSTANCE$13 = new LocalKt$LocalAPI$1(13);
    public static final LocalKt$LocalAPI$1 INSTANCE$14 = new LocalKt$LocalAPI$1(14);
    public static final LocalKt$LocalAPI$1 INSTANCE$15 = new LocalKt$LocalAPI$1(15);
    public static final LocalKt$LocalAPI$1 INSTANCE$16 = new LocalKt$LocalAPI$1(16);
    public static final LocalKt$LocalAPI$1 INSTANCE$17 = new LocalKt$LocalAPI$1(17);
    public static final LocalKt$LocalAPI$1 INSTANCE$18 = new LocalKt$LocalAPI$1(18);
    public static final LocalKt$LocalAPI$1 INSTANCE$19 = new LocalKt$LocalAPI$1(19);
    public static final LocalKt$LocalAPI$1 INSTANCE$20 = new LocalKt$LocalAPI$1(20);
    public static final LocalKt$LocalAPI$1 INSTANCE$21 = new LocalKt$LocalAPI$1(21);
    public static final LocalKt$LocalAPI$1 INSTANCE$22 = new LocalKt$LocalAPI$1(22);
    public static final LocalKt$LocalAPI$1 INSTANCE$23 = new LocalKt$LocalAPI$1(23);
    public static final LocalKt$LocalAPI$1 INSTANCE$24 = new LocalKt$LocalAPI$1(24);
    public static final LocalKt$LocalAPI$1 INSTANCE$25 = new LocalKt$LocalAPI$1(25);
    public static final LocalKt$LocalAPI$1 INSTANCE$27 = new LocalKt$LocalAPI$1(27);
    public static final LocalKt$LocalAPI$1 INSTANCE$28 = new LocalKt$LocalAPI$1(28);
    public static final LocalKt$LocalAPI$1 INSTANCE$29 = new LocalKt$LocalAPI$1(29);
    public static final LocalKt$LocalAPI$1 INSTANCE = new LocalKt$LocalAPI$1(0);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LocalKt$LocalAPI$1(int i) {
        super(0);
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Choreographer choreographer;
        int i = this.$r8$classId;
        switch (i) {
            case 0:
                throw new IllegalArgumentException("Stub");
            case 1:
                AndroidCompositionLocals_androidKt.access$noLocalProvidedFor("LocalContext");
                throw null;
            case 2:
                AndroidCompositionLocals_androidKt.access$noLocalProvidedFor("LocalImageVectorCache");
                throw null;
            case 3:
                AndroidCompositionLocals_androidKt.access$noLocalProvidedFor("LocalLifecycleOwner");
                throw null;
            case 4:
                AndroidCompositionLocals_androidKt.access$noLocalProvidedFor("LocalSavedStateRegistryOwner");
                throw null;
            case 5:
                AndroidCompositionLocals_androidKt.access$noLocalProvidedFor("LocalView");
                throw null;
            case 6:
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    choreographer = Choreographer.getInstance();
                } else {
                    DefaultScheduler defaultScheduler = Dispatchers.Default;
                    choreographer = (Choreographer) Sui.runBlocking(MainDispatcherLoader.dispatcher, new AndroidUiDispatcher$Companion$Main$2$dispatcher$1(null));
                }
                AndroidUiDispatcher androidUiDispatcher = new AndroidUiDispatcher(choreographer, _UtilKt.createAsync(Looper.getMainLooper()));
                return androidUiDispatcher.plus(androidUiDispatcher.frameClock);
            case 7:
            case 8:
                return null;
            case 9:
                CompositionLocalsKt.access$noLocalProvidedFor("LocalAutofillTree");
                throw null;
            case 10:
                CompositionLocalsKt.access$noLocalProvidedFor("LocalClipboardManager");
                throw null;
            case 11:
                CompositionLocalsKt.access$noLocalProvidedFor("LocalDensity");
                throw null;
            case 12:
                CompositionLocalsKt.access$noLocalProvidedFor("LocalFocusManager");
                throw null;
            case 13:
                CompositionLocalsKt.access$noLocalProvidedFor("LocalFontFamilyResolver");
                throw null;
            case 14:
                CompositionLocalsKt.access$noLocalProvidedFor("LocalFontLoader");
                throw null;
            case 15:
                CompositionLocalsKt.access$noLocalProvidedFor("LocalHapticFeedback");
                throw null;
            case 16:
                CompositionLocalsKt.access$noLocalProvidedFor("LocalInputManager");
                throw null;
            case 17:
                CompositionLocalsKt.access$noLocalProvidedFor("LocalLayoutDirection");
                throw null;
            case 18:
                throw new IllegalStateException("No PlatformTextInputServiceProvider provided".toString());
            case 19:
            case 20:
                return null;
            case 21:
                CompositionLocalsKt.access$noLocalProvidedFor("LocalTextToolbar");
                throw null;
            case 22:
                CompositionLocalsKt.access$noLocalProvidedFor("LocalUriHandler");
                throw null;
            case 23:
                CompositionLocalsKt.access$noLocalProvidedFor("LocalViewConfiguration");
                throw null;
            case 24:
                CompositionLocalsKt.access$noLocalProvidedFor("LocalWindowInfo");
                throw null;
            case 25:
                switch (i) {
                    case 25:
                        return Boolean.FALSE;
                    default:
                        return Boolean.FALSE;
                }
            case 26:
                switch (i) {
                    case 25:
                        return Boolean.FALSE;
                    default:
                        return Boolean.FALSE;
                }
            case 27:
                return null;
            case 28:
                long j = SpanStyleKt.DefaultColor;
                return j != Color.Unspecified ? new ColorStyle(j) : TextForegroundStyle.Unspecified.INSTANCE;
            default:
                return "DEFAULT_TEST_TAG";
        }
    }
}
