package kotlinx.serialization.json;

import kotlin.ResultKt;
import kotlin.ULong;
import kotlin.UnsignedKt;
import kotlin.jvm.internal.Reflection;
import kotlin.text.ScreenFloatValueRegEx;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.InlineClassDescriptor;
import kotlinx.serialization.internal.PrimitiveSerialDescriptor;
import kotlinx.serialization.internal.ULongSerializer;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class JsonLiteralSerializer implements KSerializer {
    public static final JsonLiteralSerializer INSTANCE = new JsonLiteralSerializer();
    public static final PrimitiveSerialDescriptor descriptor = Sui.PrimitiveSerialDescriptor("kotlinx.serialization.json.JsonLiteral");

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        JsonElement jsonElementDecodeJsonElement = UnsignedKt.asJsonDecoder(decoder).decodeJsonElement();
        if (jsonElementDecodeJsonElement instanceof JsonLiteral) {
            return (JsonLiteral) jsonElementDecodeJsonElement;
        }
        throw Sui.JsonDecodingException("Unexpected JSON element, expected JsonLiteral, had " + Reflection.getOrCreateKotlinClass(jsonElementDecodeJsonElement.getClass()), jsonElementDecodeJsonElement.toString(), -1);
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        long jLongValue;
        JsonLiteral jsonLiteral = (JsonLiteral) obj;
        UnsignedKt.access$verify(encoder);
        String str = jsonLiteral.content;
        if (!jsonLiteral.isString) {
            SerialDescriptor serialDescriptor = jsonLiteral.coerceToInlineType;
            if (serialDescriptor == null) {
                InlineClassDescriptor inlineClassDescriptor = JsonElementKt.jsonUnquotedLiteralDescriptor;
                Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str);
                if (longOrNull != null) {
                    jLongValue = longOrNull.longValue();
                } else {
                    ULong uLongOrNull = ResultKt.toULongOrNull(str);
                    if (uLongOrNull != null) {
                        encoder = encoder.encodeInline(ULongSerializer.descriptor);
                        jLongValue = uLongOrNull.data;
                    } else {
                        String str2 = jsonLiteral.content;
                        Double dValueOf = ScreenFloatValueRegEx.value.nativePattern.matcher(str2).matches() ? Double.valueOf(Double.parseDouble(str2)) : null;
                        if (dValueOf != null) {
                            encoder.encodeDouble(dValueOf.doubleValue());
                            return;
                        }
                        Boolean booleanOrNull = JsonElementKt.getBooleanOrNull(jsonLiteral);
                        if (booleanOrNull != null) {
                            encoder.encodeBoolean(booleanOrNull.booleanValue());
                            return;
                        }
                    }
                }
                encoder.encodeLong(jLongValue);
                return;
            }
            encoder = encoder.encodeInline(serialDescriptor);
        }
        encoder.encodeString(str);
    }
}
