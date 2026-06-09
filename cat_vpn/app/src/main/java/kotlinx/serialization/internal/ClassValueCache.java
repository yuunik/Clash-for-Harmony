package kotlinx.serialization.internal;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.UnsignedKt;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KClass;
import kotlin.reflect.KVariance$EnumUnboxingLocalUtility;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: loaded from: classes.dex */
public final class ClassValueCache {
    public final /* synthetic */ int $r8$classId;
    public final Object classValue;
    public final Function1 compute;

    public ClassValueCache(int i, JsonObject.AnonymousClass1 anonymousClass1) {
        this.$r8$classId = i;
        if (i != 1) {
            this.compute = anonymousClass1;
            this.classValue = new ClassValueReferences();
        } else {
            this.compute = anonymousClass1;
            this.classValue = new ConcurrentHashMap();
        }
    }

    private void get$kotlinx$serialization$internal$ClassValueCache(KClass kClass) {
        KVariance$EnumUnboxingLocalUtility.m(((ClassValueReferences) this.classValue).get(UnsignedKt.getJavaClass(kClass)));
        throw null;
    }

    public final KSerializer get(KClass kClass) {
        Object objPutIfAbsent;
        switch (this.$r8$classId) {
            case 0:
                get$kotlinx$serialization$internal$ClassValueCache(kClass);
                throw null;
            default:
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.classValue;
                Class javaClass = UnsignedKt.getJavaClass(kClass);
                Object cacheEntry = concurrentHashMap.get(javaClass);
                if (cacheEntry == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(javaClass, (cacheEntry = new CacheEntry((KSerializer) this.compute.invoke(kClass))))) != null) {
                    cacheEntry = objPutIfAbsent;
                }
                return ((CacheEntry) cacheEntry).serializer;
        }
    }
}
