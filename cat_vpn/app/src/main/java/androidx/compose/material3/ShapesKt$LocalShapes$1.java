package androidx.compose.material3;

import android.graphics.PathMeasure;
import android.os.Looper;
import androidx.compose.foundation.DefaultDebugIndication;
import androidx.compose.foundation.OverscrollConfiguration;
import androidx.compose.foundation.layout.FixedIntInsets;
import androidx.compose.foundation.text.selection.TextSelectionColorsKt;
import androidx.compose.material.ripple.DebugRippleTheme;
import androidx.compose.runtime.DefaultChoreographerFrameClock;
import androidx.compose.runtime.SdkStubsFallbackFrameClock;
import androidx.compose.ui.graphics.AndroidPathMeasure;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.unit.Dp;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class ShapesKt$LocalShapes$1 extends Lambda implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public static final ShapesKt$LocalShapes$1 INSTANCE$1 = new ShapesKt$LocalShapes$1(1);
    public static final ShapesKt$LocalShapes$1 INSTANCE$2 = new ShapesKt$LocalShapes$1(2);
    public static final ShapesKt$LocalShapes$1 INSTANCE$3 = new ShapesKt$LocalShapes$1(3);
    public static final ShapesKt$LocalShapes$1 INSTANCE$5 = new ShapesKt$LocalShapes$1(5);
    public static final ShapesKt$LocalShapes$1 INSTANCE$6 = new ShapesKt$LocalShapes$1(6);
    public static final ShapesKt$LocalShapes$1 INSTANCE$7 = new ShapesKt$LocalShapes$1(7);
    public static final ShapesKt$LocalShapes$1 INSTANCE$8 = new ShapesKt$LocalShapes$1(8);
    public static final ShapesKt$LocalShapes$1 INSTANCE$9 = new ShapesKt$LocalShapes$1(9);
    public static final ShapesKt$LocalShapes$1 INSTANCE$10 = new ShapesKt$LocalShapes$1(10);
    public static final ShapesKt$LocalShapes$1 INSTANCE$11 = new ShapesKt$LocalShapes$1(11);
    public static final ShapesKt$LocalShapes$1 INSTANCE$12 = new ShapesKt$LocalShapes$1(12);
    public static final ShapesKt$LocalShapes$1 INSTANCE$13 = new ShapesKt$LocalShapes$1(13);
    public static final ShapesKt$LocalShapes$1 INSTANCE = new ShapesKt$LocalShapes$1(0);
    public static final ShapesKt$LocalShapes$1 INSTANCE$14 = new ShapesKt$LocalShapes$1(14);
    public static final ShapesKt$LocalShapes$1 INSTANCE$15 = new ShapesKt$LocalShapes$1(15);
    public static final ShapesKt$LocalShapes$1 INSTANCE$16 = new ShapesKt$LocalShapes$1(16);
    public static final ShapesKt$LocalShapes$1 INSTANCE$17 = new ShapesKt$LocalShapes$1(17);
    public static final ShapesKt$LocalShapes$1 INSTANCE$19 = new ShapesKt$LocalShapes$1(19);
    public static final ShapesKt$LocalShapes$1 INSTANCE$20 = new ShapesKt$LocalShapes$1(20);
    public static final ShapesKt$LocalShapes$1 INSTANCE$21 = new ShapesKt$LocalShapes$1(21);
    public static final ShapesKt$LocalShapes$1 INSTANCE$22 = new ShapesKt$LocalShapes$1(22);
    public static final ShapesKt$LocalShapes$1 INSTANCE$23 = new ShapesKt$LocalShapes$1(23);
    public static final ShapesKt$LocalShapes$1 INSTANCE$24 = new ShapesKt$LocalShapes$1(24);
    public static final ShapesKt$LocalShapes$1 INSTANCE$25 = new ShapesKt$LocalShapes$1(25);
    public static final ShapesKt$LocalShapes$1 INSTANCE$27 = new ShapesKt$LocalShapes$1(27);
    public static final ShapesKt$LocalShapes$1 INSTANCE$28 = new ShapesKt$LocalShapes$1(28);
    public static final ShapesKt$LocalShapes$1 INSTANCE$29 = new ShapesKt$LocalShapes$1(29);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ShapesKt$LocalShapes$1(int i) {
        super(0);
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final LayoutNode invoke() {
        switch (this.$r8$classId) {
            case 26:
                return new LayoutNode(true, 2);
            default:
                return new LayoutNode(false, 3);
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Unit unit = Unit.INSTANCE;
        int i = this.$r8$classId;
        switch (i) {
            case 0:
                return new Shapes();
            case 1:
                return null;
            case 2:
                return DefaultDebugIndication.INSTANCE;
            case 3:
                return new OverscrollConfiguration();
            case 4:
            case 5:
                return unit;
            case 6:
                switch (i) {
                    case 6:
                        return Boolean.FALSE;
                    default:
                        return Boolean.TRUE;
                }
            case 7:
                return new FixedIntInsets();
            case 8:
            case 9:
                return null;
            case 10:
                return TextSelectionColorsKt.DefaultTextSelectionColors;
            case 11:
                return DebugRippleTheme.INSTANCE;
            case 12:
                return ColorSchemeKt.m134lightColorSchemeG1PFcw$default(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 536870911);
            case 13:
                return new Color(Color.Black);
            case 14:
                return new Dp(0);
            case 15:
                return TextStyle.Default;
            case 16:
                switch (i) {
                    case 6:
                        return Boolean.FALSE;
                    default:
                        return Boolean.TRUE;
                }
            case 17:
                return new Typography();
            case 18:
                return Looper.getMainLooper() != null ? DefaultChoreographerFrameClock.INSTANCE : SdkStubsFallbackFrameClock.INSTANCE;
            case 19:
            case 20:
                return null;
            case 21:
                return new AndroidPathMeasure(new PathMeasure());
            case 22:
                return unit;
            case 23:
            case 24:
            case 25:
                return null;
            case 26:
                return invoke();
            case 27:
                return new LinkedHashMap();
            case 28:
                return invoke();
            default:
                AndroidCompositionLocals_androidKt.access$noLocalProvidedFor("LocalConfiguration");
                throw null;
        }
    }
}
