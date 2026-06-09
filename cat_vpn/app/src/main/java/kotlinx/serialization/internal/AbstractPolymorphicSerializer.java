package kotlinx.serialization.internal;

import java.util.Map;
import kotlin.UInt;
import kotlin.UnsignedKt;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import okio.Utf8;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractPolymorphicSerializer implements KSerializer {
    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor descriptor = getDescriptor();
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(descriptor);
        compositeDecoderBeginStructure.decodeSequentially();
        Object objDecodeSerializableElement = null;
        String strDecodeStringElement = null;
        while (true) {
            int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(getDescriptor());
            if (iDecodeElementIndex == -1) {
                if (objDecodeSerializableElement != null) {
                    compositeDecoderBeginStructure.endStructure(descriptor);
                    return objDecodeSerializableElement;
                }
                throw new IllegalArgumentException(("Polymorphic value has not been read for class " + strDecodeStringElement).toString());
            }
            if (iDecodeElementIndex == 0) {
                strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(getDescriptor(), iDecodeElementIndex);
            } else {
                if (iDecodeElementIndex != 1) {
                    StringBuilder sb = new StringBuilder("Invalid index in polymorphic deserialization of ");
                    if (strDecodeStringElement == null) {
                        strDecodeStringElement = "unknown class";
                    }
                    sb.append(strDecodeStringElement);
                    sb.append("\n Expected 0, 1 or DECODE_DONE(-1), but found ");
                    sb.append(iDecodeElementIndex);
                    throw new SerializationException(sb.toString());
                }
                if (strDecodeStringElement == null) {
                    throw new IllegalArgumentException("Cannot read polymorphic value before its type token".toString());
                }
                DeserializationStrategy deserializationStrategyFindPolymorphicSerializerOrNull = findPolymorphicSerializerOrNull(compositeDecoderBeginStructure, strDecodeStringElement);
                if (deserializationStrategyFindPolymorphicSerializerOrNull == null) {
                    Utf8.throwSubtypeNotRegistered(strDecodeStringElement, getBaseClass());
                    throw null;
                }
                objDecodeSerializableElement = compositeDecoderBeginStructure.decodeSerializableElement(getDescriptor(), iDecodeElementIndex, deserializationStrategyFindPolymorphicSerializerOrNull, null);
            }
        }
    }

    public DeserializationStrategy findPolymorphicSerializerOrNull(CompositeDecoder compositeDecoder, String str) {
        UInt.Companion serializersModule = compositeDecoder.getSerializersModule();
        getBaseClass();
        serializersModule.getClass();
        Utf8.isFunctionOfArity(1, null);
        return null;
    }

    public abstract KClass getBaseClass();

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        KSerializer kSerializerFindPolymorphicSerializer = Utf8.findPolymorphicSerializer(this, encoder, obj);
        Sui sui = (Sui) encoder.beginStructure(getDescriptor());
        sui.encodeStringElement(getDescriptor(), 0, kSerializerFindPolymorphicSerializer.getDescriptor().getSerialName());
        sui.encodeSerializableElement(getDescriptor(), 1, kSerializerFindPolymorphicSerializer, obj);
        sui.endStructure();
    }

    public KSerializer findPolymorphicSerializerOrNull(Encoder encoder, Object obj) {
        boolean zIsInstance;
        UInt.Companion serializersModule = encoder.getSerializersModule();
        KClass baseClass = getBaseClass();
        serializersModule.getClass();
        Map map = ClassReference.FUNCTION_CLASSES;
        Class javaObjectType = ((ClassReference) baseClass).jClass;
        Integer num = (Integer) map.get(javaObjectType);
        if (num != null) {
            zIsInstance = Utf8.isFunctionOfArity(num.intValue(), obj);
        } else {
            if (javaObjectType.isPrimitive()) {
                javaObjectType = UnsignedKt.getJavaObjectType(Reflection.getOrCreateKotlinClass(javaObjectType));
            }
            zIsInstance = javaObjectType.isInstance(obj);
        }
        if (zIsInstance) {
            Utf8.isFunctionOfArity(1, null);
        }
        return null;
    }
}
