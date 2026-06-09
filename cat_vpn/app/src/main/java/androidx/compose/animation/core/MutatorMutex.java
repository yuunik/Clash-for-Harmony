package androidx.compose.animation.core;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.UnsignedKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.sync.MutexImpl;

/* JADX INFO: loaded from: classes.dex */
public final class MutatorMutex {
    public final AtomicReference currentMutator = new AtomicReference(null);
    public final MutexImpl mutex = UnsignedKt.Mutex$default();

    public final class Mutator {
        public final Job job;
        public final int priority;

        public Mutator(int i, Job job) {
            this.priority = i;
            this.job = job;
        }
    }
}
