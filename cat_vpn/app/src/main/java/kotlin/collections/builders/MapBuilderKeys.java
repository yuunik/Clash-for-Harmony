package kotlin.collections.builders;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kotlin.UnsignedKt;
import kotlin.collections.AbstractMutableSet;
import kotlin.collections.builders.MapBuilder;

/* JADX INFO: loaded from: classes.dex */
public final class MapBuilderKeys extends AbstractMutableSet {
    public final /* synthetic */ int $r8$classId;
    public final MapBuilder backing;

    public MapBuilderKeys(MapBuilder mapBuilder, int i) {
        this.$r8$classId = i;
        if (i != 1) {
            this.backing = mapBuilder;
        } else {
            this.backing = mapBuilder;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        switch (this.$r8$classId) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        int i = this.$r8$classId;
        MapBuilder mapBuilder = this.backing;
        switch (i) {
            case 0:
                mapBuilder.clear();
                break;
            default:
                mapBuilder.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return this.backing.containsKey(obj);
            default:
                return contains$kotlin$collections$builders$AbstractMapBuilderEntrySet(obj);
        }
    }

    public final boolean contains$kotlin$collections$builders$AbstractMapBuilderEntrySet(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        MapBuilder mapBuilder = this.backing;
        mapBuilder.getClass();
        int iFindKey = mapBuilder.findKey(entry.getKey());
        if (iFindKey < 0) {
            return false;
        }
        return UnsignedKt.areEqual(mapBuilder.valuesArray[iFindKey], entry.getValue());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        switch (this.$r8$classId) {
            case 1:
                return this.backing.containsAllEntries$kotlin_stdlib(collection);
            default:
                return super.containsAll(collection);
        }
    }

    @Override // kotlin.collections.AbstractMutableSet
    public final int getSize() {
        int i = this.$r8$classId;
        MapBuilder mapBuilder = this.backing;
        switch (i) {
        }
        return mapBuilder.size;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        int i = this.$r8$classId;
        MapBuilder mapBuilder = this.backing;
        switch (i) {
        }
        return mapBuilder.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        int i = this.$r8$classId;
        MapBuilder mapBuilder = this.backing;
        switch (i) {
            case 0:
                mapBuilder.getClass();
                return new MapBuilder.KeysItr(mapBuilder, 0);
            default:
                mapBuilder.getClass();
                return new MapBuilder.KeysItr(mapBuilder, 1);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                MapBuilder mapBuilder = this.backing;
                mapBuilder.checkIsMutable$kotlin_stdlib();
                int iFindKey = mapBuilder.findKey(obj);
                if (iFindKey < 0) {
                    iFindKey = -1;
                } else {
                    mapBuilder.removeKeyAt(iFindKey);
                }
                return iFindKey >= 0;
            default:
                return remove$kotlin$collections$builders$AbstractMapBuilderEntrySet(obj);
        }
    }

    public final boolean remove$kotlin$collections$builders$AbstractMapBuilderEntrySet(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        MapBuilder mapBuilder = this.backing;
        mapBuilder.checkIsMutable$kotlin_stdlib();
        int iFindKey = mapBuilder.findKey(entry.getKey());
        if (iFindKey < 0 || !UnsignedKt.areEqual(mapBuilder.valuesArray[iFindKey], entry.getValue())) {
            return false;
        }
        mapBuilder.removeKeyAt(iFindKey);
        return true;
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        int i = this.$r8$classId;
        MapBuilder mapBuilder = this.backing;
        switch (i) {
            case 0:
                mapBuilder.checkIsMutable$kotlin_stdlib();
                break;
            default:
                mapBuilder.checkIsMutable$kotlin_stdlib();
                break;
        }
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        int i = this.$r8$classId;
        MapBuilder mapBuilder = this.backing;
        switch (i) {
            case 0:
                mapBuilder.checkIsMutable$kotlin_stdlib();
                break;
            default:
                mapBuilder.checkIsMutable$kotlin_stdlib();
                break;
        }
        return super.retainAll(collection);
    }
}
