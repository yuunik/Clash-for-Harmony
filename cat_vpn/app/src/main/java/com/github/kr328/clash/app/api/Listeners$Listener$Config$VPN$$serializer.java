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
public final class Listeners$Listener$Config$VPN$$serializer implements GeneratedSerializer {
    public static final Listeners$Listener$Config$VPN$$serializer INSTANCE;
    public static final /* synthetic */ PluginGeneratedSerialDescriptor descriptor;

    static {
        Listeners$Listener$Config$VPN$$serializer listeners$Listener$Config$VPN$$serializer = new Listeners$Listener$Config$VPN$$serializer();
        INSTANCE = listeners$Listener$Config$VPN$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("VPN", listeners$Listener$Config$VPN$$serializer, 4);
        pluginGeneratedSerialDescriptor.addElement("dnsHijack", false);
        pluginGeneratedSerialDescriptor.addElement("routeMode", false);
        pluginGeneratedSerialDescriptor.addElement("systemProxy", false);
        pluginGeneratedSerialDescriptor.addElement("accessControl", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{BooleanSerializer.INSTANCE, Listeners$Listener.Config.VPN.$childSerializers[1], Listeners$Listener$Config$VPN$SystemProxyConfig$$serializer.INSTANCE, Listeners$Listener$Config$VPN$AccessControlConfig$$serializer.INSTANCE};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(pluginGeneratedSerialDescriptor);
        KSerializer[] kSerializerArr = Listeners$Listener.Config.VPN.$childSerializers;
        compositeDecoderBeginStructure.decodeSequentially();
        Object objDecodeSerializableElement = null;
        boolean z = true;
        Object objDecodeSerializableElement2 = null;
        Object objDecodeSerializableElement3 = null;
        int i = 0;
        boolean zDecodeBooleanElement = false;
        while (z) {
            int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(pluginGeneratedSerialDescriptor);
            if (iDecodeElementIndex == -1) {
                z = false;
            } else if (iDecodeElementIndex == 0) {
                zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(pluginGeneratedSerialDescriptor, 0);
                i |= 1;
            } else if (iDecodeElementIndex == 1) {
                objDecodeSerializableElement = compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 1, kSerializerArr[1], objDecodeSerializableElement);
                i |= 2;
            } else if (iDecodeElementIndex == 2) {
                objDecodeSerializableElement2 = compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 2, Listeners$Listener$Config$VPN$SystemProxyConfig$$serializer.INSTANCE, objDecodeSerializableElement2);
                i |= 4;
            } else {
                if (iDecodeElementIndex != 3) {
                    throw new UnknownFieldException(iDecodeElementIndex);
                }
                objDecodeSerializableElement3 = compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 3, Listeners$Listener$Config$VPN$AccessControlConfig$$serializer.INSTANCE, objDecodeSerializableElement3);
                i |= 8;
            }
        }
        compositeDecoderBeginStructure.endStructure(pluginGeneratedSerialDescriptor);
        return new Listeners$Listener.Config.VPN(i, zDecodeBooleanElement, (Listeners$Listener.Config.VPN.RouteMode) objDecodeSerializableElement, (Listeners$Listener.Config.VPN.SystemProxyConfig) objDecodeSerializableElement2, (Listeners$Listener.Config.VPN.AccessControlConfig) objDecodeSerializableElement3);
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        Listeners$Listener.Config.VPN vpn = (Listeners$Listener.Config.VPN) obj;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(pluginGeneratedSerialDescriptor);
        Sui sui = (Sui) compositeEncoderBeginStructure;
        sui.encodeBooleanElement(pluginGeneratedSerialDescriptor, 0, vpn.dnsHijack);
        sui.encodeSerializableElement(pluginGeneratedSerialDescriptor, 1, Listeners$Listener.Config.VPN.$childSerializers[1], vpn.routeMode);
        sui.encodeSerializableElement(pluginGeneratedSerialDescriptor, 2, Listeners$Listener$Config$VPN$SystemProxyConfig$$serializer.INSTANCE, vpn.systemProxy);
        sui.encodeSerializableElement(pluginGeneratedSerialDescriptor, 3, Listeners$Listener$Config$VPN$AccessControlConfig$$serializer.INSTANCE, vpn.accessControl);
        compositeEncoderBeginStructure.endStructure();
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final void typeParametersSerializers() {
    }
}
