package kotlin.text;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.ranges.IntRange;
import kotlin.sequences.Sequence;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public final class DelimitedRangesSequence implements Sequence {
    public final Function2 getNextMatch;
    public final CharSequence input;
    public final int limit;
    public final int startIndex;

    /* JADX INFO: renamed from: kotlin.text.DelimitedRangesSequence$iterator$1, reason: invalid class name */
    public final class AnonymousClass1 implements Iterator, KMappedMarker {
        public int counter;
        public int currentStartIndex;
        public IntRange nextItem;
        public int nextSearchIndex;
        public int nextState = -1;

        public AnonymousClass1() {
            int iCoerceIn = Utf8.coerceIn(DelimitedRangesSequence.this.startIndex, 0, DelimitedRangesSequence.this.input.length());
            this.currentStartIndex = iCoerceIn;
            this.nextSearchIndex = iCoerceIn;
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x001a  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void calcNext() {
            /*
                r7 = this;
                int r0 = r7.nextSearchIndex
                r1 = 0
                if (r0 >= 0) goto Lb
                r7.nextState = r1
                r0 = 0
                r7.nextItem = r0
                goto L77
            Lb:
                kotlin.text.DelimitedRangesSequence r2 = kotlin.text.DelimitedRangesSequence.this
                int r3 = r2.limit
                r4 = -1
                r5 = 1
                if (r3 <= 0) goto L1a
                int r6 = r7.counter
                int r6 = r6 + r5
                r7.counter = r6
                if (r6 >= r3) goto L22
            L1a:
                java.lang.CharSequence r3 = r2.input
                int r3 = r3.length()
                if (r0 <= r3) goto L34
            L22:
                kotlin.ranges.IntRange r0 = new kotlin.ranges.IntRange
                int r1 = r7.currentStartIndex
                java.lang.CharSequence r2 = r2.input
                int r2 = kotlin.text.StringsKt__StringsKt.getLastIndex(r2)
                r0.<init>(r1, r2)
            L2f:
                r7.nextItem = r0
                r7.nextSearchIndex = r4
                goto L75
            L34:
                kotlin.jvm.functions.Function2 r0 = r2.getNextMatch
                java.lang.CharSequence r3 = r2.input
                int r6 = r7.nextSearchIndex
                java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
                java.lang.Object r0 = r0.invoke(r3, r6)
                kotlin.Pair r0 = (kotlin.Pair) r0
                if (r0 != 0) goto L54
                kotlin.ranges.IntRange r0 = new kotlin.ranges.IntRange
                int r1 = r7.currentStartIndex
                java.lang.CharSequence r2 = r2.input
                int r2 = kotlin.text.StringsKt__StringsKt.getLastIndex(r2)
                r0.<init>(r1, r2)
                goto L2f
            L54:
                java.lang.Object r2 = r0.first
                java.lang.Number r2 = (java.lang.Number) r2
                int r2 = r2.intValue()
                java.lang.Object r0 = r0.second
                java.lang.Number r0 = (java.lang.Number) r0
                int r0 = r0.intValue()
                int r3 = r7.currentStartIndex
                kotlin.ranges.IntRange r3 = okio.Utf8.until(r3, r2)
                r7.nextItem = r3
                int r2 = r2 + r0
                r7.currentStartIndex = r2
                if (r0 != 0) goto L72
                r1 = r5
            L72:
                int r2 = r2 + r1
                r7.nextSearchIndex = r2
            L75:
                r7.nextState = r5
            L77:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.text.DelimitedRangesSequence.AnonymousClass1.calcNext():void");
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.nextState == -1) {
                calcNext();
            }
            return this.nextState == 1;
        }

        @Override // java.util.Iterator
        public final Object next() {
            if (this.nextState == -1) {
                calcNext();
            }
            if (this.nextState == 0) {
                throw new NoSuchElementException();
            }
            IntRange intRange = this.nextItem;
            this.nextItem = null;
            this.nextState = -1;
            return intRange;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public DelimitedRangesSequence(CharSequence charSequence, int i, int i2, StringsKt__StringsKt$rangesDelimitedBy$1 stringsKt__StringsKt$rangesDelimitedBy$1) {
        this.input = charSequence;
        this.startIndex = i;
        this.limit = i2;
        this.getNextMatch = stringsKt__StringsKt$rangesDelimitedBy$1;
    }

    @Override // kotlin.sequences.Sequence
    public final Iterator iterator() {
        return new AnonymousClass1();
    }
}
