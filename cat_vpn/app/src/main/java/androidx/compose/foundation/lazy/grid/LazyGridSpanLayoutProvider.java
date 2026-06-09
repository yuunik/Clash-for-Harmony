package androidx.compose.foundation.lazy.grid;

import com.github.kr328.clash.core.RunKt$runCore$2$1$1;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;
import okio.Utf8;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class LazyGridSpanLayoutProvider {
    public final ArrayList buckets;
    public final ArrayList cachedBucket;
    public int cachedBucketIndex;
    public final LazyGridItemProvider itemProvider;
    public int lastLineIndex;
    public int lastLineStartItemIndex;
    public int lastLineStartKnownSpan;
    public List previousDefaultSpans;
    public int slotsPerLine;

    public final class Bucket {
        public final int firstItemIndex;
        public final int firstItemKnownSpan;

        public Bucket(int i, int i2) {
            this.firstItemIndex = i;
            this.firstItemKnownSpan = i2;
        }
    }

    public final class LazyGridItemSpanScopeImpl implements LazyGridItemSpanScope {
        public static final LazyGridItemSpanScopeImpl INSTANCE = new LazyGridItemSpanScopeImpl();
    }

    public final class LineConfiguration {
        public final int firstItemIndex;
        public final List spans;

        public LineConfiguration(int i, List list) {
            this.firstItemIndex = i;
            this.spans = list;
        }
    }

    public LazyGridSpanLayoutProvider(LazyGridItemProvider lazyGridItemProvider) {
        this.itemProvider = lazyGridItemProvider;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Bucket(0, 0));
        this.buckets = arrayList;
        this.cachedBucketIndex = -1;
        this.cachedBucket = new ArrayList();
        this.previousDefaultSpans = EmptyList.INSTANCE;
    }

    public final int getBucketSize() {
        return ((int) Math.sqrt((((double) getTotalSize()) * 1.0d) / ((double) this.slotsPerLine))) + 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider.LineConfiguration getLineConfiguration(int r14) {
        /*
            Method dump skipped, instruction units count: 356
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider.getLineConfiguration(int):androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider$LineConfiguration");
    }

    /* JADX INFO: renamed from: getLineIndexOfItem--_Ze7BM, reason: not valid java name */
    public final int m70getLineIndexOfItem_Ze7BM(int i) {
        int i2;
        if (getTotalSize() <= 0) {
            return 0;
        }
        if (!(i < getTotalSize())) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (!this.itemProvider.getHasCustomSpans()) {
            return i / this.slotsPerLine;
        }
        ArrayList arrayList = this.buckets;
        RunKt$runCore$2$1$1.AnonymousClass2 anonymousClass2 = new RunKt$runCore$2$1$1.AnonymousClass2(i, 5);
        int size = arrayList.size();
        Sui.rangeCheck$CollectionsKt__CollectionsKt(arrayList.size(), 0, size);
        int i3 = size - 1;
        int i4 = 0;
        while (true) {
            if (i4 > i3) {
                i2 = -(i4 + 1);
                break;
            }
            i2 = (i4 + i3) >>> 1;
            int iIntValue = ((Number) anonymousClass2.invoke(arrayList.get(i2))).intValue();
            if (iIntValue >= 0) {
                if (iIntValue <= 0) {
                    break;
                }
                i3 = i2 - 1;
            } else {
                i4 = i2 + 1;
            }
        }
        if (i2 < 0) {
            i2 = (-i2) - 2;
        }
        int bucketSize = getBucketSize() * i2;
        int i5 = ((Bucket) arrayList.get(i2)).firstItemIndex;
        if (!(i5 <= i)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        int i6 = 0;
        while (i5 < i) {
            int i7 = i5 + 1;
            int iSpanOf = spanOf(i5);
            i6 += iSpanOf;
            int i8 = this.slotsPerLine;
            if (i6 >= i8) {
                bucketSize++;
                i6 = i6 == i8 ? 0 : iSpanOf;
            }
            if (bucketSize % getBucketSize() == 0 && bucketSize / getBucketSize() >= arrayList.size()) {
                arrayList.add(new Bucket(i7 - (i6 > 0 ? 1 : 0), 0));
            }
            i5 = i7;
        }
        return spanOf(i) + i6 > this.slotsPerLine ? bucketSize + 1 : bucketSize;
    }

    public final int getTotalSize() {
        return this.itemProvider.getItemCount();
    }

    public final int spanOf(int i) {
        return Utf8.coerceIn((int) this.itemProvider.mo69getSpan_orMbw(i), 1, this.slotsPerLine);
    }
}
