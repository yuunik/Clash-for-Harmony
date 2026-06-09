package androidx.compose.foundation.lazy.grid;

/* JADX INFO: loaded from: classes.dex */
public final class LineIndex {
    public final int value;

    public final boolean equals(Object obj) {
        if (obj instanceof LineIndex) {
            return this.value == ((LineIndex) obj).value;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.value);
    }

    public final String toString() {
        return "LineIndex(value=" + this.value + ')';
    }
}
