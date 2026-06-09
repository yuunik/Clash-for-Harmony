package androidx.compose.foundation;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.foundation.lazy.layout.LazySaveableStateHolder;
import androidx.compose.foundation.text.TextFieldScrollerPosition;
import androidx.compose.material3.IconKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.graphics.vector.VectorKt;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import okhttp3.CertificatePinner;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public final class ScrollState$Companion$Saver$1 extends Lambda implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public static final ScrollState$Companion$Saver$1 INSTANCE = new ScrollState$Companion$Saver$1(0);
    public static final ScrollState$Companion$Saver$1 INSTANCE$1 = new ScrollState$Companion$Saver$1(1);
    public static final ScrollState$Companion$Saver$1 INSTANCE$2 = new ScrollState$Companion$Saver$1(2);
    public static final ScrollState$Companion$Saver$1 INSTANCE$3 = new ScrollState$Companion$Saver$1(3);
    public static final ScrollState$Companion$Saver$1 INSTANCE$4 = new ScrollState$Companion$Saver$1(4);
    public static final ScrollState$Companion$Saver$1 INSTANCE$5 = new ScrollState$Companion$Saver$1(5);
    public static final ScrollState$Companion$Saver$1 INSTANCE$6 = new ScrollState$Companion$Saver$1(6);
    public static final ScrollState$Companion$Saver$1 INSTANCE$7 = new ScrollState$Companion$Saver$1(7);
    public static final ScrollState$Companion$Saver$1 INSTANCE$8 = new ScrollState$Companion$Saver$1(8);
    public static final ScrollState$Companion$Saver$1 INSTANCE$9 = new ScrollState$Companion$Saver$1(9);
    public static final ScrollState$Companion$Saver$1 INSTANCE$10 = new ScrollState$Companion$Saver$1(10);
    public static final ScrollState$Companion$Saver$1 INSTANCE$11 = new ScrollState$Companion$Saver$1(11);
    public static final ScrollState$Companion$Saver$1 INSTANCE$12 = new ScrollState$Companion$Saver$1(12);
    public static final ScrollState$Companion$Saver$1 INSTANCE$13 = new ScrollState$Companion$Saver$1(13);
    public static final ScrollState$Companion$Saver$1 INSTANCE$14 = new ScrollState$Companion$Saver$1(14);
    public static final ScrollState$Companion$Saver$1 INSTANCE$15 = new ScrollState$Companion$Saver$1(15);
    public static final ScrollState$Companion$Saver$1 INSTANCE$16 = new ScrollState$Companion$Saver$1(16);
    public static final ScrollState$Companion$Saver$1 INSTANCE$17 = new ScrollState$Companion$Saver$1(17);
    public static final ScrollState$Companion$Saver$1 INSTANCE$18 = new ScrollState$Companion$Saver$1(18);
    public static final ScrollState$Companion$Saver$1 INSTANCE$19 = new ScrollState$Companion$Saver$1(19);
    public static final ScrollState$Companion$Saver$1 INSTANCE$20 = new ScrollState$Companion$Saver$1(20);
    public static final ScrollState$Companion$Saver$1 INSTANCE$21 = new ScrollState$Companion$Saver$1(21);
    public static final ScrollState$Companion$Saver$1 INSTANCE$22 = new ScrollState$Companion$Saver$1(22);
    public static final ScrollState$Companion$Saver$1 INSTANCE$23 = new ScrollState$Companion$Saver$1(23);
    public static final ScrollState$Companion$Saver$1 INSTANCE$24 = new ScrollState$Companion$Saver$1(24);
    public static final ScrollState$Companion$Saver$1 INSTANCE$25 = new ScrollState$Companion$Saver$1(25);
    public static final ScrollState$Companion$Saver$1 INSTANCE$26 = new ScrollState$Companion$Saver$1(26);
    public static final ScrollState$Companion$Saver$1 INSTANCE$27 = new ScrollState$Companion$Saver$1(27);
    public static final ScrollState$Companion$Saver$1 INSTANCE$28 = new ScrollState$Companion$Saver$1(28);
    public static final ScrollState$Companion$Saver$1 INSTANCE$29 = new ScrollState$Companion$Saver$1(29);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ScrollState$Companion$Saver$1(int i) {
        super(2);
        this.$r8$classId = i;
    }

    public final Integer invoke(IntrinsicMeasurable intrinsicMeasurable, int i) {
        switch (this.$r8$classId) {
            case 2:
                return Integer.valueOf(intrinsicMeasurable.maxIntrinsicHeight(i));
            case 3:
                return Integer.valueOf(intrinsicMeasurable.maxIntrinsicWidth(i));
            case 4:
                return Integer.valueOf(intrinsicMeasurable.maxIntrinsicWidth(i));
            case 5:
                return Integer.valueOf(intrinsicMeasurable.maxIntrinsicHeight(i));
            case 6:
                return Integer.valueOf(intrinsicMeasurable.minIntrinsicHeight(i));
            case 7:
                return Integer.valueOf(intrinsicMeasurable.maxIntrinsicWidth(i));
            case 8:
                return Integer.valueOf(intrinsicMeasurable.minIntrinsicWidth(i));
            case 9:
                return Integer.valueOf(intrinsicMeasurable.maxIntrinsicHeight(i));
            case 10:
                return Integer.valueOf(intrinsicMeasurable.maxIntrinsicHeight(i));
            case 11:
                return Integer.valueOf(intrinsicMeasurable.maxIntrinsicWidth(i));
            case 12:
                return Integer.valueOf(intrinsicMeasurable.maxIntrinsicWidth(i));
            case 13:
                return Integer.valueOf(intrinsicMeasurable.maxIntrinsicHeight(i));
            case 14:
                return Integer.valueOf(intrinsicMeasurable.minIntrinsicHeight(i));
            case 15:
                return Integer.valueOf(intrinsicMeasurable.maxIntrinsicWidth(i));
            case 16:
                return Integer.valueOf(intrinsicMeasurable.minIntrinsicWidth(i));
            case 17:
                return Integer.valueOf(intrinsicMeasurable.maxIntrinsicHeight(i));
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            default:
                return Integer.valueOf(intrinsicMeasurable.maxIntrinsicHeight(i));
            case 25:
                return Integer.valueOf(intrinsicMeasurable.maxIntrinsicHeight(i));
            case 26:
                return Integer.valueOf(intrinsicMeasurable.maxIntrinsicWidth(i));
            case 27:
                return Integer.valueOf(intrinsicMeasurable.minIntrinsicHeight(i));
            case 28:
                return Integer.valueOf(intrinsicMeasurable.minIntrinsicWidth(i));
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Unit unit = Unit.INSTANCE;
        switch (this.$r8$classId) {
            case 0:
                break;
            case 1:
                break;
            case 18:
                LazyListState lazyListState = (LazyListState) obj2;
                break;
            case 19:
                ((Number) obj2).intValue();
                break;
            case 20:
                LazyGridState lazyGridState = (LazyGridState) obj2;
                break;
            case 21:
                Map mapPerformSave = ((LazySaveableStateHolder) obj2).performSave();
                if (mapPerformSave.isEmpty()) {
                }
                break;
            case 22:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            case 23:
                TextFieldScrollerPosition textFieldScrollerPosition = (TextFieldScrollerPosition) obj2;
                Object[] objArr = new Object[2];
                objArr[0] = Float.valueOf(textFieldScrollerPosition.getOffset());
                objArr[1] = Boolean.valueOf(((Orientation) textFieldScrollerPosition.orientation$delegate.getValue()) == Orientation.Vertical);
                break;
            case 24:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
        }
        return invoke((IntrinsicMeasurable) obj, ((Number) obj2).intValue());
    }

    public final void invoke(Composer composer, int i) {
        switch (this.$r8$classId) {
            case 22:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl = (ComposerImpl) composer;
                    if (composerImpl.getSkipping()) {
                        composerImpl.skipToGroupEnd();
                        break;
                    }
                }
                break;
            default:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl2 = (ComposerImpl) composer;
                    if (composerImpl2.getSkipping()) {
                        composerImpl2.skipToGroupEnd();
                    }
                }
                ImageVector imageVectorBuild = Utf8._close;
                if (imageVectorBuild == null) {
                    ImageVector.Builder builder = new ImageVector.Builder("Filled.Close", 24.0f, 24.0f, 24.0f, 24.0f);
                    int i2 = VectorKt.$r8$clinit;
                    SolidColor solidColor = new SolidColor(Color.Black);
                    CertificatePinner.Builder builder2 = new CertificatePinner.Builder(0);
                    builder2.moveTo(19.0f, 6.41f);
                    builder2.lineTo(17.59f, 5.0f);
                    builder2.lineTo(12.0f, 10.59f);
                    builder2.lineTo(6.41f, 5.0f);
                    builder2.lineTo(5.0f, 6.41f);
                    builder2.lineTo(10.59f, 12.0f);
                    builder2.lineTo(5.0f, 17.59f);
                    builder2.lineTo(6.41f, 19.0f);
                    builder2.lineTo(12.0f, 13.41f);
                    builder2.lineTo(17.59f, 19.0f);
                    builder2.lineTo(19.0f, 17.59f);
                    builder2.lineTo(13.41f, 12.0f);
                    builder2.close();
                    ImageVector.Builder.m323addPathoIyEayM$default(builder, builder2.pins, 0, solidColor, 1.0f, 2, 1.0f);
                    imageVectorBuild = builder.build();
                    Utf8._close = imageVectorBuild;
                }
                IconKt.m137Iconww6aTOc(imageVectorBuild, (String) null, (Modifier) null, 0L, composer, 48, 12);
                break;
        }
    }
}
