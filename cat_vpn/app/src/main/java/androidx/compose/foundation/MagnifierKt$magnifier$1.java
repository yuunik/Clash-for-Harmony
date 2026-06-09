package androidx.compose.foundation;

import androidx.compose.animation.core.AnimationVector2D;
import androidx.compose.animation.core.AnimationVector4D;
import androidx.compose.animation.core.KeyframesSpec;
import androidx.compose.foundation.lazy.grid.LineIndex;
import androidx.compose.foundation.text.selection.TextFieldPreparedSelection;
import androidx.compose.ui.focus.FocusProperties;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.semantics.ProgressBarRangeInfo;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.input.DeleteSurroundingTextCommand;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;
import okio.Utf8;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class MagnifierKt$magnifier$1 extends Lambda implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public static final MagnifierKt$magnifier$1 INSTANCE$1 = new MagnifierKt$magnifier$1(1);
    public static final MagnifierKt$magnifier$1 INSTANCE$2 = new MagnifierKt$magnifier$1(2);
    public static final MagnifierKt$magnifier$1 INSTANCE$3 = new MagnifierKt$magnifier$1(3);
    public static final MagnifierKt$magnifier$1 INSTANCE$4 = new MagnifierKt$magnifier$1(4);
    public static final MagnifierKt$magnifier$1 INSTANCE$5 = new MagnifierKt$magnifier$1(5);
    public static final MagnifierKt$magnifier$1 INSTANCE = new MagnifierKt$magnifier$1(0);
    public static final MagnifierKt$magnifier$1 INSTANCE$6 = new MagnifierKt$magnifier$1(7);
    public static final MagnifierKt$magnifier$1 INSTANCE$7 = new MagnifierKt$magnifier$1(8);
    public static final MagnifierKt$magnifier$1 INSTANCE$9 = new MagnifierKt$magnifier$1(10);
    public static final MagnifierKt$magnifier$1 INSTANCE$10 = new MagnifierKt$magnifier$1(11);
    public static final MagnifierKt$magnifier$1 INSTANCE$11 = new MagnifierKt$magnifier$1(12);
    public static final MagnifierKt$magnifier$1 INSTANCE$12 = new MagnifierKt$magnifier$1(13);
    public static final MagnifierKt$magnifier$1 INSTANCE$13 = new MagnifierKt$magnifier$1(14);
    public static final MagnifierKt$magnifier$1 INSTANCE$14 = new MagnifierKt$magnifier$1(15);
    public static final MagnifierKt$magnifier$1 INSTANCE$15 = new MagnifierKt$magnifier$1(16);
    public static final MagnifierKt$magnifier$1 INSTANCE$16 = new MagnifierKt$magnifier$1(17);
    public static final MagnifierKt$magnifier$1 INSTANCE$17 = new MagnifierKt$magnifier$1(18);
    public static final MagnifierKt$magnifier$1 INSTANCE$18 = new MagnifierKt$magnifier$1(19);
    public static final MagnifierKt$magnifier$1 INSTANCE$19 = new MagnifierKt$magnifier$1(20);
    public static final MagnifierKt$magnifier$1 INSTANCE$21 = new MagnifierKt$magnifier$1(22);
    public static final MagnifierKt$magnifier$1 INSTANCE$23 = new MagnifierKt$magnifier$1(24);
    public static final MagnifierKt$magnifier$1 INSTANCE$24 = new MagnifierKt$magnifier$1(25);
    public static final MagnifierKt$magnifier$1 INSTANCE$25 = new MagnifierKt$magnifier$1(26);
    public static final MagnifierKt$magnifier$1 INSTANCE$26 = new MagnifierKt$magnifier$1(27);
    public static final MagnifierKt$magnifier$1 INSTANCE$27 = new MagnifierKt$magnifier$1(28);
    public static final MagnifierKt$magnifier$1 INSTANCE$28 = new MagnifierKt$magnifier$1(29);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MagnifierKt$magnifier$1(int i) {
        super(1);
        this.$r8$classId = i;
    }

    public final DeleteSurroundingTextCommand invoke(TextFieldPreparedSelection textFieldPreparedSelection) {
        switch (this.$r8$classId) {
            case 26:
                return new DeleteSurroundingTextCommand(TextRange.m427getEndimpl(textFieldPreparedSelection.selection) - _UtilKt.findPrecedingBreak(textFieldPreparedSelection.annotatedString.text, TextRange.m427getEndimpl(textFieldPreparedSelection.selection)), 0);
            case 27:
                int iFindFollowingBreak = _UtilKt.findFollowingBreak(textFieldPreparedSelection.annotatedString.text, TextRange.m427getEndimpl(textFieldPreparedSelection.selection));
                if (iFindFollowingBreak != -1) {
                    return new DeleteSurroundingTextCommand(0, iFindFollowingBreak - TextRange.m427getEndimpl(textFieldPreparedSelection.selection));
                }
                return null;
            case 28:
                Integer previousWordOffset = textFieldPreparedSelection.getPreviousWordOffset();
                if (previousWordOffset == null) {
                    return null;
                }
                return new DeleteSurroundingTextCommand(TextRange.m427getEndimpl(textFieldPreparedSelection.selection) - previousWordOffset.intValue(), 0);
            default:
                Integer nextWordOffset = textFieldPreparedSelection.getNextWordOffset();
                if (nextWordOffset != null) {
                    return new DeleteSurroundingTextCommand(0, nextWordOffset.intValue() - TextRange.m427getEndimpl(textFieldPreparedSelection.selection));
                }
                return null;
        }
    }

    public final Float invoke(PointerInputChange pointerInputChange) {
        switch (this.$r8$classId) {
            case 10:
                return Float.valueOf(Offset.m204getYimpl(Utf8.positionChangeInternal(pointerInputChange, true)));
            default:
                return Float.valueOf(Offset.m203getXimpl(Utf8.positionChangeInternal(pointerInputChange, true)));
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Unit unit = Unit.INSTANCE;
        int i = this.$r8$classId;
        switch (i) {
            case 0:
                break;
            case 1:
                AnimationVector4D animationVector4D = (AnimationVector4D) obj;
                break;
            case 2:
                long j = ((Size) obj).packedValue;
                break;
            case 3:
                AnimationVector2D animationVector2D = (AnimationVector2D) obj;
                break;
            case 4:
                ((LayoutNodeDrawScope) ((ContentDrawScope) obj)).drawContent();
                break;
            case 5:
                ((FocusProperties) obj).setCanFocus(false);
                break;
            case 7:
                invoke((SemanticsPropertyReceiver) obj);
                break;
            case 9:
                long j2 = ((Offset) obj).packedValue;
                break;
            case 12:
                break;
            case 13:
                break;
            case 14:
                break;
            case 15:
                break;
            case 16:
                List list = (List) obj;
                break;
            case 17:
                break;
            case 18:
                List list2 = (List) obj;
                break;
            case 19:
                ((LineIndex) obj).getClass();
                break;
            case 20:
                invoke((SemanticsPropertyReceiver) obj);
                break;
            case 22:
                KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig = (KeyframesSpec.KeyframesSpecConfig) obj;
                keyframesSpecConfig.durationMillis = 1000;
                keyframesSpecConfig.at(0, Float.valueOf(1.0f));
                keyframesSpecConfig.at(499, Float.valueOf(1.0f));
                keyframesSpecConfig.at(500, Float.valueOf(0.0f));
                keyframesSpecConfig.at(999, Float.valueOf(0.0f));
                break;
            case 23:
                break;
            case 24:
                TextFieldPreparedSelection textFieldPreparedSelection = (TextFieldPreparedSelection) obj;
                switch (i) {
                    case 24:
                        textFieldPreparedSelection.moveCursorLeft();
                        break;
                    default:
                        textFieldPreparedSelection.moveCursorRight();
                        break;
                }
                break;
            case 25:
                TextFieldPreparedSelection textFieldPreparedSelection2 = (TextFieldPreparedSelection) obj;
                switch (i) {
                    case 24:
                        textFieldPreparedSelection2.moveCursorLeft();
                        break;
                    default:
                        textFieldPreparedSelection2.moveCursorRight();
                        break;
                }
                break;
        }
        return invoke((TextFieldPreparedSelection) obj);
    }

    public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        switch (this.$r8$classId) {
            case 7:
                ProgressBarRangeInfo progressBarRangeInfo = ProgressBarRangeInfo.Indeterminate;
                KProperty[] kPropertyArr = SemanticsPropertiesKt.$$delegatedProperties;
                SemanticsPropertyKey semanticsPropertyKey = SemanticsProperties.ProgressBarRangeInfo;
                KProperty kProperty = SemanticsPropertiesKt.$$delegatedProperties[1];
                semanticsPropertyKey.setValue(semanticsPropertyReceiver, progressBarRangeInfo);
                break;
            default:
                KProperty[] kPropertyArr2 = SemanticsPropertiesKt.$$delegatedProperties;
                ((SemanticsConfiguration) semanticsPropertyReceiver).set(SemanticsProperties.SelectableGroup, Unit.INSTANCE);
                break;
        }
    }
}
