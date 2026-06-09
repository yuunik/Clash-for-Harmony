package kotlinx.serialization.json.internal;

import java.util.NoSuchElementException;
import kotlin.UInt;
import kotlin.UnsignedKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.descriptors.PolymorphicKind;
import kotlinx.serialization.descriptors.PrimitiveKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialKind;
import kotlinx.serialization.descriptors.StructureKind;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.internal.InlineClassDescriptor;
import kotlinx.serialization.internal.NamedValueDecoder;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonConfiguration;
import kotlinx.serialization.json.JsonDecoder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonLiteral;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractJsonTreeDecoder extends NamedValueDecoder implements JsonDecoder {
    public final JsonConfiguration configuration;
    public final Json json;

    public AbstractJsonTreeDecoder(Json json) {
        this.json = json;
        this.configuration = json.configuration;
    }

    public static JsonLiteral asLiteral(JsonPrimitive jsonPrimitive, String str) {
        JsonLiteral jsonLiteral = jsonPrimitive instanceof JsonLiteral ? (JsonLiteral) jsonPrimitive : null;
        if (jsonLiteral != null) {
            return jsonLiteral;
        }
        throw Sui.JsonDecodingException("Unexpected 'null' when " + str + " was expected", -1);
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public CompositeDecoder beginStructure(SerialDescriptor serialDescriptor) {
        CompositeDecoder jsonTreeDecoder;
        JsonElement jsonElementCurrentObject = currentObject();
        SerialKind kind = serialDescriptor.getKind();
        boolean z = UnsignedKt.areEqual(kind, StructureKind.MAP.INSTANCE$2) ? true : kind instanceof PolymorphicKind;
        Json json = this.json;
        if (z) {
            if (!(jsonElementCurrentObject instanceof JsonArray)) {
                throw Sui.JsonDecodingException("Expected " + Reflection.getOrCreateKotlinClass(JsonArray.class) + " as the serialized body of " + serialDescriptor.getSerialName() + ", but had " + Reflection.getOrCreateKotlinClass(jsonElementCurrentObject.getClass()), -1);
            }
            jsonTreeDecoder = new JsonTreeListDecoder(json, (JsonArray) jsonElementCurrentObject);
        } else if (UnsignedKt.areEqual(kind, StructureKind.MAP.INSTANCE)) {
            SerialDescriptor serialDescriptorCarrierDescriptor = Sui.carrierDescriptor(serialDescriptor.getElementDescriptor(0), json.serializersModule);
            SerialKind kind2 = serialDescriptorCarrierDescriptor.getKind();
            if ((kind2 instanceof PrimitiveKind) || UnsignedKt.areEqual(kind2, SerialKind.ENUM.INSTANCE)) {
                if (!(jsonElementCurrentObject instanceof JsonObject)) {
                    throw Sui.JsonDecodingException("Expected " + Reflection.getOrCreateKotlinClass(JsonObject.class) + " as the serialized body of " + serialDescriptor.getSerialName() + ", but had " + Reflection.getOrCreateKotlinClass(jsonElementCurrentObject.getClass()), -1);
                }
                jsonTreeDecoder = new JsonTreeMapDecoder(json, (JsonObject) jsonElementCurrentObject);
            } else {
                if (!json.configuration.allowStructuredMapKeys) {
                    throw Sui.InvalidKeyKindException(serialDescriptorCarrierDescriptor);
                }
                if (!(jsonElementCurrentObject instanceof JsonArray)) {
                    throw Sui.JsonDecodingException("Expected " + Reflection.getOrCreateKotlinClass(JsonArray.class) + " as the serialized body of " + serialDescriptor.getSerialName() + ", but had " + Reflection.getOrCreateKotlinClass(jsonElementCurrentObject.getClass()), -1);
                }
                jsonTreeDecoder = new JsonTreeListDecoder(json, (JsonArray) jsonElementCurrentObject);
            }
        } else {
            if (!(jsonElementCurrentObject instanceof JsonObject)) {
                throw Sui.JsonDecodingException("Expected " + Reflection.getOrCreateKotlinClass(JsonObject.class) + " as the serialized body of " + serialDescriptor.getSerialName() + ", but had " + Reflection.getOrCreateKotlinClass(jsonElementCurrentObject.getClass()), -1);
            }
            jsonTreeDecoder = new JsonTreeDecoder(json, (JsonObject) jsonElementCurrentObject, null, null);
        }
        return jsonTreeDecoder;
    }

    public abstract JsonElement currentElement(String str);

    public final JsonElement currentObject() {
        JsonElement jsonElementCurrentElement;
        String str = (String) CollectionsKt___CollectionsKt.lastOrNull(this.tagStack);
        return (str == null || (jsonElementCurrentElement = currentElement(str)) == null) ? getValue() : jsonElementCurrentElement;
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public final Decoder decodeInline(SerialDescriptor serialDescriptor) {
        if (CollectionsKt___CollectionsKt.lastOrNull(this.tagStack) != null) {
            return decodeTaggedInline(popTag(), serialDescriptor);
        }
        return new JsonPrimitiveDecoder(this.json, getValue()).decodeInline(serialDescriptor);
    }

    @Override // kotlinx.serialization.json.JsonDecoder
    public final JsonElement decodeJsonElement() {
        return currentObject();
    }

    @Override // kotlinx.serialization.internal.NamedValueDecoder, kotlinx.serialization.encoding.Decoder
    public boolean decodeNotNullMark() {
        return !(currentObject() instanceof JsonNull);
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public final Object decodeSerializableValue$1(DeserializationStrategy deserializationStrategy) {
        return UnsignedKt.decodeSerializableValuePolymorphic(this, deserializationStrategy);
    }

    @Override // kotlinx.serialization.internal.NamedValueDecoder
    public final boolean decodeTaggedBoolean(Object obj) {
        String str = (String) obj;
        JsonPrimitive primitiveValue = getPrimitiveValue(str);
        if (!this.json.configuration.isLenient && asLiteral(primitiveValue, "boolean").isString) {
            throw Sui.JsonDecodingException("Boolean literal for key '" + str + "' should be unquoted.\nUse 'isLenient = true' in 'Json {}` builder to accept non-compliant JSON.", currentObject().toString(), -1);
        }
        try {
            Boolean booleanOrNull = JsonElementKt.getBooleanOrNull(primitiveValue);
            if (booleanOrNull != null) {
                return booleanOrNull.booleanValue();
            }
            throw new IllegalArgumentException();
        } catch (IllegalArgumentException unused) {
            unparsedPrimitive("boolean");
            throw null;
        }
    }

    @Override // kotlinx.serialization.internal.NamedValueDecoder
    public final byte decodeTaggedByte(Object obj) {
        JsonPrimitive primitiveValue = getPrimitiveValue((String) obj);
        try {
            InlineClassDescriptor inlineClassDescriptor = JsonElementKt.jsonUnquotedLiteralDescriptor;
            int i = Integer.parseInt(primitiveValue.getContent());
            Byte bValueOf = -128 <= i && i <= 127 ? Byte.valueOf((byte) i) : null;
            if (bValueOf != null) {
                return bValueOf.byteValue();
            }
            unparsedPrimitive("byte");
            throw null;
        } catch (IllegalArgumentException unused) {
            unparsedPrimitive("byte");
            throw null;
        }
    }

    @Override // kotlinx.serialization.internal.NamedValueDecoder
    public final char decodeTaggedChar(Object obj) {
        try {
            String content = getPrimitiveValue((String) obj).getContent();
            int length = content.length();
            if (length == 0) {
                throw new NoSuchElementException("Char sequence is empty.");
            }
            if (length == 1) {
                return content.charAt(0);
            }
            throw new IllegalArgumentException("Char sequence has more than one element.");
        } catch (IllegalArgumentException unused) {
            unparsedPrimitive("char");
            throw null;
        }
    }

    @Override // kotlinx.serialization.internal.NamedValueDecoder
    public final double decodeTaggedDouble(Object obj) {
        String str = (String) obj;
        JsonPrimitive primitiveValue = getPrimitiveValue(str);
        try {
            InlineClassDescriptor inlineClassDescriptor = JsonElementKt.jsonUnquotedLiteralDescriptor;
            double d = Double.parseDouble(primitiveValue.getContent());
            if (!this.json.configuration.allowSpecialFloatingPointValues) {
                if (!((Double.isInfinite(d) || Double.isNaN(d)) ? false : true)) {
                    throw Sui.InvalidFloatingPointDecoded(Double.valueOf(d), str, currentObject().toString());
                }
            }
            return d;
        } catch (IllegalArgumentException unused) {
            unparsedPrimitive("double");
            throw null;
        }
    }

    @Override // kotlinx.serialization.internal.NamedValueDecoder
    public final float decodeTaggedFloat(Object obj) {
        String str = (String) obj;
        JsonPrimitive primitiveValue = getPrimitiveValue(str);
        try {
            InlineClassDescriptor inlineClassDescriptor = JsonElementKt.jsonUnquotedLiteralDescriptor;
            float f = Float.parseFloat(primitiveValue.getContent());
            if (!this.json.configuration.allowSpecialFloatingPointValues) {
                if (!((Float.isInfinite(f) || Float.isNaN(f)) ? false : true)) {
                    throw Sui.InvalidFloatingPointDecoded(Float.valueOf(f), str, currentObject().toString());
                }
            }
            return f;
        } catch (IllegalArgumentException unused) {
            unparsedPrimitive("float");
            throw null;
        }
    }

    @Override // kotlinx.serialization.internal.NamedValueDecoder
    public final Decoder decodeTaggedInline(Object obj, SerialDescriptor serialDescriptor) {
        String str = (String) obj;
        if (StreamingJsonEncoderKt.isUnsignedNumber(serialDescriptor)) {
            return new JsonDecoderForUnsignedTypes(new StringJsonLexer(getPrimitiveValue(str).getContent()), this.json);
        }
        this.tagStack.add(str);
        return this;
    }

    @Override // kotlinx.serialization.internal.NamedValueDecoder
    public final short decodeTaggedShort(Object obj) {
        JsonPrimitive primitiveValue = getPrimitiveValue((String) obj);
        try {
            InlineClassDescriptor inlineClassDescriptor = JsonElementKt.jsonUnquotedLiteralDescriptor;
            int i = Integer.parseInt(primitiveValue.getContent());
            Short shValueOf = -32768 <= i && i <= 32767 ? Short.valueOf((short) i) : null;
            if (shValueOf != null) {
                return shValueOf.shortValue();
            }
            unparsedPrimitive("short");
            throw null;
        } catch (IllegalArgumentException unused) {
            unparsedPrimitive("short");
            throw null;
        }
    }

    @Override // kotlinx.serialization.internal.NamedValueDecoder
    public final String decodeTaggedString(Object obj) {
        String str = (String) obj;
        JsonPrimitive primitiveValue = getPrimitiveValue(str);
        if (this.json.configuration.isLenient || asLiteral(primitiveValue, "string").isString) {
            if (primitiveValue instanceof JsonNull) {
                throw Sui.JsonDecodingException("Unexpected 'null' value instead of string literal", currentObject().toString(), -1);
            }
            return primitiveValue.getContent();
        }
        throw Sui.JsonDecodingException("String literal for key '" + str + "' should be quoted.\nUse 'isLenient = true' in 'Json {}` builder to accept non-compliant JSON.", currentObject().toString(), -1);
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public void endStructure(SerialDescriptor serialDescriptor) {
    }

    @Override // kotlinx.serialization.json.JsonDecoder
    public final Json getJson() {
        return this.json;
    }

    public final JsonPrimitive getPrimitiveValue(String str) {
        JsonElement jsonElementCurrentElement = currentElement(str);
        JsonPrimitive jsonPrimitive = jsonElementCurrentElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElementCurrentElement : null;
        if (jsonPrimitive != null) {
            return jsonPrimitive;
        }
        throw Sui.JsonDecodingException("Expected JsonPrimitive at " + str + ", found " + jsonElementCurrentElement, currentObject().toString(), -1);
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public final UInt.Companion getSerializersModule() {
        return this.json.serializersModule;
    }

    public abstract JsonElement getValue();

    public final void unparsedPrimitive(String str) {
        throw Sui.JsonDecodingException("Failed to parse '" + str + '\'', currentObject().toString(), -1);
    }
}
