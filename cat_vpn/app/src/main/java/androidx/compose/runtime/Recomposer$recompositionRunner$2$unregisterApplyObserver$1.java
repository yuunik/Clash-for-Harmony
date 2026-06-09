package androidx.compose.runtime;

import androidx.compose.runtime.Recomposer;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.channels.Channel;

/* JADX INFO: loaded from: classes.dex */
public final class Recomposer$recompositionRunner$2$unregisterApplyObserver$1 extends Lambda implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Recomposer$recompositionRunner$2$unregisterApplyObserver$1(int i, Object obj) {
        super(2);
        this.$r8$classId = i;
        this.this$0 = obj;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        Unit unit = Unit.INSTANCE;
        switch (this.$r8$classId) {
            case 0:
                invoke((Set) obj);
                break;
            default:
                invoke((Set) obj);
                break;
        }
        return unit;
    }

    public final void invoke(Set set) {
        CancellableContinuation cancellableContinuationDeriveStateLocked;
        switch (this.$r8$classId) {
            case 0:
                Recomposer recomposer = (Recomposer) this.this$0;
                synchronized (recomposer.stateLock) {
                    if (((Recomposer.State) recomposer._state.getValue()).compareTo(Recomposer.State.Idle) >= 0) {
                        recomposer.snapshotInvalidations.addAll(set);
                        cancellableContinuationDeriveStateLocked = recomposer.deriveStateLocked();
                    } else {
                        cancellableContinuationDeriveStateLocked = null;
                    }
                    break;
                }
                if (cancellableContinuationDeriveStateLocked != null) {
                    cancellableContinuationDeriveStateLocked.resumeWith(Unit.INSTANCE);
                    return;
                }
                return;
            default:
                ((Channel) this.this$0).mo581trySendJP2dKIU(set);
                return;
        }
    }
}
