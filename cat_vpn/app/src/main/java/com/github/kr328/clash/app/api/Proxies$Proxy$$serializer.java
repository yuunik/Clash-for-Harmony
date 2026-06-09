package com.github.kr328.clash.app.api;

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
public final class Proxies$Proxy$$serializer implements GeneratedSerializer {
    public static final Proxies$Proxy$$serializer INSTANCE;
    public static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    static {
        Proxies$Proxy$$serializer proxies$Proxy$$serializer = new Proxies$Proxy$$serializer();
        INSTANCE = proxies$Proxy$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.github.kr328.clash.app.api.Proxies.Proxy", proxies$Proxy$$serializer, 7);
        pluginGeneratedSerialDescriptor.addElement("name", false);
        pluginGeneratedSerialDescriptor.addElement("type", false);
        pluginGeneratedSerialDescriptor.addElement("udp", false);
        pluginGeneratedSerialDescriptor.addElement("history", false);
        pluginGeneratedSerialDescriptor.addElement("proxies", true);
        pluginGeneratedSerialDescriptor.addElement("providers", true);
        pluginGeneratedSerialDescriptor.addElement("now", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        KSerializer[] kSerializerArr = Proxies$Proxy.$childSerializers;
        StringSerializer stringSerializer = StringSerializer.INSTANCE;
        return new KSerializer[]{stringSerializer, kSerializerArr[1], BooleanSerializer.INSTANCE, kSerializerArr[3], Sui.getNullable(kSerializerArr[4]), Sui.getNullable(kSerializerArr[5]), Sui.getNullable(stringSerializer)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(pluginGeneratedSerialDescriptor);
        KSerializer[] kSerializerArr = Proxies$Proxy.$childSerializers;
        compositeDecoderBeginStructure.decodeSequentially();
        Object objDecodeSerializableElement = null;
        boolean z = true;
        int i = 0;
        boolean zDecodeBooleanElement = false;
        Object objDecodeNullableSerializableElement = null;
        Object objDecodeSerializableElement2 = null;
        Object objDecodeNullableSerializableElement2 = null;
        String strDecodeStringElement = null;
        Object objDecodeNullableSerializableElement3 = null;
        while (z) {
            int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(pluginGeneratedSerialDescriptor);
            switch (iDecodeElementIndex) {
                case -1:
                    z = false;
                    break;
                case 0:
                    strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(pluginGeneratedSerialDescriptor, 0);
                    i |= 1;
                    break;
                case 1:
                    objDecodeSerializableElement2 = compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 1, kSerializerArr[1], objDecodeSerializableElement2);
                    i |= 2;
                    break;
                case 2:
                    zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(pluginGeneratedSerialDescriptor, 2);
                    i |= 4;
                    break;
                case 3:
                    objDecodeSerializableElement = compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 3, kSerializerArr[3], objDecodeSerializableElement);
                    i |= 8;
                    break;
                case 4:
                    objDecodeNullableSerializableElement2 = compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 4, kSerializerArr[4], objDecodeNullableSerializableElement2);
                    i |= 16;
                    break;
                case 5:
                    objDecodeNullableSerializableElement = compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 5, kSerializerArr[5], objDecodeNullableSerializableElement);
                    i |= 32;
                    break;
                case 6:
                    objDecodeNullableSerializableElement3 = compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 6, StringSerializer.INSTANCE, objDecodeNullableSerializableElement3);
                    i |= 64;
                    break;
                default:
                    throw new UnknownFieldException(iDecodeElementIndex);
            }
        }
        compositeDecoderBeginStructure.endStructure(pluginGeneratedSerialDescriptor);
        return new Proxies$Proxy(i, strDecodeStringElement, (Proxies$Type) objDecodeSerializableElement2, zDecodeBooleanElement, (List) objDecodeSerializableElement, (List) objDecodeNullableSerializableElement2, (List) objDecodeNullableSerializableElement, (String) objDecodeNullableSerializableElement3);
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        Proxies$Proxy proxies$Proxy = (Proxies$Proxy) obj;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(pluginGeneratedSerialDescriptor);
        Sui sui = (Sui) compositeEncoderBeginStructure;
        sui.encodeStringElement(pluginGeneratedSerialDescriptor, 0, proxies$Proxy.name);
        KSerializer[] kSerializerArr = Proxies$Proxy.$childSerializers;
        sui.encodeSerializableElement(pluginGeneratedSerialDescriptor, 1, kSerializerArr[1], proxies$Proxy.type);
        sui.encodeBooleanElement(pluginGeneratedSerialDescriptor, 2, proxies$Proxy.udp);
        sui.encodeSerializableElement(pluginGeneratedSerialDescriptor, 3, kSerializerArr[3], proxies$Proxy.history);
        boolean zShouldEncodeElementDefault = sui.shouldEncodeElementDefault();
        List list = proxies$Proxy.proxies;
        if (zShouldEncodeElementDefault || list != null) {
            sui.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 4, kSerializerArr[4], list);
        }
        boolean zShouldEncodeElementDefault2 = sui.shouldEncodeElementDefault();
        List list2 = proxies$Proxy.providers;
        if (zShouldEncodeElementDefault2 || list2 != null) {
            sui.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 5, kSerializerArr[5], list2);
        }
        boolean zShouldEncodeElementDefault3 = sui.shouldEncodeElementDefault();
        String str = proxies$Proxy.now;
        if (zShouldEncodeElementDefault3 || str != null) {
            sui.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 6, StringSerializer.INSTANCE, str);
        }
        compositeEncoderBeginStructure.endStructure();
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final void typeParametersSerializers() {
    }
}
