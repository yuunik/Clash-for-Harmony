package com.github.kr328.clash.app.api;

import com.github.kr328.clash.app.api.Profiles;
import kotlin.UnsignedKt;
import kotlinx.datetime.Instant;
import kotlinx.datetime.serializers.InstantIso8601Serializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class Profiles$Profile$Attributes$$serializer implements GeneratedSerializer {
    public static final Profiles$Profile$Attributes$$serializer INSTANCE;
    public static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    static {
        Profiles$Profile$Attributes$$serializer profiles$Profile$Attributes$$serializer = new Profiles$Profile$Attributes$$serializer();
        INSTANCE = profiles$Profile$Attributes$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.github.kr328.clash.app.api.Profiles.Profile.Attributes", profiles$Profile$Attributes$$serializer, 4);
        pluginGeneratedSerialDescriptor.addElement("name", false);
        pluginGeneratedSerialDescriptor.addElement("updatedAt", false);
        pluginGeneratedSerialDescriptor.addElement("remoteURL", true);
        pluginGeneratedSerialDescriptor.addElement("updateExpr", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        StringSerializer stringSerializer = StringSerializer.INSTANCE;
        return new KSerializer[]{stringSerializer, InstantIso8601Serializer.INSTANCE, stringSerializer, stringSerializer};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(pluginGeneratedSerialDescriptor);
        compositeDecoderBeginStructure.decodeSequentially();
        Object objDecodeSerializableElement = null;
        boolean z = true;
        String strDecodeStringElement = null;
        String strDecodeStringElement2 = null;
        String strDecodeStringElement3 = null;
        int i = 0;
        while (z) {
            int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(pluginGeneratedSerialDescriptor);
            if (iDecodeElementIndex == -1) {
                z = false;
            } else if (iDecodeElementIndex == 0) {
                strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(pluginGeneratedSerialDescriptor, 0);
                i |= 1;
            } else if (iDecodeElementIndex == 1) {
                objDecodeSerializableElement = compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 1, InstantIso8601Serializer.INSTANCE, objDecodeSerializableElement);
                i |= 2;
            } else if (iDecodeElementIndex == 2) {
                strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(pluginGeneratedSerialDescriptor, 2);
                i |= 4;
            } else {
                if (iDecodeElementIndex != 3) {
                    throw new UnknownFieldException(iDecodeElementIndex);
                }
                strDecodeStringElement3 = compositeDecoderBeginStructure.decodeStringElement(pluginGeneratedSerialDescriptor, 3);
                i |= 8;
            }
        }
        compositeDecoderBeginStructure.endStructure(pluginGeneratedSerialDescriptor);
        return new Profiles.Profile.Attributes(i, strDecodeStringElement, (Instant) objDecodeSerializableElement, strDecodeStringElement2, strDecodeStringElement3);
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        Profiles.Profile.Attributes attributes = (Profiles.Profile.Attributes) obj;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(pluginGeneratedSerialDescriptor);
        Sui sui = (Sui) compositeEncoderBeginStructure;
        sui.encodeStringElement(pluginGeneratedSerialDescriptor, 0, attributes.name);
        sui.encodeSerializableElement(pluginGeneratedSerialDescriptor, 1, InstantIso8601Serializer.INSTANCE, attributes.updatedAt);
        boolean zShouldEncodeElementDefault = sui.shouldEncodeElementDefault();
        String str = attributes.remoteURL;
        if (zShouldEncodeElementDefault || !UnsignedKt.areEqual(str, "")) {
            sui.encodeStringElement(pluginGeneratedSerialDescriptor, 2, str);
        }
        boolean zShouldEncodeElementDefault2 = sui.shouldEncodeElementDefault();
        String str2 = attributes.updateExpr;
        if (zShouldEncodeElementDefault2 || !UnsignedKt.areEqual(str2, "")) {
            sui.encodeStringElement(pluginGeneratedSerialDescriptor, 3, str2);
        }
        compositeEncoderBeginStructure.endStructure();
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final void typeParametersSerializers() {
    }
}
