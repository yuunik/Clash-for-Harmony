package androidx.compose.ui.unit;

/* JADX INFO: loaded from: classes.dex */
public final class TextUnitType {
    public final long type;

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m475equalsimpl0(long j, long j2) {
        return j == j2;
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m476toStringimpl(long j) {
        return m475equalsimpl0(j, 0L) ? "Unspecified" : m475equalsimpl0(j, 4294967296L) ? "Sp" : m475equalsimpl0(j, 8589934592L) ? "Em" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof TextUnitType) {
            return this.type == ((TextUnitType) obj).type;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.type);
    }

    public final String toString() {
        return m476toStringimpl(this.type);
    }
}
