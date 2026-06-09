package androidx.compose.foundation;

import _COROUTINE.ArtificialStackFrames;
import androidx.compose.foundation.MagnifierKt$magnifier$4;
import androidx.compose.foundation.gestures.DefaultScrollableState;
import androidx.compose.foundation.gestures.ScrollableState;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.runtime.DerivedSnapshotState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.StructuralEqualityPolicy;
import androidx.compose.runtime.saveable.SaverKt;
import androidx.compose.runtime.saveable.SaverKt$Saver$1;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function2;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class ScrollState implements ScrollableState {
    public static final ArtificialStackFrames Companion = new ArtificialStackFrames(8, 0);
    public static final SaverKt$Saver$1 Saver;
    public final ParcelableSnapshotMutableState _maxValueState;
    public float accumulator;
    public final DerivedSnapshotState canScrollBackward$delegate;
    public final DerivedSnapshotState canScrollForward$delegate;
    public final MutableInteractionSourceImpl internalInteractionSource;
    public final DefaultScrollableState scrollableState;
    public final ParcelableSnapshotMutableState value$delegate;
    public final ParcelableSnapshotMutableState viewportSize$delegate;

    static {
        ScrollState$Companion$Saver$1 scrollState$Companion$Saver$1 = ScrollState$Companion$Saver$1.INSTANCE;
        MagnifierKt$magnifier$1 magnifierKt$magnifier$1 = MagnifierKt$magnifier$1.INSTANCE$7;
        SaverKt$Saver$1 saverKt$Saver$1 = SaverKt.AutoSaver;
        Saver = new SaverKt$Saver$1(scrollState$Companion$Saver$1, magnifierKt$magnifier$1);
    }

    public ScrollState(int i) {
        Integer numValueOf = Integer.valueOf(i);
        StructuralEqualityPolicy structuralEqualityPolicy = StructuralEqualityPolicy.INSTANCE;
        this.value$delegate = new ParcelableSnapshotMutableState(numValueOf, structuralEqualityPolicy);
        this.viewportSize$delegate = new ParcelableSnapshotMutableState(0, structuralEqualityPolicy);
        this.internalInteractionSource = new MutableInteractionSourceImpl();
        this._maxValueState = new ParcelableSnapshotMutableState(Integer.MAX_VALUE, structuralEqualityPolicy);
        this.scrollableState = new DefaultScrollableState(new MagnifierKt$magnifier$4.AnonymousClass3(5, this));
        this.canScrollForward$delegate = _UtilKt.derivedStateOf(new ScrollState$canScrollForward$2(this, 0));
        this.canScrollBackward$delegate = _UtilKt.derivedStateOf(new ScrollState$canScrollForward$2(this, 3));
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

    public final int getValue() {
        return ((Number) this.value$delegate.getValue()).intValue();
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public final boolean isScrollInProgress() {
        return this.scrollableState.isScrollInProgress();
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public final Object scroll(MutatePriority mutatePriority, Function2 function2, Continuation continuation) {
        Object objScroll = this.scrollableState.scroll(mutatePriority, function2, continuation);
        return objScroll == CoroutineSingletons.COROUTINE_SUSPENDED ? objScroll : Unit.INSTANCE;
    }
}
