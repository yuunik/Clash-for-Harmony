package kotlinx.serialization.internal;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import androidx.compose.ui.node.NodeCoordinator;
import com.github.kr328.clash.app.core.CoreManager;
import java.lang.annotation.Annotation;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.SynchronizedLazyImpl;
import kotlin.collections.EmptyList;
import kotlin.io.FilesKt__UtilsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public final class EnumSerializer implements KSerializer {
    public final /* synthetic */ int $r8$classId;
    public final Lazy descriptor$delegate;
    public final Object overriddenDescriptor;
    public final Object values;

    public EnumSerializer(Object obj, String str) {
        this.$r8$classId = 1;
        this.values = obj;
        this.overriddenDescriptor = EmptyList.INSTANCE;
        this.descriptor$delegate = Utf8.lazy(2, new ObjectSerializer$descriptor$2(str, 0, this));
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        int i = this.$r8$classId;
        Object obj = this.values;
        switch (i) {
            case 0:
                int iDecodeEnum = decoder.decodeEnum(getDescriptor());
                if (iDecodeEnum >= 0 && iDecodeEnum < ((Enum[]) obj).length) {
                    return ((Enum[]) obj)[iDecodeEnum];
                }
                throw new SerializationException(iDecodeEnum + " is not among valid " + getDescriptor().getSerialName() + " enum values, values size is " + ((Enum[]) obj).length);
            default:
                SerialDescriptor descriptor = getDescriptor();
                CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(descriptor);
                compositeDecoderBeginStructure.decodeSequentially();
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(getDescriptor());
                if (iDecodeElementIndex != -1) {
                    throw new SerializationException(_BOUNDARY$$ExternalSyntheticOutline0.m("Unexpected index ", iDecodeElementIndex));
                }
                compositeDecoderBeginStructure.endStructure(descriptor);
                return obj;
        }
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        Lazy lazy = this.descriptor$delegate;
        switch (this.$r8$classId) {
        }
        return (SerialDescriptor) lazy.getValue();
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        switch (this.$r8$classId) {
            case 0:
                Enum r5 = (Enum) obj;
                Enum[] enumArr = (Enum[]) this.values;
                int iIndexOf = FilesKt__UtilsKt.indexOf(enumArr, r5);
                if (iIndexOf != -1) {
                    encoder.encodeEnum(getDescriptor(), iIndexOf);
                    return;
                }
                throw new SerializationException(r5 + " is not a valid enum " + getDescriptor().getSerialName() + ", must be one of " + Arrays.toString(enumArr));
            default:
                CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(getDescriptor());
                getDescriptor();
                compositeEncoderBeginStructure.endStructure();
                return;
        }
    }

    public final String toString() {
        switch (this.$r8$classId) {
            case 0:
                return "kotlinx.serialization.internal.EnumSerializer<" + getDescriptor().getSerialName() + '>';
            default:
                return super.toString();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EnumSerializer(String str, CoreManager.Stage stage, Annotation[] annotationArr) {
        this(stage, str);
        this.$r8$classId = 1;
        this.overriddenDescriptor = Arrays.asList(annotationArr);
    }

    public EnumSerializer(String str, Enum[] enumArr) {
        this.$r8$classId = 0;
        this.values = enumArr;
        this.descriptor$delegate = new SynchronizedLazyImpl(new NodeCoordinator.AnonymousClass1(this, 29, str));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EnumSerializer(Enum[] enumArr, EnumDescriptor enumDescriptor) {
        this("com.github.kr328.clash.app.api.General.Config.Mode", enumArr);
        this.$r8$classId = 0;
        this.overriddenDescriptor = enumDescriptor;
    }
}
