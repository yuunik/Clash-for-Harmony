package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap;

/* JADX INFO: loaded from: classes.dex */
public final class PersistentHashMapKeysIterator extends PersistentHashMapBaseIterator {
    /* JADX WARN: Illegal instructions before constructor call */
    public PersistentHashMapKeysIterator(TrieNode trieNode, int i) {
        int i2 = 0;
        if (i == 1) {
            TrieNodeBaseIterator[] trieNodeBaseIteratorArr = new TrieNodeBaseIterator[8];
            while (i2 < 8) {
                trieNodeBaseIteratorArr[i2] = new TrieNodeKeysIterator(1);
                i2++;
            }
            super(trieNode, trieNodeBaseIteratorArr);
            return;
        }
        if (i == 2) {
            TrieNodeBaseIterator[] trieNodeBaseIteratorArr2 = new TrieNodeBaseIterator[8];
            while (i2 < 8) {
                trieNodeBaseIteratorArr2[i2] = new TrieNodeKeysIterator(2);
                i2++;
            }
            super(trieNode, trieNodeBaseIteratorArr2);
            return;
        }
        TrieNodeBaseIterator[] trieNodeBaseIteratorArr3 = new TrieNodeBaseIterator[8];
        for (int i3 = 0; i3 < 8; i3++) {
            trieNodeBaseIteratorArr3[i3] = new TrieNodeKeysIterator(0);
        }
        super(trieNode, trieNodeBaseIteratorArr3);
    }
}
