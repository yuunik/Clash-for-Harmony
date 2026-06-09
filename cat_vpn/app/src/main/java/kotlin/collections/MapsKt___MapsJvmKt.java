package kotlin.collections;

import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Pair;
import kotlin.UnsignedKt;

/* JADX INFO: loaded from: classes.dex */
public abstract class MapsKt___MapsJvmKt extends UnsignedKt {
    public static final Object getValue(Object obj, Map map) {
        Object obj2 = map.get(obj);
        if (obj2 != null || map.containsKey(obj)) {
            return obj2;
        }
        throw new NoSuchElementException("Key " + obj + " is missing in the map.");
    }

    public static final Map mapOf(Pair... pairArr) {
        if (pairArr.length <= 0) {
            return EmptyMap.INSTANCE;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(UnsignedKt.mapCapacity(pairArr.length));
        putAll(linkedHashMap, pairArr);
        return linkedHashMap;
    }

    public static final void putAll(HashMap map, Pair[] pairArr) {
        for (Pair pair : pairArr) {
            map.put(pair.first, pair.second);
        }
    }

    public static final Map toMap(Iterable iterable) {
        boolean z = iterable instanceof Collection;
        EmptyMap emptyMap = EmptyMap.INSTANCE;
        if (!z) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                linkedHashMap.put(pair.first, pair.second);
            }
            int size = linkedHashMap.size();
            if (size == 0) {
                return emptyMap;
            }
            if (size != 1) {
                return linkedHashMap;
            }
            Map.Entry entry = (Map.Entry) linkedHashMap.entrySet().iterator().next();
            return Collections.singletonMap(entry.getKey(), entry.getValue());
        }
        Collection collection = (Collection) iterable;
        int size2 = collection.size();
        if (size2 == 0) {
            return emptyMap;
        }
        if (size2 == 1) {
            Pair pair2 = (Pair) (iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
            return Collections.singletonMap(pair2.first, pair2.second);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(UnsignedKt.mapCapacity(collection.size()));
        Iterator it2 = iterable.iterator();
        while (it2.hasNext()) {
            Pair pair3 = (Pair) it2.next();
            linkedHashMap2.put(pair3.first, pair3.second);
        }
        return linkedHashMap2;
    }
}
