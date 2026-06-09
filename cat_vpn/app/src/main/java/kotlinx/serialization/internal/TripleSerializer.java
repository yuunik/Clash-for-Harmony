package kotlinx.serialization.internal;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import kotlin.Triple;
import kotlin.collections.AbstractMap;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorImpl;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class TripleSerializer implements KSerializer {
    public final KSerializer aSerializer;
    public final KSerializer bSerializer;
    public final KSerializer cSerializer;
    public final SerialDescriptorImpl descriptor = Sui.buildClassSerialDescriptor("kotlin.Triple", new SerialDescriptor[0], new AbstractMap.AnonymousClass1(12, this));

    public TripleSerializer(KSerializer kSerializer, KSerializer kSerializer2, KSerializer kSerializer3) {
        this.aSerializer = kSerializer;
        this.bSerializer = kSerializer2;
        this.cSerializer = kSerializer3;
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        SerialDescriptorImpl serialDescriptorImpl = this.descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptorImpl);
        compositeDecoderBeginStructure.decodeSequentially();
        Object objDecodeSerializableElement = TuplesKt.NULL;
        Object objDecodeSerializableElement2 = objDecodeSerializableElement;
        Object objDecodeSerializableElement3 = objDecodeSerializableElement2;
        while (true) {
            int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptorImpl);
            if (iDecodeElementIndex == -1) {
                compositeDecoderBeginStructure.endStructure(serialDescriptorImpl);
                Object obj = TuplesKt.NULL;
                if (objDecodeSerializableElement == obj) {
                    throw new SerializationException("Element 'first' is missing");
                }
                if (objDecodeSerializableElement2 == obj) {
                    throw new SerializationException("Element 'second' is missing");
                }
                if (objDecodeSerializableElement3 != obj) {
                    return new Triple(objDecodeSerializableElement, objDecodeSerializableElement2, objDecodeSerializableElement3);
                }
                throw new SerializationException("Element 'third' is missing");
            }
            if (iDecodeElementIndex == 0) {
                objDecodeSerializableElement = compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptorImpl, 0, this.aSerializer, null);
            } else if (iDecodeElementIndex == 1) {
                objDecodeSerializableElement2 = compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptorImpl, 1, this.bSerializer, null);
            } else {
                if (iDecodeElementIndex != 2) {
                    throw new SerializationException(_BOUNDARY$$ExternalSyntheticOutline0.m("Unexpected index ", iDecodeElementIndex));
                }
                objDecodeSerializableElement3 = compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptorImpl, 2, this.cSerializer, null);
            }
        }
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return this.descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        Triple triple = (Triple) obj;
        SerialDescriptorImpl serialDescriptorImpl = this.descriptor;
        Sui sui = (Sui) encoder.beginStructure(serialDescriptorImpl);
        sui.encodeSerializableElement(serialDescriptorImpl, 0, this.aSerializer, triple.first);
        sui.encodeSerializableElement(serialDescriptorImpl, 1, this.bSerializer, triple.second);
        sui.encodeSerializableElement(serialDescriptorImpl, 2, this.cSerializer, triple.third);
        sui.endStructure();
    }
}
