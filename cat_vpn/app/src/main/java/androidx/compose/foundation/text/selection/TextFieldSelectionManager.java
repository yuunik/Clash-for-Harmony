package androidx.compose.foundation.text.selection;

import android.view.ActionMode;
import androidx.compose.foundation.text.HandleState;
import androidx.compose.foundation.text.TextFieldState;
import androidx.compose.foundation.text.TextLayoutResultProxy;
import androidx.compose.foundation.text.UndoManager;
import androidx.compose.foundation.text.ValidatingOffsetMappingKt;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.ui.ActualKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.focus.FocusProperties$exit$1;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.hapticfeedback.PlatformHapticFeedback;
import androidx.compose.ui.platform.AndroidClipboardManager;
import androidx.compose.ui.platform.AndroidTextToolbar;
import androidx.compose.ui.platform.ClipboardManager;
import androidx.compose.ui.platform.TextToolbar;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.VisualTransformation;
import kotlin.ResultKt;
import kotlin.UnsignedKt;
import kotlin.jvm.functions.Function1;
import okhttp3.TlsVersion;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class TextFieldSelectionManager {
    public ClipboardManager clipboardManager;
    public final ParcelableSnapshotMutableState currentDragPosition$delegate;
    public Integer dragBeginOffsetInText;
    public long dragBeginPosition;
    public long dragTotalDistance;
    public final ParcelableSnapshotMutableState draggingHandle$delegate;
    public final ParcelableSnapshotMutableState editable$delegate;
    public FocusRequester focusRequester;
    public HapticFeedback hapticFeedBack;
    public TextFieldValue oldValue;
    public TextFieldState state;
    public TextToolbar textToolbar;
    public final TextFieldSelectionManager$cursorDragObserver$1 touchSelectionObserver;
    public final UndoManager undoManager;
    public OffsetMapping offsetMapping = ValidatingOffsetMappingKt.ValidatingEmptyOffsetMappingIdentity;
    public Function1 onValueChange = FocusProperties$exit$1.INSTANCE$8;
    public final ParcelableSnapshotMutableState value$delegate = _UtilKt.mutableStateOf$default(new TextFieldValue((String) null, 0, 7));

    public TextFieldSelectionManager(UndoManager undoManager) {
        this.undoManager = undoManager;
        VisualTransformation.Companion.getClass();
        this.editable$delegate = _UtilKt.mutableStateOf$default(Boolean.TRUE);
        long j = Offset.Zero;
        this.dragBeginPosition = j;
        this.dragTotalDistance = j;
        this.draggingHandle$delegate = _UtilKt.mutableStateOf$default(null);
        this.currentDragPosition$delegate = _UtilKt.mutableStateOf$default(null);
        this.oldValue = new TextFieldValue((String) null, 0L, 7);
        this.touchSelectionObserver = new TextFieldSelectionManager$cursorDragObserver$1(this, 1);
        new TextFieldSelectionManager$mouseSelectionObserver$1(this);
    }

    public static final void access$updateSelection(TextFieldSelectionManager textFieldSelectionManager, TextFieldValue textFieldValue, int i, int i2, boolean z, SelectionAdjustment selectionAdjustment) {
        long jTextRange;
        TextLayoutResultProxy layoutResult;
        OffsetMapping offsetMapping = textFieldSelectionManager.offsetMapping;
        long j = textFieldValue.selection;
        int i3 = TextRange.$r8$clinit;
        int iOriginalToTransformed = offsetMapping.originalToTransformed((int) (j >> 32));
        OffsetMapping offsetMapping2 = textFieldSelectionManager.offsetMapping;
        long j2 = textFieldValue.selection;
        long jTextRange2 = UnsignedKt.TextRange(iOriginalToTransformed, offsetMapping2.originalToTransformed(TextRange.m427getEndimpl(j2)));
        TextFieldState textFieldState = textFieldSelectionManager.state;
        TextLayoutResult textLayoutResult = (textFieldState == null || (layoutResult = textFieldState.getLayoutResult()) == null) ? null : layoutResult.value;
        TextRange textRange = TextRange.m426getCollapsedimpl(jTextRange2) ? null : new TextRange(jTextRange2);
        if (textLayoutResult != null) {
            jTextRange = UnsignedKt.TextRange(i, i2);
            if (textRange != null || !UnsignedKt.areEqual(selectionAdjustment, Alignment.Companion.Character)) {
                jTextRange = ((TlsVersion.Companion) selectionAdjustment).m594adjustZXO7KMw(textLayoutResult, jTextRange, z, textRange);
            }
        } else {
            jTextRange = UnsignedKt.TextRange(0, 0);
        }
        long jTextRange3 = UnsignedKt.TextRange(textFieldSelectionManager.offsetMapping.transformedToOriginal((int) (jTextRange >> 32)), textFieldSelectionManager.offsetMapping.transformedToOriginal(TextRange.m427getEndimpl(jTextRange)));
        if (TextRange.m425equalsimpl0(jTextRange3, j2)) {
            return;
        }
        HapticFeedback hapticFeedback = textFieldSelectionManager.hapticFeedBack;
        if (hapticFeedback != null) {
            ((PlatformHapticFeedback) hapticFeedback).m324performHapticFeedbackCdsT49E();
        }
        textFieldSelectionManager.onValueChange.invoke(m94createTextFieldValueFDrldGo(textFieldValue.annotatedString, jTextRange3));
        TextFieldState textFieldState2 = textFieldSelectionManager.state;
        if (textFieldState2 != null) {
            textFieldState2.showSelectionHandleStart$delegate.setValue(Boolean.valueOf(ActualKt.isSelectionHandleInVisibleBound(textFieldSelectionManager, true)));
        }
        TextFieldState textFieldState3 = textFieldSelectionManager.state;
        if (textFieldState3 == null) {
            return;
        }
        textFieldState3.showSelectionHandleEnd$delegate.setValue(Boolean.valueOf(ActualKt.isSelectionHandleInVisibleBound(textFieldSelectionManager, false)));
    }

    /* JADX INFO: renamed from: createTextFieldValue-FDrldGo, reason: not valid java name */
    public static TextFieldValue m94createTextFieldValueFDrldGo(AnnotatedString annotatedString, long j) {
        return new TextFieldValue(annotatedString, j, (TextRange) null);
    }

    public final void copy$foundation_release(boolean z) {
        if (TextRange.m426getCollapsedimpl(getValue$foundation_release().selection)) {
            return;
        }
        ClipboardManager clipboardManager = this.clipboardManager;
        if (clipboardManager != null) {
            ((AndroidClipboardManager) clipboardManager).setText(ResultKt.getSelectedText(getValue$foundation_release()));
        }
        if (z) {
            int iM429getMaximpl = TextRange.m429getMaximpl(getValue$foundation_release().selection);
            this.onValueChange.invoke(m94createTextFieldValueFDrldGo(getValue$foundation_release().annotatedString, UnsignedKt.TextRange(iM429getMaximpl, iM429getMaximpl)));
            setHandleState(HandleState.None);
        }
    }

    public final void cut$foundation_release() {
        if (TextRange.m426getCollapsedimpl(getValue$foundation_release().selection)) {
            return;
        }
        ClipboardManager clipboardManager = this.clipboardManager;
        if (clipboardManager != null) {
            ((AndroidClipboardManager) clipboardManager).setText(ResultKt.getSelectedText(getValue$foundation_release()));
        }
        AnnotatedString textBeforeSelection = ResultKt.getTextBeforeSelection(getValue$foundation_release(), getValue$foundation_release().annotatedString.text.length());
        AnnotatedString textAfterSelection = ResultKt.getTextAfterSelection(getValue$foundation_release(), getValue$foundation_release().annotatedString.text.length());
        AnnotatedString.Builder builder = new AnnotatedString.Builder(textBeforeSelection);
        builder.append(textAfterSelection);
        AnnotatedString annotatedString = builder.toAnnotatedString();
        int iM430getMinimpl = TextRange.m430getMinimpl(getValue$foundation_release().selection);
        this.onValueChange.invoke(m94createTextFieldValueFDrldGo(annotatedString, UnsignedKt.TextRange(iM430getMinimpl, iM430getMinimpl)));
        setHandleState(HandleState.None);
        UndoManager undoManager = this.undoManager;
        if (undoManager != null) {
            undoManager.forceNextSnapshot = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005c  */
    /* JADX INFO: renamed from: deselect-_kEHs6E$foundation_release, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m95deselect_kEHs6E$foundation_release(androidx.compose.ui.geometry.Offset r7) {
        /*
            r6 = this;
            androidx.compose.ui.text.input.TextFieldValue r0 = r6.getValue$foundation_release()
            long r0 = r0.selection
            boolean r0 = androidx.compose.ui.text.TextRange.m426getCollapsedimpl(r0)
            r1 = 1
            if (r0 != 0) goto L45
            androidx.compose.foundation.text.TextFieldState r0 = r6.state
            r2 = 0
            if (r0 == 0) goto L17
            androidx.compose.foundation.text.TextLayoutResultProxy r0 = r0.getLayoutResult()
            goto L18
        L17:
            r0 = r2
        L18:
            if (r7 == 0) goto L29
            if (r0 == 0) goto L29
            androidx.compose.ui.text.input.OffsetMapping r3 = r6.offsetMapping
            long r4 = r7.packedValue
            int r0 = r0.m90getOffsetForPosition3MmeM6k(r4, r1)
            int r0 = r3.transformedToOriginal(r0)
            goto L33
        L29:
            androidx.compose.ui.text.input.TextFieldValue r0 = r6.getValue$foundation_release()
            long r3 = r0.selection
            int r0 = androidx.compose.ui.text.TextRange.m429getMaximpl(r3)
        L33:
            androidx.compose.ui.text.input.TextFieldValue r3 = r6.getValue$foundation_release()
            long r4 = kotlin.UnsignedKt.TextRange(r0, r0)
            r0 = 5
            androidx.compose.ui.text.input.TextFieldValue r0 = androidx.compose.ui.text.input.TextFieldValue.m438copy3r_uNRQ$default(r3, r2, r4, r0)
            kotlin.jvm.functions.Function1 r2 = r6.onValueChange
            r2.invoke(r0)
        L45:
            if (r7 == 0) goto L5c
            androidx.compose.ui.text.input.TextFieldValue r7 = r6.getValue$foundation_release()
            androidx.compose.ui.text.AnnotatedString r7 = r7.annotatedString
            java.lang.String r7 = r7.text
            int r7 = r7.length()
            if (r7 <= 0) goto L56
            goto L57
        L56:
            r1 = 0
        L57:
            if (r1 == 0) goto L5c
            androidx.compose.foundation.text.HandleState r7 = androidx.compose.foundation.text.HandleState.Cursor
            goto L5e
        L5c:
            androidx.compose.foundation.text.HandleState r7 = androidx.compose.foundation.text.HandleState.None
        L5e:
            r6.setHandleState(r7)
            r6.hideSelectionToolbar$foundation_release()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.TextFieldSelectionManager.m95deselect_kEHs6E$foundation_release(androidx.compose.ui.geometry.Offset):void");
    }

    public final void enterSelectionMode$foundation_release() {
        FocusRequester focusRequester;
        TextFieldState textFieldState = this.state;
        if (((textFieldState == null || textFieldState.getHasFocus()) ? false : true) && (focusRequester = this.focusRequester) != null) {
            focusRequester.findFocusTarget$ui_release(FocusProperties$exit$1.INSTANCE$18);
        }
        this.oldValue = getValue$foundation_release();
        TextFieldState textFieldState2 = this.state;
        if (textFieldState2 != null) {
            textFieldState2.showFloatingToolbar = true;
        }
        setHandleState(HandleState.Selection);
    }

    /* JADX INFO: renamed from: getHandlePosition-tuRUvjQ$foundation_release, reason: not valid java name */
    public final long m96getHandlePositiontuRUvjQ$foundation_release(boolean z) {
        int iM427getEndimpl;
        TextFieldValue value$foundation_release = getValue$foundation_release();
        if (z) {
            long j = value$foundation_release.selection;
            int i = TextRange.$r8$clinit;
            iM427getEndimpl = (int) (j >> 32);
        } else {
            iM427getEndimpl = TextRange.m427getEndimpl(value$foundation_release.selection);
        }
        TextFieldState textFieldState = this.state;
        TextLayoutResultProxy layoutResult = textFieldState != null ? textFieldState.getLayoutResult() : null;
        int iOriginalToTransformed = this.offsetMapping.originalToTransformed(iM427getEndimpl);
        boolean zM431getReversedimpl = TextRange.m431getReversedimpl(getValue$foundation_release().selection);
        TextLayoutResult textLayoutResult = layoutResult.value;
        return ActualKt.Offset(ResultKt.getHorizontalPosition(textLayoutResult, iOriginalToTransformed, z, zM431getReversedimpl), textLayoutResult.getLineBottom(textLayoutResult.getLineForOffset(iOriginalToTransformed)));
    }

    public final TextFieldValue getValue$foundation_release() {
        return (TextFieldValue) this.value$delegate.getValue();
    }

    public final void hideSelectionToolbar$foundation_release() {
        TextToolbar textToolbar = this.textToolbar;
        if ((textToolbar != null ? ((AndroidTextToolbar) textToolbar).status : 0) != 1 || textToolbar == null) {
            return;
        }
        AndroidTextToolbar androidTextToolbar = (AndroidTextToolbar) textToolbar;
        androidTextToolbar.status = 2;
        ActionMode actionMode = androidTextToolbar.actionMode;
        if (actionMode != null) {
            actionMode.finish();
        }
        androidTextToolbar.actionMode = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x011c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void paste$foundation_release() {
        /*
            Method dump skipped, instruction units count: 692
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.TextFieldSelectionManager.paste$foundation_release():void");
    }

    public final void setHandleState(HandleState handleState) {
        TextFieldState textFieldState = this.state;
        if (textFieldState != null) {
            textFieldState.handleState$delegate.setValue(handleState);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0176  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void showSelectionToolbar$foundation_release() {
        /*
            Method dump skipped, instruction units count: 421
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.TextFieldSelectionManager.showSelectionToolbar$foundation_release():void");
    }
}
