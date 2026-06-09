package kotlinx.serialization;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;

/* JADX INFO: loaded from: classes.dex */
public class UnknownFieldException extends SerializationException {
    public UnknownFieldException(int i) {
        this(_BOUNDARY$$ExternalSyntheticOutline0.m("An unknown field for index ", i), 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnknownFieldException(String str, int i) {
        super(str);
        if (i != 1) {
        } else {
            super(str);
        }
    }
}
