package androidx.compose.ui.unit;

import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class TextUnit {
    public static final TextUnitType[] TextUnitTypes = {new TextUnitType(0), new TextUnitType(4294967296L), new TextUnitType(8589934592L)};
    public static final long Unspecified = _UtilKt.pack(Float.NaN, 0);
    public final long packedValue;

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m470equalsimpl0(long j, long j2) {
        return j == j2;
    }

    /* JADX INFO: renamed from: getRawType-impl, reason: not valid java name */
    public static final long m471getRawTypeimpl(long j) {
        return j & 1095216660480L;
    }

    /* JADX INFO: renamed from: getType-UIouoOA, reason: not valid java name */
    public static final long m472getTypeUIouoOA(long j) {
        return TextUnitTypes[(int) (m471getRawTypeimpl(j) >>> 32)].type;
    }

    /* JADX INFO: renamed from: getValue-impl, reason: not valid java name */
    public static final float m473getValueimpl(long j) {
        return Float.intBitsToFloat((int) (j & 4294967295L));
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m474toStringimpl(long j) {
        StringBuilder sb;
        String str;
        long jM472getTypeUIouoOA = m472getTypeUIouoOA(j);
        if (TextUnitType.m475equalsimpl0(jM472getTypeUIouoOA, 0L)) {
            return "Unspecified";
        }
        if (TextUnitType.m475equalsimpl0(jM472getTypeUIouoOA, 4294967296L)) {
            sb = new StringBuilder();
            sb.append(m473getValueimpl(j));
            str = ".sp";
        } else {
            if (!TextUnitType.m475equalsimpl0(jM472getTypeUIouoOA, 8589934592L)) {
                return "Invalid";
            }
            sb = new StringBuilder();
            sb.append(m473getValueimpl(j));
            str = ".em";
        }
        sb.append(str);
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof TextUnit) {
            return this.packedValue == ((TextUnit) obj).packedValue;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.packedValue);
    }

    public final String toString() {
        return m474toStringimpl(this.packedValue);
    }
}
