package kotlinx.serialization.internal;

import kotlin.UnsignedKt;
import kotlin.time.Duration;
import kotlin.time.DurationJvmKt;
import kotlin.time.DurationUnit;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.PrimitiveKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes.dex */
public final class DurationSerializer implements KSerializer {
    public static final DurationSerializer INSTANCE = new DurationSerializer();
    public static final PrimitiveSerialDescriptor descriptor = new PrimitiveSerialDescriptor("kotlin.time.Duration", PrimitiveKind.INT.INSTANCE$8);

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        int i = Duration.$r8$clinit;
        String strDecodeString = decoder.decodeString();
        try {
            return new Duration(UnsignedKt.access$parseDuration(strDecodeString));
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid ISO duration string format: '" + strDecodeString + "'.", e);
        }
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        long j;
        int i;
        int iM576toLongimpl;
        long j2 = ((Duration) obj).rawValue;
        int i2 = Duration.$r8$clinit;
        StringBuilder sb = new StringBuilder();
        if (j2 < 0) {
            sb.append('-');
        }
        sb.append("PT");
        if (j2 < 0) {
            j = ((long) (((int) j2) & 1)) + ((-(j2 >> 1)) << 1);
            int i3 = DurationJvmKt.$r8$clinit;
        } else {
            j = j2;
        }
        long jM576toLongimpl = Duration.m576toLongimpl(j, DurationUnit.HOURS);
        int iM576toLongimpl2 = Duration.m574isInfiniteimpl(j) ? 0 : (int) (Duration.m576toLongimpl(j, DurationUnit.MINUTES) % ((long) 60));
        if (Duration.m574isInfiniteimpl(j)) {
            i = iM576toLongimpl2;
            iM576toLongimpl = 0;
        } else {
            i = iM576toLongimpl2;
            iM576toLongimpl = (int) (Duration.m576toLongimpl(j, DurationUnit.SECONDS) % ((long) 60));
        }
        int iM573getNanosecondsComponentimpl = Duration.m573getNanosecondsComponentimpl(j);
        if (Duration.m574isInfiniteimpl(j2)) {
            jM576toLongimpl = 9999999999999L;
        }
        boolean z = jM576toLongimpl != 0;
        boolean z2 = (iM576toLongimpl == 0 && iM573getNanosecondsComponentimpl == 0) ? false : true;
        boolean z3 = i != 0 || (z2 && z);
        if (z) {
            sb.append(jM576toLongimpl);
            sb.append('H');
        }
        if (z3) {
            sb.append(i);
            sb.append('M');
        }
        if (z2 || (!z && !z3)) {
            Duration.m572appendFractionalimpl(sb, iM576toLongimpl, iM573getNanosecondsComponentimpl, 9, "S", true);
        }
        encoder.encodeString(sb.toString());
    }
}
