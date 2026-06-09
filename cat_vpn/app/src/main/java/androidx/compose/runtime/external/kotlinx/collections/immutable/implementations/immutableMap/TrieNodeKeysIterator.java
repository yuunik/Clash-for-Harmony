package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap;

/* JADX INFO: loaded from: classes.dex */
public final class TrieNodeKeysIterator extends TrieNodeBaseIterator {
    public final /* synthetic */ int $r8$classId;

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.$r8$classId) {
            case 0:
                int i = this.index + 2;
                this.index = i;
                return this.buffer[i - 2];
            case 1:
                int i2 = this.index + 2;
                this.index = i2;
                Object[] objArr = this.buffer;
                return new MapEntry(objArr[i2 - 2], objArr[i2 - 1]);
            default:
                int i3 = this.index + 2;
                this.index = i3;
                return this.buffer[i3 - 1];
        }
    }
}
