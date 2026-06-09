package com.github.kr328.clash.app.api;

import kotlin.ULong;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.ULongSerializer;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class Transmit$Bytes$$serializer implements GeneratedSerializer {
    public static final Transmit$Bytes$$serializer INSTANCE;
    public static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    static {
        Transmit$Bytes$$serializer transmit$Bytes$$serializer = new Transmit$Bytes$$serializer();
        INSTANCE = transmit$Bytes$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.github.kr328.clash.app.api.Transmit.Bytes", transmit$Bytes$$serializer, 6);
        pluginGeneratedSerialDescriptor.addElement("up", false);
        pluginGeneratedSerialDescriptor.addElement("down", false);
        pluginGeneratedSerialDescriptor.addElement("directUp", false);
        pluginGeneratedSerialDescriptor.addElement("directDown", false);
        pluginGeneratedSerialDescriptor.addElement("proxyUp", false);
        pluginGeneratedSerialDescriptor.addElement("proxyDown", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        ULongSerializer uLongSerializer = ULongSerializer.INSTANCE;
        return new KSerializer[]{uLongSerializer, uLongSerializer, uLongSerializer, uLongSerializer, uLongSerializer, uLongSerializer};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        int i;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(pluginGeneratedSerialDescriptor);
        compositeDecoderBeginStructure.decodeSequentially();
        Object objDecodeSerializableElement = null;
        boolean z = true;
        int i2 = 0;
        Object objDecodeSerializableElement2 = null;
        Object objDecodeSerializableElement3 = null;
        Object objDecodeSerializableElement4 = null;
        Object objDecodeSerializableElement5 = null;
        Object objDecodeSerializableElement6 = null;
        while (z) {
            int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(pluginGeneratedSerialDescriptor);
            switch (iDecodeElementIndex) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    objDecodeSerializableElement6 = compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 0, ULongSerializer.INSTANCE, objDecodeSerializableElement6);
                    i2 |= 1;
                    continue;
                case 1:
                    objDecodeSerializableElement = compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 1, ULongSerializer.INSTANCE, objDecodeSerializableElement);
                    i = i2 | 2;
                    break;
                case 2:
                    objDecodeSerializableElement2 = compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 2, ULongSerializer.INSTANCE, objDecodeSerializableElement2);
                    i = i2 | 4;
                    break;
                case 3:
                    objDecodeSerializableElement5 = compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 3, ULongSerializer.INSTANCE, objDecodeSerializableElement5);
                    i = i2 | 8;
                    break;
                case 4:
                    objDecodeSerializableElement3 = compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 4, ULongSerializer.INSTANCE, objDecodeSerializableElement3);
                    i = i2 | 16;
                    break;
                case 5:
                    objDecodeSerializableElement4 = compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 5, ULongSerializer.INSTANCE, objDecodeSerializableElement4);
                    i = i2 | 32;
                    break;
                default:
                    throw new UnknownFieldException(iDecodeElementIndex);
            }
            i2 = i;
        }
        compositeDecoderBeginStructure.endStructure(pluginGeneratedSerialDescriptor);
        return new Transmit$Bytes(i2, (ULong) objDecodeSerializableElement6, (ULong) objDecodeSerializableElement, (ULong) objDecodeSerializableElement2, (ULong) objDecodeSerializableElement5, (ULong) objDecodeSerializableElement3, (ULong) objDecodeSerializableElement4);
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        Transmit$Bytes transmit$Bytes = (Transmit$Bytes) obj;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(pluginGeneratedSerialDescriptor);
        ULongSerializer uLongSerializer = ULongSerializer.INSTANCE;
        Sui sui = (Sui) compositeEncoderBeginStructure;
        sui.encodeSerializableElement(pluginGeneratedSerialDescriptor, 0, uLongSerializer, new ULong(transmit$Bytes.up));
        sui.encodeSerializableElement(pluginGeneratedSerialDescriptor, 1, uLongSerializer, new ULong(transmit$Bytes.down));
        sui.encodeSerializableElement(pluginGeneratedSerialDescriptor, 2, uLongSerializer, new ULong(transmit$Bytes.directUp));
        sui.encodeSerializableElement(pluginGeneratedSerialDescriptor, 3, uLongSerializer, new ULong(transmit$Bytes.directDown));
        sui.encodeSerializableElement(pluginGeneratedSerialDescriptor, 4, uLongSerializer, new ULong(transmit$Bytes.proxyUp));
        sui.encodeSerializableElement(pluginGeneratedSerialDescriptor, 5, uLongSerializer, new ULong(transmit$Bytes.proxyDown));
        compositeEncoderBeginStructure.endStructure();
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final void typeParametersSerializers() {
    }
}
