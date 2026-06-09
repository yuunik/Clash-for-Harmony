package kotlinx.datetime;

import j$.time.ZoneId;
import kotlinx.datetime.serializers.FixedOffsetTimeZoneSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;

/* JADX INFO: loaded from: classes.dex */
@Serializable(with = FixedOffsetTimeZoneSerializer.class)
public final class FixedOffsetTimeZone extends TimeZone {
    public static final Companion Companion = new Companion();

    public final class Companion {
        public final KSerializer serializer() {
            return FixedOffsetTimeZoneSerializer.INSTANCE;
        }
    }

    public FixedOffsetTimeZone(ZoneId zoneId) {
        super(zoneId);
    }

    public FixedOffsetTimeZone(UtcOffset utcOffset) {
        super(utcOffset.zoneOffset);
    }
}
