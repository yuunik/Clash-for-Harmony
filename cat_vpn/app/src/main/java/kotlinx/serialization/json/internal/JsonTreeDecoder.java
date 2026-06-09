package kotlinx.serialization.json.internal;

import androidx.compose.ui.ActualKt;
import androidx.lifecycle.ViewModelStore;
import java.util.AbstractMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.UInt;
import kotlin.UnsignedKt;
import kotlin.collections.CollectionsKt__ReversedViewsKt;
import kotlin.collections.EmptySet;
import kotlin.collections.MapsKt___MapsJvmKt;
import kotlinx.serialization.descriptors.PolymorphicKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialKind;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.internal.InlineClassDescriptor;
import kotlinx.serialization.internal.ObjectSerializer$descriptor$2;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonConfiguration;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import okio.Utf8;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public class JsonTreeDecoder extends AbstractJsonTreeDecoder {
    public boolean forceNull;
    public final SerialDescriptor polyDescriptor;
    public final String polyDiscriminator;
    public int position;
    public final JsonObject value;

    public JsonTreeDecoder(Json json, JsonObject jsonObject, String str, SerialDescriptor serialDescriptor) {
        super(json);
        this.value = jsonObject;
        this.polyDiscriminator = str;
        this.polyDescriptor = serialDescriptor;
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonTreeDecoder, kotlinx.serialization.encoding.Decoder
    public final CompositeDecoder beginStructure(SerialDescriptor serialDescriptor) {
        return serialDescriptor == this.polyDescriptor ? this : super.beginStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonTreeDecoder
    public JsonElement currentElement(String str) {
        return (JsonElement) MapsKt___MapsJvmKt.getValue(str, getValue());
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public int decodeElementIndex(SerialDescriptor serialDescriptor) {
        while (this.position < serialDescriptor.getElementsCount()) {
            int i = this.position;
            this.position = i + 1;
            String tag = getTag(serialDescriptor, i);
            boolean z = true;
            int i2 = this.position - 1;
            this.forceNull = false;
            boolean zContainsKey = getValue().containsKey(tag);
            Json json = this.json;
            if (!zContainsKey) {
                boolean z2 = (json.configuration.explicitNulls || serialDescriptor.isElementOptional(i2) || !serialDescriptor.getElementDescriptor(i2).isNullable()) ? false : true;
                this.forceNull = z2;
                if (!z2) {
                    continue;
                }
            }
            if (this.configuration.coerceInputValues) {
                SerialDescriptor elementDescriptor = serialDescriptor.getElementDescriptor(i2);
                if (elementDescriptor.isNullable() || !(currentElement(tag) instanceof JsonNull)) {
                    if (UnsignedKt.areEqual(elementDescriptor.getKind(), SerialKind.ENUM.INSTANCE) && (!elementDescriptor.isNullable() || !(currentElement(tag) instanceof JsonNull))) {
                        JsonElement jsonElementCurrentElement = currentElement(tag);
                        String content = null;
                        JsonPrimitive jsonPrimitive = jsonElementCurrentElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElementCurrentElement : null;
                        if (jsonPrimitive != null) {
                            InlineClassDescriptor inlineClassDescriptor = JsonElementKt.jsonUnquotedLiteralDescriptor;
                            if (!(jsonPrimitive instanceof JsonNull)) {
                                content = jsonPrimitive.getContent();
                            }
                        }
                        if (content == null || Utf8.getJsonNameIndex(content, elementDescriptor, json) != -3) {
                        }
                    }
                    z = false;
                }
                if (!z) {
                }
            }
            return i2;
        }
        return -1;
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonTreeDecoder, kotlinx.serialization.internal.NamedValueDecoder, kotlinx.serialization.encoding.Decoder
    public final boolean decodeNotNullMark() {
        return !this.forceNull && super.decodeNotNullMark();
    }

    @Override // kotlinx.serialization.internal.NamedValueDecoder
    public String elementName(SerialDescriptor serialDescriptor, int i) {
        Json json = this.json;
        Utf8.namingStrategy(serialDescriptor, json);
        String elementName = serialDescriptor.getElementName(i);
        if (!this.configuration.useAlternativeNames || getValue().keySet().contains(elementName)) {
            return elementName;
        }
        UInt.Companion companion = Utf8.JsonDeserializationNamesKey;
        ObjectSerializer$descriptor$2 objectSerializer$descriptor$2 = new ObjectSerializer$descriptor$2(serialDescriptor, 1, json);
        AbstractMap abstractMap = json._schemaCache.map;
        Map map = (Map) abstractMap.get(serialDescriptor);
        Object obj = null;
        Object objInvoke = map != null ? map.get(companion) : null;
        if (objInvoke == null) {
            objInvoke = null;
        }
        if (objInvoke == null) {
            objInvoke = objectSerializer$descriptor$2.invoke();
            Object concurrentHashMap = abstractMap.get(serialDescriptor);
            if (concurrentHashMap == null) {
                concurrentHashMap = new ConcurrentHashMap(2);
                abstractMap.put(serialDescriptor, concurrentHashMap);
            }
            ((Map) concurrentHashMap).put(companion, objInvoke);
        }
        Map map2 = (Map) objInvoke;
        Iterator<T> it = getValue().keySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            Integer num = (Integer) map2.get((String) next);
            if (num != null && num.intValue() == i) {
                obj = next;
                break;
            }
        }
        String str = (String) obj;
        return str != null ? str : elementName;
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonTreeDecoder, kotlinx.serialization.encoding.CompositeDecoder
    public void endStructure(SerialDescriptor serialDescriptor) {
        Set setCachedSerialNames;
        JsonConfiguration jsonConfiguration = this.configuration;
        if (jsonConfiguration.ignoreUnknownKeys || (serialDescriptor.getKind() instanceof PolymorphicKind)) {
            return;
        }
        Json json = this.json;
        Utf8.namingStrategy(serialDescriptor, json);
        if (jsonConfiguration.useAlternativeNames) {
            Set setCachedSerialNames2 = ActualKt.cachedSerialNames(serialDescriptor);
            ViewModelStore viewModelStore = json._schemaCache;
            UInt.Companion companion = Utf8.JsonDeserializationNamesKey;
            Map map = (Map) viewModelStore.map.get(serialDescriptor);
            Object obj = map != null ? map.get(companion) : null;
            if (obj == null) {
                obj = null;
            }
            Map map2 = (Map) obj;
            Set setKeySet = map2 != null ? map2.keySet() : null;
            if (setKeySet == null) {
                setKeySet = EmptySet.INSTANCE;
            }
            Integer numValueOf = Integer.valueOf(setKeySet.size());
            LinkedHashSet linkedHashSet = new LinkedHashSet(UnsignedKt.mapCapacity(numValueOf != null ? setCachedSerialNames2.size() + numValueOf.intValue() : setCachedSerialNames2.size() * 2));
            linkedHashSet.addAll(setCachedSerialNames2);
            CollectionsKt__ReversedViewsKt.addAll(setKeySet, linkedHashSet);
            setCachedSerialNames = linkedHashSet;
        } else {
            setCachedSerialNames = ActualKt.cachedSerialNames(serialDescriptor);
        }
        for (String str : getValue().keySet()) {
            if (!setCachedSerialNames.contains(str) && !UnsignedKt.areEqual(str, this.polyDiscriminator)) {
                throw Sui.JsonDecodingException("Encountered an unknown key '" + str + "'.\nUse 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.\nCurrent input: " + ((Object) Sui.minify(getValue().toString(), -1)), -1);
            }
        }
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonTreeDecoder
    public JsonObject getValue() {
        return this.value;
    }
}
