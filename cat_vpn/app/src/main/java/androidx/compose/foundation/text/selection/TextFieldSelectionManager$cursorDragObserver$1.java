package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.TextDragObserver;
import androidx.compose.foundation.text.TextFieldState;
import androidx.compose.foundation.text.TextLayoutResultProxy;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.hapticfeedback.PlatformHapticFeedback;
import androidx.compose.ui.platform.AndroidTextToolbar;
import androidx.compose.ui.platform.TextToolbar;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import kotlin.UnsignedKt;

/* JADX INFO: loaded from: classes.dex */
public final class TextFieldSelectionManager$cursorDragObserver$1 implements TextDragObserver {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ TextFieldSelectionManager this$0;

    public /* synthetic */ TextFieldSelectionManager$cursorDragObserver$1(TextFieldSelectionManager textFieldSelectionManager, int i) {
        this.$r8$classId = i;
        this.this$0 = textFieldSelectionManager;
    }

    @Override // androidx.compose.foundation.text.TextDragObserver
    public final void onCancel() {
    }

    @Override // androidx.compose.foundation.text.TextDragObserver
    /* JADX INFO: renamed from: onDown-k-4lQ0M */
    public final void mo85onDownk4lQ0M() {
        switch (this.$r8$classId) {
            case 0:
                Handle handle = Handle.Cursor;
                TextFieldSelectionManager textFieldSelectionManager = this.this$0;
                textFieldSelectionManager.draggingHandle$delegate.setValue(handle);
                textFieldSelectionManager.currentDragPosition$delegate.setValue(new Offset(SelectionHandlesKt.m92getAdjustedCoordinatesk4lQ0M(textFieldSelectionManager.m96getHandlePositiontuRUvjQ$foundation_release(true))));
                break;
        }
    }

    @Override // androidx.compose.foundation.text.TextDragObserver
    /* JADX INFO: renamed from: onDrag-k-4lQ0M */
    public final void mo86onDragk4lQ0M(long j) {
        TextLayoutResultProxy layoutResult;
        TextLayoutResultProxy layoutResult2;
        TextLayoutResult textLayoutResult;
        int i = this.$r8$classId;
        TextFieldSelectionManager textFieldSelectionManager = this.this$0;
        switch (i) {
            case 0:
                textFieldSelectionManager.dragTotalDistance = Offset.m206plusMKHz9U(textFieldSelectionManager.dragTotalDistance, j);
                TextFieldState textFieldState = textFieldSelectionManager.state;
                if (textFieldState != null && (layoutResult2 = textFieldState.getLayoutResult()) != null && (textLayoutResult = layoutResult2.value) != null) {
                    Offset offset = new Offset(Offset.m206plusMKHz9U(textFieldSelectionManager.dragBeginPosition, textFieldSelectionManager.dragTotalDistance));
                    ParcelableSnapshotMutableState parcelableSnapshotMutableState = textFieldSelectionManager.currentDragPosition$delegate;
                    parcelableSnapshotMutableState.setValue(offset);
                    int iTransformedToOriginal = textFieldSelectionManager.offsetMapping.transformedToOriginal(textLayoutResult.m423getOffsetForPositionk4lQ0M(((Offset) parcelableSnapshotMutableState.getValue()).packedValue));
                    long jTextRange = UnsignedKt.TextRange(iTransformedToOriginal, iTransformedToOriginal);
                    if (!TextRange.m425equalsimpl0(jTextRange, textFieldSelectionManager.getValue$foundation_release().selection)) {
                        HapticFeedback hapticFeedback = textFieldSelectionManager.hapticFeedBack;
                        if (hapticFeedback != null) {
                            ((PlatformHapticFeedback) hapticFeedback).m324performHapticFeedbackCdsT49E();
                        }
                        textFieldSelectionManager.onValueChange.invoke(TextFieldSelectionManager.m94createTextFieldValueFDrldGo(textFieldSelectionManager.getValue$foundation_release().annotatedString, jTextRange));
                        break;
                    }
                }
                break;
            default:
                if (!(textFieldSelectionManager.getValue$foundation_release().annotatedString.text.length() == 0)) {
                    textFieldSelectionManager.dragTotalDistance = Offset.m206plusMKHz9U(textFieldSelectionManager.dragTotalDistance, j);
                    TextFieldState textFieldState2 = textFieldSelectionManager.state;
                    if (textFieldState2 != null && (layoutResult = textFieldState2.getLayoutResult()) != null) {
                        Offset offset2 = new Offset(Offset.m206plusMKHz9U(textFieldSelectionManager.dragBeginPosition, textFieldSelectionManager.dragTotalDistance));
                        ParcelableSnapshotMutableState parcelableSnapshotMutableState2 = textFieldSelectionManager.currentDragPosition$delegate;
                        parcelableSnapshotMutableState2.setValue(offset2);
                        Integer num = textFieldSelectionManager.dragBeginOffsetInText;
                        TextFieldSelectionManager.access$updateSelection(textFieldSelectionManager, textFieldSelectionManager.getValue$foundation_release(), num != null ? num.intValue() : layoutResult.m90getOffsetForPosition3MmeM6k(textFieldSelectionManager.dragBeginPosition, false), layoutResult.m90getOffsetForPosition3MmeM6k(((Offset) parcelableSnapshotMutableState2.getValue()).packedValue, false), false, Alignment.Companion.Word);
                    }
                    TextFieldState textFieldState3 = textFieldSelectionManager.state;
                    if (textFieldState3 != null) {
                        textFieldState3.showFloatingToolbar = false;
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x007b  */
    @Override // androidx.compose.foundation.text.TextDragObserver
    /* JADX INFO: renamed from: onStart-k-4lQ0M */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void mo87onStartk4lQ0M(long r10) {
        /*
            Method dump skipped, instruction units count: 282
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.TextFieldSelectionManager$cursorDragObserver$1.mo87onStartk4lQ0M(long):void");
    }

    @Override // androidx.compose.foundation.text.TextDragObserver
    public final void onStop() {
        int i = this.$r8$classId;
        TextFieldSelectionManager textFieldSelectionManager = this.this$0;
        switch (i) {
            case 0:
                textFieldSelectionManager.draggingHandle$delegate.setValue(null);
                textFieldSelectionManager.currentDragPosition$delegate.setValue(null);
                break;
            default:
                textFieldSelectionManager.draggingHandle$delegate.setValue(null);
                textFieldSelectionManager.currentDragPosition$delegate.setValue(null);
                TextFieldState textFieldState = textFieldSelectionManager.state;
                if (textFieldState != null) {
                    textFieldState.showFloatingToolbar = true;
                }
                TextToolbar textToolbar = textFieldSelectionManager.textToolbar;
                if ((textToolbar != null ? ((AndroidTextToolbar) textToolbar).status : 0) == 2) {
                    textFieldSelectionManager.showSelectionToolbar$foundation_release();
                }
                textFieldSelectionManager.dragBeginOffsetInText = null;
                break;
        }
    }

    @Override // androidx.compose.foundation.text.TextDragObserver
    public final void onUp() {
        switch (this.$r8$classId) {
            case 0:
                TextFieldSelectionManager textFieldSelectionManager = this.this$0;
                textFieldSelectionManager.draggingHandle$delegate.setValue(null);
                textFieldSelectionManager.currentDragPosition$delegate.setValue(null);
                break;
        }
    }
}
