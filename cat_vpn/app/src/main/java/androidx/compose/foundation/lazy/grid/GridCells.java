package androidx.compose.foundation.lazy.grid;

/* JADX INFO: loaded from: classes.dex */
public interface GridCells {

    public final class Fixed implements GridCells {
        public final int count;

        public Fixed(int i) {
            this.count = i;
            if (!(i > 0)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
        }

        public final boolean equals(Object obj) {
            if (obj instanceof Fixed) {
                if (this.count == ((Fixed) obj).count) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return -this.count;
        }
    }
}
