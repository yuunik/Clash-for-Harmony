package androidx.compose.runtime.external.kotlinx.collections.immutable.internal;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;

/* JADX INFO: loaded from: classes.dex */
public final class DeltaCounter {
    public int count = 0;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DeltaCounter) && this.count == ((DeltaCounter) obj).count;
    }

    public final int hashCode() {
        return Integer.hashCode(this.count);
    }

    public final String toString() {
        return _BOUNDARY$$ExternalSyntheticOutline0.m(new StringBuilder("DeltaCounter(count="), this.count, ')');
    }
}
