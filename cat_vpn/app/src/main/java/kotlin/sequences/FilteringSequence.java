package kotlin.sequences;

import com.github.kr328.clash.misc.Logger$warn$1;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: loaded from: classes.dex */
public final class FilteringSequence implements Sequence {
    public final Function1 predicate;
    public final boolean sendWhen;
    public final Sequence sequence;

    /* JADX INFO: renamed from: kotlin.sequences.FilteringSequence$iterator$1, reason: invalid class name */
    public final class AnonymousClass1 implements Iterator, KMappedMarker {
        public final Iterator iterator;
        public Object nextItem;
        public int nextState = -1;

        public AnonymousClass1() {
            this.iterator = FilteringSequence.this.sequence.iterator();
        }

        public final void calcNext() {
            int i;
            while (true) {
                Iterator it = this.iterator;
                if (!it.hasNext()) {
                    i = 0;
                    break;
                }
                Object next = it.next();
                FilteringSequence filteringSequence = FilteringSequence.this;
                if (((Boolean) filteringSequence.predicate.invoke(next)).booleanValue() == filteringSequence.sendWhen) {
                    this.nextItem = next;
                    i = 1;
                    break;
                }
            }
            this.nextState = i;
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
            Object obj = this.nextItem;
            this.nextItem = null;
            this.nextState = -1;
            return obj;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public FilteringSequence(GeneratorSequence generatorSequence, boolean z, Logger$warn$1 logger$warn$1) {
        this.sequence = generatorSequence;
        this.sendWhen = z;
        this.predicate = logger$warn$1;
    }

    @Override // kotlin.sequences.Sequence
    public final Iterator iterator() {
        return new AnonymousClass1();
    }
}
