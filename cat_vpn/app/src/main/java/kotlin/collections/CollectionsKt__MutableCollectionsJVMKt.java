package kotlin.collections;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import kotlin.sequences.SequencesKt___SequencesJvmKt;

/* JADX INFO: loaded from: classes.dex */
public abstract class CollectionsKt__MutableCollectionsJVMKt extends SequencesKt___SequencesJvmKt {
    public static final void sortWith(List list, Comparator comparator) {
        if (list.size() > 1) {
            Collections.sort(list, comparator);
        }
    }
}
