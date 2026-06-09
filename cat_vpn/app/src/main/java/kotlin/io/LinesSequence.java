package kotlin.io;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.ResultKt;
import kotlin.UIntArray;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequenceBuilderIterator;

/* JADX INFO: loaded from: classes.dex */
public final class LinesSequence implements Sequence {
    public final /* synthetic */ int $r8$classId;
    public final Object reader;

    /* JADX INFO: renamed from: kotlin.io.LinesSequence$iterator$1, reason: invalid class name */
    public final class AnonymousClass1 implements Iterator, KMappedMarker {
        public boolean done;
        public String nextValue;

        public AnonymousClass1() {
        }

        @Override // java.util.Iterator
        public final boolean hasNext() throws IOException {
            if (this.nextValue == null && !this.done) {
                String line = ((BufferedReader) LinesSequence.this.reader).readLine();
                this.nextValue = line;
                if (line == null) {
                    this.done = true;
                }
            }
            return this.nextValue != null;
        }

        @Override // java.util.Iterator
        public final Object next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            String str = this.nextValue;
            this.nextValue = null;
            return str;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public /* synthetic */ LinesSequence(int i, Object obj) {
        this.$r8$classId = i;
        this.reader = obj;
    }

    @Override // kotlin.sequences.Sequence
    public final Iterator iterator() {
        int i = this.$r8$classId;
        Object obj = this.reader;
        switch (i) {
            case 0:
                return new AnonymousClass1();
            case 1:
                return new UIntArray.Iterator((Object[]) obj);
            case 2:
                return ((Iterable) obj).iterator();
            case 3:
                SequenceBuilderIterator sequenceBuilderIterator = new SequenceBuilderIterator();
                sequenceBuilderIterator.nextStep = ResultKt.createCoroutineUnintercepted(sequenceBuilderIterator, sequenceBuilderIterator, (Function2) obj);
                return sequenceBuilderIterator;
            default:
                return (Iterator) obj;
        }
    }

    public LinesSequence(BufferedReader bufferedReader) {
        this.$r8$classId = 0;
        this.reader = bufferedReader;
    }
}
