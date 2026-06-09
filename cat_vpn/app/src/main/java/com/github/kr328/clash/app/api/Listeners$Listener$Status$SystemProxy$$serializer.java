package com.github.kr328.clash.app.api;

import com.github.kr328.clash.app.api.Listeners$Listener;
import java.util.List;
import kotlin.UnsignedKt;
import kotlin.collections.EmptyList;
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
public final class Listeners$Listener$Status$SystemProxy$$serializer implements GeneratedSerializer {
    public static final Listeners$Listener$Status$SystemProxy$$serializer INSTANCE;
    public static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    static {
        Listeners$Listener$Status$SystemProxy$$serializer listeners$Listener$Status$SystemProxy$$serializer = new Listeners$Listener$Status$SystemProxy$$serializer();
        INSTANCE = listeners$Listener$Status$SystemProxy$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("SystemProxy", listeners$Listener$Status$SystemProxy$$serializer, 2);
        pluginGeneratedSerialDescriptor.addElement("listenAt", false);
        pluginGeneratedSerialDescriptor.addElement("excludes", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{StringSerializer.INSTANCE, Listeners$Listener.Status.SystemProxy.$childSerializers[1]};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(pluginGeneratedSerialDescriptor);
        KSerializer[] kSerializerArr = Listeners$Listener.Status.SystemProxy.$childSerializers;
        compositeDecoderBeginStructure.decodeSequentially();
        Object objDecodeSerializableElement = null;
        boolean z = true;
        String strDecodeStringElement = null;
        int i = 0;
        while (z) {
            int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(pluginGeneratedSerialDescriptor);
            if (iDecodeElementIndex == -1) {
                z = false;
            } else if (iDecodeElementIndex == 0) {
                strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(pluginGeneratedSerialDescriptor, 0);
                i |= 1;
            } else {
                if (iDecodeElementIndex != 1) {
                    throw new UnknownFieldException(iDecodeElementIndex);
                }
                objDecodeSerializableElement = compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 1, kSerializerArr[1], objDecodeSerializableElement);
                i |= 2;
            }
        }
        compositeDecoderBeginStructure.endStructure(pluginGeneratedSerialDescriptor);
        return new Listeners$Listener.Status.SystemProxy(i, strDecodeStringElement, (List) objDecodeSerializableElement);
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        Listeners$Listener.Status.SystemProxy systemProxy = (Listeners$Listener.Status.SystemProxy) obj;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(pluginGeneratedSerialDescriptor);
        Sui sui = (Sui) compositeEncoderBeginStructure;
        sui.encodeStringElement(pluginGeneratedSerialDescriptor, 0, systemProxy.listenAt);
        boolean zShouldEncodeElementDefault = sui.shouldEncodeElementDefault();
        List list = systemProxy.excludes;
        if (zShouldEncodeElementDefault || !UnsignedKt.areEqual(list, EmptyList.INSTANCE)) {
            sui.encodeSerializableElement(pluginGeneratedSerialDescriptor, 1, Listeners$Listener.Status.SystemProxy.$childSerializers[1], list);
        }
        compositeEncoderBeginStructure.endStructure();
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final void typeParametersSerializers() {
    }
}
