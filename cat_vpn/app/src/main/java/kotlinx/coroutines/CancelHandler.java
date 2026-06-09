package kotlinx.coroutines;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public abstract class CancelHandler implements NotCompleted, Function1 {
    public abstract void invoke(Throwable th);
}
