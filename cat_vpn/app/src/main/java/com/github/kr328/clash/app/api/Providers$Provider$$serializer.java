package com.github.kr328.clash.app.api;

import java.util.List;
import kotlin.UnsignedKt;
import kotlin.collections.EmptyList;
import kotlinx.datetime.Instant;
import kotlinx.datetime.serializers.InstantIso8601Serializer;
import kotlinx.serialization.DeserializationStrategy;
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
public final class Providers$Provider$$serializer implements GeneratedSerializer {
    public static final Providers$Provider$$serializer INSTANCE;
    public static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    static {
        Providers$Provider$$serializer providers$Provider$$serializer = new Providers$Provider$$serializer();
        INSTANCE = providers$Provider$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.github.kr328.clash.app.api.Providers.Provider", providers$Provider$$serializer, 5);
        pluginGeneratedSerialDescriptor.addElement("name", false);
        pluginGeneratedSerialDescriptor.addElement("type", false);
        pluginGeneratedSerialDescriptor.addElement("vehicleType", false);
        pluginGeneratedSerialDescriptor.addElement("updatedAt", true);
        pluginGeneratedSerialDescriptor.addElement("proxies", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        KSerializer[] kSerializerArr = Providers$Provider.$childSerializers;
        return new KSerializer[]{StringSerializer.INSTANCE, kSerializerArr[1], kSerializerArr[2], Sui.getNullable(InstantIso8601Serializer.INSTANCE), kSerializerArr[4]};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(pluginGeneratedSerialDescriptor);
        DeserializationStrategy[] deserializationStrategyArr = Providers$Provider.$childSerializers;
        compositeDecoderBeginStructure.decodeSequentially();
        Object objDecodeSerializableElement = null;
        boolean z = true;
        int i = 0;
        Object objDecodeSerializableElement2 = null;
        Object objDecodeNullableSerializableElement = null;
        String strDecodeStringElement = null;
        Object objDecodeSerializableElement3 = null;
        while (z) {
            int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(pluginGeneratedSerialDescriptor);
            if (iDecodeElementIndex == -1) {
                z = false;
            } else if (iDecodeElementIndex == 0) {
                strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(pluginGeneratedSerialDescriptor, 0);
                i |= 1;
            } else if (iDecodeElementIndex == 1) {
                objDecodeSerializableElement2 = compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 1, deserializationStrategyArr[1], objDecodeSerializableElement2);
                i |= 2;
            } else if (iDecodeElementIndex == 2) {
                objDecodeSerializableElement3 = compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 2, deserializationStrategyArr[2], objDecodeSerializableElement3);
                i |= 4;
            } else if (iDecodeElementIndex == 3) {
                objDecodeNullableSerializableElement = compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 3, InstantIso8601Serializer.INSTANCE, objDecodeNullableSerializableElement);
                i |= 8;
            } else {
                if (iDecodeElementIndex != 4) {
                    throw new UnknownFieldException(iDecodeElementIndex);
                }
                objDecodeSerializableElement = compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 4, deserializationStrategyArr[4], objDecodeSerializableElement);
                i |= 16;
            }
        }
        compositeDecoderBeginStructure.endStructure(pluginGeneratedSerialDescriptor);
        return new Providers$Provider(i, strDecodeStringElement, (Providers$Type) objDecodeSerializableElement2, (Vehicle$Type) objDecodeSerializableElement3, (Instant) objDecodeNullableSerializableElement, (List) objDecodeSerializableElement);
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        Providers$Provider providers$Provider = (Providers$Provider) obj;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(pluginGeneratedSerialDescriptor);
        Sui sui = (Sui) compositeEncoderBeginStructure;
        sui.encodeStringElement(pluginGeneratedSerialDescriptor, 0, providers$Provider.name);
        KSerializer[] kSerializerArr = Providers$Provider.$childSerializers;
        sui.encodeSerializableElement(pluginGeneratedSerialDescriptor, 1, kSerializerArr[1], providers$Provider.type);
        sui.encodeSerializableElement(pluginGeneratedSerialDescriptor, 2, kSerializerArr[2], providers$Provider.vehicleType);
        boolean zShouldEncodeElementDefault = sui.shouldEncodeElementDefault();
        Instant instant = providers$Provider.updatedAt;
        if (zShouldEncodeElementDefault || instant != null) {
            sui.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 3, InstantIso8601Serializer.INSTANCE, instant);
        }
        boolean zShouldEncodeElementDefault2 = sui.shouldEncodeElementDefault();
        List list = providers$Provider.proxies;
        if (zShouldEncodeElementDefault2 || !UnsignedKt.areEqual(list, EmptyList.INSTANCE)) {
            sui.encodeSerializableElement(pluginGeneratedSerialDescriptor, 4, kSerializerArr[4], list);
        }
        compositeEncoderBeginStructure.endStructure();
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final void typeParametersSerializers() {
    }
}
