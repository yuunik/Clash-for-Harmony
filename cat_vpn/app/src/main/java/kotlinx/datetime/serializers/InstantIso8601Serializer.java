package kotlinx.datetime.serializers;

import j$.time.OffsetDateTime;
import j$.time.format.DateTimeParseException;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.datetime.DateTimeFormatException;
import kotlinx.datetime.Instant;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.PrimitiveSerialDescriptor;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class InstantIso8601Serializer implements KSerializer {
    public static final InstantIso8601Serializer INSTANCE = new InstantIso8601Serializer();
    public static final PrimitiveSerialDescriptor descriptor = Sui.PrimitiveSerialDescriptor("Instant");

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        Instant.Companion companion = Instant.Companion;
        String strDecodeString = decoder.decodeString();
        companion.getClass();
        try {
            int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) strDecodeString, 'T', 0, true, 2);
            if (iIndexOf$default != -1) {
                int length = strDecodeString.length() - 1;
                if (length >= 0) {
                    while (true) {
                        int i = length - 1;
                        char cCharAt = strDecodeString.charAt(length);
                        if (cCharAt == '+' || cCharAt == '-') {
                            break;
                        }
                        if (i < 0) {
                            break;
                        }
                        length = i;
                    }
                    if (length >= iIndexOf$default && StringsKt__StringsKt.indexOf$default((CharSequence) strDecodeString, ':', length, false, 4) == -1) {
                        strDecodeString = strDecodeString + ":00";
                    }
                } else {
                    length = -1;
                    if (length >= iIndexOf$default) {
                        strDecodeString = strDecodeString + ":00";
                    }
                }
            }
            return new Instant(OffsetDateTime.parse(strDecodeString).toInstant());
        } catch (DateTimeParseException e) {
            throw new DateTimeFormatException(e, 0);
        }
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        encoder.encodeString(((Instant) obj).toString());
    }
}
