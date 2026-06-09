package kotlin;

/* JADX INFO: loaded from: classes.dex */
public final class UByte implements Comparable {
    public final byte data;

    public /* synthetic */ UByte(byte b) {
        this.data = b;
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m558toStringimpl(byte b) {
        return String.valueOf(b & 255);
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return UnsignedKt.compare(this.data & 255, ((UByte) obj).data & 255);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof UByte) {
            return this.data == ((UByte) obj).data;
        }
        return false;
    }

    public final int hashCode() {
        return Byte.hashCode(this.data);
    }

    public final String toString() {
        return m558toStringimpl(this.data);
    }
}
