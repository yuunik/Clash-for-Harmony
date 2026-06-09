package com.github.kr328.clash.app.api;

import com.github.kr328.clash.app.api.Sessions$StoreStatus;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class Sessions$StoreStatus$CompletionProgress$$serializer implements GeneratedSerializer {
    public static final Sessions$StoreStatus$CompletionProgress$$serializer INSTANCE;
    public static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    static {
        Sessions$StoreStatus$CompletionProgress$$serializer sessions$StoreStatus$CompletionProgress$$serializer = new Sessions$StoreStatus$CompletionProgress$$serializer();
        INSTANCE = sessions$StoreStatus$CompletionProgress$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.github.kr328.clash.app.api.Sessions.StoreStatus.CompletionProgress", sessions$StoreStatus$CompletionProgress$$serializer, 2);
        pluginGeneratedSerialDescriptor.addElement("total", false);
        pluginGeneratedSerialDescriptor.addElement("completed", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        IntSerializer intSerializer = IntSerializer.INSTANCE;
        return new KSerializer[]{intSerializer, intSerializer};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(pluginGeneratedSerialDescriptor);
        compositeDecoderBeginStructure.decodeSequentially();
        boolean z = true;
        int iDecodeIntElement = 0;
        int i = 0;
        int iDecodeIntElement2 = 0;
        while (z) {
            int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(pluginGeneratedSerialDescriptor);
            if (iDecodeElementIndex == -1) {
                z = false;
            } else if (iDecodeElementIndex == 0) {
                iDecodeIntElement2 = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 0);
                i |= 1;
            } else {
                if (iDecodeElementIndex != 1) {
                    throw new UnknownFieldException(iDecodeElementIndex);
                }
                iDecodeIntElement = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 1);
                i |= 2;
            }
        }
        compositeDecoderBeginStructure.endStructure(pluginGeneratedSerialDescriptor);
        return new Sessions$StoreStatus.CompletionProgress(i, iDecodeIntElement2, iDecodeIntElement);
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        Sessions$StoreStatus.CompletionProgress completionProgress = (Sessions$StoreStatus.CompletionProgress) obj;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(pluginGeneratedSerialDescriptor);
        Sui sui = (Sui) compositeEncoderBeginStructure;
        int i = completionProgress.total;
        sui.encodeElement(pluginGeneratedSerialDescriptor, 0);
        sui.encodeInt(i);
        sui.encodeElement(pluginGeneratedSerialDescriptor, 1);
        sui.encodeInt(completionProgress.completed);
        compositeEncoderBeginStructure.endStructure();
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final void typeParametersSerializers() {
    }
}
