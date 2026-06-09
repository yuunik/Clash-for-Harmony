package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.AnimationEndReason$EnumUnboxingLocalUtility;
import androidx.compose.foundation.FocusedBoundsKt;
import androidx.compose.foundation.MagnifierKt$magnifier$4;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.relocation.BringIntoViewResponder;
import androidx.compose.foundation.relocation.BringIntoViewResponderModifier;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.ActualKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.DrawModifierKt$drawWithCache$2;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.OnPlacedModifier;
import androidx.compose.ui.layout.OnRemeasuredModifier;
import androidx.compose.ui.modifier.ProvidableModifierLocal;
import androidx.compose.ui.node.LayoutNode$_foldedChildren$1;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.text.SaversKt$ColorSaver$2;
import androidx.compose.ui.unit.IntSize;
import androidx.startup.StartupException;
import com.github.kr328.clash.app.api.client.Http;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import okio._UtilKt;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class ContentInViewModifier implements BringIntoViewResponder, OnRemeasuredModifier, OnPlacedModifier {
    public final UpdatableAnimationState animationState;
    public final BringIntoViewRequestPriorityQueue bringIntoViewRequests = new BringIntoViewRequestPriorityQueue();
    public LayoutCoordinates coordinates;
    public LayoutCoordinates focusedChild;
    public Rect focusedChildBoundsFromPreviousRemeasure;
    public boolean isAnimationRunning;
    public final Modifier modifier;
    public final Orientation orientation;
    public final boolean reverseDirection;
    public final CoroutineScope scope;
    public final ScrollableState scrollState;
    public boolean trackingFocusedChild;
    public long viewportSize;

    public final class Request {
        public final CancellableContinuation continuation;
        public final Function0 currentBounds;

        public Request(BringIntoViewResponderModifier.AnonymousClass2.AnonymousClass1.C00091 c00091, CancellableContinuationImpl cancellableContinuationImpl) {
            this.currentBounds = c00091;
            this.continuation = cancellableContinuationImpl;
        }

        public final String toString() {
            CancellableContinuation cancellableContinuation = this.continuation;
            AnimationEndReason$EnumUnboxingLocalUtility.m(cancellableContinuation.getContext().get(CoroutineName.Key));
            StringBuilder sb = new StringBuilder("Request@");
            int iHashCode = hashCode();
            UnsignedKt.checkRadix(16);
            sb.append(Integer.toString(iHashCode, 16));
            sb.append("(currentBounds()=");
            sb.append(this.currentBounds.invoke());
            sb.append(", continuation=");
            sb.append(cancellableContinuation);
            sb.append(')');
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.ContentInViewModifier$launchAnimation$1, reason: invalid class name */
    public final class AnonymousClass1 extends SuspendLambda implements Function2 {
        public /* synthetic */ Object L$0;
        public int label;

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.ContentInViewModifier$launchAnimation$1$1, reason: invalid class name and collision with other inner class name */
        public final class C00031 extends SuspendLambda implements Function2 {
            public final /* synthetic */ Job $animationJob;
            public /* synthetic */ Object L$0;
            public int label;
            public final /* synthetic */ ContentInViewModifier this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00031(ContentInViewModifier contentInViewModifier, Job job, Continuation continuation) {
                super(2, continuation);
                this.this$0 = contentInViewModifier;
                this.$animationJob = job;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C00031 c00031 = new C00031(this.this$0, this.$animationJob, continuation);
                c00031.L$0 = obj;
                return c00031;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C00031) create((ScrollScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ScrollScope scrollScope = (ScrollScope) this.L$0;
                    ContentInViewModifier contentInViewModifier = this.this$0;
                    contentInViewModifier.animationState.value = ContentInViewModifier.access$calculateScrollDelta(contentInViewModifier);
                    Http.AnonymousClass3.AnonymousClass2 anonymousClass2 = new Http.AnonymousClass3.AnonymousClass2(contentInViewModifier, scrollScope, this.$animationJob, 4);
                    LayoutNode$_foldedChildren$1 layoutNode$_foldedChildren$1 = new LayoutNode$_foldedChildren$1(3, contentInViewModifier);
                    this.label = 1;
                    if (contentInViewModifier.animationState.animateToZero(anonymousClass2, layoutNode$_foldedChildren$1, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = ContentInViewModifier.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            CancellationException cancellationException = null;
            ContentInViewModifier contentInViewModifier = ContentInViewModifier.this;
            try {
                try {
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Job job = Sui.getJob(((CoroutineScope) this.L$0).getCoroutineContext());
                        contentInViewModifier.isAnimationRunning = true;
                        ScrollableState scrollableState = contentInViewModifier.scrollState;
                        C00031 c00031 = new C00031(contentInViewModifier, job, null);
                        this.label = 1;
                        if (scrollableState.scroll(MutatePriority.Default, c00031, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    contentInViewModifier.bringIntoViewRequests.resumeAndRemoveAll();
                    contentInViewModifier.isAnimationRunning = false;
                    contentInViewModifier.bringIntoViewRequests.cancelAndRemoveAll(null);
                    contentInViewModifier.trackingFocusedChild = false;
                    return Unit.INSTANCE;
                } catch (CancellationException e) {
                    cancellationException = e;
                    throw cancellationException;
                }
            } catch (Throwable th) {
                contentInViewModifier.isAnimationRunning = false;
                contentInViewModifier.bringIntoViewRequests.cancelAndRemoveAll(cancellationException);
                contentInViewModifier.trackingFocusedChild = false;
                throw th;
            }
        }
    }

    public ContentInViewModifier(CoroutineScope coroutineScope, Orientation orientation, ScrollableState scrollableState, boolean z) {
        this.scope = coroutineScope;
        this.orientation = orientation;
        this.scrollState = scrollableState;
        this.reverseDirection = z;
        int i = IntSize.$r8$clinit;
        this.viewportSize = 0L;
        this.animationState = new UpdatableAnimationState();
        MagnifierKt$magnifier$4.AnonymousClass3 anonymousClass3 = new MagnifierKt$magnifier$4.AnonymousClass3(6, this);
        ProvidableModifierLocal providableModifierLocal = FocusedBoundsKt.ModifierLocalFocusedBoundsObserver;
        boolean z2 = InspectableValueKt.isDebugInspectorInfoEnabled;
        SaversKt$ColorSaver$2 saversKt$ColorSaver$2 = SaversKt$ColorSaver$2.INSTANCE$3;
        this.modifier = _UtilKt.composed(_UtilKt.composed(this, saversKt$ColorSaver$2, new DrawModifierKt$drawWithCache$2(1, anonymousClass3)), saversKt$ColorSaver$2, new LayoutKt.AnonymousClass1(3, this));
    }

    public static final float access$calculateScrollDelta(ContentInViewModifier contentInViewModifier) {
        Rect rect;
        float fM212getHeightimpl;
        float f;
        float f2;
        float fM212getHeightimpl2;
        float fM212getHeightimpl3;
        if (!IntSize.m467equalsimpl0(contentInViewModifier.viewportSize, 0L)) {
            MutableVector mutableVector = contentInViewModifier.bringIntoViewRequests.requests;
            int i = mutableVector.size;
            Orientation orientation = contentInViewModifier.orientation;
            if (i > 0) {
                int i2 = i - 1;
                Object[] objArr = mutableVector.content;
                rect = null;
                do {
                    Rect rect2 = (Rect) ((Request) objArr[i2]).currentBounds.invoke();
                    if (rect2 != null) {
                        long jSize = _UtilKt.Size(rect2.right - rect2.left, rect2.bottom - rect2.top);
                        long jM567toSizeozmzZPI = UnsignedKt.m567toSizeozmzZPI(contentInViewModifier.viewportSize);
                        int iOrdinal = orientation.ordinal();
                        if (iOrdinal == 0) {
                            fM212getHeightimpl2 = Size.m212getHeightimpl(jSize);
                            fM212getHeightimpl3 = Size.m212getHeightimpl(jM567toSizeozmzZPI);
                        } else {
                            if (iOrdinal != 1) {
                                throw new StartupException();
                            }
                            fM212getHeightimpl2 = Size.m214getWidthimpl(jSize);
                            fM212getHeightimpl3 = Size.m214getWidthimpl(jM567toSizeozmzZPI);
                        }
                        if (Float.compare(fM212getHeightimpl2, fM212getHeightimpl3) > 0) {
                            break;
                        }
                        rect = rect2;
                        i2--;
                    } else {
                        i2--;
                    }
                } while (i2 >= 0);
            } else {
                rect = null;
            }
            if (rect == null) {
                Rect focusedChildBounds = contentInViewModifier.trackingFocusedChild ? contentInViewModifier.getFocusedChildBounds() : null;
                if (focusedChildBounds != null) {
                    rect = focusedChildBounds;
                }
            }
            long jM567toSizeozmzZPI2 = UnsignedKt.m567toSizeozmzZPI(contentInViewModifier.viewportSize);
            int iOrdinal2 = orientation.ordinal();
            if (iOrdinal2 == 0) {
                fM212getHeightimpl = Size.m212getHeightimpl(jM567toSizeozmzZPI2);
                f = rect.top;
                f2 = rect.bottom;
            } else {
                if (iOrdinal2 != 1) {
                    throw new StartupException();
                }
                fM212getHeightimpl = Size.m214getWidthimpl(jM567toSizeozmzZPI2);
                f = rect.left;
                f2 = rect.right;
            }
            return relocationDistance(f, f2, fM212getHeightimpl);
        }
        return 0.0f;
    }

    public static float relocationDistance(float f, float f2, float f3) {
        if ((f >= 0.0f && f2 <= f3) || (f < 0.0f && f2 > f3)) {
            return 0.0f;
        }
        float f4 = f2 - f3;
        return Math.abs(f) < Math.abs(f4) ? f : f4;
    }

    public final Rect getFocusedChildBounds() {
        LayoutCoordinates layoutCoordinates;
        LayoutCoordinates layoutCoordinates2 = this.coordinates;
        if (layoutCoordinates2 != null) {
            if (!layoutCoordinates2.isAttached()) {
                layoutCoordinates2 = null;
            }
            if (layoutCoordinates2 != null && (layoutCoordinates = this.focusedChild) != null) {
                if (!layoutCoordinates.isAttached()) {
                    layoutCoordinates = null;
                }
                if (layoutCoordinates != null) {
                    return layoutCoordinates2.localBoundingBoxOf(layoutCoordinates, false);
                }
            }
        }
        return null;
    }

    public final void launchAnimation() {
        if (!(!this.isAnimationRunning)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        Sui.launch$default(this.scope, null, 4, new AnonymousClass1(null), 1);
    }

    @Override // androidx.compose.ui.layout.OnPlacedModifier
    public final void onPlaced(NodeCoordinator nodeCoordinator) {
        this.coordinates = nodeCoordinator;
    }

    @Override // androidx.compose.ui.layout.OnRemeasuredModifier
    /* JADX INFO: renamed from: onRemeasured-ozmzZPI, reason: not valid java name */
    public final void mo19onRemeasuredozmzZPI(long j) {
        int iCompare;
        Rect focusedChildBounds;
        long j2 = this.viewportSize;
        this.viewportSize = j;
        int iOrdinal = this.orientation.ordinal();
        if (iOrdinal == 0) {
            iCompare = UnsignedKt.compare(IntSize.m468getHeightimpl(j), IntSize.m468getHeightimpl(j2));
        } else {
            if (iOrdinal != 1) {
                throw new StartupException();
            }
            iCompare = UnsignedKt.compare((int) (j >> 32), (int) (j2 >> 32));
        }
        if (iCompare < 0 && (focusedChildBounds = getFocusedChildBounds()) != null) {
            Rect rect = this.focusedChildBoundsFromPreviousRemeasure;
            if (rect == null) {
                rect = focusedChildBounds;
            }
            if (!this.isAnimationRunning && !this.trackingFocusedChild) {
                long jM20relocationOffsetBMxPBkI = m20relocationOffsetBMxPBkI(j2, rect);
                long j3 = Offset.Zero;
                if (Offset.m201equalsimpl0(jM20relocationOffsetBMxPBkI, j3) && !Offset.m201equalsimpl0(m20relocationOffsetBMxPBkI(j, focusedChildBounds), j3)) {
                    this.trackingFocusedChild = true;
                    launchAnimation();
                }
            }
            this.focusedChildBoundsFromPreviousRemeasure = focusedChildBounds;
        }
    }

    /* JADX INFO: renamed from: relocationOffset-BMxPBkI, reason: not valid java name */
    public final long m20relocationOffsetBMxPBkI(long j, Rect rect) {
        long jM567toSizeozmzZPI = UnsignedKt.m567toSizeozmzZPI(j);
        int iOrdinal = this.orientation.ordinal();
        if (iOrdinal == 0) {
            float fM212getHeightimpl = Size.m212getHeightimpl(jM567toSizeozmzZPI);
            return ActualKt.Offset(0.0f, relocationDistance(rect.top, rect.bottom, fM212getHeightimpl));
        }
        if (iOrdinal != 1) {
            throw new StartupException();
        }
        float fM214getWidthimpl = Size.m214getWidthimpl(jM567toSizeozmzZPI);
        return ActualKt.Offset(relocationDistance(rect.left, rect.right, fM214getWidthimpl), 0.0f);
    }
}
