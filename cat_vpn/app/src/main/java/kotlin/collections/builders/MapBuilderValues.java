package kotlin.collections.builders;

import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilderKeysIterator;
import java.util.Collection;
import java.util.Iterator;
import kotlin.UnsignedKt;
import kotlin.collections.AbstractMutableCollection;
import kotlin.collections.builders.MapBuilder;

/* JADX INFO: loaded from: classes.dex */
public final class MapBuilderValues extends AbstractMutableCollection {
    public final /* synthetic */ int $r8$classId = 1;
    public final Object backing;

    public MapBuilderValues(PersistentHashMapBuilder persistentHashMapBuilder) {
        this.backing = persistentHashMapBuilder;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection collection) {
        switch (this.$r8$classId) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                return super.addAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        Object obj = this.backing;
        switch (this.$r8$classId) {
            case 0:
                ((MapBuilder) obj).clear();
                break;
            default:
                ((PersistentHashMapBuilder) obj).clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        Object obj2 = this.backing;
        switch (this.$r8$classId) {
            case 0:
                return ((MapBuilder) obj2).containsValue(obj);
            default:
                return ((PersistentHashMapBuilder) obj2).containsValue(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean isEmpty() {
        switch (this.$r8$classId) {
            case 0:
                return ((MapBuilder) this.backing).isEmpty();
            default:
                return super.isEmpty();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        Object obj = this.backing;
        switch (this.$r8$classId) {
            case 0:
                MapBuilder mapBuilder = (MapBuilder) obj;
                mapBuilder.getClass();
                return new MapBuilder.KeysItr(mapBuilder, 2);
            default:
                return new PersistentHashMapBuilderKeysIterator(1, (PersistentHashMapBuilder) obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object obj) {
        int i;
        switch (this.$r8$classId) {
            case 0:
                MapBuilder mapBuilder = (MapBuilder) this.backing;
                mapBuilder.checkIsMutable$kotlin_stdlib();
                int i2 = mapBuilder.length;
                while (true) {
                    i = -1;
                    i2--;
                    if (i2 >= 0) {
                        if (mapBuilder.presenceArray[i2] >= 0 && UnsignedKt.areEqual(mapBuilder.valuesArray[i2], obj)) {
                            i = i2;
                        }
                    }
                }
                if (i < 0) {
                    return false;
                }
                mapBuilder.removeKeyAt(i);
                return true;
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection collection) {
        switch (this.$r8$classId) {
            case 0:
                ((MapBuilder) this.backing).checkIsMutable$kotlin_stdlib();
                break;
        }
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection collection) {
        switch (this.$r8$classId) {
            case 0:
                ((MapBuilder) this.backing).checkIsMutable$kotlin_stdlib();
                break;
        }
        return super.retainAll(collection);
    }

    public MapBuilderValues(MapBuilder mapBuilder) {
        this.backing = mapBuilder;
    }
}
