package kotlinx.serialization.descriptors;

import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: loaded from: classes.dex */
public final class SerialDescriptorKt$special$$inlined$Iterable$1 implements Iterable, KMappedMarker {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ SerialDescriptor $this_elementDescriptors$inlined;

    public /* synthetic */ SerialDescriptorKt$special$$inlined$Iterable$1(SerialDescriptor serialDescriptor, int i) {
        this.$r8$classId = i;
        this.$this_elementDescriptors$inlined = serialDescriptor;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        int i = this.$r8$classId;
        SerialDescriptor serialDescriptor = this.$this_elementDescriptors$inlined;
        switch (i) {
            case 0:
                return new SerialDescriptorKt$elementNames$1$1(serialDescriptor, 1);
            default:
                return new SerialDescriptorKt$elementNames$1$1(serialDescriptor, 0);
        }
    }
}
