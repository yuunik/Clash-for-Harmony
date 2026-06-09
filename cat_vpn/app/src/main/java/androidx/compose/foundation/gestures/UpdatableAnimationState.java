package androidx.compose.foundation.gestures;

import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.core.AnimationVector;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.animation.core.TwoWayConverterImpl;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.animation.core.VectorizedSpringSpec;
import kotlin.Function;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import okio.Okio;

/* JADX INFO: loaded from: classes.dex */
public final class UpdatableAnimationState {
    public static final VectorizedSpringSpec RebasableAnimationSpec;
    public static final AnimationVector1D ZeroVector = new AnimationVector1D(0.0f);
    public boolean isRunning;
    public long lastFrameTime = Long.MIN_VALUE;
    public AnimationVector1D lastVelocity = ZeroVector;
    public float value;

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.UpdatableAnimationState$animateToZero$1, reason: invalid class name */
    public final class AnonymousClass1 extends ContinuationImpl {
        public float F$0;
        public UpdatableAnimationState L$0;
        public Function L$1;
        public Function0 L$2;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UpdatableAnimationState.this.animateToZero(null, null, this);
        }
    }

    static {
        SpringSpec springSpecSpring$default = Okio.spring$default(0.0f, null, 7);
        TwoWayConverterImpl twoWayConverterImpl = VectorConvertersKt.FloatToVector;
        Object obj = springSpecSpring$default.visibilityThreshold;
        RebasableAnimationSpec = new VectorizedSpringSpec(springSpecSpring$default.dampingRatio, springSpecSpring$default.stiffness, obj != null ? (AnimationVector) EnterExitTransitionKt.AnonymousClass1.INSTANCE$19.invoke(obj) : null);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0086 A[Catch: all -> 0x00f5, PHI: r0 r2 r3 r4 r5 r12 r14
  0x0086: PHI (r0v16 kotlin.jvm.functions.Function1) = (r0v10 kotlin.jvm.functions.Function1), (r0v17 kotlin.jvm.functions.Function1) binds: [B:30:0x007b, B:44:0x00b8] A[DONT_GENERATE, DONT_INLINE]
  0x0086: PHI (r2v8 kotlin.jvm.functions.Function0) = (r2v5 kotlin.jvm.functions.Function0), (r2v9 kotlin.jvm.functions.Function0) binds: [B:30:0x007b, B:44:0x00b8] A[DONT_GENERATE, DONT_INLINE]
  0x0086: PHI (r3v4 androidx.compose.foundation.gestures.UpdatableAnimationState$animateToZero$1) = 
  (r3v1 androidx.compose.foundation.gestures.UpdatableAnimationState$animateToZero$1)
  (r3v5 androidx.compose.foundation.gestures.UpdatableAnimationState$animateToZero$1)
 binds: [B:30:0x007b, B:44:0x00b8] A[DONT_GENERATE, DONT_INLINE]
  0x0086: PHI (r4v5 kotlin.coroutines.intrinsics.CoroutineSingletons) = (r4v2 kotlin.coroutines.intrinsics.CoroutineSingletons), (r4v6 kotlin.coroutines.intrinsics.CoroutineSingletons) binds: [B:30:0x007b, B:44:0x00b8] A[DONT_GENERATE, DONT_INLINE]
  0x0086: PHI (r5v5 float) = (r5v1 float), (r5v6 float) binds: [B:30:0x007b, B:44:0x00b8] A[DONT_GENERATE, DONT_INLINE]
  0x0086: PHI (r12v2 androidx.compose.animation.core.AnimationVector1D) = (r12v0 androidx.compose.animation.core.AnimationVector1D), (r12v3 androidx.compose.animation.core.AnimationVector1D) binds: [B:30:0x007b, B:44:0x00b8] A[DONT_GENERATE, DONT_INLINE]
  0x0086: PHI (r14v2 androidx.compose.foundation.gestures.UpdatableAnimationState) = 
  (r14v0 androidx.compose.foundation.gestures.UpdatableAnimationState)
  (r14v3 androidx.compose.foundation.gestures.UpdatableAnimationState)
 binds: [B:30:0x007b, B:44:0x00b8] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #1 {all -> 0x00f5, blocks: (B:39:0x00ae, B:31:0x0086, B:36:0x0098), top: B:70:0x00ae }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0098 A[Catch: all -> 0x00f5, TryCatch #1 {all -> 0x00f5, blocks: (B:39:0x00ae, B:31:0x0086, B:36:0x0098), top: B:70:0x00ae }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00cc A[Catch: all -> 0x00f1, TRY_LEAVE, TryCatch #0 {all -> 0x00f1, blocks: (B:46:0x00be, B:51:0x00cc), top: B:68:0x00be }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00ab -> B:70:0x00ae). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object animateToZero(com.github.kr328.clash.app.api.client.Http.AnonymousClass3.AnonymousClass2 r18, androidx.compose.ui.node.LayoutNode$_foldedChildren$1 r19, kotlin.coroutines.Continuation r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 266
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.UpdatableAnimationState.animateToZero(com.github.kr328.clash.app.api.client.Http$request$3$2, androidx.compose.ui.node.LayoutNode$_foldedChildren$1, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
