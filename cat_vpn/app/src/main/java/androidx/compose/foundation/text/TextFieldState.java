package androidx.compose.foundation.text;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.RecomposeScope;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.ui.focus.FocusProperties$exit$1;
import androidx.compose.ui.graphics.AndroidPaint;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.input.EditProcessor;
import androidx.compose.ui.text.input.TextInputSession;
import androidx.compose.ui.unit.Dp;
import kotlin.jvm.functions.Function1;
import net.lingala.zip4j.util.RawIO;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class TextFieldState {
    public final ParcelableSnapshotMutableState handleState$delegate;
    public final ParcelableSnapshotMutableState hasFocus$delegate;
    public TextInputSession inputSession;
    public boolean isLayoutResultStale;
    public final RawIO keyboardActionRunner;
    public LayoutCoordinates layoutCoordinates;
    public final ParcelableSnapshotMutableState layoutResultState;
    public final ParcelableSnapshotMutableState minHeightForSingleLineField$delegate;
    public final TextFieldState$onValueChange$1 onImeActionPerformed;
    public final TextFieldState$onValueChange$1 onValueChange;
    public Function1 onValueChangeOriginal;
    public final EditProcessor processor = new EditProcessor();
    public final RecomposeScope recomposeScope;
    public final AndroidPaint selectionPaint;
    public final ParcelableSnapshotMutableState showCursorHandle$delegate;
    public boolean showFloatingToolbar;
    public final ParcelableSnapshotMutableState showSelectionHandleEnd$delegate;
    public final ParcelableSnapshotMutableState showSelectionHandleStart$delegate;
    public TextDelegate textDelegate;
    public AnnotatedString untransformedText;

    public TextFieldState(TextDelegate textDelegate, RecomposeScopeImpl recomposeScopeImpl) {
        this.textDelegate = textDelegate;
        this.recomposeScope = recomposeScopeImpl;
        Boolean bool = Boolean.FALSE;
        this.hasFocus$delegate = _UtilKt.mutableStateOf$default(bool);
        this.minHeightForSingleLineField$delegate = _UtilKt.mutableStateOf$default(new Dp(0));
        this.layoutResultState = _UtilKt.mutableStateOf$default(null);
        this.handleState$delegate = _UtilKt.mutableStateOf$default(HandleState.None);
        this.showSelectionHandleStart$delegate = _UtilKt.mutableStateOf$default(bool);
        this.showSelectionHandleEnd$delegate = _UtilKt.mutableStateOf$default(bool);
        this.showCursorHandle$delegate = _UtilKt.mutableStateOf$default(bool);
        this.isLayoutResultStale = true;
        this.keyboardActionRunner = new RawIO(1);
        this.onValueChangeOriginal = FocusProperties$exit$1.INSTANCE$4;
        this.onValueChange = new TextFieldState$onValueChange$1(this, 0);
        this.onImeActionPerformed = new TextFieldState$onValueChange$1(this, 4);
        this.selectionPaint = Matrix.Paint();
    }

    public final HandleState getHandleState() {
        return (HandleState) this.handleState$delegate.getValue();
    }

    public final boolean getHasFocus() {
        return ((Boolean) this.hasFocus$delegate.getValue()).booleanValue();
    }

    public final TextLayoutResultProxy getLayoutResult() {
        return (TextLayoutResultProxy) this.layoutResultState.getValue();
    }
}
