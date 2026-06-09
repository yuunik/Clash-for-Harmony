package kotlin.jvm.internal;

import java.util.List;
import kotlin.UnsignedKt;
import kotlin.collections.AbstractMap;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KType;

/* JADX INFO: loaded from: classes.dex */
public final class TypeReference implements KType {
    public final List arguments;
    public final KClassifier classifier;
    public final int flags = 0;

    public TypeReference(ClassReference classReference, List list) {
        this.classifier = classReference;
        this.arguments = list;
    }

    public final String asString(boolean z) {
        KClassifier kClassifier = this.classifier;
        KClass kClass = kClassifier instanceof KClass ? (KClass) kClassifier : null;
        Class javaClass = kClass != null ? UnsignedKt.getJavaClass(kClass) : null;
        return (javaClass == null ? kClassifier.toString() : (this.flags & 4) != 0 ? "kotlin.Nothing" : javaClass.isArray() ? UnsignedKt.areEqual(javaClass, boolean[].class) ? "kotlin.BooleanArray" : UnsignedKt.areEqual(javaClass, char[].class) ? "kotlin.CharArray" : UnsignedKt.areEqual(javaClass, byte[].class) ? "kotlin.ByteArray" : UnsignedKt.areEqual(javaClass, short[].class) ? "kotlin.ShortArray" : UnsignedKt.areEqual(javaClass, int[].class) ? "kotlin.IntArray" : UnsignedKt.areEqual(javaClass, float[].class) ? "kotlin.FloatArray" : UnsignedKt.areEqual(javaClass, long[].class) ? "kotlin.LongArray" : UnsignedKt.areEqual(javaClass, double[].class) ? "kotlin.DoubleArray" : "kotlin.Array" : (z && javaClass.isPrimitive()) ? UnsignedKt.getJavaObjectType((KClass) kClassifier).getName() : javaClass.getName()) + (this.arguments.isEmpty() ? "" : CollectionsKt___CollectionsKt.joinToString$default(this.arguments, ", ", "<", ">", new AbstractMap.AnonymousClass1(5, this), 24)) + (isMarkedNullable() ? "?" : "");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof TypeReference) {
            TypeReference typeReference = (TypeReference) obj;
            if (UnsignedKt.areEqual(this.classifier, typeReference.classifier)) {
                if (UnsignedKt.areEqual(this.arguments, typeReference.arguments) && UnsignedKt.areEqual(null, null) && this.flags == typeReference.flags) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // kotlin.reflect.KType
    public final List getArguments() {
        return this.arguments;
    }

    @Override // kotlin.reflect.KType
    public final KClassifier getClassifier() {
        return this.classifier;
    }

    public final int hashCode() {
        return Integer.hashCode(this.flags) + ((this.arguments.hashCode() + (this.classifier.hashCode() * 31)) * 31);
    }

    @Override // kotlin.reflect.KType
    public final boolean isMarkedNullable() {
        return (this.flags & 1) != 0;
    }

    public final String toString() {
        return asString(false) + " (Kotlin reflection is not available)";
    }
}
