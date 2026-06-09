package androidx.compose.runtime;

import kotlin.UnsignedKt;

/* JADX INFO: loaded from: classes.dex */
public final class SkippableUpdater {
    public final Composer composer;

    public /* synthetic */ SkippableUpdater(Composer composer) {
        this.composer = composer;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof SkippableUpdater) {
            return UnsignedKt.areEqual(this.composer, ((SkippableUpdater) obj).composer);
        }
        return false;
    }

    public final int hashCode() {
        return this.composer.hashCode();
    }

    public final String toString() {
        return "SkippableUpdater(composer=" + this.composer + ')';
    }
}
