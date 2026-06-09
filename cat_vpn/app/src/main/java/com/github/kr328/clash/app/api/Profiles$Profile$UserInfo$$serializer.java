package com.github.kr328.clash.app.api;

import com.github.kr328.clash.app.api.Profiles;
import kotlin.ULong;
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
import kotlinx.serialization.internal.ULongSerializer;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class Profiles$Profile$UserInfo$$serializer implements GeneratedSerializer {
    public static final Profiles$Profile$UserInfo$$serializer INSTANCE;
    public static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    static {
        Profiles$Profile$UserInfo$$serializer profiles$Profile$UserInfo$$serializer = new Profiles$Profile$UserInfo$$serializer();
        INSTANCE = profiles$Profile$UserInfo$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.github.kr328.clash.app.api.Profiles.Profile.UserInfo", profiles$Profile$UserInfo$$serializer, 4);
        pluginGeneratedSerialDescriptor.addElement("upload", false);
        pluginGeneratedSerialDescriptor.addElement("download", false);
        pluginGeneratedSerialDescriptor.addElement("total", false);
        pluginGeneratedSerialDescriptor.addElement("expireAt", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        ULongSerializer uLongSerializer = ULongSerializer.INSTANCE;
        return new KSerializer[]{uLongSerializer, uLongSerializer, uLongSerializer, InstantIso8601Serializer.INSTANCE};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(pluginGeneratedSerialDescriptor);
        compositeDecoderBeginStructure.decodeSequentially();
        Object objDecodeSerializableElement = null;
        boolean z = true;
        Object objDecodeSerializableElement2 = null;
        Object objDecodeSerializableElement3 = null;
        Object objDecodeSerializableElement4 = null;
        int i = 0;
        while (z) {
            int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(pluginGeneratedSerialDescriptor);
            if (iDecodeElementIndex == -1) {
                z = false;
            } else if (iDecodeElementIndex == 0) {
                objDecodeSerializableElement = compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 0, ULongSerializer.INSTANCE, objDecodeSerializableElement);
                i |= 1;
            } else if (iDecodeElementIndex == 1) {
                objDecodeSerializableElement2 = compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 1, ULongSerializer.INSTANCE, objDecodeSerializableElement2);
                i |= 2;
            } else if (iDecodeElementIndex == 2) {
                objDecodeSerializableElement4 = compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 2, ULongSerializer.INSTANCE, objDecodeSerializableElement4);
                i |= 4;
            } else {
                if (iDecodeElementIndex != 3) {
                    throw new UnknownFieldException(iDecodeElementIndex);
                }
                objDecodeSerializableElement3 = compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 3, InstantIso8601Serializer.INSTANCE, objDecodeSerializableElement3);
                i |= 8;
            }
        }
        compositeDecoderBeginStructure.endStructure(pluginGeneratedSerialDescriptor);
        return new Profiles.Profile.UserInfo(i, (ULong) objDecodeSerializableElement, (ULong) objDecodeSerializableElement2, (ULong) objDecodeSerializableElement4, (Instant) objDecodeSerializableElement3);
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        Profiles.Profile.UserInfo userInfo = (Profiles.Profile.UserInfo) obj;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(pluginGeneratedSerialDescriptor);
        ULongSerializer uLongSerializer = ULongSerializer.INSTANCE;
        Sui sui = (Sui) compositeEncoderBeginStructure;
        sui.encodeSerializableElement(pluginGeneratedSerialDescriptor, 0, uLongSerializer, new ULong(userInfo.upload));
        sui.encodeSerializableElement(pluginGeneratedSerialDescriptor, 1, uLongSerializer, new ULong(userInfo.download));
        sui.encodeSerializableElement(pluginGeneratedSerialDescriptor, 2, uLongSerializer, new ULong(userInfo.total));
        sui.encodeSerializableElement(pluginGeneratedSerialDescriptor, 3, InstantIso8601Serializer.INSTANCE, userInfo.expireAt);
        compositeEncoderBeginStructure.endStructure();
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final void typeParametersSerializers() {
    }
}
