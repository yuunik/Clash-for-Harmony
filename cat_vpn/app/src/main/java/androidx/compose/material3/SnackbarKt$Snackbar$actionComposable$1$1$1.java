package androidx.compose.material3;

import androidx.compose.material3.SnackbarHostState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CancellableContinuation;

/* JADX INFO: loaded from: classes.dex */
public final class SnackbarKt$Snackbar$actionComposable$1$1$1 extends Lambda implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ SnackbarHostState.SnackbarDataImpl $snackbarData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SnackbarKt$Snackbar$actionComposable$1$1$1(SnackbarHostState.SnackbarDataImpl snackbarDataImpl, int i) {
        super(0);
        this.$r8$classId = i;
        this.$snackbarData = snackbarDataImpl;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Unit unit = Unit.INSTANCE;
        switch (this.$r8$classId) {
            case 0:
                m149invoke();
                return unit;
            case 1:
                CancellableContinuation cancellableContinuation = this.$snackbarData.continuation;
                if (cancellableContinuation.isActive()) {
                    cancellableContinuation.resumeWith(SnackbarResult.Dismissed);
                }
                return Boolean.TRUE;
            default:
                m149invoke();
                return unit;
        }
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m149invoke() {
        int i = this.$r8$classId;
        SnackbarHostState.SnackbarDataImpl snackbarDataImpl = this.$snackbarData;
        switch (i) {
            case 0:
                CancellableContinuation cancellableContinuation = snackbarDataImpl.continuation;
                if (cancellableContinuation.isActive()) {
                    cancellableContinuation.resumeWith(SnackbarResult.ActionPerformed);
                }
                break;
            default:
                CancellableContinuation cancellableContinuation2 = snackbarDataImpl.continuation;
                if (cancellableContinuation2.isActive()) {
                    cancellableContinuation2.resumeWith(SnackbarResult.Dismissed);
                }
                break;
        }
    }
}
