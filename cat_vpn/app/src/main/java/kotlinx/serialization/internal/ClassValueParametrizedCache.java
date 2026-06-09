package kotlinx.serialization.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.UnsignedKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlin.reflect.KVariance$EnumUnboxingLocalUtility;
import kotlin.sequences.SequencesKt___SequencesJvmKt;
import kotlinx.serialization.KSerializer;

/* JADX INFO: loaded from: classes.dex */
public final class ClassValueParametrizedCache {
    public final /* synthetic */ int $r8$classId;
    public final Object classValue;
    public final Function2 compute;

    public ClassValueParametrizedCache(int i, CoroutineContext.AnonymousClass1 anonymousClass1) {
        this.$r8$classId = i;
        if (i != 1) {
            this.compute = anonymousClass1;
            this.classValue = new ClassValueReferences();
        } else {
            this.compute = anonymousClass1;
            this.classValue = new ConcurrentHashMap();
        }
    }

    /* JADX INFO: renamed from: get-gIAlu-s$kotlinx$serialization$internal$ClassValueParametrizedCache, reason: not valid java name */
    private void m585x7efa846a(KClass kClass) {
        KVariance$EnumUnboxingLocalUtility.m(((ClassValueReferences) this.classValue).get(UnsignedKt.getJavaClass(kClass)));
        throw null;
    }

    /* JADX INFO: renamed from: get-gIAlu-s, reason: not valid java name */
    public final Object m586getgIAlus(KClass kClass, ArrayList arrayList) {
        Object failure;
        Object objPutIfAbsent;
        switch (this.$r8$classId) {
            case 0:
                m585x7efa846a(kClass);
                throw null;
            default:
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.classValue;
                Class javaClass = UnsignedKt.getJavaClass(kClass);
                Object parametrizedCacheEntry = concurrentHashMap.get(javaClass);
                if (parametrizedCacheEntry == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(javaClass, (parametrizedCacheEntry = new ParametrizedCacheEntry()))) != null) {
                    parametrizedCacheEntry = objPutIfAbsent;
                }
                ParametrizedCacheEntry parametrizedCacheEntry2 = (ParametrizedCacheEntry) parametrizedCacheEntry;
                ArrayList arrayList2 = new ArrayList(SequencesKt___SequencesJvmKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new KTypeWrapper((KType) it.next()));
                }
                ConcurrentHashMap concurrentHashMap2 = parametrizedCacheEntry2.serializers;
                Object result = concurrentHashMap2.get(arrayList2);
                if (result == null) {
                    try {
                        failure = (KSerializer) this.compute.invoke(kClass, arrayList);
                    } catch (Throwable th) {
                        failure = new Result.Failure(th);
                    }
                    result = new Result(failure);
                    Object objPutIfAbsent2 = concurrentHashMap2.putIfAbsent(arrayList2, result);
                    if (objPutIfAbsent2 != null) {
                        result = objPutIfAbsent2;
                    }
                    break;
                }
                return ((Result) result).value;
        }
    }
}
