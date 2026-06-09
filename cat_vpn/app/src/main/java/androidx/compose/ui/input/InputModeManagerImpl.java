package androidx.compose.ui.input;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class InputModeManagerImpl implements InputModeManager {
    public final ParcelableSnapshotMutableState inputMode$delegate;

    public InputModeManagerImpl(int i) {
        this.inputMode$delegate = _UtilKt.mutableStateOf$default(new InputMode(i));
    }
}
