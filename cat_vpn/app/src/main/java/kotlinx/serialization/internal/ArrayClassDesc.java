package kotlinx.serialization.internal;

import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: loaded from: classes.dex */
public final class ArrayClassDesc extends ListLikeDescriptor {
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ArrayClassDesc(SerialDescriptor serialDescriptor, int i) {
        super(serialDescriptor);
        this.$r8$classId = i;
        if (i == 1) {
            super(serialDescriptor);
            return;
        }
        if (i == 2) {
            super(serialDescriptor);
        } else if (i != 3) {
        } else {
            super(serialDescriptor);
        }
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final String getSerialName() {
        switch (this.$r8$classId) {
            case 0:
                return "kotlin.Array";
            case 1:
                return "kotlin.collections.ArrayList";
            case 2:
                return "kotlin.collections.HashSet";
            default:
                return "kotlin.collections.LinkedHashSet";
        }
    }
}
