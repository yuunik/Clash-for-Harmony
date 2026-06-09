package kotlinx.serialization.internal;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import java.util.Iterator;
import java.util.Map;
import kotlin.collections.MapsKt___MapsJvmKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.PrimitiveKind;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Encoder;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public abstract class MapLikeSerializer extends AbstractCollectionSerializer {
    public final KSerializer keySerializer;
    public final KSerializer valueSerializer;

    public MapLikeSerializer(KSerializer kSerializer, KSerializer kSerializer2) {
        this.keySerializer = kSerializer;
        this.valueSerializer = kSerializer2;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        collectionSize(obj);
        HashMapClassDesc hashMapClassDesc = ((HashMapSerializer) this).descriptor;
        CompositeEncoder compositeEncoderBeginStructure = ((Sui) encoder).beginStructure(hashMapClassDesc);
        Iterator itCollectionIterator = collectionIterator(obj);
        int i = 0;
        while (itCollectionIterator.hasNext()) {
            Map.Entry entry = (Map.Entry) itCollectionIterator.next();
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i2 = i + 1;
            Sui sui = (Sui) compositeEncoderBeginStructure;
            sui.encodeSerializableElement(hashMapClassDesc, i, this.keySerializer, key);
            i = i2 + 1;
            sui.encodeSerializableElement(hashMapClassDesc, i2, this.valueSerializer, value);
        }
        compositeEncoderBeginStructure.endStructure();
    }

    @Override // kotlinx.serialization.internal.AbstractCollectionSerializer
    public final void readElement(CompositeDecoder compositeDecoder, int i, Map map, boolean z) {
        int iDecodeElementIndex;
        HashMapClassDesc hashMapClassDesc = ((HashMapSerializer) this).descriptor;
        Object objDecodeSerializableElement = compositeDecoder.decodeSerializableElement(hashMapClassDesc, i, this.keySerializer, null);
        if (z) {
            iDecodeElementIndex = compositeDecoder.decodeElementIndex(hashMapClassDesc);
            if (!(iDecodeElementIndex == i + 1)) {
                throw new IllegalArgumentException(_BOUNDARY$$ExternalSyntheticOutline0.m("Value must follow key in a map, index for key: ", i, ", returned index for value: ", iDecodeElementIndex).toString());
            }
        } else {
            iDecodeElementIndex = i + 1;
        }
        boolean zContainsKey = map.containsKey(objDecodeSerializableElement);
        KSerializer kSerializer = this.valueSerializer;
        map.put(objDecodeSerializableElement, (!zContainsKey || (kSerializer.getDescriptor().getKind() instanceof PrimitiveKind)) ? compositeDecoder.decodeSerializableElement(hashMapClassDesc, iDecodeElementIndex, kSerializer, null) : compositeDecoder.decodeSerializableElement(hashMapClassDesc, iDecodeElementIndex, kSerializer, MapsKt___MapsJvmKt.getValue(objDecodeSerializableElement, map)));
    }
}
