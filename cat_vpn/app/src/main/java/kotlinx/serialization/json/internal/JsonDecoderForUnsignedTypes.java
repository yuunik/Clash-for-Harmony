package kotlinx.serialization.json.internal;

import kotlin.ResultKt;
import kotlin.UByte;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.UShort;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.json.Json;

/* JADX INFO: loaded from: classes.dex */
public final class JsonDecoderForUnsignedTypes extends ResultKt {
    public final StringJsonLexer lexer;
    public final UInt.Companion serializersModule;

    public JsonDecoderForUnsignedTypes(StringJsonLexer stringJsonLexer, Json json) {
        this.lexer = stringJsonLexer;
        this.serializersModule = json.serializersModule;
    }

    @Override // kotlin.ResultKt, kotlinx.serialization.encoding.Decoder
    public final byte decodeByte() {
        UByte uByte;
        StringJsonLexer stringJsonLexer = this.lexer;
        String strConsumeStringLenient = stringJsonLexer.consumeStringLenient();
        try {
            UInt uIntOrNull$1 = ResultKt.toUIntOrNull$1(strConsumeStringLenient);
            if (uIntOrNull$1 != null) {
                int i = uIntOrNull$1.data;
                uByte = Integer.compare(Integer.MIN_VALUE ^ i, -2147483393) > 0 ? null : new UByte((byte) i);
            }
            if (uByte != null) {
                return uByte.data;
            }
            StringsKt__StringNumberConversionsKt.numberFormatError(strConsumeStringLenient);
            throw null;
        } catch (IllegalArgumentException unused) {
            StringJsonLexer.fail$default(stringJsonLexer, "Failed to parse type 'UByte' for input '" + strConsumeStringLenient + '\'', 0, null, 6);
            throw null;
        }
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public final int decodeElementIndex(SerialDescriptor serialDescriptor) {
        throw new IllegalStateException("unsupported".toString());
    }

    @Override // kotlin.ResultKt, kotlinx.serialization.encoding.Decoder
    public final int decodeInt() {
        StringJsonLexer stringJsonLexer = this.lexer;
        String strConsumeStringLenient = stringJsonLexer.consumeStringLenient();
        try {
            UInt uIntOrNull$1 = ResultKt.toUIntOrNull$1(strConsumeStringLenient);
            if (uIntOrNull$1 != null) {
                return uIntOrNull$1.data;
            }
            StringsKt__StringNumberConversionsKt.numberFormatError(strConsumeStringLenient);
            throw null;
        } catch (IllegalArgumentException unused) {
            StringJsonLexer.fail$default(stringJsonLexer, "Failed to parse type 'UInt' for input '" + strConsumeStringLenient + '\'', 0, null, 6);
            throw null;
        }
    }

    @Override // kotlin.ResultKt, kotlinx.serialization.encoding.Decoder
    public final long decodeLong() {
        StringJsonLexer stringJsonLexer = this.lexer;
        String strConsumeStringLenient = stringJsonLexer.consumeStringLenient();
        try {
            ULong uLongOrNull = ResultKt.toULongOrNull(strConsumeStringLenient);
            if (uLongOrNull != null) {
                return uLongOrNull.data;
            }
            StringsKt__StringNumberConversionsKt.numberFormatError(strConsumeStringLenient);
            throw null;
        } catch (IllegalArgumentException unused) {
            StringJsonLexer.fail$default(stringJsonLexer, "Failed to parse type 'ULong' for input '" + strConsumeStringLenient + '\'', 0, null, 6);
            throw null;
        }
    }

    @Override // kotlin.ResultKt, kotlinx.serialization.encoding.Decoder
    public final short decodeShort() {
        UShort uShort;
        StringJsonLexer stringJsonLexer = this.lexer;
        String strConsumeStringLenient = stringJsonLexer.consumeStringLenient();
        try {
            UInt uIntOrNull$1 = ResultKt.toUIntOrNull$1(strConsumeStringLenient);
            if (uIntOrNull$1 != null) {
                int i = uIntOrNull$1.data;
                uShort = Integer.compare(Integer.MIN_VALUE ^ i, -2147418113) > 0 ? null : new UShort((short) i);
            }
            if (uShort != null) {
                return uShort.data;
            }
            StringsKt__StringNumberConversionsKt.numberFormatError(strConsumeStringLenient);
            throw null;
        } catch (IllegalArgumentException unused) {
            StringJsonLexer.fail$default(stringJsonLexer, "Failed to parse type 'UShort' for input '" + strConsumeStringLenient + '\'', 0, null, 6);
            throw null;
        }
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public final UInt.Companion getSerializersModule() {
        return this.serializersModule;
    }
}
