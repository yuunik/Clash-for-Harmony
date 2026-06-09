package kotlinx.serialization.json.internal;

import androidx.compose.animation.core.AnimationEndReason$EnumUnboxingLocalUtility;
import java.util.Arrays;
import kotlin.ResultKt;
import kotlin.UInt;
import kotlin.reflect.KVariance$EnumUnboxingLocalUtility;
import kotlinx.coroutines.internal.Symbol;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonConfiguration;
import kotlinx.serialization.json.JsonDecoder;
import kotlinx.serialization.json.JsonElement;
import okio.Utf8;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class StreamingJsonDecoder extends ResultKt implements JsonDecoder {
    public final JsonConfiguration configuration;
    public int currentIndex = -1;
    public Symbol discriminatorHolder;
    public final JsonElementMarker elementMarker;
    public final Json json;
    public final StringJsonLexer lexer;
    public final int mode;
    public final UInt.Companion serializersModule;

    public StreamingJsonDecoder(Json json, int i, StringJsonLexer stringJsonLexer, SerialDescriptor serialDescriptor, Symbol symbol) {
        this.json = json;
        this.mode = i;
        this.lexer = stringJsonLexer;
        this.serializersModule = json.serializersModule;
        this.discriminatorHolder = symbol;
        JsonConfiguration jsonConfiguration = json.configuration;
        this.configuration = jsonConfiguration;
        this.elementMarker = jsonConfiguration.explicitNulls ? null : new JsonElementMarker(serialDescriptor);
    }

    @Override // kotlin.ResultKt, kotlinx.serialization.encoding.Decoder
    public final CompositeDecoder beginStructure(SerialDescriptor serialDescriptor) {
        Json json = this.json;
        int iSwitchMode = Sui.switchMode(serialDescriptor, json);
        StringJsonLexer stringJsonLexer = this.lexer;
        JsonPath jsonPath = stringJsonLexer.path;
        int i = jsonPath.currentDepth + 1;
        jsonPath.currentDepth = i;
        Object[] objArr = jsonPath.currentObjectPath;
        if (i == objArr.length) {
            int i2 = i * 2;
            jsonPath.currentObjectPath = Arrays.copyOf(objArr, i2);
            jsonPath.indicies = Arrays.copyOf((int[]) jsonPath.indicies, i2);
        }
        jsonPath.currentObjectPath[i] = serialDescriptor;
        stringJsonLexer.consumeNextToken(KVariance$EnumUnboxingLocalUtility.getBegin(iSwitchMode));
        if (stringJsonLexer.peekNextToken() != 4) {
            int iOrdinal = AnimationEndReason$EnumUnboxingLocalUtility.ordinal(iSwitchMode);
            return (iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3) ? new StreamingJsonDecoder(this.json, iSwitchMode, this.lexer, serialDescriptor, this.discriminatorHolder) : (this.mode == iSwitchMode && json.configuration.explicitNulls) ? this : new StreamingJsonDecoder(this.json, iSwitchMode, this.lexer, serialDescriptor, this.discriminatorHolder);
        }
        StringJsonLexer.fail$default(stringJsonLexer, "Unexpected leading comma", 0, null, 6);
        throw null;
    }

    @Override // kotlin.ResultKt, kotlinx.serialization.encoding.Decoder
    public final boolean decodeBoolean() {
        boolean z;
        boolean z2 = this.configuration.isLenient;
        StringJsonLexer stringJsonLexer = this.lexer;
        if (!z2) {
            return stringJsonLexer.consumeBoolean(stringJsonLexer.skipWhitespaces());
        }
        int iSkipWhitespaces = stringJsonLexer.skipWhitespaces();
        String str = stringJsonLexer.source;
        if (iSkipWhitespaces == str.length()) {
            StringJsonLexer.fail$default(stringJsonLexer, "EOF", 0, null, 6);
            throw null;
        }
        if (str.charAt(iSkipWhitespaces) == '\"') {
            iSkipWhitespaces++;
            z = true;
        } else {
            z = false;
        }
        boolean zConsumeBoolean = stringJsonLexer.consumeBoolean(iSkipWhitespaces);
        if (!z) {
            return zConsumeBoolean;
        }
        if (stringJsonLexer.currentPosition == str.length()) {
            StringJsonLexer.fail$default(stringJsonLexer, "EOF", 0, null, 6);
            throw null;
        }
        if (str.charAt(stringJsonLexer.currentPosition) == '\"') {
            stringJsonLexer.currentPosition++;
            return zConsumeBoolean;
        }
        StringJsonLexer.fail$default(stringJsonLexer, "Expected closing quotation mark", 0, null, 6);
        throw null;
    }

    @Override // kotlin.ResultKt, kotlinx.serialization.encoding.Decoder
    public final byte decodeByte() {
        StringJsonLexer stringJsonLexer = this.lexer;
        long jConsumeNumericLiteral = stringJsonLexer.consumeNumericLiteral();
        byte b = (byte) jConsumeNumericLiteral;
        if (jConsumeNumericLiteral == b) {
            return b;
        }
        StringJsonLexer.fail$default(stringJsonLexer, "Failed to parse byte for input '" + jConsumeNumericLiteral + '\'', 0, null, 6);
        throw null;
    }

    @Override // kotlin.ResultKt, kotlinx.serialization.encoding.Decoder
    public final char decodeChar() {
        StringJsonLexer stringJsonLexer = this.lexer;
        String strConsumeStringLenient = stringJsonLexer.consumeStringLenient();
        if (strConsumeStringLenient.length() == 1) {
            return strConsumeStringLenient.charAt(0);
        }
        StringJsonLexer.fail$default(stringJsonLexer, "Expected single char, but got '" + strConsumeStringLenient + '\'', 0, null, 6);
        throw null;
    }

    @Override // kotlin.ResultKt, kotlinx.serialization.encoding.Decoder
    public final double decodeDouble() {
        StringJsonLexer stringJsonLexer = this.lexer;
        String strConsumeStringLenient = stringJsonLexer.consumeStringLenient();
        boolean z = false;
        try {
            double d = Double.parseDouble(strConsumeStringLenient);
            if (!this.json.configuration.allowSpecialFloatingPointValues) {
                if (!Double.isInfinite(d) && !Double.isNaN(d)) {
                    z = true;
                }
                if (!z) {
                    Sui.throwInvalidFloatingPointDecoded(stringJsonLexer, Double.valueOf(d));
                    throw null;
                }
            }
            return d;
        } catch (IllegalArgumentException unused) {
            StringJsonLexer.fail$default(stringJsonLexer, "Failed to parse type 'double' for input '" + strConsumeStringLenient + '\'', 0, null, 6);
            throw null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:90:0x0113, code lost:
    
        if (r5 == null) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0115, code lost:
    
        r1 = r5.origin;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0119, code lost:
    
        if (r6 >= 64) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x011b, code lost:
    
        r1.lowerMarks |= 1 << r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0124, code lost:
    
        r3 = (r6 >>> 6) - 1;
        r1 = r1.highMarksArray;
        r1[r3] = (1 << (r6 & 63)) | r1[r3];
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0135, code lost:
    
        r10 = r6;
     */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0113 A[EDGE_INSN: B:185:0x0113->B:90:0x0113 BREAK  A[LOOP:0: B:49:0x008d->B:151:0x0226], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x010c  */
    @Override // kotlinx.serialization.encoding.CompositeDecoder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int decodeElementIndex(kotlinx.serialization.descriptors.SerialDescriptor r20) {
        /*
            Method dump skipped, instruction units count: 693
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.serialization.json.internal.StreamingJsonDecoder.decodeElementIndex(kotlinx.serialization.descriptors.SerialDescriptor):int");
    }

    @Override // kotlin.ResultKt, kotlinx.serialization.encoding.Decoder
    public final int decodeEnum(SerialDescriptor serialDescriptor) {
        return Utf8.getJsonNameIndexOrThrow(serialDescriptor, this.json, decodeString(), " at path ".concat(this.lexer.path.getPath()));
    }

    @Override // kotlin.ResultKt, kotlinx.serialization.encoding.Decoder
    public final float decodeFloat() {
        StringJsonLexer stringJsonLexer = this.lexer;
        String strConsumeStringLenient = stringJsonLexer.consumeStringLenient();
        boolean z = false;
        try {
            float f = Float.parseFloat(strConsumeStringLenient);
            if (!this.json.configuration.allowSpecialFloatingPointValues) {
                if (!Float.isInfinite(f) && !Float.isNaN(f)) {
                    z = true;
                }
                if (!z) {
                    Sui.throwInvalidFloatingPointDecoded(stringJsonLexer, Float.valueOf(f));
                    throw null;
                }
            }
            return f;
        } catch (IllegalArgumentException unused) {
            StringJsonLexer.fail$default(stringJsonLexer, "Failed to parse type 'float' for input '" + strConsumeStringLenient + '\'', 0, null, 6);
            throw null;
        }
    }

    @Override // kotlin.ResultKt, kotlinx.serialization.encoding.Decoder
    public final Decoder decodeInline(SerialDescriptor serialDescriptor) {
        return StreamingJsonEncoderKt.isUnsignedNumber(serialDescriptor) ? new JsonDecoderForUnsignedTypes(this.lexer, this.json) : this;
    }

    @Override // kotlin.ResultKt, kotlinx.serialization.encoding.Decoder
    public final int decodeInt() {
        StringJsonLexer stringJsonLexer = this.lexer;
        long jConsumeNumericLiteral = stringJsonLexer.consumeNumericLiteral();
        int i = (int) jConsumeNumericLiteral;
        if (jConsumeNumericLiteral == i) {
            return i;
        }
        StringJsonLexer.fail$default(stringJsonLexer, "Failed to parse int for input '" + jConsumeNumericLiteral + '\'', 0, null, 6);
        throw null;
    }

    @Override // kotlinx.serialization.json.JsonDecoder
    public final JsonElement decodeJsonElement() {
        return new JsonTreeReader(this.json.configuration, this.lexer).read();
    }

    @Override // kotlin.ResultKt, kotlinx.serialization.encoding.Decoder
    public final long decodeLong() {
        return this.lexer.consumeNumericLiteral();
    }

    @Override // kotlin.ResultKt, kotlinx.serialization.encoding.Decoder
    public final boolean decodeNotNullMark() {
        JsonElementMarker jsonElementMarker = this.elementMarker;
        return ((jsonElementMarker != null ? jsonElementMarker.isUnmarkedNull : false) || this.lexer.tryConsumeNull(true)) ? false : true;
    }

    @Override // kotlin.ResultKt, kotlinx.serialization.encoding.Decoder
    public final void decodeNull() {
    }

    @Override // kotlin.ResultKt, kotlinx.serialization.encoding.CompositeDecoder
    public final Object decodeSerializableElement(SerialDescriptor serialDescriptor, int i, DeserializationStrategy deserializationStrategy, Object obj) {
        boolean z = this.mode == 3 && (i & 1) == 0;
        StringJsonLexer stringJsonLexer = this.lexer;
        if (z) {
            JsonPath jsonPath = stringJsonLexer.path;
            int[] iArr = (int[]) jsonPath.indicies;
            int i2 = jsonPath.currentDepth;
            if (iArr[i2] == -2) {
                jsonPath.currentObjectPath[i2] = UInt.Companion.INSTANCE$1;
            }
        }
        Object objDecodeSerializableValue$1 = decodeSerializableValue$1(deserializationStrategy);
        if (z) {
            JsonPath jsonPath2 = stringJsonLexer.path;
            int[] iArr2 = (int[]) jsonPath2.indicies;
            int i3 = jsonPath2.currentDepth;
            if (iArr2[i3] != -2) {
                int i4 = i3 + 1;
                jsonPath2.currentDepth = i4;
                Object[] objArr = jsonPath2.currentObjectPath;
                if (i4 == objArr.length) {
                    int i5 = i4 * 2;
                    jsonPath2.currentObjectPath = Arrays.copyOf(objArr, i5);
                    jsonPath2.indicies = Arrays.copyOf((int[]) jsonPath2.indicies, i5);
                }
            }
            Object[] objArr2 = jsonPath2.currentObjectPath;
            int i6 = jsonPath2.currentDepth;
            objArr2[i6] = objDecodeSerializableValue$1;
            ((int[]) jsonPath2.indicies)[i6] = -2;
        }
        return objDecodeSerializableValue$1;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0052 A[Catch: MissingFieldException -> 0x0076, TryCatch #0 {MissingFieldException -> 0x0076, blocks: (B:3:0x0004, B:5:0x0008, B:8:0x000f, B:24:0x004d, B:26:0x0052, B:28:0x005b, B:30:0x0060, B:23:0x004a, B:33:0x006e, B:34:0x0070, B:35:0x0071, B:9:0x001d, B:13:0x0028, B:15:0x0031, B:17:0x0037, B:21:0x0041, B:22:0x0046, B:14:0x002d), top: B:43:0x0004, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005b A[Catch: MissingFieldException -> 0x0076, TryCatch #0 {MissingFieldException -> 0x0076, blocks: (B:3:0x0004, B:5:0x0008, B:8:0x000f, B:24:0x004d, B:26:0x0052, B:28:0x005b, B:30:0x0060, B:23:0x004a, B:33:0x006e, B:34:0x0070, B:35:0x0071, B:9:0x001d, B:13:0x0028, B:15:0x0031, B:17:0x0037, B:21:0x0041, B:22:0x0046, B:14:0x002d), top: B:43:0x0004, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0060 A[Catch: MissingFieldException -> 0x0076, TryCatch #0 {MissingFieldException -> 0x0076, blocks: (B:3:0x0004, B:5:0x0008, B:8:0x000f, B:24:0x004d, B:26:0x0052, B:28:0x005b, B:30:0x0060, B:23:0x004a, B:33:0x006e, B:34:0x0070, B:35:0x0071, B:9:0x001d, B:13:0x0028, B:15:0x0031, B:17:0x0037, B:21:0x0041, B:22:0x0046, B:14:0x002d), top: B:43:0x0004, inners: #1 }] */
    @Override // kotlin.ResultKt, kotlinx.serialization.encoding.Decoder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object decodeSerializableValue$1(kotlinx.serialization.DeserializationStrategy r8) {
        /*
            r7 = this;
            kotlinx.serialization.json.internal.StringJsonLexer r0 = r7.lexer
            kotlinx.serialization.json.Json r1 = r7.json
            boolean r2 = r8 instanceof kotlinx.serialization.internal.AbstractPolymorphicSerializer     // Catch: kotlinx.serialization.MissingFieldException -> L76
            if (r2 == 0) goto L71
            kotlinx.serialization.json.JsonConfiguration r2 = r1.configuration     // Catch: kotlinx.serialization.MissingFieldException -> L76
            boolean r2 = r2.useArrayPolymorphism     // Catch: kotlinx.serialization.MissingFieldException -> L76
            if (r2 == 0) goto Lf
            goto L71
        Lf:
            kotlinx.serialization.descriptors.SerialDescriptor r2 = r8.getDescriptor()     // Catch: kotlinx.serialization.MissingFieldException -> L76
            java.lang.String r1 = kotlin.UnsignedKt.classDiscriminator(r2, r1)     // Catch: kotlinx.serialization.MissingFieldException -> L76
            kotlinx.serialization.json.JsonConfiguration r2 = r7.configuration     // Catch: kotlinx.serialization.MissingFieldException -> L76
            boolean r2 = r2.isLenient     // Catch: kotlinx.serialization.MissingFieldException -> L76
            int r3 = r0.currentPosition     // Catch: kotlinx.serialization.MissingFieldException -> L76
            byte r4 = r0.consumeNextToken()     // Catch: java.lang.Throwable -> L6d
            r5 = 6
            r6 = 0
            if (r4 == r5) goto L26
            goto L4d
        L26:
            if (r2 == 0) goto L2d
            java.lang.String r4 = r0.consumeKeyString()     // Catch: java.lang.Throwable -> L6d
            goto L31
        L2d:
            java.lang.String r4 = r0.consumeStringLenientNotNull()     // Catch: java.lang.Throwable -> L6d
        L31:
            boolean r4 = kotlin.UnsignedKt.areEqual(r4, r1)     // Catch: java.lang.Throwable -> L6d
            if (r4 == 0) goto L4d
            byte r4 = r0.consumeNextToken()     // Catch: java.lang.Throwable -> L6d
            r5 = 5
            if (r4 == r5) goto L3f
            goto L4d
        L3f:
            if (r2 == 0) goto L46
            java.lang.String r2 = r0.consumeString$1()     // Catch: java.lang.Throwable -> L6d
            goto L4a
        L46:
            java.lang.String r2 = r0.consumeStringLenientNotNull()     // Catch: java.lang.Throwable -> L6d
        L4a:
            r0.currentPosition = r3     // Catch: kotlinx.serialization.MissingFieldException -> L76
            goto L50
        L4d:
            r0.currentPosition = r3     // Catch: kotlinx.serialization.MissingFieldException -> L76
            r2 = r6
        L50:
            if (r2 == 0) goto L59
            r3 = r8
            kotlinx.serialization.internal.AbstractPolymorphicSerializer r3 = (kotlinx.serialization.internal.AbstractPolymorphicSerializer) r3     // Catch: kotlinx.serialization.MissingFieldException -> L76
            kotlinx.serialization.DeserializationStrategy r6 = r3.findPolymorphicSerializerOrNull(r7, r2)     // Catch: kotlinx.serialization.MissingFieldException -> L76
        L59:
            if (r6 != 0) goto L60
            java.lang.Object r8 = kotlin.UnsignedKt.decodeSerializableValuePolymorphic(r7, r8)     // Catch: kotlinx.serialization.MissingFieldException -> L76
            return r8
        L60:
            kotlinx.coroutines.internal.Symbol r8 = new kotlinx.coroutines.internal.Symbol     // Catch: kotlinx.serialization.MissingFieldException -> L76
            r2 = 2
            r8.<init>(r1, r2)     // Catch: kotlinx.serialization.MissingFieldException -> L76
            r7.discriminatorHolder = r8     // Catch: kotlinx.serialization.MissingFieldException -> L76
            java.lang.Object r8 = r6.deserialize(r7)     // Catch: kotlinx.serialization.MissingFieldException -> L76
            return r8
        L6d:
            r8 = move-exception
            r0.currentPosition = r3     // Catch: kotlinx.serialization.MissingFieldException -> L76
            throw r8     // Catch: kotlinx.serialization.MissingFieldException -> L76
        L71:
            java.lang.Object r8 = r8.deserialize(r7)     // Catch: kotlinx.serialization.MissingFieldException -> L76
            return r8
        L76:
            r8 = move-exception
            java.lang.String r1 = r8.getMessage()
            r2 = 0
            java.lang.String r3 = "at path"
            boolean r1 = kotlin.text.StringsKt__StringsKt.contains(r1, r3, r2)
            if (r1 == 0) goto L85
            throw r8
        L85:
            kotlinx.serialization.MissingFieldException r1 = new kotlinx.serialization.MissingFieldException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = r8.getMessage()
            r2.append(r3)
            java.lang.String r3 = " at path: "
            r2.append(r3)
            kotlinx.serialization.json.internal.JsonPath r0 = r0.path
            java.lang.String r0 = r0.getPath()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            java.util.List r2 = r8.missingFields
            r1.<init>(r2, r0, r8)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.serialization.json.internal.StreamingJsonDecoder.decodeSerializableValue$1(kotlinx.serialization.DeserializationStrategy):java.lang.Object");
    }

    @Override // kotlin.ResultKt, kotlinx.serialization.encoding.Decoder
    public final short decodeShort() {
        StringJsonLexer stringJsonLexer = this.lexer;
        long jConsumeNumericLiteral = stringJsonLexer.consumeNumericLiteral();
        short s = (short) jConsumeNumericLiteral;
        if (jConsumeNumericLiteral == s) {
            return s;
        }
        StringJsonLexer.fail$default(stringJsonLexer, "Failed to parse short for input '" + jConsumeNumericLiteral + '\'', 0, null, 6);
        throw null;
    }

    @Override // kotlin.ResultKt, kotlinx.serialization.encoding.Decoder
    public final String decodeString() {
        boolean z = this.configuration.isLenient;
        StringJsonLexer stringJsonLexer = this.lexer;
        return z ? stringJsonLexer.consumeStringLenientNotNull() : stringJsonLexer.consumeString$1();
    }

    @Override // kotlin.ResultKt, kotlinx.serialization.encoding.CompositeDecoder
    public final void endStructure(SerialDescriptor serialDescriptor) {
        if (this.json.configuration.ignoreUnknownKeys && serialDescriptor.getElementsCount() == 0) {
            while (decodeElementIndex(serialDescriptor) != -1) {
            }
        }
        char end = KVariance$EnumUnboxingLocalUtility.getEnd(this.mode);
        StringJsonLexer stringJsonLexer = this.lexer;
        stringJsonLexer.consumeNextToken(end);
        JsonPath jsonPath = stringJsonLexer.path;
        int i = jsonPath.currentDepth;
        int[] iArr = (int[]) jsonPath.indicies;
        if (iArr[i] == -2) {
            iArr[i] = -1;
            jsonPath.currentDepth = i - 1;
        }
        int i2 = jsonPath.currentDepth;
        if (i2 != -1) {
            jsonPath.currentDepth = i2 - 1;
        }
    }

    @Override // kotlinx.serialization.json.JsonDecoder
    public final Json getJson() {
        return this.json;
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public final UInt.Companion getSerializersModule() {
        return this.serializersModule;
    }
}
