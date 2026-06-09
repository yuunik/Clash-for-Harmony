package kotlin.collections;

import com.github.kr328.clash.app.AppKt$App$1$1;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.sequences.Sequence;
import kotlin.text.DelimitedRangesSequence;

/* JADX INFO: loaded from: classes.dex */
public final class IndexingIterable implements Iterable, KMappedMarker {
    public final /* synthetic */ int $r8$classId = 0;
    public final Object iteratorFactory;

    public IndexingIterable(AppKt$App$1$1 appKt$App$1$1) {
        this.iteratorFactory = appKt$App$1$1;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        int i = this.$r8$classId;
        Object obj = this.iteratorFactory;
        switch (i) {
            case 0:
                return new IndexingIterator((Iterator) ((Function0) obj).invoke());
            default:
                return ((Sequence) obj).iterator();
        }
    }

    public IndexingIterable(DelimitedRangesSequence delimitedRangesSequence) {
        this.iteratorFactory = delimitedRangesSequence;
    }
}
