package kotlinx.serialization.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashSet;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: loaded from: classes.dex */
public final class HashSetSerializer extends CollectionSerializer {
    public final /* synthetic */ int $r8$classId;
    public final ArrayClassDesc descriptor;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HashSetSerializer(KSerializer kSerializer, int i) {
        super(kSerializer);
        this.$r8$classId = i;
        if (i == 1) {
            super(kSerializer);
            this.descriptor = new ArrayClassDesc(kSerializer.getDescriptor(), 1);
        } else if (i != 2) {
            this.descriptor = new ArrayClassDesc(kSerializer.getDescriptor(), 2);
        } else {
            super(kSerializer);
            this.descriptor = new ArrayClassDesc(kSerializer.getDescriptor(), 3);
        }
    }

    @Override // kotlinx.serialization.internal.AbstractCollectionSerializer
    public final Object builder() {
        switch (this.$r8$classId) {
            case 0:
                return new HashSet();
            case 1:
                return new ArrayList();
            default:
                return new LinkedHashSet();
        }
    }

    @Override // kotlinx.serialization.internal.AbstractCollectionSerializer
    public final int builderSize(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return ((HashSet) obj).size();
            case 1:
                return ((ArrayList) obj).size();
            default:
                return ((LinkedHashSet) obj).size();
        }
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return this.descriptor;
    }

    @Override // kotlinx.serialization.internal.CollectionLikeSerializer
    public final void insert(Object obj, int i, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                ((HashSet) obj).add(obj2);
                break;
            case 1:
                ((ArrayList) obj).add(i, obj2);
                break;
            default:
                ((LinkedHashSet) obj).add(obj2);
                break;
        }
    }

    @Override // kotlinx.serialization.internal.AbstractCollectionSerializer
    public final Object toBuilder(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return new HashSet((Collection) null);
            case 1:
                return new ArrayList((Collection) null);
            default:
                return new LinkedHashSet((Collection) null);
        }
    }

    @Override // kotlinx.serialization.internal.AbstractCollectionSerializer
    public final Object toResult(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return (HashSet) obj;
            case 1:
                return (ArrayList) obj;
            default:
                return (LinkedHashSet) obj;
        }
    }
}
