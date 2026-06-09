package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap;

import androidx.compose.ui.graphics.vector.VectorGroup;

/* JADX INFO: loaded from: classes.dex */
public final class TrieNodeMutableEntriesIterator extends TrieNodeBaseIterator {
    public final VectorGroup.AnonymousClass1 parentIterator;

    public TrieNodeMutableEntriesIterator(VectorGroup.AnonymousClass1 anonymousClass1) {
        this.parentIterator = anonymousClass1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.index + 2;
        this.index = i;
        Object[] objArr = this.buffer;
        return new MutableMapEntry(this.parentIterator, objArr[i - 2], objArr[i - 1]);
    }
}
