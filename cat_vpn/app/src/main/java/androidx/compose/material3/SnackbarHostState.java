package androidx.compose.material3;

import androidx.compose.animation.core.AnimationEndReason$EnumUnboxingLocalUtility;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import kotlin.UnsignedKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexImpl;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class SnackbarHostState {
    public final MutexImpl mutex = UnsignedKt.Mutex$default();
    public final ParcelableSnapshotMutableState currentSnackbarData$delegate = _UtilKt.mutableStateOf$default(null);

    public final class SnackbarDataImpl {
        public final CancellableContinuation continuation;
        public final SnackbarVisualsImpl visuals;

        public SnackbarDataImpl(SnackbarVisualsImpl snackbarVisualsImpl, CancellableContinuationImpl cancellableContinuationImpl) {
            this.visuals = snackbarVisualsImpl;
            this.continuation = cancellableContinuationImpl;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !UnsignedKt.areEqual(Reflection.getOrCreateKotlinClass(SnackbarDataImpl.class), Reflection.getOrCreateKotlinClass(obj.getClass()))) {
                return false;
            }
            SnackbarDataImpl snackbarDataImpl = (SnackbarDataImpl) obj;
            return UnsignedKt.areEqual(this.visuals, snackbarDataImpl.visuals) && UnsignedKt.areEqual(this.continuation, snackbarDataImpl.continuation);
        }

        public final int hashCode() {
            return this.continuation.hashCode() + (this.visuals.hashCode() * 31);
        }
    }

    public final class SnackbarVisualsImpl {
        public final String actionLabel;
        public final int duration;
        public final String message;
        public final boolean withDismissAction;

        public SnackbarVisualsImpl(String str, String str2, boolean z, int i) {
            this.message = str;
            this.actionLabel = str2;
            this.withDismissAction = z;
            this.duration = i;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !UnsignedKt.areEqual(Reflection.getOrCreateKotlinClass(SnackbarVisualsImpl.class), Reflection.getOrCreateKotlinClass(obj.getClass()))) {
                return false;
            }
            SnackbarVisualsImpl snackbarVisualsImpl = (SnackbarVisualsImpl) obj;
            return UnsignedKt.areEqual(this.message, snackbarVisualsImpl.message) && UnsignedKt.areEqual(this.actionLabel, snackbarVisualsImpl.actionLabel) && this.withDismissAction == snackbarVisualsImpl.withDismissAction && this.duration == snackbarVisualsImpl.duration;
        }

        public final int hashCode() {
            int iHashCode = this.message.hashCode() * 31;
            String str = this.actionLabel;
            return AnimationEndReason$EnumUnboxingLocalUtility.ordinal(this.duration) + ((Boolean.hashCode(this.withDismissAction) + ((iHashCode + (str != null ? str.hashCode() : 0)) * 31)) * 31);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.material3.SnackbarHostState$showSnackbar$2, reason: invalid class name */
    public final class AnonymousClass2 extends ContinuationImpl {
        public SnackbarHostState L$0;
        public SnackbarVisualsImpl L$1;
        public Mutex L$2;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass2(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SnackbarHostState.this.showSnackbar(null, this);
        }
    }

    public static Object showSnackbar$default(SnackbarHostState snackbarHostState, String str, Continuation continuation) {
        snackbarHostState.getClass();
        return snackbarHostState.showSnackbar(new SnackbarVisualsImpl(str, null, false, 1), continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object showSnackbar(androidx.compose.material3.SnackbarHostState.SnackbarVisualsImpl r9, kotlin.coroutines.Continuation r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof androidx.compose.material3.SnackbarHostState.AnonymousClass2
            if (r0 == 0) goto L13
            r0 = r10
            androidx.compose.material3.SnackbarHostState$showSnackbar$2 r0 = (androidx.compose.material3.SnackbarHostState.AnonymousClass2) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.material3.SnackbarHostState$showSnackbar$2 r0 = new androidx.compose.material3.SnackbarHostState$showSnackbar$2
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L46
            if (r2 == r4) goto L3a
            if (r2 != r3) goto L32
            kotlinx.coroutines.sync.Mutex r9 = r0.L$2
            androidx.compose.material3.SnackbarHostState r0 = r0.L$0
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L2f
            goto L87
        L2f:
            r10 = move-exception
            goto L97
        L32:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3a:
            kotlinx.coroutines.sync.Mutex r9 = r0.L$2
            androidx.compose.material3.SnackbarHostState$SnackbarVisualsImpl r2 = r0.L$1
            androidx.compose.material3.SnackbarHostState r6 = r0.L$0
            kotlin.ResultKt.throwOnFailure(r10)
            r10 = r9
            r9 = r2
            goto L5b
        L46:
            kotlin.ResultKt.throwOnFailure(r10)
            r0.L$0 = r8
            r0.L$1 = r9
            kotlinx.coroutines.sync.MutexImpl r10 = r8.mutex
            r0.L$2 = r10
            r0.label = r4
            java.lang.Object r2 = r10.lock(r5, r0)
            if (r2 != r1) goto L5a
            return r1
        L5a:
            r6 = r8
        L5b:
            r0.L$0 = r6     // Catch: java.lang.Throwable -> L92
            r0.L$1 = r9     // Catch: java.lang.Throwable -> L92
            r0.L$2 = r10     // Catch: java.lang.Throwable -> L92
            r0.getClass()     // Catch: java.lang.Throwable -> L92
            r0.label = r3     // Catch: java.lang.Throwable -> L92
            kotlinx.coroutines.CancellableContinuationImpl r2 = new kotlinx.coroutines.CancellableContinuationImpl     // Catch: java.lang.Throwable -> L92
            kotlin.coroutines.Continuation r0 = kotlin.ResultKt.intercepted(r0)     // Catch: java.lang.Throwable -> L92
            r2.<init>(r4, r0)     // Catch: java.lang.Throwable -> L92
            r2.initCancellability()     // Catch: java.lang.Throwable -> L92
            androidx.compose.material3.SnackbarHostState$SnackbarDataImpl r0 = new androidx.compose.material3.SnackbarHostState$SnackbarDataImpl     // Catch: java.lang.Throwable -> L92
            r0.<init>(r9, r2)     // Catch: java.lang.Throwable -> L92
            androidx.compose.runtime.ParcelableSnapshotMutableState r9 = r6.currentSnackbarData$delegate     // Catch: java.lang.Throwable -> L92
            r9.setValue(r0)     // Catch: java.lang.Throwable -> L92
            java.lang.Object r9 = r2.getResult()     // Catch: java.lang.Throwable -> L92
            if (r9 != r1) goto L83
            return r1
        L83:
            r0 = r6
            r7 = r10
            r10 = r9
            r9 = r7
        L87:
            androidx.compose.runtime.ParcelableSnapshotMutableState r0 = r0.currentSnackbarData$delegate     // Catch: java.lang.Throwable -> L9d
            r0.setValue(r5)     // Catch: java.lang.Throwable -> L9d
            kotlinx.coroutines.sync.MutexImpl r9 = (kotlinx.coroutines.sync.MutexImpl) r9
            r9.unlock(r5)
            return r10
        L92:
            r9 = move-exception
            r0 = r6
            r7 = r10
            r10 = r9
            r9 = r7
        L97:
            androidx.compose.runtime.ParcelableSnapshotMutableState r0 = r0.currentSnackbarData$delegate     // Catch: java.lang.Throwable -> L9d
            r0.setValue(r5)     // Catch: java.lang.Throwable -> L9d
            throw r10     // Catch: java.lang.Throwable -> L9d
        L9d:
            r10 = move-exception
            kotlinx.coroutines.sync.MutexImpl r9 = (kotlinx.coroutines.sync.MutexImpl) r9
            r9.unlock(r5)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SnackbarHostState.showSnackbar(androidx.compose.material3.SnackbarHostState$SnackbarVisualsImpl, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
