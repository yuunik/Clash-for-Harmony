package kotlinx.serialization.internal;

import java.util.Map;
import kotlin.UnsignedKt;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: loaded from: classes.dex */
public final class MapEntrySerializer$MapEntry implements Map.Entry, KMappedMarker {
    public final Object key;
    public final Object value;

    public MapEntrySerializer$MapEntry(Object obj, Object obj2) {
        this.key = obj;
        this.value = obj2;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MapEntrySerializer$MapEntry)) {
            return false;
        }
        MapEntrySerializer$MapEntry mapEntrySerializer$MapEntry = (MapEntrySerializer$MapEntry) obj;
        return UnsignedKt.areEqual(this.key, mapEntrySerializer$MapEntry.key) && UnsignedKt.areEqual(this.value, mapEntrySerializer$MapEntry.value);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.key;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.value;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object obj = this.key;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.value;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final String toString() {
        return "MapEntry(key=" + this.key + ", value=" + this.value + ')';
    }
}
