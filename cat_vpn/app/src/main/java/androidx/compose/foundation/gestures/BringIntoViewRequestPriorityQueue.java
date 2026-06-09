package androidx.compose.foundation.gestures;

import androidx.compose.foundation.gestures.ContentInViewModifier;
import androidx.compose.runtime.collection.MutableVector;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.CancellableContinuation;

/* JADX INFO: loaded from: classes.dex */
public final class BringIntoViewRequestPriorityQueue {
    public final MutableVector requests = new MutableVector(new ContentInViewModifier.Request[16]);

    public final void cancelAndRemoveAll(CancellationException cancellationException) {
        MutableVector mutableVector = this.requests;
        int i = mutableVector.size;
        CancellableContinuation[] cancellableContinuationArr = new CancellableContinuation[i];
        for (int i2 = 0; i2 < i; i2++) {
            cancellableContinuationArr[i2] = ((ContentInViewModifier.Request) mutableVector.content[i2]).continuation;
        }
        for (int i3 = 0; i3 < i; i3++) {
            cancellableContinuationArr[i3].cancel(cancellationException);
        }
        if (!mutableVector.isEmpty()) {
            throw new IllegalStateException("Check failed.".toString());
        }
    }

    public final void resumeAndRemoveAll() {
        MutableVector mutableVector = this.requests;
        int i = 0;
        int i2 = new IntRange(0, mutableVector.size - 1).last;
        if (i2 >= 0) {
            while (true) {
                ((ContentInViewModifier.Request) mutableVector.content[i]).continuation.resumeWith(Unit.INSTANCE);
                if (i == i2) {
                    break;
                } else {
                    i++;
                }
            }
        }
        mutableVector.clear();
    }
}
