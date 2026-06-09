package kotlinx.serialization.json;

import androidx.compose.animation.core.AnimationEndReason$EnumUnboxingLocalUtility;
import androidx.lifecycle.ViewModelStore;
import androidx.startup.StartupException;
import kotlin.UInt;
import kotlin.UnsignedKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.json.internal.Composer;
import kotlinx.serialization.json.internal.ComposerWithPrettyPrint;
import kotlinx.serialization.json.internal.JsonPrimitiveDecoder;
import kotlinx.serialization.json.internal.JsonToStringWriter;
import kotlinx.serialization.json.internal.JsonTreeDecoder;
import kotlinx.serialization.json.internal.JsonTreeListDecoder;
import kotlinx.serialization.json.internal.StreamingJsonDecoder;
import kotlinx.serialization.json.internal.StreamingJsonEncoder;
import kotlinx.serialization.json.internal.StringJsonLexer;

/* JADX INFO: loaded from: classes.dex */
public abstract class Json {
    public static final Default Default = new Default();
    public final ViewModelStore _schemaCache = new ViewModelStore(3);
    public final JsonConfiguration configuration;
    public final UInt.Companion serializersModule;

    public final class Default extends Json {
        public Default() {
            super(new JsonConfiguration(false, false, false, false, false, true, "    ", false, false, "type", false, true), UnsignedKt.EmptySerializersModule);
        }
    }

    public Json(JsonConfiguration jsonConfiguration, UInt.Companion companion) {
        this.configuration = jsonConfiguration;
        this.serializersModule = companion;
    }

    public final Object decodeFromJsonElement(KSerializer kSerializer, JsonElement jsonElement) {
        JsonDecoder jsonPrimitiveDecoder;
        if (jsonElement instanceof JsonObject) {
            jsonPrimitiveDecoder = new JsonTreeDecoder(this, (JsonObject) jsonElement, null, null);
        } else if (jsonElement instanceof JsonArray) {
            jsonPrimitiveDecoder = new JsonTreeListDecoder(this, (JsonArray) jsonElement);
        } else {
            if (!(jsonElement instanceof JsonLiteral ? true : UnsignedKt.areEqual(jsonElement, JsonNull.INSTANCE))) {
                throw new StartupException();
            }
            jsonPrimitiveDecoder = new JsonPrimitiveDecoder(this, (JsonPrimitive) jsonElement);
        }
        return UnsignedKt.decodeSerializableValuePolymorphic(jsonPrimitiveDecoder, kSerializer);
    }

    public final Object decodeFromString(KSerializer kSerializer, String str) {
        StringJsonLexer stringJsonLexer = new StringJsonLexer(str);
        Object objDecodeSerializableValue$1 = new StreamingJsonDecoder(this, 1, stringJsonLexer, kSerializer.getDescriptor(), null).decodeSerializableValue$1(kSerializer);
        if (stringJsonLexer.consumeNextToken() == 10) {
            return objDecodeSerializableValue$1;
        }
        StringJsonLexer.fail$default(stringJsonLexer, "Expected EOF after parsing, but had " + stringJsonLexer.source.charAt(stringJsonLexer.currentPosition - 1) + " instead", 0, null, 6);
        throw null;
    }

    public final String encodeToString(KSerializer kSerializer, Object obj) {
        JsonToStringWriter jsonToStringWriter = new JsonToStringWriter();
        try {
            new StreamingJsonEncoder(this.configuration.prettyPrint ? new ComposerWithPrettyPrint(jsonToStringWriter, this) : new Composer(jsonToStringWriter), this, 1, new StreamingJsonEncoder[AnimationEndReason$EnumUnboxingLocalUtility.values(4).length]).encodeSerializableValue(kSerializer, obj);
            return jsonToStringWriter.toString();
        } finally {
            jsonToStringWriter.release();
        }
    }
}
