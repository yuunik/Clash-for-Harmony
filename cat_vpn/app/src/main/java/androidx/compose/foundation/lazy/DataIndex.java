package androidx.compose.foundation.lazy;

/* JADX INFO: loaded from: classes.dex */
public final class DataIndex {
    public final int value;

    public final boolean equals(Object obj) {
        if (obj instanceof DataIndex) {
            return this.value == ((DataIndex) obj).value;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.value);
    }

    public final String toString() {
        return "DataIndex(value=" + this.value + ')';
    }
}
