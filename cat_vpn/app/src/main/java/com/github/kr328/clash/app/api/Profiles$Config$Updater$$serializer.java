package com.github.kr328.clash.app.api;

import com.github.kr328.clash.app.api.Profiles;
import kotlin.UInt;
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
import kotlinx.serialization.internal.UIntSerializer;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class Profiles$Config$Updater$$serializer implements GeneratedSerializer {
    public static final Profiles$Config$Updater$$serializer INSTANCE;
    public static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    static {
        Profiles$Config$Updater$$serializer profiles$Config$Updater$$serializer = new Profiles$Config$Updater$$serializer();
        INSTANCE = profiles$Config$Updater$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.github.kr328.clash.app.api.Profiles.Config.Updater", profiles$Config$Updater$$serializer, 3);
        pluginGeneratedSerialDescriptor.addElement("notify", false);
        pluginGeneratedSerialDescriptor.addElement("maxRetryCount", false);
        pluginGeneratedSerialDescriptor.addElement("withTunnel", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{Profiles$Config$Updater$Notify$$serializer.INSTANCE, UIntSerializer.INSTANCE, BooleanSerializer.INSTANCE};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(pluginGeneratedSerialDescriptor);
        compositeDecoderBeginStructure.decodeSequentially();
        Object objDecodeSerializableElement = null;
        boolean z = true;
        Object objDecodeSerializableElement2 = null;
        boolean zDecodeBooleanElement = false;
        int i = 0;
        while (z) {
            int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(pluginGeneratedSerialDescriptor);
            if (iDecodeElementIndex == -1) {
                z = false;
            } else if (iDecodeElementIndex == 0) {
                objDecodeSerializableElement2 = compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 0, Profiles$Config$Updater$Notify$$serializer.INSTANCE, objDecodeSerializableElement2);
                i |= 1;
            } else if (iDecodeElementIndex == 1) {
                objDecodeSerializableElement = compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 1, UIntSerializer.INSTANCE, objDecodeSerializableElement);
                i |= 2;
            } else {
                if (iDecodeElementIndex != 2) {
                    throw new UnknownFieldException(iDecodeElementIndex);
                }
                zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(pluginGeneratedSerialDescriptor, 2);
                i |= 4;
            }
        }
        compositeDecoderBeginStructure.endStructure(pluginGeneratedSerialDescriptor);
        return new Profiles.Config.Updater(i, (Profiles.Config.Updater.Notify) objDecodeSerializableElement2, (UInt) objDecodeSerializableElement, zDecodeBooleanElement);
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        Profiles.Config.Updater updater = (Profiles.Config.Updater) obj;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(pluginGeneratedSerialDescriptor);
        Sui sui = (Sui) compositeEncoderBeginStructure;
        sui.encodeSerializableElement(pluginGeneratedSerialDescriptor, 0, Profiles$Config$Updater$Notify$$serializer.INSTANCE, updater.notify);
        sui.encodeSerializableElement(pluginGeneratedSerialDescriptor, 1, UIntSerializer.INSTANCE, new UInt(updater.maxRetryCount));
        sui.encodeBooleanElement(pluginGeneratedSerialDescriptor, 2, updater.withTunnel);
        compositeEncoderBeginStructure.endStructure();
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final void typeParametersSerializers() {
    }
}
