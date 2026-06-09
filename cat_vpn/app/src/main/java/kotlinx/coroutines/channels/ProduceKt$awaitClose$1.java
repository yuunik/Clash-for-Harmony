package kotlinx.coroutines.channels;

import kotlin.UnsignedKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final class ProduceKt$awaitClose$1 extends ContinuationImpl {
    public Function0 L$1;
    public int label;
    public /* synthetic */ Object result;

    public ProduceKt$awaitClose$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return UnsignedKt.awaitClose(null, null, this);
    }
}
