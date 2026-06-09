package androidx.compose.ui.input.pointer;

import androidx.compose.foundation.MagnifierKt$magnifier$4;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntSize;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class SuspendingPointerInputFilter extends PointerInputFilter implements PointerInputModifier, PointerInputScope, Density {
    public final /* synthetic */ Density $$delegate_0;
    public PointerEvent lastPointerEvent;
    public final ViewConfiguration viewConfiguration;
    public PointerEvent currentEvent = SuspendingPointerInputFilterKt.EmptyPointerEvent;
    public final MutableVector pointerHandlers = new MutableVector(new PointerEventHandlerCoroutine[16]);
    public final MutableVector dispatchingPointerHandlers = new MutableVector(new PointerEventHandlerCoroutine[16]);
    public long boundsSize = 0;
    public CoroutineScope coroutineScope = GlobalScope.INSTANCE;

    public final class PointerEventHandlerCoroutine implements Density, Continuation {
        public final /* synthetic */ SuspendingPointerInputFilter $$delegate_0;
        public PointerEventPass awaitPass = PointerEventPass.Main;
        public final Continuation completion;
        public CancellableContinuation pointerAwaiter;

        public PointerEventHandlerCoroutine(CancellableContinuationImpl cancellableContinuationImpl) {
            this.completion = cancellableContinuationImpl;
            this.$$delegate_0 = SuspendingPointerInputFilter.this;
        }

        public final Object awaitPointerEvent(PointerEventPass pointerEventPass, BaseContinuationImpl baseContinuationImpl) {
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, ResultKt.intercepted(baseContinuationImpl));
            cancellableContinuationImpl.initCancellability();
            this.awaitPass = pointerEventPass;
            this.pointerAwaiter = cancellableContinuationImpl;
            return cancellableContinuationImpl.getResult();
        }

        @Override // kotlin.coroutines.Continuation
        public final CoroutineContext getContext() {
            return EmptyCoroutineContext.INSTANCE;
        }

        @Override // androidx.compose.ui.unit.Density
        public final float getDensity() {
            return this.$$delegate_0.getDensity();
        }

        /* JADX INFO: renamed from: getExtendedTouchPadding-NH-jbRc, reason: not valid java name */
        public final long m332getExtendedTouchPaddingNHjbRc() {
            SuspendingPointerInputFilter suspendingPointerInputFilter = SuspendingPointerInputFilter.this;
            long jMo37toSizeXkaWNTQ = suspendingPointerInputFilter.mo37toSizeXkaWNTQ(suspendingPointerInputFilter.viewConfiguration.mo355getMinimumTouchTargetSizeMYxV2XQ());
            LayoutCoordinates layoutCoordinates = suspendingPointerInputFilter.layoutCoordinates;
            long jMo335getSizeYbymL2g = layoutCoordinates != null ? layoutCoordinates.mo335getSizeYbymL2g() : 0L;
            return _UtilKt.Size(Math.max(0.0f, Size.m214getWidthimpl(jMo37toSizeXkaWNTQ) - ((int) (jMo335getSizeYbymL2g >> 32))) / 2.0f, Math.max(0.0f, Size.m212getHeightimpl(jMo37toSizeXkaWNTQ) - IntSize.m468getHeightimpl(jMo335getSizeYbymL2g)) / 2.0f);
        }

        @Override // androidx.compose.ui.unit.Density
        public final float getFontScale() {
            return this.$$delegate_0.getFontScale();
        }

        @Override // kotlin.coroutines.Continuation
        public final void resumeWith(Object obj) {
            SuspendingPointerInputFilter suspendingPointerInputFilter = SuspendingPointerInputFilter.this;
            synchronized (suspendingPointerInputFilter.pointerHandlers) {
                suspendingPointerInputFilter.pointerHandlers.remove(this);
            }
            this.completion.resumeWith(obj);
        }

        @Override // androidx.compose.ui.unit.Density
        /* JADX INFO: renamed from: roundToPx-0680j_4 */
        public final int mo30roundToPx0680j_4(float f) {
            return this.$$delegate_0.mo30roundToPx0680j_4(f);
        }

        @Override // androidx.compose.ui.unit.Density
        /* JADX INFO: renamed from: toDp-GaN1DYA */
        public final float mo31toDpGaN1DYA(long j) {
            return this.$$delegate_0.mo31toDpGaN1DYA(j);
        }

        @Override // androidx.compose.ui.unit.Density
        /* JADX INFO: renamed from: toDp-u2uoSUM */
        public final float mo32toDpu2uoSUM(float f) {
            return this.$$delegate_0.mo32toDpu2uoSUM(f);
        }

        @Override // androidx.compose.ui.unit.Density
        /* JADX INFO: renamed from: toDpSize-k-rfVVM */
        public final long mo34toDpSizekrfVVM(long j) {
            return this.$$delegate_0.mo34toDpSizekrfVVM(j);
        }

        @Override // androidx.compose.ui.unit.Density
        /* JADX INFO: renamed from: toPx--R2X_6o */
        public final float mo35toPxR2X_6o(long j) {
            return this.$$delegate_0.mo35toPxR2X_6o(j);
        }

        @Override // androidx.compose.ui.unit.Density
        /* JADX INFO: renamed from: toPx-0680j_4 */
        public final float mo36toPx0680j_4(float f) {
            return this.$$delegate_0.mo36toPx0680j_4(f);
        }

        @Override // androidx.compose.ui.unit.Density
        /* JADX INFO: renamed from: toSize-XkaWNTQ */
        public final long mo37toSizeXkaWNTQ(long j) {
            return this.$$delegate_0.mo37toSizeXkaWNTQ(j);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /* JADX WARN: Type inference failed for: r10v0, types: [kotlin.jvm.functions.Function2] */
        /* JADX WARN: Type inference failed for: r8v0, types: [long] */
        /* JADX WARN: Type inference failed for: r8v1, types: [kotlinx.coroutines.Job] */
        /* JADX WARN: Type inference failed for: r8v4, types: [kotlinx.coroutines.Job] */
        /* JADX WARN: Type inference failed for: r8v7 */
        /* JADX WARN: Type inference failed for: r8v8 */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object withTimeout(long r8, kotlin.jvm.functions.Function2 r10, kotlin.coroutines.Continuation r11) {
            /*
                r7 = this;
                boolean r0 = r11 instanceof androidx.compose.ui.input.pointer.SuspendingPointerInputFilter$PointerEventHandlerCoroutine$withTimeout$1
                if (r0 == 0) goto L13
                r0 = r11
                androidx.compose.ui.input.pointer.SuspendingPointerInputFilter$PointerEventHandlerCoroutine$withTimeout$1 r0 = (androidx.compose.ui.input.pointer.SuspendingPointerInputFilter$PointerEventHandlerCoroutine$withTimeout$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                androidx.compose.ui.input.pointer.SuspendingPointerInputFilter$PointerEventHandlerCoroutine$withTimeout$1 r0 = new androidx.compose.ui.input.pointer.SuspendingPointerInputFilter$PointerEventHandlerCoroutine$withTimeout$1
                r0.<init>(r7, r11)
            L18:
                java.lang.Object r11 = r0.result
                kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r2 = r0.label
                r3 = 0
                r4 = 1
                if (r2 == 0) goto L32
                if (r2 != r4) goto L2a
                kotlinx.coroutines.StandaloneCoroutine r8 = r0.L$0
                kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Throwable -> L6a
                goto L66
            L2a:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L32:
                kotlin.ResultKt.throwOnFailure(r11)
                r5 = 0
                int r11 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
                if (r11 > 0) goto L4c
                kotlinx.coroutines.CancellableContinuation r11 = r7.pointerAwaiter
                if (r11 == 0) goto L4c
                androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException r2 = new androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException
                r2.<init>(r8)
                kotlin.Result$Failure r5 = new kotlin.Result$Failure
                r5.<init>(r2)
                r11.resumeWith(r5)
            L4c:
                androidx.compose.ui.input.pointer.SuspendingPointerInputFilter r11 = androidx.compose.ui.input.pointer.SuspendingPointerInputFilter.this
                kotlinx.coroutines.CoroutineScope r11 = r11.coroutineScope
                androidx.compose.ui.input.pointer.SuspendingPointerInputFilter$PointerEventHandlerCoroutine$withTimeout$job$1 r2 = new androidx.compose.ui.input.pointer.SuspendingPointerInputFilter$PointerEventHandlerCoroutine$withTimeout$job$1
                r2.<init>(r8, r7, r3)
                r8 = 3
                r9 = 0
                kotlinx.coroutines.StandaloneCoroutine r8 = rikka.sui.Sui.launch$default(r11, r3, r9, r2, r8)
                r0.L$0 = r8     // Catch: java.lang.Throwable -> L6a
                r0.label = r4     // Catch: java.lang.Throwable -> L6a
                java.lang.Object r11 = r10.invoke(r7, r0)     // Catch: java.lang.Throwable -> L6a
                if (r11 != r1) goto L66
                return r1
            L66:
                r8.cancel(r3)
                return r11
            L6a:
                r9 = move-exception
                r8.cancel(r3)
                throw r9
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.input.pointer.SuspendingPointerInputFilter.PointerEventHandlerCoroutine.withTimeout(long, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object withTimeoutOrNull(long r5, androidx.compose.foundation.gestures.TapGestureDetectorKt$awaitSecondDown$2 r7, kotlin.coroutines.Continuation r8) {
            /*
                r4 = this;
                boolean r0 = r8 instanceof androidx.compose.ui.input.pointer.SuspendingPointerInputFilter$PointerEventHandlerCoroutine$withTimeoutOrNull$1
                if (r0 == 0) goto L13
                r0 = r8
                androidx.compose.ui.input.pointer.SuspendingPointerInputFilter$PointerEventHandlerCoroutine$withTimeoutOrNull$1 r0 = (androidx.compose.ui.input.pointer.SuspendingPointerInputFilter$PointerEventHandlerCoroutine$withTimeoutOrNull$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                androidx.compose.ui.input.pointer.SuspendingPointerInputFilter$PointerEventHandlerCoroutine$withTimeoutOrNull$1 r0 = new androidx.compose.ui.input.pointer.SuspendingPointerInputFilter$PointerEventHandlerCoroutine$withTimeoutOrNull$1
                r0.<init>(r4, r8)
            L18:
                java.lang.Object r8 = r0.result
                kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L2f
                if (r2 != r3) goto L27
                kotlin.ResultKt.throwOnFailure(r8)     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L3b
                goto L3c
            L27:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L2f:
                kotlin.ResultKt.throwOnFailure(r8)
                r0.label = r3     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L3b
                java.lang.Object r8 = r4.withTimeout(r5, r7, r0)     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L3b
                if (r8 != r1) goto L3c
                return r1
            L3b:
                r8 = 0
            L3c:
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.input.pointer.SuspendingPointerInputFilter.PointerEventHandlerCoroutine.withTimeoutOrNull(long, androidx.compose.foundation.gestures.TapGestureDetectorKt$awaitSecondDown$2, kotlin.coroutines.Continuation):java.lang.Object");
        }

        @Override // androidx.compose.ui.unit.Density
        /* JADX INFO: renamed from: toDp-u2uoSUM */
        public final float mo33toDpu2uoSUM(int i) {
            return this.$$delegate_0.mo33toDpu2uoSUM(i);
        }
    }

    public SuspendingPointerInputFilter(ViewConfiguration viewConfiguration, Density density) {
        this.viewConfiguration = viewConfiguration;
        this.$$delegate_0 = density;
    }

    public final Object awaitPointerEventScope(Function2 function2, Continuation continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, ResultKt.intercepted(continuation));
        cancellableContinuationImpl.initCancellability();
        PointerEventHandlerCoroutine pointerEventHandlerCoroutine = new PointerEventHandlerCoroutine(cancellableContinuationImpl);
        synchronized (this.pointerHandlers) {
            this.pointerHandlers.add(pointerEventHandlerCoroutine);
            new SafeContinuation(CoroutineSingletons.COROUTINE_SUSPENDED, ResultKt.intercepted(ResultKt.createCoroutineUnintercepted(pointerEventHandlerCoroutine, pointerEventHandlerCoroutine, function2))).resumeWith(Unit.INSTANCE);
        }
        cancellableContinuationImpl.invokeOnCancellation(new MagnifierKt$magnifier$4.AnonymousClass3(28, pointerEventHandlerCoroutine));
        return cancellableContinuationImpl.getResult();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x003a A[Catch: all -> 0x005e, TryCatch #1 {all -> 0x005e, blocks: (B:6:0x000d, B:13:0x001b, B:15:0x0021, B:16:0x0024, B:18:0x002c, B:20:0x0030, B:21:0x0035, B:24:0x003a, B:26:0x0040, B:27:0x0043, B:29:0x004b, B:31:0x004f), top: B:44:0x000d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void dispatchPointerEvent(androidx.compose.ui.input.pointer.PointerEvent r7, androidx.compose.ui.input.pointer.PointerEventPass r8) {
        /*
            r6 = this;
            androidx.compose.runtime.collection.MutableVector r0 = r6.pointerHandlers
            monitor-enter(r0)
            androidx.compose.runtime.collection.MutableVector r1 = r6.dispatchingPointerHandlers     // Catch: java.lang.Throwable -> L65
            androidx.compose.runtime.collection.MutableVector r2 = r6.pointerHandlers     // Catch: java.lang.Throwable -> L65
            int r3 = r1.size     // Catch: java.lang.Throwable -> L65
            r1.addAll(r3, r2)     // Catch: java.lang.Throwable -> L65
            monitor-exit(r0)
            int r0 = r8.ordinal()     // Catch: java.lang.Throwable -> L5e
            r1 = 0
            if (r0 == 0) goto L3a
            r2 = 1
            if (r0 == r2) goto L1b
            r2 = 2
            if (r0 == r2) goto L3a
            goto L58
        L1b:
            androidx.compose.runtime.collection.MutableVector r0 = r6.dispatchingPointerHandlers     // Catch: java.lang.Throwable -> L5e
            int r3 = r0.size     // Catch: java.lang.Throwable -> L5e
            if (r3 <= 0) goto L58
            int r3 = r3 - r2
            java.lang.Object[] r0 = r0.content     // Catch: java.lang.Throwable -> L5e
        L24:
            r2 = r0[r3]     // Catch: java.lang.Throwable -> L5e
            androidx.compose.ui.input.pointer.SuspendingPointerInputFilter$PointerEventHandlerCoroutine r2 = (androidx.compose.ui.input.pointer.SuspendingPointerInputFilter.PointerEventHandlerCoroutine) r2     // Catch: java.lang.Throwable -> L5e
            androidx.compose.ui.input.pointer.PointerEventPass r4 = r2.awaitPass     // Catch: java.lang.Throwable -> L5e
            if (r8 != r4) goto L35
            kotlinx.coroutines.CancellableContinuation r4 = r2.pointerAwaiter     // Catch: java.lang.Throwable -> L5e
            if (r4 == 0) goto L35
            r2.pointerAwaiter = r1     // Catch: java.lang.Throwable -> L5e
            r4.resumeWith(r7)     // Catch: java.lang.Throwable -> L5e
        L35:
            int r3 = r3 + (-1)
            if (r3 >= 0) goto L24
            goto L58
        L3a:
            androidx.compose.runtime.collection.MutableVector r0 = r6.dispatchingPointerHandlers     // Catch: java.lang.Throwable -> L5e
            int r2 = r0.size     // Catch: java.lang.Throwable -> L5e
            if (r2 <= 0) goto L58
            java.lang.Object[] r0 = r0.content     // Catch: java.lang.Throwable -> L5e
            r3 = 0
        L43:
            r4 = r0[r3]     // Catch: java.lang.Throwable -> L5e
            androidx.compose.ui.input.pointer.SuspendingPointerInputFilter$PointerEventHandlerCoroutine r4 = (androidx.compose.ui.input.pointer.SuspendingPointerInputFilter.PointerEventHandlerCoroutine) r4     // Catch: java.lang.Throwable -> L5e
            androidx.compose.ui.input.pointer.PointerEventPass r5 = r4.awaitPass     // Catch: java.lang.Throwable -> L5e
            if (r8 != r5) goto L54
            kotlinx.coroutines.CancellableContinuation r5 = r4.pointerAwaiter     // Catch: java.lang.Throwable -> L5e
            if (r5 == 0) goto L54
            r4.pointerAwaiter = r1     // Catch: java.lang.Throwable -> L5e
            r5.resumeWith(r7)     // Catch: java.lang.Throwable -> L5e
        L54:
            int r3 = r3 + 1
            if (r3 < r2) goto L43
        L58:
            androidx.compose.runtime.collection.MutableVector r7 = r6.dispatchingPointerHandlers
            r7.clear()
            return
        L5e:
            r7 = move-exception
            androidx.compose.runtime.collection.MutableVector r8 = r6.dispatchingPointerHandlers
            r8.clear()
            throw r7
        L65:
            r7 = move-exception
            monitor-exit(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.input.pointer.SuspendingPointerInputFilter.dispatchPointerEvent(androidx.compose.ui.input.pointer.PointerEvent, androidx.compose.ui.input.pointer.PointerEventPass):void");
    }

    @Override // androidx.compose.ui.unit.Density
    public final float getDensity() {
        return this.$$delegate_0.getDensity();
    }

    @Override // androidx.compose.ui.unit.Density
    public final float getFontScale() {
        return this.$$delegate_0.getFontScale();
    }

    @Override // androidx.compose.ui.unit.Density
    /* JADX INFO: renamed from: roundToPx-0680j_4 */
    public final int mo30roundToPx0680j_4(float f) {
        return this.$$delegate_0.mo30roundToPx0680j_4(f);
    }

    @Override // androidx.compose.ui.unit.Density
    /* JADX INFO: renamed from: toDp-GaN1DYA */
    public final float mo31toDpGaN1DYA(long j) {
        return this.$$delegate_0.mo31toDpGaN1DYA(j);
    }

    @Override // androidx.compose.ui.unit.Density
    /* JADX INFO: renamed from: toDp-u2uoSUM */
    public final float mo32toDpu2uoSUM(float f) {
        return this.$$delegate_0.mo32toDpu2uoSUM(f);
    }

    @Override // androidx.compose.ui.unit.Density
    /* JADX INFO: renamed from: toDpSize-k-rfVVM */
    public final long mo34toDpSizekrfVVM(long j) {
        return this.$$delegate_0.mo34toDpSizekrfVVM(j);
    }

    @Override // androidx.compose.ui.unit.Density
    /* JADX INFO: renamed from: toPx--R2X_6o */
    public final float mo35toPxR2X_6o(long j) {
        return this.$$delegate_0.mo35toPxR2X_6o(j);
    }

    @Override // androidx.compose.ui.unit.Density
    /* JADX INFO: renamed from: toPx-0680j_4 */
    public final float mo36toPx0680j_4(float f) {
        return this.$$delegate_0.mo36toPx0680j_4(f);
    }

    @Override // androidx.compose.ui.unit.Density
    /* JADX INFO: renamed from: toSize-XkaWNTQ */
    public final long mo37toSizeXkaWNTQ(long j) {
        return this.$$delegate_0.mo37toSizeXkaWNTQ(j);
    }

    @Override // androidx.compose.ui.unit.Density
    /* JADX INFO: renamed from: toDp-u2uoSUM */
    public final float mo33toDpu2uoSUM(int i) {
        return this.$$delegate_0.mo33toDpu2uoSUM(i);
    }
}
