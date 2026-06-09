package com.github.kr328.clash.app.api;

import com.github.kr328.clash.app.api.Profiles;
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
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class Profiles$Config$Updater$Notify$$serializer implements GeneratedSerializer {
    public static final Profiles$Config$Updater$Notify$$serializer INSTANCE;
    public static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    static {
        Profiles$Config$Updater$Notify$$serializer profiles$Config$Updater$Notify$$serializer = new Profiles$Config$Updater$Notify$$serializer();
        INSTANCE = profiles$Config$Updater$Notify$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.github.kr328.clash.app.api.Profiles.Config.Updater.Notify", profiles$Config$Updater$Notify$$serializer, 2);
        pluginGeneratedSerialDescriptor.addElement("onSuccess", false);
        pluginGeneratedSerialDescriptor.addElement("onFailure", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        BooleanSerializer booleanSerializer = BooleanSerializer.INSTANCE;
        return new KSerializer[]{booleanSerializer, booleanSerializer};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(pluginGeneratedSerialDescriptor);
        compositeDecoderBeginStructure.decodeSequentially();
        boolean z = true;
        boolean zDecodeBooleanElement = false;
        int i = 0;
        boolean zDecodeBooleanElement2 = false;
        while (z) {
            int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(pluginGeneratedSerialDescriptor);
            if (iDecodeElementIndex == -1) {
                z = false;
            } else if (iDecodeElementIndex == 0) {
                zDecodeBooleanElement2 = compositeDecoderBeginStructure.decodeBooleanElement(pluginGeneratedSerialDescriptor, 0);
                i |= 1;
            } else {
                if (iDecodeElementIndex != 1) {
                    throw new UnknownFieldException(iDecodeElementIndex);
                }
                zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(pluginGeneratedSerialDescriptor, 1);
                i |= 2;
            }
        }
        compositeDecoderBeginStructure.endStructure(pluginGeneratedSerialDescriptor);
        return new Profiles.Config.Updater.Notify(i, zDecodeBooleanElement2, zDecodeBooleanElement);
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        Profiles.Config.Updater.Notify notify = (Profiles.Config.Updater.Notify) obj;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(pluginGeneratedSerialDescriptor);
        Sui sui = (Sui) compositeEncoderBeginStructure;
        sui.encodeBooleanElement(pluginGeneratedSerialDescriptor, 0, notify.onSuccess);
        sui.encodeBooleanElement(pluginGeneratedSerialDescriptor, 1, notify.onFailure);
        compositeEncoderBeginStructure.endStructure();
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final void typeParametersSerializers() {
    }
}
