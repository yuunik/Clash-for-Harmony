package androidx.compose.ui.focus;

import androidx.startup.StartupException;

/* JADX INFO: loaded from: classes.dex */
public enum FocusStateImpl implements FocusState {
    Active,
    ActiveParent,
    Captured,
    Inactive;

    public final boolean isFocused() {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return true;
        }
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                return true;
            }
            if (iOrdinal != 3) {
                throw new StartupException();
            }
        }
        return false;
    }
}
