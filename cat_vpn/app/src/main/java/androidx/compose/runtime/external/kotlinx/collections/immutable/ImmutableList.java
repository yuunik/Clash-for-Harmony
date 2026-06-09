package androidx.compose.runtime.external.kotlinx.collections.immutable;

import java.util.Collection;
import java.util.List;
import kotlin.ResultKt;
import kotlin.collections.AbstractCollection;
import kotlin.collections.AbstractList;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: loaded from: classes.dex */
public interface ImmutableList extends List, Collection, KMappedMarker {

    public final class SubList extends AbstractList implements ImmutableList {
        public final int _size;
        public final int fromIndex;
        public final ImmutableList source;

        /* JADX WARN: Multi-variable type inference failed */
        public SubList(ImmutableList immutableList, int i, int i2) {
            this.source = immutableList;
            this.fromIndex = i;
            ResultKt.checkRangeIndexes$runtime_release(i, i2, ((AbstractCollection) immutableList).getSize());
            this._size = i2 - i;
        }

        @Override // java.util.List
        public final Object get(int i) {
            ResultKt.checkElementIndex$runtime_release(i, this._size);
            return this.source.get(this.fromIndex + i);
        }

        @Override // kotlin.collections.AbstractCollection
        public final int getSize() {
            return this._size;
        }

        @Override // kotlin.collections.AbstractList, java.util.List
        public final List subList(int i, int i2) {
            ResultKt.checkRangeIndexes$runtime_release(i, i2, this._size);
            int i3 = this.fromIndex;
            return new SubList(this.source, i + i3, i3 + i2);
        }
    }
}
