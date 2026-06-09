package com.github.kr328.clash.app.api;

import com.github.kr328.clash.app.api.Sessions$CreateSessionSpec;
import java.util.UUID;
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
public final class Sessions$CreateSessionSpec$$serializer implements GeneratedSerializer {
    public static final Sessions$CreateSessionSpec$$serializer INSTANCE;
    public static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    static {
        Sessions$CreateSessionSpec$$serializer sessions$CreateSessionSpec$$serializer = new Sessions$CreateSessionSpec$$serializer();
        INSTANCE = sessions$CreateSessionSpec$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.github.kr328.clash.app.api.Sessions.CreateSessionSpec", sessions$CreateSessionSpec$$serializer, 5);
        pluginGeneratedSerialDescriptor.addElement("type", false);
        pluginGeneratedSerialDescriptor.addElement("profileId", true);
        pluginGeneratedSerialDescriptor.addElement("url", true);
        pluginGeneratedSerialDescriptor.addElement("fileName", true);
        pluginGeneratedSerialDescriptor.addElement("fileContent", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        StringSerializer stringSerializer = StringSerializer.INSTANCE;
        return new KSerializer[]{Sessions$CreateSessionSpec.$childSerializers[0], Sui.getNullable(UUIDSerializer.INSTANCE), Sui.getNullable(stringSerializer), Sui.getNullable(stringSerializer), Sui.getNullable(stringSerializer)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        int i;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(pluginGeneratedSerialDescriptor);
        DeserializationStrategy[] deserializationStrategyArr = Sessions$CreateSessionSpec.$childSerializers;
        compositeDecoderBeginStructure.decodeSequentially();
        Object objDecodeSerializableElement = null;
        boolean z = true;
        int i2 = 0;
        Object objDecodeNullableSerializableElement = null;
        Object objDecodeNullableSerializableElement2 = null;
        Object objDecodeNullableSerializableElement3 = null;
        Object objDecodeNullableSerializableElement4 = null;
        while (z) {
            int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(pluginGeneratedSerialDescriptor);
            if (iDecodeElementIndex == -1) {
                z = false;
            } else if (iDecodeElementIndex != 0) {
                if (iDecodeElementIndex == 1) {
                    objDecodeNullableSerializableElement = compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 1, UUIDSerializer.INSTANCE, objDecodeNullableSerializableElement);
                    i = i2 | 2;
                } else if (iDecodeElementIndex == 2) {
                    objDecodeNullableSerializableElement2 = compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 2, StringSerializer.INSTANCE, objDecodeNullableSerializableElement2);
                    i = i2 | 4;
                } else if (iDecodeElementIndex == 3) {
                    objDecodeNullableSerializableElement4 = compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 3, StringSerializer.INSTANCE, objDecodeNullableSerializableElement4);
                    i = i2 | 8;
                } else {
                    if (iDecodeElementIndex != 4) {
                        throw new UnknownFieldException(iDecodeElementIndex);
                    }
                    objDecodeNullableSerializableElement3 = compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 4, StringSerializer.INSTANCE, objDecodeNullableSerializableElement3);
                    i = i2 | 16;
                }
                i2 = i;
            } else {
                objDecodeSerializableElement = compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 0, deserializationStrategyArr[0], objDecodeSerializableElement);
                i2 |= 1;
            }
        }
        compositeDecoderBeginStructure.endStructure(pluginGeneratedSerialDescriptor);
        return new Sessions$CreateSessionSpec(i2, (Sessions$CreateSessionSpec.Type) objDecodeSerializableElement, (UUID) objDecodeNullableSerializableElement, (String) objDecodeNullableSerializableElement2, (String) objDecodeNullableSerializableElement4, (String) objDecodeNullableSerializableElement3);
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        Sessions$CreateSessionSpec sessions$CreateSessionSpec = (Sessions$CreateSessionSpec) obj;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(pluginGeneratedSerialDescriptor);
        Sui sui = (Sui) compositeEncoderBeginStructure;
        sui.encodeSerializableElement(pluginGeneratedSerialDescriptor, 0, Sessions$CreateSessionSpec.$childSerializers[0], sessions$CreateSessionSpec.type);
        boolean zShouldEncodeElementDefault = sui.shouldEncodeElementDefault();
        UUID uuid = sessions$CreateSessionSpec.profileId;
        if (zShouldEncodeElementDefault || uuid != null) {
            sui.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 1, UUIDSerializer.INSTANCE, uuid);
        }
        boolean zShouldEncodeElementDefault2 = sui.shouldEncodeElementDefault();
        String str = sessions$CreateSessionSpec.url;
        if (zShouldEncodeElementDefault2 || str != null) {
            sui.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 2, StringSerializer.INSTANCE, str);
        }
        boolean zShouldEncodeElementDefault3 = sui.shouldEncodeElementDefault();
        String str2 = sessions$CreateSessionSpec.fileName;
        if (zShouldEncodeElementDefault3 || str2 != null) {
            sui.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 3, StringSerializer.INSTANCE, str2);
        }
        boolean zShouldEncodeElementDefault4 = sui.shouldEncodeElementDefault();
        String str3 = sessions$CreateSessionSpec.fileContent;
        if (zShouldEncodeElementDefault4 || str3 != null) {
            sui.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 4, StringSerializer.INSTANCE, str3);
        }
        compositeEncoderBeginStructure.endStructure();
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final void typeParametersSerializers() {
    }
}
