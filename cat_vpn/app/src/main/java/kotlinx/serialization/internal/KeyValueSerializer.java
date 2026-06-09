package kotlinx.serialization.internal;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import java.util.Map;
import kotlin.Pair;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptorImpl;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public abstract class KeyValueSerializer implements KSerializer {
    public final KSerializer keySerializer;
    public final KSerializer valueSerializer;

    public KeyValueSerializer(KSerializer kSerializer, KSerializer kSerializer2) {
        this.keySerializer = kSerializer;
        this.valueSerializer = kSerializer2;
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        Object mapEntrySerializer$MapEntry;
        PairSerializer pairSerializer = (PairSerializer) this;
        SerialDescriptorImpl serialDescriptorImpl = pairSerializer.descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptorImpl);
        compositeDecoderBeginStructure.decodeSequentially();
        Object objDecodeSerializableElement = TuplesKt.NULL;
        Object objDecodeSerializableElement2 = objDecodeSerializableElement;
        while (true) {
            int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptorImpl);
            if (iDecodeElementIndex == -1) {
                Object obj = TuplesKt.NULL;
                if (objDecodeSerializableElement == obj) {
                    throw new SerializationException("Element 'key' is missing");
                }
                if (objDecodeSerializableElement2 == obj) {
                    throw new SerializationException("Element 'value' is missing");
                }
                switch (pairSerializer.$r8$classId) {
                    case 0:
                        mapEntrySerializer$MapEntry = new Pair(objDecodeSerializableElement, objDecodeSerializableElement2);
                        break;
                    default:
                        mapEntrySerializer$MapEntry = new MapEntrySerializer$MapEntry(objDecodeSerializableElement, objDecodeSerializableElement2);
                        break;
                }
                compositeDecoderBeginStructure.endStructure(serialDescriptorImpl);
                return mapEntrySerializer$MapEntry;
            }
            if (iDecodeElementIndex == 0) {
                objDecodeSerializableElement = compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptorImpl, 0, this.keySerializer, null);
            } else {
                if (iDecodeElementIndex != 1) {
                    throw new SerializationException(_BOUNDARY$$ExternalSyntheticOutline0.m("Invalid index: ", iDecodeElementIndex));
                }
                objDecodeSerializableElement2 = compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptorImpl, 1, this.valueSerializer, null);
            }
        }
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        Object key;
        Object value;
        PairSerializer pairSerializer = (PairSerializer) this;
        SerialDescriptorImpl serialDescriptorImpl = pairSerializer.descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptorImpl);
        int i = pairSerializer.$r8$classId;
        switch (i) {
            case 0:
                key = ((Pair) obj).first;
                break;
            default:
                key = ((Map.Entry) obj).getKey();
                break;
        }
        Sui sui = (Sui) compositeEncoderBeginStructure;
        sui.encodeSerializableElement(serialDescriptorImpl, 0, this.keySerializer, key);
        switch (i) {
            case 0:
                value = ((Pair) obj).second;
                break;
            default:
                value = ((Map.Entry) obj).getValue();
                break;
        }
        sui.encodeSerializableElement(serialDescriptorImpl, 1, this.valueSerializer, value);
        sui.endStructure();
    }
}
