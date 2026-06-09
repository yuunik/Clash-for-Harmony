package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap;

/* JADX INFO: loaded from: classes.dex */
public final class PersistentHashMapBuilderKeysIterator extends PersistentHashMapBuilderBaseIterator {
    /* JADX WARN: Illegal instructions before constructor call */
    public PersistentHashMapBuilderKeysIterator(int i, PersistentHashMapBuilder persistentHashMapBuilder) {
        if (i == 1) {
            TrieNodeBaseIterator[] trieNodeBaseIteratorArr = new TrieNodeBaseIterator[8];
            for (int i2 = 0; i2 < 8; i2++) {
                trieNodeBaseIteratorArr[i2] = new TrieNodeKeysIterator(2);
            }
            super(persistentHashMapBuilder, trieNodeBaseIteratorArr);
            return;
        }
        TrieNodeBaseIterator[] trieNodeBaseIteratorArr2 = new TrieNodeBaseIterator[8];
        for (int i3 = 0; i3 < 8; i3++) {
            trieNodeBaseIteratorArr2[i3] = new TrieNodeKeysIterator(0);
        }
        super(persistentHashMapBuilder, trieNodeBaseIteratorArr2);
    }
}
