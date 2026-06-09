package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.Handle;
import androidx.compose.ui.geometry.Offset;

/* JADX INFO: loaded from: classes.dex */
public final class SelectionHandleInfo {
    public final Handle handle;
    public final long position;

    public SelectionHandleInfo(Handle handle, long j) {
        this.handle = handle;
        this.position = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SelectionHandleInfo)) {
            return false;
        }
        SelectionHandleInfo selectionHandleInfo = (SelectionHandleInfo) obj;
        return this.handle == selectionHandleInfo.handle && Offset.m201equalsimpl0(this.position, selectionHandleInfo.position);
    }

    public final int hashCode() {
        int iHashCode = this.handle.hashCode() * 31;
        int i = Offset.$r8$clinit;
        return Long.hashCode(this.position) + iHashCode;
    }

    public final String toString() {
        return "SelectionHandleInfo(handle=" + this.handle + ", position=" + ((Object) Offset.m208toStringimpl(this.position)) + ')';
    }
}
