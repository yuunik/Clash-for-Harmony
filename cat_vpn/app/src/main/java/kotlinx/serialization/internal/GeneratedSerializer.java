package kotlinx.serialization.internal;

import kotlinx.serialization.KSerializer;

/* JADX INFO: loaded from: classes.dex */
public interface GeneratedSerializer extends KSerializer {
    KSerializer[] childSerializers();

    void typeParametersSerializers();
}
