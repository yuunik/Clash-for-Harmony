package com.github.kr328.clash.app.api;

import com.github.kr328.clash.app.api.Listeners$Listener;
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
public final class Listeners$Listener$Status$VPN$$serializer implements GeneratedSerializer {
    public static final Listeners$Listener$Status$VPN$$serializer INSTANCE;
    public static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    static {
        Listeners$Listener$Status$VPN$$serializer listeners$Listener$Status$VPN$$serializer = new Listeners$Listener$Status$VPN$$serializer();
        INSTANCE = listeners$Listener$Status$VPN$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("VPN", listeners$Listener$Status$VPN$$serializer, 3);
        pluginGeneratedSerialDescriptor.addElement("hasChanges", false);
        pluginGeneratedSerialDescriptor.addElement("dnsHijacked", false);
        pluginGeneratedSerialDescriptor.addElement("systemProxyListening", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        BooleanSerializer booleanSerializer = BooleanSerializer.INSTANCE;
        return new KSerializer[]{booleanSerializer, booleanSerializer, booleanSerializer};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(pluginGeneratedSerialDescriptor);
        compositeDecoderBeginStructure.decodeSequentially();
        boolean z = true;
        boolean zDecodeBooleanElement = false;
        boolean zDecodeBooleanElement2 = false;
        boolean zDecodeBooleanElement3 = false;
        int i = 0;
        while (z) {
            int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(pluginGeneratedSerialDescriptor);
            if (iDecodeElementIndex == -1) {
                z = false;
            } else if (iDecodeElementIndex == 0) {
                zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(pluginGeneratedSerialDescriptor, 0);
                i |= 1;
            } else if (iDecodeElementIndex == 1) {
                zDecodeBooleanElement2 = compositeDecoderBeginStructure.decodeBooleanElement(pluginGeneratedSerialDescriptor, 1);
                i |= 2;
            } else {
                if (iDecodeElementIndex != 2) {
                    throw new UnknownFieldException(iDecodeElementIndex);
                }
                zDecodeBooleanElement3 = compositeDecoderBeginStructure.decodeBooleanElement(pluginGeneratedSerialDescriptor, 2);
                i |= 4;
            }
        }
        compositeDecoderBeginStructure.endStructure(pluginGeneratedSerialDescriptor);
        return new Listeners$Listener.Status.VPN(i, zDecodeBooleanElement, zDecodeBooleanElement2, zDecodeBooleanElement3);
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        Listeners$Listener.Status.VPN vpn = (Listeners$Listener.Status.VPN) obj;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(pluginGeneratedSerialDescriptor);
        Sui sui = (Sui) compositeEncoderBeginStructure;
        sui.encodeBooleanElement(pluginGeneratedSerialDescriptor, 0, vpn.hasChanges);
        sui.encodeBooleanElement(pluginGeneratedSerialDescriptor, 1, vpn.dnsHijacked);
        sui.encodeBooleanElement(pluginGeneratedSerialDescriptor, 2, vpn.systemProxyListening);
        compositeEncoderBeginStructure.endStructure();
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final void typeParametersSerializers() {
    }
}
