package kotlinx.serialization.json.internal;

import kotlinx.serialization.UnknownFieldException;

/* JADX INFO: loaded from: classes.dex */
public final class JsonDecodingException extends UnknownFieldException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JsonDecodingException(String str, int i) {
        super(str, 1);
        if (i != 1) {
        } else {
            super(str, 1);
        }
    }
}
