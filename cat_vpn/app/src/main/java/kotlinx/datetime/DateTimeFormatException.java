package kotlinx.datetime;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;

/* JADX INFO: loaded from: classes.dex */
public final class DateTimeFormatException extends IllegalArgumentException {
    public DateTimeFormatException(int i, int i2) {
        super(_BOUNDARY$$ExternalSyntheticOutline0.m("Unpaired surrogate at index ", i, " of ", i2));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DateTimeFormatException(Exception exc, int i) {
        super(exc);
        if (i != 2) {
        } else {
            super(exc);
        }
    }
}
