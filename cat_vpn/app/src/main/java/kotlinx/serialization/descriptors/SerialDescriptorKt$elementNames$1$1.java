package kotlinx.serialization.descriptors;

import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: loaded from: classes.dex */
public final class SerialDescriptorKt$elementNames$1$1 implements Iterator, KMappedMarker {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ SerialDescriptor $this_elementNames;
    public int elementsLeft;

    public SerialDescriptorKt$elementNames$1$1(SerialDescriptor serialDescriptor, int i) {
        this.$r8$classId = i;
        if (i != 1) {
            this.$this_elementNames = serialDescriptor;
            this.elementsLeft = serialDescriptor.getElementsCount();
        } else {
            this.$this_elementNames = serialDescriptor;
            this.elementsLeft = serialDescriptor.getElementsCount();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.$r8$classId) {
            case 0:
                if (this.elementsLeft <= 0) {
                    break;
                }
                break;
            default:
                if (this.elementsLeft <= 0) {
                    break;
                }
                break;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.$r8$classId;
        SerialDescriptor serialDescriptor = this.$this_elementNames;
        switch (i) {
            case 0:
                int elementsCount = serialDescriptor.getElementsCount();
                int i2 = this.elementsLeft;
                this.elementsLeft = i2 - 1;
                return serialDescriptor.getElementName(elementsCount - i2);
            default:
                int elementsCount2 = serialDescriptor.getElementsCount();
                int i3 = this.elementsLeft;
                this.elementsLeft = i3 - 1;
                return serialDescriptor.getElementDescriptor(elementsCount2 - i3);
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.$r8$classId) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }
}
