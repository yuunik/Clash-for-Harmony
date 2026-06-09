package kotlinx.coroutines.channels;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
public final class ProduceKt$awaitClose$4$1 extends Lambda implements Function1 {
    public final /* synthetic */ CancellableContinuation $cont;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ProduceKt$awaitClose$4$1(CancellableContinuationImpl cancellableContinuationImpl, int i) {
        super(1);
        this.$r8$classId = i;
        this.$cont = cancellableContinuationImpl;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Unit unit = Unit.INSTANCE;
        int i = this.$r8$classId;
        CancellableContinuation cancellableContinuation = this.$cont;
        switch (i) {
            case 0:
                cancellableContinuation.resumeWith(unit);
                break;
            default:
                cancellableContinuation.resumeWith(Integer.valueOf(((Number) obj).intValue()));
                break;
        }
        return unit;
    }
}
