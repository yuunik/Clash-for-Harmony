package kotlin;

/* JADX INFO: loaded from: classes.dex */
public final class UShort implements Comparable {
    public final short data;

    public /* synthetic */ UShort(short s) {
        this.data = s;
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m562toStringimpl(short s) {
        return String.valueOf(s & 65535);
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return UnsignedKt.compare(this.data & 65535, ((UShort) obj).data & 65535);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof UShort) {
            return this.data == ((UShort) obj).data;
        }
        return false;
    }

    public final int hashCode() {
        return Short.hashCode(this.data);
    }

    public final String toString() {
        return m562toStringimpl(this.data);
    }
}
