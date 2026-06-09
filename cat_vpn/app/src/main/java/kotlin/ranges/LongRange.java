package kotlin.ranges;

/* JADX INFO: loaded from: classes.dex */
public final class LongRange extends LongProgression {
    static {
        new LongRange(1L, 0L);
    }

    public LongRange(long j, long j2) {
        super(j, j2);
    }

    public final boolean contains(long j) {
        return this.first <= j && j <= this.last;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r12) {
        /*
            r11 = this;
            boolean r0 = r12 instanceof kotlin.ranges.LongRange
            r1 = 0
            if (r0 == 0) goto L32
            long r2 = r11.first
            long r4 = r11.last
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            r6 = 1
            if (r0 <= 0) goto L10
            r0 = r6
            goto L11
        L10:
            r0 = r1
        L11:
            if (r0 == 0) goto L23
            r0 = r12
            kotlin.ranges.LongRange r0 = (kotlin.ranges.LongRange) r0
            long r7 = r0.first
            long r9 = r0.last
            int r0 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r0 <= 0) goto L20
            r0 = r6
            goto L21
        L20:
            r0 = r1
        L21:
            if (r0 != 0) goto L31
        L23:
            kotlin.ranges.LongRange r12 = (kotlin.ranges.LongRange) r12
            long r7 = r12.first
            int r0 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r0 != 0) goto L32
            long r2 = r12.last
            int r12 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r12 != 0) goto L32
        L31:
            r1 = r6
        L32:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.ranges.LongRange.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        long j = this.first;
        long j2 = this.last;
        if (j > j2) {
            return -1;
        }
        return (int) ((((long) 31) * (j ^ (j >>> 32))) + ((j2 >>> 32) ^ j2));
    }

    public final String toString() {
        return this.first + ".." + this.last;
    }
}
