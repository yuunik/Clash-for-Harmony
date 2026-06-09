package androidx.compose.ui.text.platform;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.State;
import androidx.core.app.ActivityCompat$1;
import androidx.emoji2.text.EmojiCompat;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class DefaultImpl {
    public State loadState;

    public DefaultImpl() {
        this.loadState = EmojiCompat.isConfigured() ? getFontLoadState() : null;
    }

    public final State getFontLoadState() {
        EmojiCompat emojiCompat = EmojiCompat.get();
        if (emojiCompat.getLoadState() == 1) {
            return new ImmutableBool(true);
        }
        ParcelableSnapshotMutableState parcelableSnapshotMutableStateMutableStateOf$default = _UtilKt.mutableStateOf$default(Boolean.FALSE);
        DefaultImpl$getFontLoadState$initCallback$1 defaultImpl$getFontLoadState$initCallback$1 = new DefaultImpl$getFontLoadState$initCallback$1(parcelableSnapshotMutableStateMutableStateOf$default, this);
        emojiCompat.mInitLock.writeLock().lock();
        try {
            if (emojiCompat.mLoadState == 1 || emojiCompat.mLoadState == 2) {
                emojiCompat.mMainHandler.post(new ActivityCompat$1(defaultImpl$getFontLoadState$initCallback$1, emojiCompat.mLoadState));
            } else {
                emojiCompat.mInitCallbacks.add(defaultImpl$getFontLoadState$initCallback$1);
            }
            return parcelableSnapshotMutableStateMutableStateOf$default;
        } finally {
            emojiCompat.mInitLock.writeLock().unlock();
        }
    }
}
