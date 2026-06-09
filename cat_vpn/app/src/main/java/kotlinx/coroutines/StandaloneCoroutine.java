package kotlinx.coroutines;

import kotlin.coroutines.CoroutineContext;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public class StandaloneCoroutine extends AbstractCoroutine {
    public StandaloneCoroutine(CoroutineContext coroutineContext, boolean z) {
        super(coroutineContext, z);
    }

    @Override // kotlinx.coroutines.JobSupport
    public final boolean handleJobException(Throwable th) {
        Sui.handleCoroutineException(this.context, th);
        return true;
    }
}
