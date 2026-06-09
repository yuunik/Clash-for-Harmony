package kotlinx.serialization.internal;

import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: loaded from: classes.dex */
public final class HashMapClassDesc extends MapLikeDescriptor {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HashMapClassDesc(SerialDescriptor serialDescriptor, SerialDescriptor serialDescriptor2, int i) {
        super("kotlin.collections.HashMap", serialDescriptor, serialDescriptor2);
        if (i != 1) {
        } else {
            super("kotlin.collections.LinkedHashMap", serialDescriptor, serialDescriptor2);
        }
    }
}
