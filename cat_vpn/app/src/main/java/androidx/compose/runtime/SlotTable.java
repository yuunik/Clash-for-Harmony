package androidx.compose.runtime;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.UnsignedKt;
import kotlin.jvm.internal.markers.KMappedMarker;
import okio.Utf8;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class SlotTable implements Iterable, KMappedMarker {
    public int groupsSize;
    public int readers;
    public int slotsSize;
    public int version;
    public boolean writer;
    public int[] groups = new int[0];
    public Object[] slots = new Object[0];
    public ArrayList anchors = new ArrayList();

    public final Anchor anchor() {
        if (!(!this.writer)) {
            Utf8.composeRuntimeError("use active SlotWriter to create an anchor location instead ".toString());
            throw null;
        }
        int i = this.groupsSize;
        if (!(i > 0)) {
            throw new IllegalArgumentException("Parameter index is out of range".toString());
        }
        ArrayList arrayList = this.anchors;
        int iSearch = _UtilKt.search(arrayList, 0, i);
        if (iSearch >= 0) {
            return (Anchor) arrayList.get(iSearch);
        }
        Anchor anchor = new Anchor(0);
        arrayList.add(-(iSearch + 1), anchor);
        return anchor;
    }

    public final int anchorIndex(Anchor anchor) {
        if (!(!this.writer)) {
            Utf8.composeRuntimeError("Use active SlotWriter to determine anchor location instead".toString());
            throw null;
        }
        if (anchor.getValid()) {
            return anchor.location;
        }
        throw new IllegalArgumentException("Anchor refers to a group that was removed".toString());
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new GroupIterator(0, this.groupsSize, this);
    }

    public final SlotReader openReader() {
        if (this.writer) {
            throw new IllegalStateException("Cannot read while a writer is pending".toString());
        }
        this.readers++;
        return new SlotReader(this);
    }

    public final SlotWriter openWriter() {
        if (!(!this.writer)) {
            Utf8.composeRuntimeError("Cannot start a writer when another writer is pending".toString());
            throw null;
        }
        if (!(this.readers <= 0)) {
            Utf8.composeRuntimeError("Cannot start a writer when a reader is pending".toString());
            throw null;
        }
        this.writer = true;
        this.version++;
        return new SlotWriter(this);
    }

    public final boolean ownsAnchor(Anchor anchor) {
        if (!anchor.getValid()) {
            return false;
        }
        int iSearch = _UtilKt.search(this.anchors, anchor.location, this.groupsSize);
        return iSearch >= 0 && UnsignedKt.areEqual(this.anchors.get(iSearch), anchor);
    }
}
