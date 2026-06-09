package kotlinx.coroutines.sync;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.sync.MutexImpl;

/* JADX INFO: loaded from: classes.dex */
public final class MutexImpl$CancellableContinuationWithOwner$resume$2 extends Lambda implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ MutexImpl this$0;
    public final /* synthetic */ MutexImpl.CancellableContinuationWithOwner this$1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MutexImpl$CancellableContinuationWithOwner$resume$2(MutexImpl mutexImpl, MutexImpl.CancellableContinuationWithOwner cancellableContinuationWithOwner, int i) {
        super(1);
        this.$r8$classId = i;
        this.this$0 = mutexImpl;
        this.this$1 = cancellableContinuationWithOwner;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Unit unit = Unit.INSTANCE;
        switch (this.$r8$classId) {
            case 0:
                invoke((Throwable) obj);
                break;
            default:
                invoke((Throwable) obj);
                break;
        }
        return unit;
    }

    public final void invoke(Throwable th) {
        int i = this.$r8$classId;
        MutexImpl mutexImpl = this.this$0;
        MutexImpl.CancellableContinuationWithOwner cancellableContinuationWithOwner = this.this$1;
        switch (i) {
            case 0:
                mutexImpl.unlock(cancellableContinuationWithOwner.owner);
                break;
            default:
                MutexImpl.owner$FU.set(mutexImpl, cancellableContinuationWithOwner.owner);
                mutexImpl.unlock(cancellableContinuationWithOwner.owner);
                break;
        }
    }
}
