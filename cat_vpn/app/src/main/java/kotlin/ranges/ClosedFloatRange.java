package kotlin.ranges;

/* JADX INFO: loaded from: classes.dex */
public final class ClosedFloatRange {
    public final float _endInclusive;
    public final float _start = 0.0f;

    public ClosedFloatRange(float f) {
        this._endInclusive = f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean lessThanOrEquals(Comparable comparable, Comparable comparable2) {
        return ((Number) comparable).floatValue() <= ((Number) comparable2).floatValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof kotlin.ranges.ClosedFloatRange
            r1 = 0
            if (r0 == 0) goto L3c
            float r0 = r6._start
            float r2 = r6._endInclusive
            int r3 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r4 = 1
            if (r3 <= 0) goto L10
            r3 = r4
            goto L11
        L10:
            r3 = r1
        L11:
            if (r3 == 0) goto L23
            r3 = r7
            kotlin.ranges.ClosedFloatRange r3 = (kotlin.ranges.ClosedFloatRange) r3
            float r5 = r3._start
            float r3 = r3._endInclusive
            int r3 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r3 <= 0) goto L20
            r3 = r4
            goto L21
        L20:
            r3 = r1
        L21:
            if (r3 != 0) goto L3b
        L23:
            kotlin.ranges.ClosedFloatRange r7 = (kotlin.ranges.ClosedFloatRange) r7
            float r3 = r7._start
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 != 0) goto L2d
            r0 = r4
            goto L2e
        L2d:
            r0 = r1
        L2e:
            if (r0 == 0) goto L3c
            float r7 = r7._endInclusive
            int r7 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r7 != 0) goto L38
            r7 = r4
            goto L39
        L38:
            r7 = r1
        L39:
            if (r7 == 0) goto L3c
        L3b:
            r1 = r4
        L3c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.ranges.ClosedFloatRange.equals(java.lang.Object):boolean");
    }

    public final Comparable getEndInclusive() {
        return Float.valueOf(this._endInclusive);
    }

    public final Comparable getStart() {
        return Float.valueOf(this._start);
    }

    public final int hashCode() {
        float f = this._start;
        float f2 = this._endInclusive;
        if (f > f2) {
            return -1;
        }
        return (Float.hashCode(f) * 31) + Float.hashCode(f2);
    }

    public final String toString() {
        return this._start + ".." + this._endInclusive;
    }
}
