package com.github.kr328.clash.app.api;

import com.github.kr328.clash.app.api.Network$Resolver;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class Network$Resolver$FallbackFilter$$serializer implements GeneratedSerializer {
    public static final Network$Resolver$FallbackFilter$$serializer INSTANCE;
    public static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    static {
        Network$Resolver$FallbackFilter$$serializer network$Resolver$FallbackFilter$$serializer = new Network$Resolver$FallbackFilter$$serializer();
        INSTANCE = network$Resolver$FallbackFilter$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.github.kr328.clash.app.api.Network.Resolver.FallbackFilter", network$Resolver$FallbackFilter$$serializer, 4);
        pluginGeneratedSerialDescriptor.addElement("geoip", false);
        pluginGeneratedSerialDescriptor.addElement("geoipCode", false);
        pluginGeneratedSerialDescriptor.addElement("ipcidr", false);
        pluginGeneratedSerialDescriptor.addElement("domains", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        KSerializer[] kSerializerArr = Network$Resolver.FallbackFilter.$childSerializers;
        return new KSerializer[]{BooleanSerializer.INSTANCE, StringSerializer.INSTANCE, kSerializerArr[2], kSerializerArr[3]};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(pluginGeneratedSerialDescriptor);
        KSerializer[] kSerializerArr = Network$Resolver.FallbackFilter.$childSerializers;
        compositeDecoderBeginStructure.decodeSequentially();
        Object objDecodeSerializableElement = null;
        boolean z = true;
        Object objDecodeSerializableElement2 = null;
        String strDecodeStringElement = null;
        int i = 0;
        boolean zDecodeBooleanElement = false;
        while (z) {
            int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(pluginGeneratedSerialDescriptor);
            if (iDecodeElementIndex == -1) {
                z = false;
            } else if (iDecodeElementIndex == 0) {
                zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(pluginGeneratedSerialDescriptor, 0);
                i |= 1;
            } else if (iDecodeElementIndex == 1) {
                strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(pluginGeneratedSerialDescriptor, 1);
                i |= 2;
            } else if (iDecodeElementIndex == 2) {
                objDecodeSerializableElement = compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 2, kSerializerArr[2], objDecodeSerializableElement);
                i |= 4;
            } else {
                if (iDecodeElementIndex != 3) {
                    throw new UnknownFieldException(iDecodeElementIndex);
                }
                objDecodeSerializableElement2 = compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 3, kSerializerArr[3], objDecodeSerializableElement2);
                i |= 8;
            }
        }
        compositeDecoderBeginStructure.endStructure(pluginGeneratedSerialDescriptor);
        return new Network$Resolver.FallbackFilter(i, zDecodeBooleanElement, strDecodeStringElement, (List) objDecodeSerializableElement, (List) objDecodeSerializableElement2);
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        Network$Resolver.FallbackFilter fallbackFilter = (Network$Resolver.FallbackFilter) obj;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(pluginGeneratedSerialDescriptor);
        Sui sui = (Sui) compositeEncoderBeginStructure;
        sui.encodeBooleanElement(pluginGeneratedSerialDescriptor, 0, fallbackFilter.geoip);
        sui.encodeStringElement(pluginGeneratedSerialDescriptor, 1, fallbackFilter.geoipCode);
        KSerializer[] kSerializerArr = Network$Resolver.FallbackFilter.$childSerializers;
        sui.encodeSerializableElement(pluginGeneratedSerialDescriptor, 2, kSerializerArr[2], fallbackFilter.ipcidr);
        sui.encodeSerializableElement(pluginGeneratedSerialDescriptor, 3, kSerializerArr[3], fallbackFilter.domains);
        compositeEncoderBeginStructure.endStructure();
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final void typeParametersSerializers() {
    }
}
