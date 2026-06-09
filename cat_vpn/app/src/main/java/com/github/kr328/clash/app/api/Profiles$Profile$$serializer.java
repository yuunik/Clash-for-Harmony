package com.github.kr328.clash.app.api;

import com.github.kr328.clash.app.api.Profiles;
import java.util.UUID;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class Profiles$Profile$$serializer implements GeneratedSerializer {
    public static final Profiles$Profile$$serializer INSTANCE;
    public static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    static {
        Profiles$Profile$$serializer profiles$Profile$$serializer = new Profiles$Profile$$serializer();
        INSTANCE = profiles$Profile$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.github.kr328.clash.app.api.Profiles.Profile", profiles$Profile$$serializer, 3);
        pluginGeneratedSerialDescriptor.addElement("id", false);
        pluginGeneratedSerialDescriptor.addElement("attributes", false);
        pluginGeneratedSerialDescriptor.addElement("userInfo", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{UUIDSerializer.INSTANCE, Profiles$Profile$Attributes$$serializer.INSTANCE, Sui.getNullable(Profiles$Profile$UserInfo$$serializer.INSTANCE)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(pluginGeneratedSerialDescriptor);
        compositeDecoderBeginStructure.decodeSequentially();
        Object objDecodeSerializableElement = null;
        boolean z = true;
        Object objDecodeNullableSerializableElement = null;
        Object objDecodeSerializableElement2 = null;
        int i = 0;
        while (z) {
            int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(pluginGeneratedSerialDescriptor);
            if (iDecodeElementIndex == -1) {
                z = false;
            } else if (iDecodeElementIndex == 0) {
                objDecodeSerializableElement2 = compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 0, UUIDSerializer.INSTANCE, objDecodeSerializableElement2);
                i |= 1;
            } else if (iDecodeElementIndex == 1) {
                objDecodeSerializableElement = compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 1, Profiles$Profile$Attributes$$serializer.INSTANCE, objDecodeSerializableElement);
                i |= 2;
            } else {
                if (iDecodeElementIndex != 2) {
                    throw new UnknownFieldException(iDecodeElementIndex);
                }
                objDecodeNullableSerializableElement = compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 2, Profiles$Profile$UserInfo$$serializer.INSTANCE, objDecodeNullableSerializableElement);
                i |= 4;
            }
        }
        compositeDecoderBeginStructure.endStructure(pluginGeneratedSerialDescriptor);
        return new Profiles.Profile(i, (UUID) objDecodeSerializableElement2, (Profiles.Profile.Attributes) objDecodeSerializableElement, (Profiles.Profile.UserInfo) objDecodeNullableSerializableElement);
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        Profiles.Profile profile = (Profiles.Profile) obj;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(pluginGeneratedSerialDescriptor);
        Sui sui = (Sui) compositeEncoderBeginStructure;
        sui.encodeSerializableElement(pluginGeneratedSerialDescriptor, 0, UUIDSerializer.INSTANCE, profile.id);
        sui.encodeSerializableElement(pluginGeneratedSerialDescriptor, 1, Profiles$Profile$Attributes$$serializer.INSTANCE, profile.attributes);
        boolean zShouldEncodeElementDefault = sui.shouldEncodeElementDefault();
        Profiles.Profile.UserInfo userInfo = profile.userInfo;
        if (zShouldEncodeElementDefault || userInfo != null) {
            sui.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 2, Profiles$Profile$UserInfo$$serializer.INSTANCE, userInfo);
        }
        compositeEncoderBeginStructure.endStructure();
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final void typeParametersSerializers() {
    }
}
