package androidx.compose.foundation.lazy.grid;

import _COROUTINE.ArtificialStackFrames;
import androidx.compose.foundation.MagnifierKt$magnifier$1;
import androidx.compose.foundation.MagnifierKt$magnifier$4;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.ScrollState$Companion$Saver$1;
import androidx.compose.foundation.gestures.DefaultScrollableState;
import androidx.compose.foundation.gestures.ScrollableState;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.foundation.lazy.AwaitFirstLayoutModifier;
import androidx.compose.foundation.lazy.LazyListScrollPosition;
import androidx.compose.foundation.lazy.LazyListState$remeasurementModifier$1;
import androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList;
import androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.saveable.SaverKt$Saver$1;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.runtime.snapshots.SnapshotKt;
import androidx.compose.ui.ActualKt;
import androidx.compose.ui.unit.DensityImpl;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import okio.Okio;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class LazyGridState implements ScrollableState {
    public static final ArtificialStackFrames Companion = new ArtificialStackFrames(14, 0);
    public static final SaverKt$Saver$1 Saver = ActualKt.listSaver(ScrollState$Companion$Saver$1.INSTANCE$20, MagnifierKt$magnifier$1.INSTANCE$17);
    public final ParcelableSnapshotMutableState canScrollBackward$delegate;
    public final ParcelableSnapshotMutableState canScrollForward$delegate;
    public final LazyLayoutPrefetchState prefetchState;
    public final LazyListScrollPosition scrollPosition;
    public float scrollToBeConsumed;
    public boolean wasScrollingForward;
    public final ParcelableSnapshotMutableState layoutInfoState = _UtilKt.mutableStateOf$default(EmptyLazyGridLayoutInfo.INSTANCE);
    public final MutableInteractionSourceImpl internalInteractionSource = new MutableInteractionSourceImpl();
    public final ParcelableSnapshotMutableState slotsPerLine$delegate = _UtilKt.mutableStateOf$default(0);
    public final ParcelableSnapshotMutableState density$delegate = _UtilKt.mutableStateOf$default(new DensityImpl(1.0f, 1.0f));
    public final ParcelableSnapshotMutableState isVertical$delegate = _UtilKt.mutableStateOf$default(Boolean.TRUE);
    public final DefaultScrollableState scrollableState = new DefaultScrollableState(new MagnifierKt$magnifier$4.AnonymousClass3(13, this));
    public final boolean prefetchingEnabled = true;
    public int lineToPrefetch = -1;
    public final MutableVector currentLinePrefetchHandles = new MutableVector(new LazyLayoutPrefetchState.PrefetchHandle[16]);
    public final ParcelableSnapshotMutableState remeasurement$delegate = _UtilKt.mutableStateOf$default(null);
    public final LazyListState$remeasurementModifier$1 remeasurementModifier = new LazyListState$remeasurementModifier$1(this, 1);
    public final AwaitFirstLayoutModifier awaitLayoutModifier = new AwaitFirstLayoutModifier();
    public final ParcelableSnapshotMutableState prefetchInfoRetriever$delegate = _UtilKt.mutableStateOf$default(MagnifierKt$magnifier$1.INSTANCE$18);
    public final ParcelableSnapshotMutableState placementAnimator$delegate = _UtilKt.mutableStateOf$default(null);
    public final LazyLayoutPinnedItemList pinnedItems = new LazyLayoutPinnedItemList();

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.grid.LazyGridState$scroll$1, reason: invalid class name */
    public final class AnonymousClass1 extends ContinuationImpl {
        public LazyGridState L$0;
        public MutatePriority L$1;
        public Function2 L$2;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LazyGridState.this.scroll(null, null, this);
        }
    }

    public LazyGridState(int i, int i2) {
        this.scrollPosition = new LazyListScrollPosition(i, i2, 1);
        Boolean bool = Boolean.FALSE;
        this.canScrollForward$delegate = _UtilKt.mutableStateOf$default(bool);
        this.canScrollBackward$delegate = _UtilKt.mutableStateOf$default(bool);
        this.prefetchState = new LazyLayoutPrefetchState();
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public final float dispatchRawDelta(float f) {
        return this.scrollableState.dispatchRawDelta(f);
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public final boolean getCanScrollBackward() {
        return ((Boolean) this.canScrollBackward$delegate.getValue()).booleanValue();
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public final boolean getCanScrollForward() {
        return ((Boolean) this.canScrollForward$delegate.getValue()).booleanValue();
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public final boolean isScrollInProgress() {
        return this.scrollableState.isScrollInProgress();
    }

    public final boolean isVertical$foundation_release() {
        return ((Boolean) this.isVertical$delegate.getValue()).booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.compose.foundation.gestures.ScrollableState
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object scroll(androidx.compose.foundation.MutatePriority r6, kotlin.jvm.functions.Function2 r7, kotlin.coroutines.Continuation r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof androidx.compose.foundation.lazy.grid.LazyGridState.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r8
            androidx.compose.foundation.lazy.grid.LazyGridState$scroll$1 r0 = (androidx.compose.foundation.lazy.grid.LazyGridState.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.foundation.lazy.grid.LazyGridState$scroll$1 r0 = new androidx.compose.foundation.lazy.grid.LazyGridState$scroll$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r8)
            goto L63
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L32:
            kotlin.jvm.functions.Function2 r7 = r0.L$2
            androidx.compose.foundation.MutatePriority r6 = r0.L$1
            androidx.compose.foundation.lazy.grid.LazyGridState r2 = r0.L$0
            kotlin.ResultKt.throwOnFailure(r8)
            goto L51
        L3c:
            kotlin.ResultKt.throwOnFailure(r8)
            r0.L$0 = r5
            r0.L$1 = r6
            r0.L$2 = r7
            r0.label = r4
            androidx.compose.foundation.lazy.AwaitFirstLayoutModifier r8 = r5.awaitLayoutModifier
            java.lang.Object r8 = r8.waitForFirstLayout(r0)
            if (r8 != r1) goto L50
            return r1
        L50:
            r2 = r5
        L51:
            androidx.compose.foundation.gestures.DefaultScrollableState r8 = r2.scrollableState
            r2 = 0
            r0.L$0 = r2
            r0.L$1 = r2
            r0.L$2 = r2
            r0.label = r3
            java.lang.Object r6 = r8.scroll(r6, r7, r0)
            if (r6 != r1) goto L63
            return r1
        L63:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.grid.LazyGridState.scroll(androidx.compose.foundation.MutatePriority, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void updateScrollPositionIfTheFirstItemWasMoved$foundation_release(LazyGridItemProvider lazyGridItemProvider) {
        LazyListScrollPosition lazyListScrollPosition = this.scrollPosition;
        lazyListScrollPosition.getClass();
        Snapshot snapshotCreateTransparentSnapshotWithNoParentReadObserver = SnapshotKt.createTransparentSnapshotWithNoParentReadObserver((Snapshot) SnapshotKt.threadSnapshot.get(), null, false);
        try {
            Snapshot snapshotMakeCurrent = snapshotCreateTransparentSnapshotWithNoParentReadObserver.makeCurrent();
            try {
                lazyListScrollPosition.m66updateyO3Fmg4(Okio.findIndexByKey(lazyGridItemProvider, lazyListScrollPosition.lastKnownFirstItemKey, ((ItemIndex) lazyListScrollPosition.index$delegate.getValue()).value), lazyListScrollPosition.getScrollOffset());
            } finally {
                Snapshot.restoreCurrent(snapshotMakeCurrent);
            }
        } finally {
            snapshotCreateTransparentSnapshotWithNoParentReadObserver.dispose();
        }
    }
}
