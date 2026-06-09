package kotlinx.serialization;

import kotlin.coroutines.CoroutineContext;
import kotlinx.serialization.internal.CachingKt;
import kotlinx.serialization.internal.ClassValueCache;
import kotlinx.serialization.internal.ClassValueParametrizedCache;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class SerializersCacheKt {
    public static final ClassValueParametrizedCache PARAMETRIZED_SERIALIZERS_CACHE;
    public static final ClassValueParametrizedCache PARAMETRIZED_SERIALIZERS_CACHE_NULLABLE;
    public static final ClassValueCache SERIALIZERS_CACHE;
    public static final ClassValueCache SERIALIZERS_CACHE_NULLABLE;

    static {
        JsonObject.AnonymousClass1 anonymousClass1 = JsonObject.AnonymousClass1.INSTANCE$4;
        boolean z = CachingKt.useClassValue;
        SERIALIZERS_CACHE = z ? new ClassValueCache(0, anonymousClass1) : new ClassValueCache(1, anonymousClass1);
        JsonObject.AnonymousClass1 anonymousClass12 = JsonObject.AnonymousClass1.INSTANCE$5;
        SERIALIZERS_CACHE_NULLABLE = z ? new ClassValueCache(0, anonymousClass12) : new ClassValueCache(1, anonymousClass12);
        CoroutineContext.AnonymousClass1 anonymousClass13 = CoroutineContext.AnonymousClass1.INSTANCE$17;
        PARAMETRIZED_SERIALIZERS_CACHE = z ? new ClassValueParametrizedCache(0, anonymousClass13) : new ClassValueParametrizedCache(1, anonymousClass13);
        CoroutineContext.AnonymousClass1 anonymousClass14 = CoroutineContext.AnonymousClass1.INSTANCE$18;
        PARAMETRIZED_SERIALIZERS_CACHE_NULLABLE = z ? new ClassValueParametrizedCache(0, anonymousClass14) : new ClassValueParametrizedCache(1, anonymousClass14);
    }
}
