package kotlinx.serialization.json;

import com.github.kr328.clash.app.text.TextKt$LocalI18n$1;
import java.lang.reflect.InvocationTargetException;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;
import kotlin.SynchronizedLazyImpl;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.reflect.KClass;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.ClassSerialDescriptorBuilder;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialKind;
import kotlinx.serialization.internal.PrimitivesKt;
import kotlinx.serialization.json.internal.StringOpsKt;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
@Serializable(with = JsonObjectSerializer.class)
public final class JsonObject extends JsonElement implements Map<String, JsonElement>, KMappedMarker {
    public static final Companion Companion = new Companion();
    public final Map content;

    public final class Companion {
        public final KSerializer serializer() {
            return JsonObjectSerializer.INSTANCE;
        }
    }

    public JsonObject(Map map) {
        this.content = map;
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ JsonElement compute(String str, BiFunction<? super String, ? super JsonElement, ? extends JsonElement> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ JsonElement computeIfAbsent(String str, Function<? super String, ? extends JsonElement> function) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ JsonElement computeIfPresent(String str, BiFunction<? super String, ? super JsonElement, ? extends JsonElement> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        return this.content.containsKey((String) obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        if (!(obj instanceof JsonElement)) {
            return false;
        }
        return this.content.containsValue((JsonElement) obj);
    }

    @Override // java.util.Map
    public final Set<Map.Entry<String, JsonElement>> entrySet() {
        return this.content.entrySet();
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        return UnsignedKt.areEqual(this.content, obj);
    }

    @Override // java.util.Map
    public final JsonElement get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return (JsonElement) this.content.get((String) obj);
    }

    @Override // java.util.Map
    public final int hashCode() {
        return this.content.hashCode();
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.content.isEmpty();
    }

    @Override // java.util.Map
    public final Set<String> keySet() {
        return this.content.keySet();
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ JsonElement merge(String str, JsonElement jsonElement, BiFunction<? super JsonElement, ? super JsonElement, ? extends JsonElement> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ JsonElement put(String str, JsonElement jsonElement) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final void putAll(Map<? extends String, ? extends JsonElement> map) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ JsonElement putIfAbsent(String str, JsonElement jsonElement) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final JsonElement remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ JsonElement replace(String str, JsonElement jsonElement) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final void replaceAll(BiFunction<? super String, ? super JsonElement, ? extends JsonElement> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final int size() {
        return this.content.size();
    }

    public final String toString() {
        return CollectionsKt___CollectionsKt.joinToString$default(this.content.entrySet(), ",", "{", "}", AnonymousClass1.INSTANCE, 24);
    }

    @Override // java.util.Map
    public final Collection<JsonElement> values() {
        return this.content.values();
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ boolean replace(String str, JsonElement jsonElement, JsonElement jsonElement2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* JADX INFO: renamed from: kotlinx.serialization.json.JsonObject$toString$1, reason: invalid class name */
    public final class AnonymousClass1 extends Lambda implements Function1 {
        public final /* synthetic */ int $r8$classId;
        public static final AnonymousClass1 INSTANCE$1 = new AnonymousClass1(1);
        public static final AnonymousClass1 INSTANCE$2 = new AnonymousClass1(2);
        public static final AnonymousClass1 INSTANCE$4 = new AnonymousClass1(4);
        public static final AnonymousClass1 INSTANCE$5 = new AnonymousClass1(5);
        public static final AnonymousClass1 INSTANCE$6 = new AnonymousClass1(6);
        public static final AnonymousClass1 INSTANCE$7 = new AnonymousClass1(7);
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1(0);

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass1(int i) {
            super(1);
            this.$r8$classId = i;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Unit unit = Unit.INSTANCE;
            switch (this.$r8$classId) {
                case 0:
                    Map.Entry entry = (Map.Entry) obj;
                    String str = (String) entry.getKey();
                    JsonElement jsonElement = (JsonElement) entry.getValue();
                    StringBuilder sb = new StringBuilder();
                    StringOpsKt.printQuoted(sb, str);
                    sb.append(':');
                    sb.append(jsonElement);
                    return sb.toString();
                case 1:
                    CoroutineContext.Element element = (CoroutineContext.Element) obj;
                    if (element instanceof ExecutorCoroutineDispatcher) {
                        return (ExecutorCoroutineDispatcher) element;
                    }
                    return null;
                case 2:
                    return obj;
                case 3:
                    return null;
                case 4:
                    return invoke((KClass) obj);
                case 5:
                    return invoke((KClass) obj);
                case 6:
                    invoke((ClassSerialDescriptorBuilder) obj);
                    return unit;
                default:
                    invoke((ClassSerialDescriptorBuilder) obj);
                    return unit;
            }
        }

        public final KSerializer invoke(KClass kClass) throws IllegalAccessException, InvocationTargetException {
            switch (this.$r8$classId) {
                case 4:
                    KSerializer kSerializerConstructSerializerForGivenTypeArgs = UnsignedKt.constructSerializerForGivenTypeArgs(kClass, new KSerializer[0]);
                    return kSerializerConstructSerializerForGivenTypeArgs == null ? (KSerializer) PrimitivesKt.BUILTIN_SERIALIZERS.get(kClass) : kSerializerConstructSerializerForGivenTypeArgs;
                default:
                    KSerializer kSerializerConstructSerializerForGivenTypeArgs2 = UnsignedKt.constructSerializerForGivenTypeArgs(kClass, new KSerializer[0]);
                    if (kSerializerConstructSerializerForGivenTypeArgs2 == null) {
                        kSerializerConstructSerializerForGivenTypeArgs2 = (KSerializer) PrimitivesKt.BUILTIN_SERIALIZERS.get(kClass);
                    }
                    if (kSerializerConstructSerializerForGivenTypeArgs2 != null) {
                        return Sui.getNullable(kSerializerConstructSerializerForGivenTypeArgs2);
                    }
                    return null;
            }
        }

        public final void invoke(ClassSerialDescriptorBuilder classSerialDescriptorBuilder) {
            switch (this.$r8$classId) {
                case 6:
                    break;
                default:
                    final TextKt$LocalI18n$1 textKt$LocalI18n$1 = TextKt$LocalI18n$1.INSTANCE$12;
                    ClassSerialDescriptorBuilder.element$default(classSerialDescriptorBuilder, "JsonPrimitive", new SerialDescriptor(textKt$LocalI18n$1) { // from class: kotlinx.serialization.json.JsonElementSerializersKt$defer$1
                        public final SynchronizedLazyImpl original$delegate;

                        {
                            this.original$delegate = new SynchronizedLazyImpl(textKt$LocalI18n$1);
                        }

                        @Override // kotlinx.serialization.descriptors.SerialDescriptor
                        public final List getAnnotations() {
                            return EmptyList.INSTANCE;
                        }

                        @Override // kotlinx.serialization.descriptors.SerialDescriptor
                        public final List getElementAnnotations(int i) {
                            return getOriginal().getElementAnnotations(i);
                        }

                        @Override // kotlinx.serialization.descriptors.SerialDescriptor
                        public final SerialDescriptor getElementDescriptor(int i) {
                            return getOriginal().getElementDescriptor(i);
                        }

                        @Override // kotlinx.serialization.descriptors.SerialDescriptor
                        public final int getElementIndex(String str) {
                            return getOriginal().getElementIndex(str);
                        }

                        @Override // kotlinx.serialization.descriptors.SerialDescriptor
                        public final String getElementName(int i) {
                            return getOriginal().getElementName(i);
                        }

                        @Override // kotlinx.serialization.descriptors.SerialDescriptor
                        public final int getElementsCount() {
                            return getOriginal().getElementsCount();
                        }

                        @Override // kotlinx.serialization.descriptors.SerialDescriptor
                        public final SerialKind getKind() {
                            return getOriginal().getKind();
                        }

                        public final SerialDescriptor getOriginal() {
                            return (SerialDescriptor) this.original$delegate.getValue();
                        }

                        @Override // kotlinx.serialization.descriptors.SerialDescriptor
                        public final String getSerialName() {
                            return getOriginal().getSerialName();
                        }

                        @Override // kotlinx.serialization.descriptors.SerialDescriptor
                        public final boolean isElementOptional(int i) {
                            return getOriginal().isElementOptional(i);
                        }

                        @Override // kotlinx.serialization.descriptors.SerialDescriptor
                        public final boolean isInline() {
                            return false;
                        }

                        @Override // kotlinx.serialization.descriptors.SerialDescriptor
                        public final boolean isNullable() {
                            return false;
                        }
                    });
                    final TextKt$LocalI18n$1 textKt$LocalI18n$12 = TextKt$LocalI18n$1.INSTANCE$13;
                    ClassSerialDescriptorBuilder.element$default(classSerialDescriptorBuilder, "JsonNull", new SerialDescriptor(textKt$LocalI18n$12) { // from class: kotlinx.serialization.json.JsonElementSerializersKt$defer$1
                        public final SynchronizedLazyImpl original$delegate;

                        {
                            this.original$delegate = new SynchronizedLazyImpl(textKt$LocalI18n$12);
                        }

                        @Override // kotlinx.serialization.descriptors.SerialDescriptor
                        public final List getAnnotations() {
                            return EmptyList.INSTANCE;
                        }

                        @Override // kotlinx.serialization.descriptors.SerialDescriptor
                        public final List getElementAnnotations(int i) {
                            return getOriginal().getElementAnnotations(i);
                        }

                        @Override // kotlinx.serialization.descriptors.SerialDescriptor
                        public final SerialDescriptor getElementDescriptor(int i) {
                            return getOriginal().getElementDescriptor(i);
                        }

                        @Override // kotlinx.serialization.descriptors.SerialDescriptor
                        public final int getElementIndex(String str) {
                            return getOriginal().getElementIndex(str);
                        }

                        @Override // kotlinx.serialization.descriptors.SerialDescriptor
                        public final String getElementName(int i) {
                            return getOriginal().getElementName(i);
                        }

                        @Override // kotlinx.serialization.descriptors.SerialDescriptor
                        public final int getElementsCount() {
                            return getOriginal().getElementsCount();
                        }

                        @Override // kotlinx.serialization.descriptors.SerialDescriptor
                        public final SerialKind getKind() {
                            return getOriginal().getKind();
                        }

                        public final SerialDescriptor getOriginal() {
                            return (SerialDescriptor) this.original$delegate.getValue();
                        }

                        @Override // kotlinx.serialization.descriptors.SerialDescriptor
                        public final String getSerialName() {
                            return getOriginal().getSerialName();
                        }

                        @Override // kotlinx.serialization.descriptors.SerialDescriptor
                        public final boolean isElementOptional(int i) {
                            return getOriginal().isElementOptional(i);
                        }

                        @Override // kotlinx.serialization.descriptors.SerialDescriptor
                        public final boolean isInline() {
                            return false;
                        }

                        @Override // kotlinx.serialization.descriptors.SerialDescriptor
                        public final boolean isNullable() {
                            return false;
                        }
                    });
                    final TextKt$LocalI18n$1 textKt$LocalI18n$13 = TextKt$LocalI18n$1.INSTANCE$14;
                    ClassSerialDescriptorBuilder.element$default(classSerialDescriptorBuilder, "JsonLiteral", new SerialDescriptor(textKt$LocalI18n$13) { // from class: kotlinx.serialization.json.JsonElementSerializersKt$defer$1
                        public final SynchronizedLazyImpl original$delegate;

                        {
                            this.original$delegate = new SynchronizedLazyImpl(textKt$LocalI18n$13);
                        }

                        @Override // kotlinx.serialization.descriptors.SerialDescriptor
                        public final List getAnnotations() {
                            return EmptyList.INSTANCE;
                        }

                        @Override // kotlinx.serialization.descriptors.SerialDescriptor
                        public final List getElementAnnotations(int i) {
                            return getOriginal().getElementAnnotations(i);
                        }

                        @Override // kotlinx.serialization.descriptors.SerialDescriptor
                        public final SerialDescriptor getElementDescriptor(int i) {
                            return getOriginal().getElementDescriptor(i);
                        }

                        @Override // kotlinx.serialization.descriptors.SerialDescriptor
                        public final int getElementIndex(String str) {
                            return getOriginal().getElementIndex(str);
                        }

                        @Override // kotlinx.serialization.descriptors.SerialDescriptor
                        public final String getElementName(int i) {
                            return getOriginal().getElementName(i);
                        }

                        @Override // kotlinx.serialization.descriptors.SerialDescriptor
                        public final int getElementsCount() {
                            return getOriginal().getElementsCount();
                        }

                        @Override // kotlinx.serialization.descriptors.SerialDescriptor
                        public final SerialKind getKind() {
                            return getOriginal().getKind();
                        }

                        public final SerialDescriptor getOriginal() {
                            return (SerialDescriptor) this.original$delegate.getValue();
                        }

                        @Override // kotlinx.serialization.descriptors.SerialDescriptor
                        public final String getSerialName() {
                            return getOriginal().getSerialName();
                        }

                        @Override // kotlinx.serialization.descriptors.SerialDescriptor
                        public final boolean isElementOptional(int i) {
                            return getOriginal().isElementOptional(i);
                        }

                        @Override // kotlinx.serialization.descriptors.SerialDescriptor
                        public final boolean isInline() {
                            return false;
                        }

                        @Override // kotlinx.serialization.descriptors.SerialDescriptor
                        public final boolean isNullable() {
                            return false;
                        }
                    });
                    final TextKt$LocalI18n$1 textKt$LocalI18n$14 = TextKt$LocalI18n$1.INSTANCE$15;
                    ClassSerialDescriptorBuilder.element$default(classSerialDescriptorBuilder, "JsonObject", new SerialDescriptor(textKt$LocalI18n$14) { // from class: kotlinx.serialization.json.JsonElementSerializersKt$defer$1
                        public final SynchronizedLazyImpl original$delegate;

                        {
                            this.original$delegate = new SynchronizedLazyImpl(textKt$LocalI18n$14);
                        }

                        @Override // kotlinx.serialization.descriptors.SerialDescriptor
                        public final List getAnnotations() {
                            return EmptyList.INSTANCE;
                        }

                        @Override // kotlinx.serialization.descriptors.SerialDescriptor
                        public final List getElementAnnotations(int i) {
                            return getOriginal().getElementAnnotations(i);
                        }

                        @Override // kotlinx.serialization.descriptors.SerialDescriptor
                        public final SerialDescriptor getElementDescriptor(int i) {
                            return getOriginal().getElementDescriptor(i);
                        }

                        @Override // kotlinx.serialization.descriptors.SerialDescriptor
                        public final int getElementIndex(String str) {
                            return getOriginal().getElementIndex(str);
                        }

                        @Override // kotlinx.serialization.descriptors.SerialDescriptor
                        public final String getElementName(int i) {
                            return getOriginal().getElementName(i);
                        }

                        @Override // kotlinx.serialization.descriptors.SerialDescriptor
                        public final int getElementsCount() {
                            return getOriginal().getElementsCount();
                        }

                        @Override // kotlinx.serialization.descriptors.SerialDescriptor
                        public final SerialKind getKind() {
                            return getOriginal().getKind();
                        }

                        public final SerialDescriptor getOriginal() {
                            return (SerialDescriptor) this.original$delegate.getValue();
                        }

                        @Override // kotlinx.serialization.descriptors.SerialDescriptor
                        public final String getSerialName() {
                            return getOriginal().getSerialName();
                        }

                        @Override // kotlinx.serialization.descriptors.SerialDescriptor
                        public final boolean isElementOptional(int i) {
                            return getOriginal().isElementOptional(i);
                        }

                        @Override // kotlinx.serialization.descriptors.SerialDescriptor
                        public final boolean isInline() {
                            return false;
                        }

                        @Override // kotlinx.serialization.descriptors.SerialDescriptor
                        public final boolean isNullable() {
                            return false;
                        }
                    });
                    final TextKt$LocalI18n$1 textKt$LocalI18n$15 = TextKt$LocalI18n$1.INSTANCE$16;
                    ClassSerialDescriptorBuilder.element$default(classSerialDescriptorBuilder, "JsonArray", new SerialDescriptor(textKt$LocalI18n$15) { // from class: kotlinx.serialization.json.JsonElementSerializersKt$defer$1
                        public final SynchronizedLazyImpl original$delegate;

                        {
                            this.original$delegate = new SynchronizedLazyImpl(textKt$LocalI18n$15);
                        }

                        @Override // kotlinx.serialization.descriptors.SerialDescriptor
                        public final List getAnnotations() {
                            return EmptyList.INSTANCE;
                        }

                        @Override // kotlinx.serialization.descriptors.SerialDescriptor
                        public final List getElementAnnotations(int i) {
                            return getOriginal().getElementAnnotations(i);
                        }

                        @Override // kotlinx.serialization.descriptors.SerialDescriptor
                        public final SerialDescriptor getElementDescriptor(int i) {
                            return getOriginal().getElementDescriptor(i);
                        }

                        @Override // kotlinx.serialization.descriptors.SerialDescriptor
                        public final int getElementIndex(String str) {
                            return getOriginal().getElementIndex(str);
                        }

                        @Override // kotlinx.serialization.descriptors.SerialDescriptor
                        public final String getElementName(int i) {
                            return getOriginal().getElementName(i);
                        }

                        @Override // kotlinx.serialization.descriptors.SerialDescriptor
                        public final int getElementsCount() {
                            return getOriginal().getElementsCount();
                        }

                        @Override // kotlinx.serialization.descriptors.SerialDescriptor
                        public final SerialKind getKind() {
                            return getOriginal().getKind();
                        }

                        public final SerialDescriptor getOriginal() {
                            return (SerialDescriptor) this.original$delegate.getValue();
                        }

                        @Override // kotlinx.serialization.descriptors.SerialDescriptor
                        public final String getSerialName() {
                            return getOriginal().getSerialName();
                        }

                        @Override // kotlinx.serialization.descriptors.SerialDescriptor
                        public final boolean isElementOptional(int i) {
                            return getOriginal().isElementOptional(i);
                        }

                        @Override // kotlinx.serialization.descriptors.SerialDescriptor
                        public final boolean isInline() {
                            return false;
                        }

                        @Override // kotlinx.serialization.descriptors.SerialDescriptor
                        public final boolean isNullable() {
                            return false;
                        }
                    });
                    break;
            }
        }
    }
}
