package androidx.compose.ui.text.input;

import android.view.inputmethod.InputMethodManager;
import androidx.compose.ui.text.TextRange;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.UnsignedKt;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class TextInputSession {
    public final PlatformTextInputService platformTextInputService;
    public final TextInputService textInputService;

    public TextInputSession(TextInputService textInputService, PlatformTextInputService platformTextInputService) {
        this.textInputService = textInputService;
        this.platformTextInputService = platformTextInputService;
    }

    public final boolean isOpen() {
        return UnsignedKt.areEqual((TextInputSession) this.textInputService._currentInputSession.get(), this);
    }

    public final void updateState(TextFieldValue textFieldValue, TextFieldValue textFieldValue2) {
        if (isOpen()) {
            TextInputServiceAndroid textInputServiceAndroid = (TextInputServiceAndroid) this.platformTextInputService;
            long j = textInputServiceAndroid.state.selection;
            long j2 = textFieldValue2.selection;
            boolean zM425equalsimpl0 = TextRange.m425equalsimpl0(j, j2);
            boolean z = true;
            TextRange textRange = textFieldValue2.composition;
            boolean z2 = (zM425equalsimpl0 && UnsignedKt.areEqual(textInputServiceAndroid.state.composition, textRange)) ? false : true;
            textInputServiceAndroid.state = textFieldValue2;
            ArrayList arrayList = textInputServiceAndroid.ics;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                RecordingInputConnection recordingInputConnection = (RecordingInputConnection) ((WeakReference) arrayList.get(i)).get();
                if (recordingInputConnection != null) {
                    recordingInputConnection.mTextFieldValue = textFieldValue2;
                }
            }
            boolean zAreEqual = UnsignedKt.areEqual(textFieldValue, textFieldValue2);
            InputMethodManagerImpl inputMethodManagerImpl = textInputServiceAndroid.inputMethodManager;
            if (zAreEqual) {
                if (z2) {
                    int iM430getMinimpl = TextRange.m430getMinimpl(j2);
                    int iM429getMaximpl = TextRange.m429getMaximpl(j2);
                    TextRange textRange2 = textInputServiceAndroid.state.composition;
                    int iM430getMinimpl2 = textRange2 != null ? TextRange.m430getMinimpl(textRange2.packedValue) : -1;
                    TextRange textRange3 = textInputServiceAndroid.state.composition;
                    ((InputMethodManager) inputMethodManagerImpl.imm$delegate.getValue()).updateSelection(inputMethodManagerImpl.view, iM430getMinimpl, iM429getMaximpl, iM430getMinimpl2, textRange3 != null ? TextRange.m429getMaximpl(textRange3.packedValue) : -1);
                    return;
                }
                return;
            }
            if (textFieldValue == null || (UnsignedKt.areEqual(textFieldValue.annotatedString.text, textFieldValue2.annotatedString.text) && (!TextRange.m425equalsimpl0(textFieldValue.selection, j2) || UnsignedKt.areEqual(textFieldValue.composition, textRange)))) {
                z = false;
            }
            if (z) {
                ((InputMethodManager) inputMethodManagerImpl.imm$delegate.getValue()).restartInput(inputMethodManagerImpl.view);
                return;
            }
            int size2 = arrayList.size();
            for (int i2 = 0; i2 < size2; i2++) {
                RecordingInputConnection recordingInputConnection2 = (RecordingInputConnection) ((WeakReference) arrayList.get(i2)).get();
                if (recordingInputConnection2 != null) {
                    TextFieldValue textFieldValue3 = textInputServiceAndroid.state;
                    if (recordingInputConnection2.isActive) {
                        recordingInputConnection2.mTextFieldValue = textFieldValue3;
                        if (recordingInputConnection2.extractedTextMonitorMode) {
                            ((InputMethodManager) inputMethodManagerImpl.imm$delegate.getValue()).updateExtractedText(inputMethodManagerImpl.view, recordingInputConnection2.currentExtractedTextRequestToken, _UtilKt.toExtractedText(textFieldValue3));
                        }
                        TextRange textRange4 = textFieldValue3.composition;
                        int iM430getMinimpl3 = textRange4 != null ? TextRange.m430getMinimpl(textRange4.packedValue) : -1;
                        int iM429getMaximpl2 = textRange4 != null ? TextRange.m429getMaximpl(textRange4.packedValue) : -1;
                        long j3 = textFieldValue3.selection;
                        ((InputMethodManager) inputMethodManagerImpl.imm$delegate.getValue()).updateSelection(inputMethodManagerImpl.view, TextRange.m430getMinimpl(j3), TextRange.m429getMaximpl(j3), iM430getMinimpl3, iM429getMaximpl2);
                    }
                }
            }
        }
    }
}
