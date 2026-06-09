package kotlinx.serialization;

import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Lambda;
import kotlinx.serialization.descriptors.ClassSerialDescriptorBuilder;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialKind;
import kotlinx.serialization.internal.StringSerializer;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class SealedClassSerializer$descriptor$2$1 extends Lambda implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ SealedClassSerializer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SealedClassSerializer$descriptor$2$1(SealedClassSerializer sealedClassSerializer, int i) {
        super(1);
        this.$r8$classId = i;
        this.this$0 = sealedClassSerializer;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Unit unit = Unit.INSTANCE;
        switch (this.$r8$classId) {
            case 0:
                invoke((ClassSerialDescriptorBuilder) obj);
                break;
            default:
                invoke((ClassSerialDescriptorBuilder) obj);
                break;
        }
        return unit;
    }

    public final void invoke(ClassSerialDescriptorBuilder classSerialDescriptorBuilder) {
        int i = this.$r8$classId;
        SealedClassSerializer sealedClassSerializer = this.this$0;
        switch (i) {
            case 0:
                ClassSerialDescriptorBuilder.element$default(classSerialDescriptorBuilder, "type", StringSerializer.descriptor);
                ClassSerialDescriptorBuilder.element$default(classSerialDescriptorBuilder, "value", Sui.buildSerialDescriptor("kotlinx.serialization.Sealed<" + ((ClassReference) sealedClassSerializer.baseClass).getSimpleName() + '>', SerialKind.CONTEXTUAL.INSTANCE, new SerialDescriptor[0], new SealedClassSerializer$descriptor$2$1(sealedClassSerializer, 1)));
                classSerialDescriptorBuilder.annotations = sealedClassSerializer._annotations;
                break;
            default:
                for (Map.Entry entry : sealedClassSerializer.serialName2Serializer.entrySet()) {
                    ClassSerialDescriptorBuilder.element$default(classSerialDescriptorBuilder, (String) entry.getKey(), ((KSerializer) entry.getValue()).getDescriptor());
                }
                break;
        }
    }
}
