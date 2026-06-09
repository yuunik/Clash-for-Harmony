package _COROUTINE;

import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.AndroidWindowInsets;
import androidx.compose.foundation.layout.InsetsValues;
import androidx.compose.foundation.layout.ValueInsets;
import androidx.compose.foundation.layout.WindowInsetsHolder;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.foundation.text.TextDelegate;
import androidx.compose.foundation.text.TextFieldDelegateKt;
import androidx.compose.foundation.text.TextFieldScrollerPosition;
import androidx.compose.foundation.text.TextFieldState$onValueChange$1;
import androidx.compose.runtime.saveable.SaverKt$Saver$1;
import androidx.compose.ui.ActualKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.input.EditProcessor;
import androidx.compose.ui.text.input.ImeOptions;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.text.input.PlatformTextInputPluginRegistryImpl;
import androidx.compose.ui.text.input.PlatformTextInputService;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.TextInputService;
import androidx.compose.ui.text.input.TextInputServiceAndroid;
import androidx.compose.ui.text.input.TextInputSession;
import androidx.compose.ui.unit.IntSize;
import com.github.kr328.clash.app.api.client.Http;
import java.util.WeakHashMap;
import kotlin.ResultKt;
import kotlin.jvm.internal.Ref$ObjectRef;
import okio.Utf8;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class ArtificialStackFrames {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ArtificialStackFrames(int i) {
        this.$r8$classId = i;
    }

    public static final AndroidWindowInsets access$systemInsets(int i, String str) {
        WeakHashMap weakHashMap = WindowInsetsHolder.viewMap;
        return new AndroidWindowInsets(str, i);
    }

    public static final ValueInsets access$valueInsetsIgnoringVisibility(int i, String str) {
        WeakHashMap weakHashMap = WindowInsetsHolder.viewMap;
        return new ValueInsets(new InsetsValues(0, 0, 0, 0), str);
    }

    public static void notifyFocusedRect$foundation_release(TextFieldValue textFieldValue, TextDelegate textDelegate, TextLayoutResult textLayoutResult, LayoutCoordinates layoutCoordinates, TextInputSession textInputSession, boolean z, OffsetMapping offsetMapping) {
        Rect boundingBox;
        android.graphics.Rect rect;
        if (z) {
            int iOriginalToTransformed = offsetMapping.originalToTransformed(TextRange.m429getMaximpl(textFieldValue.selection));
            if (iOriginalToTransformed < textLayoutResult.layoutInput.text.length()) {
                boundingBox = textLayoutResult.getBoundingBox(iOriginalToTransformed);
            } else if (iOriginalToTransformed != 0) {
                iOriginalToTransformed--;
                boundingBox = textLayoutResult.getBoundingBox(iOriginalToTransformed);
            } else {
                boundingBox = new Rect(0.0f, 0.0f, 1.0f, IntSize.m468getHeightimpl(TextFieldDelegateKt.computeSizeForDefaultText(textDelegate.style, textDelegate.density, textDelegate.fontFamilyResolver, TextFieldDelegateKt.EmptyTextReplacement, 1)));
            }
            float f = boundingBox.left;
            float f2 = boundingBox.top;
            long jMo337localToRootMKHz9U = layoutCoordinates.mo337localToRootMKHz9U(ActualKt.Offset(f, f2));
            Rect rectM627Recttz77jQw = Utf8.m627Recttz77jQw(ActualKt.Offset(Offset.m203getXimpl(jMo337localToRootMKHz9U), Offset.m204getYimpl(jMo337localToRootMKHz9U)), _UtilKt.Size(boundingBox.right - boundingBox.left, boundingBox.bottom - f2));
            if (textInputSession.isOpen()) {
                TextInputServiceAndroid textInputServiceAndroid = (TextInputServiceAndroid) textInputSession.platformTextInputService;
                textInputServiceAndroid.getClass();
                textInputServiceAndroid.focusedRect = new android.graphics.Rect(ResultKt.roundToInt(rectM627Recttz77jQw.left), ResultKt.roundToInt(rectM627Recttz77jQw.top), ResultKt.roundToInt(rectM627Recttz77jQw.right), ResultKt.roundToInt(rectM627Recttz77jQw.bottom));
                if (!textInputServiceAndroid.ics.isEmpty() || (rect = textInputServiceAndroid.focusedRect) == null) {
                    return;
                }
                textInputServiceAndroid.view.requestRectangleOnScreen(new android.graphics.Rect(rect));
            }
        }
    }

    public static TextInputSession restartInput$foundation_release(TextInputService textInputService, TextFieldValue textFieldValue, EditProcessor editProcessor, ImeOptions imeOptions, TextFieldState$onValueChange$1 textFieldState$onValueChange$1, TextFieldState$onValueChange$1 textFieldState$onValueChange$12) {
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        Http.AnonymousClass3.AnonymousClass2 anonymousClass2 = new Http.AnonymousClass3.AnonymousClass2(editProcessor, textFieldState$onValueChange$1, ref$ObjectRef, 8);
        PlatformTextInputService platformTextInputService = textInputService.platformTextInputService;
        TextInputServiceAndroid textInputServiceAndroid = (TextInputServiceAndroid) platformTextInputService;
        PlatformTextInputPluginRegistryImpl.AdapterInput adapterInput = textInputServiceAndroid.platformTextInput;
        if (adapterInput != null) {
            adapterInput.this$0.focusedPlugin = adapterInput.plugin;
        }
        textInputServiceAndroid.state = textFieldValue;
        textInputServiceAndroid.imeOptions = imeOptions;
        textInputServiceAndroid.onEditCommand = anonymousClass2;
        textInputServiceAndroid.onImeActionPerformed = textFieldState$onValueChange$12;
        textInputServiceAndroid.sendInputCommand(TextInputServiceAndroid.TextInputCommand.StartInput);
        TextInputSession textInputSession = new TextInputSession(textInputService, platformTextInputService);
        textInputService._currentInputSession.set(textInputSession);
        ref$ObjectRef.element = textInputSession;
        return textInputSession;
    }

    public final SaverKt$Saver$1 getSaver() {
        switch (this.$r8$classId) {
            case 8:
                return ScrollState.Saver;
            case 13:
                return LazyListState.Saver;
            case 14:
                return LazyGridState.Saver;
            default:
                return TextFieldScrollerPosition.Saver;
        }
    }

    public final String toString() {
        switch (this.$r8$classId) {
            case 28:
                return "Empty";
            default:
                return super.toString();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ArtificialStackFrames(int i, int i2) {
        this(29);
        this.$r8$classId = i;
        switch (i) {
            case 2:
                this(2);
                break;
            case 3:
                this(3);
                break;
            case 4:
                this(4);
                break;
            case 5:
                this(5);
                break;
            case 6:
                this(6);
                break;
            case 7:
                this(7);
                break;
            case 8:
                this(8);
                break;
            case 9:
                this(9);
                break;
            case 10:
                this(10);
                break;
            case 11:
                this(11);
                break;
            case 12:
                this(12);
                break;
            case 13:
                this(13);
                break;
            case 14:
                this(14);
                break;
            case 15:
                this(15);
                break;
            case 16:
                this(16);
                break;
            case 17:
                this(17);
                break;
            case 18:
                this(18);
                break;
            case 19:
                this(19);
                break;
            case 20:
                this(20);
                break;
            case 21:
                this(21);
                break;
            case 22:
                this(22);
                break;
            case 23:
                this(23);
                break;
            case 24:
                this(24);
                break;
            case 25:
                this(25);
                break;
            case 26:
                this(26);
                break;
            case 27:
                this(27);
                break;
            case 28:
            default:
                this(1);
                break;
            case 29:
                break;
        }
    }
}
