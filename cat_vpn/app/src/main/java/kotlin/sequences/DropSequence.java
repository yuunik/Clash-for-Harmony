package kotlin.sequences;

import java.util.Iterator;
import kotlin.collections.IndexingIterator;

/* JADX INFO: loaded from: classes.dex */
public final class DropSequence implements Sequence, DropTakeSequence {
    public final /* synthetic */ int $r8$classId;
    public final int count;
    public final Sequence sequence;

    public DropSequence(Sequence sequence, int i, int i2) {
        this.$r8$classId = i2;
        if (i2 != 1) {
            this.sequence = sequence;
            this.count = i;
            if (i >= 0) {
                return;
            }
            throw new IllegalArgumentException(("count must be non-negative, but was " + i + '.').toString());
        }
        this.sequence = sequence;
        this.count = i;
        if (i >= 0) {
            return;
        }
        throw new IllegalArgumentException(("count must be non-negative, but was " + i + '.').toString());
    }

    @Override // kotlin.sequences.DropTakeSequence
    public final Sequence drop(int i) {
        int i2 = this.$r8$classId;
        Sequence sequence = this.sequence;
        int i3 = this.count;
        switch (i2) {
            case 0:
                int i4 = i3 + i;
                return i4 < 0 ? new DropSequence(this, i, 0) : new DropSequence(sequence, i4, 0);
            default:
                return i >= i3 ? EmptySequence.INSTANCE : new SubSequence(sequence, i, i3);
        }
    }

    @Override // kotlin.sequences.Sequence
    public final Iterator iterator() {
        switch (this.$r8$classId) {
            case 0:
                return new IndexingIterator(this);
            default:
                return new IndexingIterator(this, 0);
        }
    }

    @Override // kotlin.sequences.DropTakeSequence
    public final Sequence take(int i) {
        int i2 = this.$r8$classId;
        Sequence sequence = this.sequence;
        int i3 = this.count;
        switch (i2) {
            case 0:
                int i4 = i3 + i;
                return i4 < 0 ? new DropSequence(this, i, 1) : new SubSequence(sequence, i3, i4);
            default:
                return i >= i3 ? this : new DropSequence(sequence, i, 1);
        }
    }
}
