package androidx.compose.ui.graphics;

/* JADX INFO: loaded from: classes.dex */
public final class StrokeJoin {
    public final int value;

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m280toStringimpl(int i) {
        if (i == 0) {
            return "Miter";
        }
        if (i == 1) {
            return "Round";
        }
        return i == 2 ? "Bevel" : "Unknown";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof StrokeJoin) {
            return this.value == ((StrokeJoin) obj).value;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.value);
    }

    public final String toString() {
        return m280toStringimpl(this.value);
    }
}
