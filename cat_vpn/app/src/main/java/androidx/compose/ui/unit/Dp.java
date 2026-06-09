package androidx.compose.ui.unit;

/* JADX INFO: loaded from: classes.dex */
public final class Dp implements Comparable {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final float value;

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m455equalsimpl0(float f, float f2) {
        return Float.compare(f, f2) == 0;
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m456toStringimpl(float f) {
        if (Float.isNaN(f)) {
            return "Dp.Unspecified";
        }
        return f + ".dp";
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Float.compare(this.value, ((Dp) obj).value);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Dp) {
            return Float.compare(this.value, ((Dp) obj).value) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.value);
    }

    public final String toString() {
        return m456toStringimpl(this.value);
    }
}
