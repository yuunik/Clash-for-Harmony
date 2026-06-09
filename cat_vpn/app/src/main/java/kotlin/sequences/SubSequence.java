package kotlin.sequences;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.Links;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: loaded from: classes.dex */
public final class SubSequence implements Sequence, DropTakeSequence {
    public final int endIndex;
    public final Sequence sequence;
    public final int startIndex;

    /* JADX INFO: renamed from: kotlin.sequences.SubSequence$iterator$1, reason: invalid class name */
    public final class AnonymousClass1 implements Iterator, KMappedMarker {
        public final /* synthetic */ int $r8$classId;
        public Object iterator;
        public int position;
        public final Object this$0;

        public AnonymousClass1(Object obj, PersistentHashMap persistentHashMap) {
            this.$r8$classId = 1;
            this.iterator = obj;
            this.this$0 = persistentHashMap;
        }

        public final void calcNext() {
            int i = this.position;
            GeneratorSequence generatorSequence = (GeneratorSequence) this.this$0;
            Object objInvoke = i == -2 ? ((Function0) generatorSequence.getInitialValue).invoke() : generatorSequence.getNextValue.invoke(this.iterator);
            this.iterator = objInvoke;
            this.position = objInvoke == null ? 0 : 1;
        }

        public final void drop() {
            while (this.position < ((SubSequence) this.this$0).startIndex && ((Iterator) this.iterator).hasNext()) {
                ((Iterator) this.iterator).next();
                this.position++;
            }
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            int i = this.$r8$classId;
            Object obj = this.this$0;
            switch (i) {
                case 0:
                    drop();
                    if (this.position >= ((SubSequence) obj).endIndex || !((Iterator) this.iterator).hasNext()) {
                    }
                    break;
                case 1:
                    if (this.position >= ((Map) obj).size()) {
                        break;
                    }
                    break;
                default:
                    if (this.position < 0) {
                        calcNext();
                    }
                    if (this.position != 1) {
                        break;
                    }
                    break;
            }
            return false;
        }

        @Override // java.util.Iterator
        public final Object next() {
            int i = this.$r8$classId;
            Object obj = this.this$0;
            switch (i) {
                case 0:
                    drop();
                    int i2 = this.position;
                    if (i2 >= ((SubSequence) obj).endIndex) {
                        throw new NoSuchElementException();
                    }
                    this.position = i2 + 1;
                    return ((Iterator) this.iterator).next();
                case 1:
                    if (!hasNext()) {
                        throw new NoSuchElementException();
                    }
                    Object obj2 = this.iterator;
                    this.position++;
                    Object obj3 = ((Map) obj).get(obj2);
                    if (obj3 != null) {
                        this.iterator = ((Links) obj3).next;
                        return obj2;
                    }
                    throw new ConcurrentModificationException("Hash code of an element (" + obj2 + ") has changed after it was added to the persistent set.");
                default:
                    if (this.position < 0) {
                        calcNext();
                    }
                    if (this.position == 0) {
                        throw new NoSuchElementException();
                    }
                    Object obj4 = this.iterator;
                    this.position = -1;
                    return obj4;
            }
        }

        @Override // java.util.Iterator
        public final void remove() {
            switch (this.$r8$classId) {
                case 0:
                    throw new UnsupportedOperationException("Operation is not supported for read-only collection");
                case 1:
                    throw new UnsupportedOperationException("Operation is not supported for read-only collection");
                default:
                    throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            }
        }

        public AnonymousClass1(GeneratorSequence generatorSequence) {
            this.$r8$classId = 2;
            this.this$0 = generatorSequence;
            this.position = -2;
        }

        public AnonymousClass1(SubSequence subSequence) {
            this.$r8$classId = 0;
            this.this$0 = subSequence;
            this.iterator = subSequence.sequence.iterator();
        }
    }

    public SubSequence(Sequence sequence, int i, int i2) {
        this.sequence = sequence;
        this.startIndex = i;
        this.endIndex = i2;
        if (!(i >= 0)) {
            throw new IllegalArgumentException(_BOUNDARY$$ExternalSyntheticOutline0.m("startIndex should be non-negative, but is ", i).toString());
        }
        if (!(i2 >= 0)) {
            throw new IllegalArgumentException(_BOUNDARY$$ExternalSyntheticOutline0.m("endIndex should be non-negative, but is ", i2).toString());
        }
        if (!(i2 >= i)) {
            throw new IllegalArgumentException(_BOUNDARY$$ExternalSyntheticOutline0.m("endIndex should be not less than startIndex, but was ", i2, " < ", i).toString());
        }
    }

    @Override // kotlin.sequences.DropTakeSequence
    public final Sequence drop(int i) {
        int i2 = this.endIndex;
        int i3 = this.startIndex;
        return i >= i2 - i3 ? EmptySequence.INSTANCE : new SubSequence(this.sequence, i3 + i, i2);
    }

    @Override // kotlin.sequences.Sequence
    public final Iterator iterator() {
        return new AnonymousClass1(this);
    }

    @Override // kotlin.sequences.DropTakeSequence
    public final Sequence take(int i) {
        int i2 = this.endIndex;
        int i3 = this.startIndex;
        return i >= i2 - i3 ? this : new SubSequence(this.sequence, i3, i + i3);
    }
}
