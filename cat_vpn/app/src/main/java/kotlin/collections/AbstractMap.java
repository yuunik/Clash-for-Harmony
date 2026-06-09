package kotlin.collections;

import androidx.compose.animation.core.AnimationEndReason$EnumUnboxingLocalUtility;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapKeys;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapValues;
import androidx.compose.ui.geometry.Offset;
import androidx.startup.StartupException;
import com.github.kr328.clash.app.window.overlays.OverlayState;
import com.github.kr328.clash.core.bridge.Message;
import com.github.kr328.clash.misc.Logger$log$builder$1;
import j$.time.Instant;
import j$.time.LocalDateTime;
import j$.time.ZoneId;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.TypeReference;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.ranges.IntRange;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeProjection;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.sync.SemaphoreImpl;
import kotlinx.serialization.PolymorphicSerializer;
import kotlinx.serialization.descriptors.ClassSerialDescriptorBuilder;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorImpl;
import kotlinx.serialization.descriptors.SerialKind;
import kotlinx.serialization.internal.EnumSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.internal.TripleSerializer;
import kotlinx.serialization.json.JsonObject;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractMap implements Map, KMappedMarker {
    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        Set setEntrySet = entrySet();
        if (setEntrySet.isEmpty()) {
            return false;
        }
        Iterator it = setEntrySet.iterator();
        while (it.hasNext()) {
            if (UnsignedKt.areEqual(((Map.Entry) it.next()).getValue(), obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        return new PersistentHashMapKeys((PersistentHashMap) this, 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0039  */
    @Override // java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r7) {
        /*
            r6 = this;
            r0 = 1
            if (r7 != r6) goto L4
            return r0
        L4:
            boolean r1 = r7 instanceof java.util.Map
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            r1 = r6
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap r1 = (androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap) r1
            java.util.Map r7 = (java.util.Map) r7
            int r3 = r7.size()
            int r4 = r1.size
            if (r4 == r3) goto L18
            return r2
        L18:
            java.util.Set r7 = r7.entrySet()
            boolean r3 = r7 instanceof java.util.Collection
            if (r3 == 0) goto L27
            boolean r3 = r7.isEmpty()
            if (r3 == 0) goto L27
            goto L5b
        L27:
            java.util.Iterator r7 = r7.iterator()
        L2b:
            boolean r3 = r7.hasNext()
            if (r3 == 0) goto L5b
            java.lang.Object r3 = r7.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            if (r3 != 0) goto L3b
        L39:
            r3 = r2
            goto L58
        L3b:
            java.lang.Object r4 = r3.getKey()
            java.lang.Object r3 = r3.getValue()
            java.lang.Object r5 = r1.get(r4)
            boolean r3 = kotlin.UnsignedKt.areEqual(r3, r5)
            if (r3 != 0) goto L4e
            goto L39
        L4e:
            if (r5 != 0) goto L57
            boolean r3 = r1.containsKey(r4)
            if (r3 != 0) goto L57
            goto L39
        L57:
            r3 = r0
        L58:
            if (r3 != 0) goto L2b
            r0 = r2
        L5b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.AbstractMap.equals(java.lang.Object):boolean");
    }

    @Override // java.util.Map
    public final int hashCode() {
        return entrySet().hashCode();
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return ((PersistentHashMap) this).size == 0;
    }

    @Override // java.util.Map
    public final Set keySet() {
        return new PersistentHashMapKeys((PersistentHashMap) this, 0);
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final int size() {
        return ((PersistentHashMap) this).size;
    }

    public final String toString() {
        return CollectionsKt___CollectionsKt.joinToString$default(entrySet(), ", ", "{", "}", new AnonymousClass1(0, this), 24);
    }

    @Override // java.util.Map
    public final Collection values() {
        return new PersistentHashMapValues((PersistentHashMap) this);
    }

    /* JADX INFO: renamed from: kotlin.collections.AbstractMap$toString$1, reason: invalid class name */
    public final class AnonymousClass1 extends Lambda implements Function1 {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ Object this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass1(int i, Object obj) {
            super(1);
            this.$r8$classId = i;
            this.this$0 = obj;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            String str;
            String strAsString;
            Unit unit = Unit.INSTANCE;
            int i = this.$r8$classId;
            Object obj2 = this.this$0;
            switch (i) {
                case 0:
                    Map.Entry entry = (Map.Entry) obj;
                    AbstractMap abstractMap = (AbstractMap) obj2;
                    abstractMap.getClass();
                    StringBuilder sb = new StringBuilder();
                    Object key = entry.getKey();
                    sb.append(key == abstractMap ? "(this Map)" : String.valueOf(key));
                    sb.append('=');
                    Object value = entry.getValue();
                    sb.append(value != abstractMap ? String.valueOf(value) : "(this Map)");
                    return sb.toString();
                case 1:
                    long j = ((Offset) obj).packedValue;
                    ((OverlayState) obj2).onCloseRequest.invoke();
                    return unit;
                case 2:
                    invoke((Logger$log$builder$1) obj);
                    return unit;
                case 3:
                    invoke((Logger$log$builder$1) obj);
                    return unit;
                case 4:
                    return obj == ((AbstractCollection) obj2) ? "(this Collection)" : String.valueOf(obj);
                case 5:
                    KTypeProjection kTypeProjection = (KTypeProjection) obj;
                    ((TypeReference) obj2).getClass();
                    int i2 = kTypeProjection.variance;
                    if (i2 == 0) {
                        return "*";
                    }
                    KType kType = kTypeProjection.type;
                    TypeReference typeReference = kType instanceof TypeReference ? (TypeReference) kType : null;
                    String strValueOf = (typeReference == null || (strAsString = typeReference.asString(true)) == null) ? String.valueOf(kType) : strAsString;
                    int iOrdinal = AnimationEndReason$EnumUnboxingLocalUtility.ordinal(i2);
                    if (iOrdinal == 0) {
                        return strValueOf;
                    }
                    if (iOrdinal == 1) {
                        str = "in ";
                    } else {
                        if (iOrdinal != 2) {
                            throw new StartupException();
                        }
                        str = "out ";
                    }
                    return str.concat(strValueOf);
                case 6:
                    return StringsKt__StringsKt.substring((CharSequence) obj2, (IntRange) obj);
                case 7:
                    ((SemaphoreImpl) obj2).release();
                    return unit;
                case 8:
                    invoke((ClassSerialDescriptorBuilder) obj);
                    return unit;
                case 9:
                    return invoke(((Number) obj).intValue());
                case 10:
                    invoke((ClassSerialDescriptorBuilder) obj);
                    return unit;
                case 11:
                    return invoke(((Number) obj).intValue());
                default:
                    invoke((ClassSerialDescriptorBuilder) obj);
                    return unit;
            }
        }

        public final String invoke(int i) {
            int i2 = this.$r8$classId;
            Object obj = this.this$0;
            switch (i2) {
                case 9:
                    StringBuilder sb = new StringBuilder();
                    SerialDescriptorImpl serialDescriptorImpl = (SerialDescriptorImpl) obj;
                    sb.append(serialDescriptorImpl.elementNames[i]);
                    sb.append(": ");
                    sb.append(serialDescriptorImpl.elementDescriptors[i].getSerialName());
                    return sb.toString();
                default:
                    StringBuilder sb2 = new StringBuilder();
                    PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = (PluginGeneratedSerialDescriptor) obj;
                    sb2.append(pluginGeneratedSerialDescriptor.names[i]);
                    sb2.append(": ");
                    sb2.append(pluginGeneratedSerialDescriptor.getElementDescriptor(i).getSerialName());
                    return sb2.toString();
            }
        }

        public final void invoke(Logger$log$builder$1 logger$log$builder$1) {
            int i = this.$r8$classId;
            Object obj = this.this$0;
            switch (i) {
                case 2:
                    logger$log$builder$1.value(LocalDateTime.ofInstant((Instant) obj, ZoneId.systemDefault()), "at");
                    break;
                default:
                    logger$log$builder$1.value((Message) obj, "msg");
                    break;
            }
        }

        public final void invoke(ClassSerialDescriptorBuilder classSerialDescriptorBuilder) {
            int i = this.$r8$classId;
            Object obj = this.this$0;
            switch (i) {
                case 8:
                    ClassSerialDescriptorBuilder.element$default(classSerialDescriptorBuilder, "type", StringSerializer.descriptor);
                    ClassSerialDescriptorBuilder.element$default(classSerialDescriptorBuilder, "value", Sui.buildSerialDescriptor("kotlinx.serialization.Polymorphic<" + ((ClassReference) ((PolymorphicSerializer) obj).baseClass).getSimpleName() + '>', SerialKind.CONTEXTUAL.INSTANCE, new SerialDescriptor[0], JsonObject.AnonymousClass1.INSTANCE$6));
                    classSerialDescriptorBuilder.annotations = EmptyList.INSTANCE;
                    break;
                case 9:
                default:
                    TripleSerializer tripleSerializer = (TripleSerializer) obj;
                    ClassSerialDescriptorBuilder.element$default(classSerialDescriptorBuilder, "first", tripleSerializer.aSerializer.getDescriptor());
                    ClassSerialDescriptorBuilder.element$default(classSerialDescriptorBuilder, "second", tripleSerializer.bSerializer.getDescriptor());
                    ClassSerialDescriptorBuilder.element$default(classSerialDescriptorBuilder, "third", tripleSerializer.cSerializer.getDescriptor());
                    break;
                case 10:
                    classSerialDescriptorBuilder.annotations = (List) ((EnumSerializer) obj).overriddenDescriptor;
                    break;
            }
        }
    }
}
