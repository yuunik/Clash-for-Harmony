package androidx.compose.foundation.lazy.grid;

/* JADX INFO: loaded from: classes.dex */
public final class ItemIndex {
    public final int value;

    public final boolean equals(Object obj) {
        if (obj instanceof ItemIndex) {
            return this.value == ((ItemIndex) obj).value;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.value);
    }

    public final String toString() {
        return "ItemIndex(value=" + this.value + ')';
    }
}
