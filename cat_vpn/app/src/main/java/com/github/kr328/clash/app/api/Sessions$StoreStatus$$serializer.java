package com.github.kr328.clash.app.api;

import com.github.kr328.clash.app.api.Sessions$StoreStatus;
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
public final class Sessions$StoreStatus$$serializer implements GeneratedSerializer {
    public static final Sessions$StoreStatus$$serializer INSTANCE;
    public static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    static {
        Sessions$StoreStatus$$serializer sessions$StoreStatus$$serializer = new Sessions$StoreStatus$$serializer();
        INSTANCE = sessions$StoreStatus$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.github.kr328.clash.app.api.Sessions.StoreStatus", sessions$StoreStatus$$serializer, 3);
        pluginGeneratedSerialDescriptor.addElement("stage", false);
        pluginGeneratedSerialDescriptor.addElement("providerProgress", true);
        pluginGeneratedSerialDescriptor.addElement("error", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{Sessions$StoreStatus.$childSerializers[0], Sui.getNullable(Sessions$StoreStatus$CompletionProgress$$serializer.INSTANCE), Sui.getNullable(StringSerializer.INSTANCE)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(pluginGeneratedSerialDescriptor);
        DeserializationStrategy[] deserializationStrategyArr = Sessions$StoreStatus.$childSerializers;
        compositeDecoderBeginStructure.decodeSequentially();
        Object objDecodeSerializableElement = null;
        boolean z = true;
        Object objDecodeNullableSerializableElement = null;
        Object objDecodeNullableSerializableElement2 = null;
        int i = 0;
        while (z) {
            int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(pluginGeneratedSerialDescriptor);
            if (iDecodeElementIndex == -1) {
                z = false;
            } else if (iDecodeElementIndex == 0) {
                objDecodeSerializableElement = compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 0, deserializationStrategyArr[0], objDecodeSerializableElement);
                i |= 1;
            } else if (iDecodeElementIndex == 1) {
                objDecodeNullableSerializableElement2 = compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 1, Sessions$StoreStatus$CompletionProgress$$serializer.INSTANCE, objDecodeNullableSerializableElement2);
                i |= 2;
            } else {
                if (iDecodeElementIndex != 2) {
                    throw new UnknownFieldException(iDecodeElementIndex);
                }
                objDecodeNullableSerializableElement = compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 2, StringSerializer.INSTANCE, objDecodeNullableSerializableElement);
                i |= 4;
            }
        }
        compositeDecoderBeginStructure.endStructure(pluginGeneratedSerialDescriptor);
        return new Sessions$StoreStatus(i, (Sessions$StoreStatus.Stage) objDecodeSerializableElement, (Sessions$StoreStatus.CompletionProgress) objDecodeNullableSerializableElement2, (String) objDecodeNullableSerializableElement);
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        Sessions$StoreStatus sessions$StoreStatus = (Sessions$StoreStatus) obj;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(pluginGeneratedSerialDescriptor);
        Sui sui = (Sui) compositeEncoderBeginStructure;
        sui.encodeSerializableElement(pluginGeneratedSerialDescriptor, 0, Sessions$StoreStatus.$childSerializers[0], sessions$StoreStatus.stage);
        boolean zShouldEncodeElementDefault = sui.shouldEncodeElementDefault();
        Sessions$StoreStatus.CompletionProgress completionProgress = sessions$StoreStatus.providerProgress;
        if (zShouldEncodeElementDefault || completionProgress != null) {
            sui.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 1, Sessions$StoreStatus$CompletionProgress$$serializer.INSTANCE, completionProgress);
        }
        boolean zShouldEncodeElementDefault2 = sui.shouldEncodeElementDefault();
        String str = sessions$StoreStatus.error;
        if (zShouldEncodeElementDefault2 || str != null) {
            sui.encodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 2, StringSerializer.INSTANCE, str);
        }
        compositeEncoderBeginStructure.endStructure();
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final void typeParametersSerializers() {
    }
}
