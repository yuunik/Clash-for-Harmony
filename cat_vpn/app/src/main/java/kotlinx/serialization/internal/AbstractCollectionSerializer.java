package kotlinx.serialization.internal;

import java.util.Iterator;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.Decoder;

/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractCollectionSerializer implements KSerializer {
    public abstract Object builder();

    public abstract int builderSize(Object obj);

    public abstract Iterator collectionIterator(Object obj);

    public abstract int collectionSize(Object obj);

    @Override // kotlinx.serialization.DeserializationStrategy
    public Object deserialize(Decoder decoder) {
        return merge(decoder);
    }

    public final Object merge(Decoder decoder) {
        Object objBuilder = builder();
        int iBuilderSize = builderSize(objBuilder);
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(getDescriptor());
        compositeDecoderBeginStructure.decodeSequentially();
        while (true) {
            int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(getDescriptor());
            if (iDecodeElementIndex == -1) {
                compositeDecoderBeginStructure.endStructure(getDescriptor());
                return toResult(objBuilder);
            }
            readElement(compositeDecoderBeginStructure, iDecodeElementIndex + iBuilderSize, objBuilder, true);
        }
    }

    public abstract void readElement(CompositeDecoder compositeDecoder, int i, Object obj, boolean z);

    public abstract Object toBuilder(Object obj);

    public abstract Object toResult(Object obj);
}
