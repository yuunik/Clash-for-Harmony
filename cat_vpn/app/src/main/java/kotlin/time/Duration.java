package kotlin.time;

import kotlin.UnsignedKt;
import kotlin.ranges.LongRange;
import kotlin.text.StringsKt__StringsKt;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public final class Duration implements Comparable {
    public static final /* synthetic */ int $r8$clinit = 0;
    public static final long INFINITE;
    public static final long NEG_INFINITE;
    public final long rawValue;

    static {
        int i = DurationJvmKt.$r8$clinit;
        INFINITE = UnsignedKt.durationOfMillis(4611686018427387903L);
        NEG_INFINITE = UnsignedKt.durationOfMillis(-4611686018427387903L);
    }

    /* JADX INFO: renamed from: addValuesMixedRanges-UwyO8pc, reason: not valid java name */
    public static final long m571addValuesMixedRangesUwyO8pc(long j, long j2) {
        long j3 = 1000000;
        long j4 = j2 / j3;
        long j5 = j + j4;
        if (!new LongRange(-4611686018426L, 4611686018426L).contains(j5)) {
            return UnsignedKt.durationOfMillis(Utf8.coerceIn(j5, -4611686018427387903L, 4611686018427387903L));
        }
        return UnsignedKt.durationOfNanos((j5 * j3) + (j2 - (j4 * j3)));
    }

    /* JADX INFO: renamed from: appendFractional-impl, reason: not valid java name */
    public static final void m572appendFractionalimpl(StringBuilder sb, int i, int i2, int i3, String str, boolean z) {
        sb.append(i);
        if (i2 != 0) {
            sb.append('.');
            String strPadStart = StringsKt__StringsKt.padStart(String.valueOf(i2), i3);
            int i4 = -1;
            int length = strPadStart.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i5 = length - 1;
                    if (strPadStart.charAt(length) != '0') {
                        i4 = length;
                        break;
                    } else if (i5 < 0) {
                        break;
                    } else {
                        length = i5;
                    }
                }
            }
            int i6 = i4 + 1;
            if (z || i6 >= 3) {
                i6 = ((i6 + 2) / 3) * 3;
            }
            sb.append((CharSequence) strPadStart, 0, i6);
        }
        sb.append(str);
    }

    /* JADX INFO: renamed from: getNanosecondsComponent-impl, reason: not valid java name */
    public static final int m573getNanosecondsComponentimpl(long j) {
        if (m574isInfiniteimpl(j)) {
            return 0;
        }
        boolean z = (((int) j) & 1) == 1;
        long j2 = j >> 1;
        return (int) (z ? (j2 % ((long) 1000)) * ((long) 1000000) : j2 % ((long) 1000000000));
    }

    /* JADX INFO: renamed from: isInfinite-impl, reason: not valid java name */
    public static final boolean m574isInfiniteimpl(long j) {
        return j == INFINITE || j == NEG_INFINITE;
    }

    /* JADX INFO: renamed from: plus-LRDsOJo, reason: not valid java name */
    public static final long m575plusLRDsOJo(long j, long j2) {
        if (m574isInfiniteimpl(j)) {
            if ((!m574isInfiniteimpl(j2)) || (j2 ^ j) >= 0) {
                return j;
            }
            throw new IllegalArgumentException("Summing infinite durations of different signs yields an undefined result.");
        }
        if (m574isInfiniteimpl(j2)) {
            return j2;
        }
        int i = ((int) j) & 1;
        if (i != (((int) j2) & 1)) {
            return i == 1 ? m571addValuesMixedRangesUwyO8pc(j >> 1, j2 >> 1) : m571addValuesMixedRangesUwyO8pc(j2 >> 1, j >> 1);
        }
        long j3 = (j >> 1) + (j2 >> 1);
        return i == 0 ? new LongRange(-4611686018426999999L, 4611686018426999999L).contains(j3) ? UnsignedKt.durationOfNanos(j3) : UnsignedKt.durationOfMillis(j3 / ((long) 1000000)) : UnsignedKt.durationOfMillisNormalized(j3);
    }

    /* JADX INFO: renamed from: toLong-impl, reason: not valid java name */
    public static final long m576toLongimpl(long j, DurationUnit durationUnit) {
        if (j == INFINITE) {
            return Long.MAX_VALUE;
        }
        if (j == NEG_INFINITE) {
            return Long.MIN_VALUE;
        }
        return durationUnit.timeUnit.convert(j >> 1, ((((int) j) & 1) == 0 ? DurationUnit.NANOSECONDS : DurationUnit.MILLISECONDS).timeUnit);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j = ((Duration) obj).rawValue;
        long j2 = this.rawValue;
        long j3 = j2 ^ j;
        if (j3 >= 0 && (((int) j3) & 1) != 0) {
            int i = (((int) j2) & 1) - (((int) j) & 1);
            return (j2 < 0 ? 1 : 0) != 0 ? -i : i;
        }
        if (j2 < j) {
            i = -1;
        } else if (j2 != j) {
            i = 1;
        }
        return i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Duration) {
            return this.rawValue == ((Duration) obj).rawValue;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.rawValue);
    }

    public final String toString() {
        int i;
        int i2;
        String str;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        String str2;
        long j = this.rawValue;
        if (j == 0) {
            return "0s";
        }
        if (j == INFINITE) {
            return "Infinity";
        }
        if (j == NEG_INFINITE) {
            return "-Infinity";
        }
        boolean z = j < 0;
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append('-');
        }
        if (j < 0) {
            j = ((long) (((int) j) & 1)) + ((-(j >> 1)) << 1);
            int i8 = DurationJvmKt.$r8$clinit;
        }
        long jM576toLongimpl = m576toLongimpl(j, DurationUnit.DAYS);
        int iM576toLongimpl = m574isInfiniteimpl(j) ? 0 : (int) (m576toLongimpl(j, DurationUnit.HOURS) % ((long) 24));
        int iM576toLongimpl2 = m574isInfiniteimpl(j) ? 0 : (int) (m576toLongimpl(j, DurationUnit.MINUTES) % ((long) 60));
        int iM576toLongimpl3 = m574isInfiniteimpl(j) ? 0 : (int) (m576toLongimpl(j, DurationUnit.SECONDS) % ((long) 60));
        int iM573getNanosecondsComponentimpl = m573getNanosecondsComponentimpl(j);
        boolean z2 = jM576toLongimpl != 0;
        boolean z3 = iM576toLongimpl != 0;
        boolean z4 = iM576toLongimpl2 != 0;
        boolean z5 = (iM576toLongimpl3 == 0 && iM573getNanosecondsComponentimpl == 0) ? false : true;
        if (z2) {
            sb.append(jM576toLongimpl);
            sb.append('d');
            i = 1;
        } else {
            i = 0;
        }
        if (z3 || (z2 && (z4 || z5))) {
            int i9 = i + 1;
            if (i > 0) {
                sb.append(' ');
            }
            sb.append(iM576toLongimpl);
            sb.append('h');
            i = i9;
        }
        if (z4 || (z5 && (z3 || z2))) {
            int i10 = i + 1;
            if (i > 0) {
                sb.append(' ');
            }
            sb.append(iM576toLongimpl2);
            sb.append('m');
            i = i10;
        }
        if (z5) {
            int i11 = i + 1;
            if (i > 0) {
                sb.append(' ');
            }
            if (iM576toLongimpl3 != 0 || z2 || z3 || z4) {
                i2 = 9;
                str = "s";
                i3 = iM576toLongimpl3;
                i4 = iM573getNanosecondsComponentimpl;
            } else {
                if (iM573getNanosecondsComponentimpl >= 1000000) {
                    i5 = iM573getNanosecondsComponentimpl / 1000000;
                    i6 = iM573getNanosecondsComponentimpl % 1000000;
                    i7 = 6;
                    str2 = "ms";
                } else if (iM573getNanosecondsComponentimpl >= 1000) {
                    i5 = iM573getNanosecondsComponentimpl / 1000;
                    i6 = iM573getNanosecondsComponentimpl % 1000;
                    i7 = 3;
                    str2 = "us";
                } else {
                    sb.append(iM573getNanosecondsComponentimpl);
                    sb.append("ns");
                    i = i11;
                }
                i4 = i6;
                i2 = i7;
                i3 = i5;
                str = str2;
            }
            m572appendFractionalimpl(sb, i3, i4, i2, str, false);
            i = i11;
        }
        if (z && i > 1) {
            sb.insert(1, '(').append(')');
        }
        return sb.toString();
    }
}
