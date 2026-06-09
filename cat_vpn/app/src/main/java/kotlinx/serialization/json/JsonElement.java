package kotlinx.serialization.json;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;

/* JADX INFO: loaded from: classes.dex */
@Serializable(with = JsonElementSerializer.class)
public abstract class JsonElement {
    public static final Companion Companion = new Companion();

    public final class Companion {
        public final KSerializer serializer() {
            return JsonElementSerializer.INSTANCE;
        }
    }
}
