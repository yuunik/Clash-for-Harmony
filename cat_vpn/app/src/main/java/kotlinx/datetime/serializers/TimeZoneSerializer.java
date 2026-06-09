package kotlinx.datetime.serializers;

import j$.time.DateTimeException;
import j$.time.ZoneId;
import kotlinx.datetime.DateTimeFormatException;
import kotlinx.datetime.TimeZone;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.PrimitiveSerialDescriptor;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class TimeZoneSerializer implements KSerializer {
    public static final TimeZoneSerializer INSTANCE = new TimeZoneSerializer();
    public static final PrimitiveSerialDescriptor descriptor = Sui.PrimitiveSerialDescriptor("TimeZone");

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) throws Exception {
        TimeZone.Companion companion = TimeZone.Companion;
        String strDecodeString = decoder.decodeString();
        companion.getClass();
        try {
            return TimeZone.Companion.ofZone$kotlinx_datetime(ZoneId.of(strDecodeString));
        } catch (Exception e) {
            if (e instanceof DateTimeException) {
                throw new DateTimeFormatException(e, 2);
            }
            throw e;
        }
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        encoder.encodeString(((TimeZone) obj).zoneId.getId());
    }
}
