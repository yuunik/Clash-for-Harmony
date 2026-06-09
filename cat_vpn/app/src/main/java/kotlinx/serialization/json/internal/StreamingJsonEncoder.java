package kotlinx.serialization.json.internal;

import androidx.compose.animation.core.AnimationEndReason$EnumUnboxingLocalUtility;
import androidx.compose.ui.ActualKt;
import kotlin.UInt;
import kotlin.UnsignedKt;
import kotlin.reflect.KVariance$EnumUnboxingLocalUtility;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SealedClassSerializer;
import kotlinx.serialization.descriptors.PolymorphicKind;
import kotlinx.serialization.descriptors.PrimitiveKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialKind;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.AbstractPolymorphicSerializer;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonConfiguration;
import kotlinx.serialization.json.JsonElementKt;
import okio.Utf8;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class StreamingJsonEncoder extends Sui {
    public final Composer composer;
    public final JsonConfiguration configuration;
    public boolean forceQuoting;
    public final Json json;
    public final int mode;
    public final StreamingJsonEncoder[] modeReuseCache;
    public String polymorphicDiscriminator;
    public final UInt.Companion serializersModule;

    public StreamingJsonEncoder(Composer composer, Json json, int i, StreamingJsonEncoder[] streamingJsonEncoderArr) {
        this.composer = composer;
        this.json = json;
        this.mode = i;
        this.modeReuseCache = streamingJsonEncoderArr;
        this.serializersModule = json.serializersModule;
        this.configuration = json.configuration;
        if (i == 0) {
            throw null;
        }
        int i2 = i - 1;
        if (streamingJsonEncoderArr != null) {
            StreamingJsonEncoder streamingJsonEncoder = streamingJsonEncoderArr[i2];
            if (streamingJsonEncoder == null && streamingJsonEncoder == this) {
                return;
            }
            streamingJsonEncoderArr[i2] = this;
        }
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final CompositeEncoder beginStructure(SerialDescriptor serialDescriptor) {
        StreamingJsonEncoder streamingJsonEncoder;
        Json json = this.json;
        int iSwitchMode = Sui.switchMode(serialDescriptor, json);
        char begin = KVariance$EnumUnboxingLocalUtility.getBegin(iSwitchMode);
        Composer composer = this.composer;
        if (begin != 0) {
            composer.print(begin);
            composer.indent();
        }
        if (this.polymorphicDiscriminator != null) {
            composer.nextItem();
            encodeString(this.polymorphicDiscriminator);
            composer.print(':');
            composer.space();
            encodeString(serialDescriptor.getSerialName());
            this.polymorphicDiscriminator = null;
        }
        if (this.mode == iSwitchMode) {
            return this;
        }
        StreamingJsonEncoder[] streamingJsonEncoderArr = this.modeReuseCache;
        return (streamingJsonEncoderArr == null || (streamingJsonEncoder = streamingJsonEncoderArr[AnimationEndReason$EnumUnboxingLocalUtility.ordinal(iSwitchMode)]) == null) ? new StreamingJsonEncoder(composer, json, iSwitchMode, streamingJsonEncoderArr) : streamingJsonEncoder;
    }

    @Override // rikka.sui.Sui, kotlinx.serialization.encoding.Encoder
    public final void encodeBoolean(boolean z) {
        if (this.forceQuoting) {
            encodeString(String.valueOf(z));
        } else {
            this.composer.writer.write(String.valueOf(z));
        }
    }

    @Override // rikka.sui.Sui, kotlinx.serialization.encoding.Encoder
    public final void encodeByte(byte b) {
        if (this.forceQuoting) {
            encodeString(String.valueOf((int) b));
        } else {
            this.composer.print(b);
        }
    }

    @Override // rikka.sui.Sui, kotlinx.serialization.encoding.Encoder
    public final void encodeChar(char c) {
        encodeString(String.valueOf(c));
    }

    @Override // rikka.sui.Sui, kotlinx.serialization.encoding.Encoder
    public final void encodeDouble(double d) {
        boolean z = this.forceQuoting;
        Composer composer = this.composer;
        if (z) {
            encodeString(String.valueOf(d));
        } else {
            composer.writer.write(String.valueOf(d));
        }
        if (this.configuration.allowSpecialFloatingPointValues) {
            return;
        }
        if (!((Double.isInfinite(d) || Double.isNaN(d)) ? false : true)) {
            throw Sui.InvalidFloatingPointEncoded(Double.valueOf(d), composer.writer.toString());
        }
    }

    @Override // rikka.sui.Sui
    public final void encodeElement(SerialDescriptor serialDescriptor, int i) {
        int iOrdinal = AnimationEndReason$EnumUnboxingLocalUtility.ordinal(this.mode);
        boolean z = true;
        Composer composer = this.composer;
        if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    if (!composer.writingFirst) {
                        composer.print(',');
                    }
                    composer.nextItem();
                    Utf8.namingStrategy(serialDescriptor, this.json);
                    encodeString(serialDescriptor.getElementName(i));
                    composer.print(':');
                    composer.space();
                    return;
                }
                if (i == 0) {
                    this.forceQuoting = true;
                }
                if (i == 1) {
                    composer.print(',');
                    composer.space();
                    this.forceQuoting = false;
                    return;
                }
                return;
            }
            if (!composer.writingFirst) {
                if (i % 2 == 0) {
                    composer.print(',');
                    composer.nextItem();
                } else {
                    composer.print(':');
                    composer.space();
                    z = false;
                }
                this.forceQuoting = z;
                return;
            }
            this.forceQuoting = true;
        } else if (!composer.writingFirst) {
            composer.print(',');
        }
        composer.nextItem();
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void encodeEnum(SerialDescriptor serialDescriptor, int i) {
        encodeString(serialDescriptor.getElementName(i));
    }

    @Override // rikka.sui.Sui, kotlinx.serialization.encoding.Encoder
    public final void encodeFloat(float f) {
        boolean z = this.forceQuoting;
        Composer composer = this.composer;
        if (z) {
            encodeString(String.valueOf(f));
        } else {
            composer.writer.write(String.valueOf(f));
        }
        if (this.configuration.allowSpecialFloatingPointValues) {
            return;
        }
        if (!((Float.isInfinite(f) || Float.isNaN(f)) ? false : true)) {
            throw Sui.InvalidFloatingPointEncoded(Float.valueOf(f), composer.writer.toString());
        }
    }

    @Override // rikka.sui.Sui, kotlinx.serialization.encoding.Encoder
    public final Encoder encodeInline(SerialDescriptor serialDescriptor) {
        boolean zIsUnsignedNumber = StreamingJsonEncoderKt.isUnsignedNumber(serialDescriptor);
        int i = this.mode;
        Json json = this.json;
        Composer composerForUnquotedLiterals = this.composer;
        if (zIsUnsignedNumber) {
            if (!(composerForUnquotedLiterals instanceof ComposerForUnsignedNumbers)) {
                composerForUnquotedLiterals = new ComposerForUnsignedNumbers(composerForUnquotedLiterals.writer, this.forceQuoting);
            }
            return new StreamingJsonEncoder(composerForUnquotedLiterals, json, i, null);
        }
        if (!(serialDescriptor.isInline() && UnsignedKt.areEqual(serialDescriptor, JsonElementKt.jsonUnquotedLiteralDescriptor))) {
            return this;
        }
        if (!(composerForUnquotedLiterals instanceof ComposerForUnquotedLiterals)) {
            composerForUnquotedLiterals = new ComposerForUnquotedLiterals(composerForUnquotedLiterals.writer, this.forceQuoting);
        }
        return new StreamingJsonEncoder(composerForUnquotedLiterals, json, i, null);
    }

    @Override // rikka.sui.Sui, kotlinx.serialization.encoding.Encoder
    public final void encodeInt(int i) {
        if (this.forceQuoting) {
            encodeString(String.valueOf(i));
        } else {
            this.composer.print(i);
        }
    }

    @Override // rikka.sui.Sui, kotlinx.serialization.encoding.Encoder
    public final void encodeLong(long j) {
        if (this.forceQuoting) {
            encodeString(String.valueOf(j));
        } else {
            this.composer.print(j);
        }
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void encodeNull() {
        this.composer.print("null");
    }

    @Override // rikka.sui.Sui, kotlinx.serialization.encoding.CompositeEncoder
    public final void encodeNullableSerializableElement(SerialDescriptor serialDescriptor, int i, KSerializer kSerializer, Object obj) {
        if (obj != null || this.configuration.explicitNulls) {
            super.encodeNullableSerializableElement(serialDescriptor, i, kSerializer, obj);
        }
    }

    @Override // rikka.sui.Sui, kotlinx.serialization.encoding.Encoder
    public final void encodeSerializableValue(KSerializer kSerializer, Object obj) {
        if (kSerializer instanceof AbstractPolymorphicSerializer) {
            Json json = this.json;
            if (!json.configuration.useArrayPolymorphism) {
                AbstractPolymorphicSerializer abstractPolymorphicSerializer = (AbstractPolymorphicSerializer) kSerializer;
                String strClassDiscriminator = UnsignedKt.classDiscriminator(kSerializer.getDescriptor(), json);
                KSerializer kSerializerFindPolymorphicSerializer = Utf8.findPolymorphicSerializer(abstractPolymorphicSerializer, this, obj);
                if ((abstractPolymorphicSerializer instanceof SealedClassSerializer) && ActualKt.cachedSerialNames(kSerializerFindPolymorphicSerializer.getDescriptor()).contains(strClassDiscriminator)) {
                    String serialName = abstractPolymorphicSerializer.getDescriptor().getSerialName();
                    throw new IllegalStateException(("Sealed class '" + kSerializerFindPolymorphicSerializer.getDescriptor().getSerialName() + "' cannot be serialized as base class '" + serialName + "' because it has property name that conflicts with JSON class discriminator '" + strClassDiscriminator + "'. You can either change class discriminator in JsonConfiguration, rename property with @SerialName annotation or fall back to array polymorphism").toString());
                }
                SerialKind kind = kSerializerFindPolymorphicSerializer.getDescriptor().getKind();
                if (kind instanceof SerialKind.ENUM) {
                    throw new IllegalStateException("Enums cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead".toString());
                }
                if (kind instanceof PrimitiveKind) {
                    throw new IllegalStateException("Primitives cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead".toString());
                }
                if (kind instanceof PolymorphicKind) {
                    throw new IllegalStateException("Actual serializer for polymorphic cannot be polymorphic itself".toString());
                }
                this.polymorphicDiscriminator = strClassDiscriminator;
                kSerializerFindPolymorphicSerializer.serialize(this, obj);
                return;
            }
        }
        kSerializer.serialize(this, obj);
    }

    @Override // rikka.sui.Sui, kotlinx.serialization.encoding.Encoder
    public final void encodeShort(short s) {
        if (this.forceQuoting) {
            encodeString(String.valueOf((int) s));
        } else {
            this.composer.print(s);
        }
    }

    @Override // rikka.sui.Sui, kotlinx.serialization.encoding.Encoder
    public final void encodeString(String str) {
        this.composer.printQuoted(str);
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    public final void endStructure() {
        int i = this.mode;
        if (KVariance$EnumUnboxingLocalUtility.getEnd(i) != 0) {
            Composer composer = this.composer;
            composer.unIndent();
            composer.nextItem();
            composer.print(KVariance$EnumUnboxingLocalUtility.getEnd(i));
        }
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final UInt.Companion getSerializersModule() {
        return this.serializersModule;
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    public final boolean shouldEncodeElementDefault() {
        return this.configuration.encodeDefaults;
    }
}
