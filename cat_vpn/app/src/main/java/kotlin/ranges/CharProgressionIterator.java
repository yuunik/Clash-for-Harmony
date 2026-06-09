package kotlin.ranges;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.UnsignedKt;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: loaded from: classes.dex */
public final class CharProgressionIterator implements Iterator, KMappedMarker {
    public final int finalElement;
    public boolean hasNext;
    public int next;
    public final int step;

    public CharProgressionIterator(char c, char c2, int i) {
        this.step = i;
        this.finalElement = c2;
        boolean z = true;
        if (i <= 0 ? UnsignedKt.compare(c, c2) < 0 : UnsignedKt.compare(c, c2) > 0) {
            z = false;
        }
        this.hasNext = z;
        this.next = z ? c : c2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.hasNext;
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: next$kotlin$collections$CharIterator, reason: merged with bridge method [inline-methods] */
    public final Object next() {
        int i = this.next;
        if (i != this.finalElement) {
            this.next = this.step + i;
        } else {
            if (!this.hasNext) {
                throw new NoSuchElementException();
            }
            this.hasNext = false;
        }
        return Character.valueOf((char) i);
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ void remove() {
        remove$kotlin$collections$CharIterator();
        throw null;
    }

    public final void remove$kotlin$collections$CharIterator() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
