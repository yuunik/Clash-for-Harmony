package kotlinx.serialization;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class MissingFieldException extends SerializationException {
    public final List missingFields;

    public MissingFieldException(List list, String str, MissingFieldException missingFieldException) {
        super(str, missingFieldException);
        this.missingFields = list;
    }
}
