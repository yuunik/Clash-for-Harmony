package androidx.compose.foundation.gestures;

import _COROUTINE.ArtificialStackFrames;
import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.FocusableKt$focusable$2$1$1;
import androidx.compose.foundation.MagnifierKt$magnifier$1;
import androidx.compose.foundation.MagnifierKt$magnifier$4$4$1;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.material3.ShapesKt$LocalShapes$1;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.ComposerImpl$recordInsert$1;
import androidx.compose.runtime.ComposerImpl$recordInsert$2;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.MotionDurationScale;
import androidx.compose.ui.focus.FocusModifierKt;
import androidx.compose.ui.focus.FocusTargetModifierNode;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilter;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.input.pointer.util.VelocityTracker;
import androidx.compose.ui.modifier.ProvidableModifierLocal;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.text.SaversKt$ColorSaver$2;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;
import okio.Utf8;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public abstract class ScrollableKt {
    public static final ScrollableKt$NoOpScrollScope$1 NoOpScrollScope = new ScrollScope() { // from class: androidx.compose.foundation.gestures.ScrollableKt$NoOpScrollScope$1
        @Override // androidx.compose.foundation.gestures.ScrollScope
        public final float scrollBy(float f) {
            return f;
        }
    };
    public static final ProvidableModifierLocal ModifierLocalScrollableContainer = new ProvidableModifierLocal(ShapesKt$LocalShapes$1.INSTANCE$6);
    public static final ScrollableKt$DefaultScrollMotionDurationScale$1 DefaultScrollMotionDurationScale = new MotionDurationScale() { // from class: androidx.compose.foundation.gestures.ScrollableKt$DefaultScrollMotionDurationScale$1
        @Override // kotlin.coroutines.CoroutineContext
        public final Object fold(Object obj, Function2 function2) {
            return function2.invoke(obj, this);
        }

        @Override // kotlin.coroutines.CoroutineContext
        public final CoroutineContext.Element get(CoroutineContext.Key key) {
            return Utf8.get(this, key);
        }

        @Override // androidx.compose.ui.MotionDurationScale
        public final float getScaleFactor() {
            return 1.0f;
        }

        @Override // kotlin.coroutines.CoroutineContext
        public final CoroutineContext minusKey(CoroutineContext.Key key) {
            return Utf8.minusKey(this, key);
        }

        @Override // kotlin.coroutines.CoroutineContext
        public final CoroutineContext plus(CoroutineContext coroutineContext) {
            return UnsignedKt.plus(this, coroutineContext);
        }
    };

    /* JADX WARN: Removed duplicated region for block: B:20:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x003c -> B:18:0x003f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$awaitScrollEvent(androidx.compose.ui.input.pointer.SuspendingPointerInputFilter.PointerEventHandlerCoroutine r5, kotlin.coroutines.Continuation r6) {
        /*
            boolean r0 = r6 instanceof androidx.compose.foundation.gestures.ScrollableKt$awaitScrollEvent$1
            if (r0 == 0) goto L13
            r0 = r6
            androidx.compose.foundation.gestures.ScrollableKt$awaitScrollEvent$1 r0 = (androidx.compose.foundation.gestures.ScrollableKt$awaitScrollEvent$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.foundation.gestures.ScrollableKt$awaitScrollEvent$1 r0 = new androidx.compose.foundation.gestures.ScrollableKt$awaitScrollEvent$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            androidx.compose.ui.input.pointer.SuspendingPointerInputFilter$PointerEventHandlerCoroutine r5 = r0.L$0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L3f
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
        L34:
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r6 = androidx.compose.ui.input.pointer.SuspendingPointerInputFilter.PointerEventHandlerCoroutine.awaitPointerEvent$default(r5, r0)
            if (r6 != r1) goto L3f
            goto L4c
        L3f:
            androidx.compose.ui.input.pointer.PointerEvent r6 = (androidx.compose.ui.input.pointer.PointerEvent) r6
            int r2 = r6.type
            r4 = 6
            if (r2 != r4) goto L48
            r2 = r3
            goto L49
        L48:
            r2 = 0
        L49:
            if (r2 == 0) goto L34
            r1 = r6
        L4c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.ScrollableKt.access$awaitScrollEvent(androidx.compose.ui.input.pointer.SuspendingPointerInputFilter$PointerEventHandlerCoroutine, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final Modifier scrollable(Modifier modifier, final ScrollableState scrollableState, final Orientation orientation, final OverscrollEffect overscrollEffect, final boolean z, final boolean z2, final DefaultFlingBehavior defaultFlingBehavior, final MutableInteractionSourceImpl mutableInteractionSourceImpl) {
        boolean z3 = InspectableValueKt.isDebugInspectorInfoEnabled;
        return _UtilKt.composed(modifier, SaversKt$ColorSaver$2.INSTANCE$3, new Function3() { // from class: androidx.compose.foundation.gestures.ScrollableKt.scrollable.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                ((Number) obj3).intValue();
                ComposerImpl composerImpl = (ComposerImpl) ((Composer) obj2);
                composerImpl.startReplaceableGroup(-629830927);
                composerImpl.startReplaceableGroup(773894976);
                composerImpl.startReplaceableGroup(-492369756);
                Object objNextSlot = composerImpl.nextSlot();
                ArtificialStackFrames artificialStackFrames = Alignment.Companion.Empty;
                if (objNextSlot == artificialStackFrames) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(UnsignedKt.createCompositionCoroutineScope(composerImpl));
                    composerImpl.updateValue(compositionScopedCoroutineScopeCanceller);
                    objNextSlot = compositionScopedCoroutineScopeCanceller;
                }
                composerImpl.end(false);
                CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objNextSlot).coroutineScope;
                composerImpl.end(false);
                Orientation orientation2 = orientation;
                int i = 2;
                ScrollableState scrollableState2 = scrollableState;
                boolean z4 = z2;
                Object[] objArr = {coroutineScope, orientation2, scrollableState2, Boolean.valueOf(z4)};
                composerImpl.startReplaceableGroup(-568225417);
                boolean zChanged = false;
                for (int i2 = 0; i2 < 4; i2++) {
                    zChanged |= composerImpl.changed(objArr[i2]);
                }
                Object objNextSlot2 = composerImpl.nextSlot();
                if (zChanged || objNextSlot2 == artificialStackFrames) {
                    objNextSlot2 = new ContentInViewModifier(coroutineScope, orientation2, scrollableState2, z4);
                    composerImpl.updateValue(objNextSlot2);
                }
                composerImpl.end(false);
                Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                Modifier modifierThen = FocusModifierKt.focusProperties(FocusableKt.focusGroupInspectorInfo, MagnifierKt$magnifier$1.INSTANCE$5).then(FocusTargetModifierNode.FocusTargetModifierElement.INSTANCE).then(((ContentInViewModifier) objNextSlot2).modifier);
                final MutableInteractionSourceImpl mutableInteractionSourceImpl2 = mutableInteractionSourceImpl;
                final Orientation orientation3 = orientation;
                boolean z5 = z2;
                ScrollableState scrollableState3 = scrollableState;
                OverscrollEffect overscrollEffect2 = overscrollEffect;
                final boolean z6 = z;
                composerImpl.startReplaceableGroup(-2012025036);
                composerImpl.startReplaceableGroup(-1730186281);
                DefaultFlingBehavior defaultFlingBehaviorFlingBehavior = defaultFlingBehavior;
                if (defaultFlingBehaviorFlingBehavior == null) {
                    defaultFlingBehaviorFlingBehavior = _UtilKt.flingBehavior(composerImpl);
                }
                DefaultFlingBehavior defaultFlingBehavior2 = defaultFlingBehaviorFlingBehavior;
                composerImpl.end(false);
                composerImpl.startReplaceableGroup(-492369756);
                Object objNextSlot3 = composerImpl.nextSlot();
                if (objNextSlot3 == artificialStackFrames) {
                    objNextSlot3 = _UtilKt.mutableStateOf$default(new NestedScrollDispatcher());
                    composerImpl.updateValue(objNextSlot3);
                }
                composerImpl.end(false);
                MutableState mutableState = (MutableState) objNextSlot3;
                MutableState mutableStateRememberUpdatedState = _UtilKt.rememberUpdatedState(new ScrollingLogic(orientation3, z5, mutableState, scrollableState3, defaultFlingBehavior2, overscrollEffect2), composerImpl);
                Boolean boolValueOf = Boolean.valueOf(z6);
                composerImpl.startReplaceableGroup(1157296644);
                boolean zChanged2 = composerImpl.changed(boolValueOf);
                Object objNextSlot4 = composerImpl.nextSlot();
                if (zChanged2 || objNextSlot4 == artificialStackFrames) {
                    objNextSlot4 = new ScrollableKt$scrollableNestedScrollConnection$1(mutableStateRememberUpdatedState, z6);
                    composerImpl.updateValue(objNextSlot4);
                }
                composerImpl.end(false);
                NestedScrollConnection nestedScrollConnection = (NestedScrollConnection) objNextSlot4;
                composerImpl.startReplaceableGroup(-492369756);
                Object objNextSlot5 = composerImpl.nextSlot();
                if (objNextSlot5 == artificialStackFrames) {
                    objNextSlot5 = new ScrollDraggableState(mutableStateRememberUpdatedState);
                    composerImpl.updateValue(objNextSlot5);
                }
                composerImpl.end(false);
                final ScrollDraggableState scrollDraggableState = (ScrollDraggableState) objNextSlot5;
                composerImpl.startReplaceableGroup(-1485272842);
                composerImpl.end(false);
                Alignment.Companion companion2 = Alignment.Companion.INSTANCE$2;
                composerImpl.startReplaceableGroup(1157296644);
                boolean zChanged3 = composerImpl.changed(mutableStateRememberUpdatedState);
                Object objNextSlot6 = composerImpl.nextSlot();
                if (zChanged3 || objNextSlot6 == artificialStackFrames) {
                    objNextSlot6 = new MagnifierKt$magnifier$4$4$1.AnonymousClass1(mutableStateRememberUpdatedState, i);
                    composerImpl.updateValue(objNextSlot6);
                }
                composerImpl.end(false);
                final Function0 function0 = (Function0) objNextSlot6;
                composerImpl.startReplaceableGroup(511388516);
                boolean zChanged4 = composerImpl.changed(mutableState) | composerImpl.changed(mutableStateRememberUpdatedState);
                Object objNextSlot7 = composerImpl.nextSlot();
                Continuation continuation = null;
                if (zChanged4 || objNextSlot7 == artificialStackFrames) {
                    objNextSlot7 = new ScrollableKt$pointerScrollable$3$1(mutableState, mutableStateRememberUpdatedState, null);
                    composerImpl.updateValue(objNextSlot7);
                }
                composerImpl.end(false);
                final Function3 function3 = (Function3) objNextSlot7;
                final DraggableKt$draggable$6 draggableKt$draggable$6 = new DraggableKt$draggable$6(0, continuation);
                final boolean z7 = false;
                SaversKt$ColorSaver$2 saversKt$ColorSaver$2 = SaversKt$ColorSaver$2.INSTANCE$3;
                Modifier modifierComposed = _UtilKt.composed(modifierThen, saversKt$ColorSaver$2, new Function3() { // from class: androidx.compose.foundation.gestures.DraggableKt$draggable$9
                    public final /* synthetic */ Function1 $canDrag = new Function1() { // from class: androidx.compose.foundation.gestures.ScrollableKt$pointerScrollable$1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj4) {
                            return Boolean.valueOf(!(((PointerInputChange) obj4).type == 2));
                        }
                    };

                    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.DraggableKt$draggable$9$2, reason: invalid class name */
                    public final class AnonymousClass2 extends SuspendLambda implements Function2 {
                        public final /* synthetic */ Channel $channel;
                        public final /* synthetic */ State $dragLogic$delegate;
                        public final /* synthetic */ Orientation $orientation;
                        public final /* synthetic */ ScrollDraggableState $state;
                        public /* synthetic */ Object L$0;
                        public Ref$ObjectRef L$1;
                        public Ref$ObjectRef L$2;
                        public int label;

                        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.DraggableKt$draggable$9$2$2, reason: invalid class name and collision with other inner class name */
                        public final class C00042 extends SuspendLambda implements Function2 {
                            public final /* synthetic */ Channel $channel;
                            public final /* synthetic */ Ref$ObjectRef $event;
                            public final /* synthetic */ Orientation $orientation;
                            public /* synthetic */ Object L$0;
                            public Ref$ObjectRef L$1;
                            public int label;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public C00042(Ref$ObjectRef ref$ObjectRef, Channel channel, Orientation orientation, Continuation continuation) {
                                super(2, continuation);
                                this.$event = ref$ObjectRef;
                                this.$channel = channel;
                                this.$orientation = orientation;
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Continuation create(Object obj, Continuation continuation) {
                                C00042 c00042 = new C00042(this.$event, this.$channel, this.$orientation, continuation);
                                c00042.L$0 = obj;
                                return c00042;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return ((C00042) create((ScrollDraggableState) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                            }

                            /* JADX WARN: Removed duplicated region for block: B:11:0x0030  */
                            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x006f -> B:27:0x0075). Please report as a decompilation issue!!! */
                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct code enable 'Show inconsistent code' option in preferences
                            */
                            public final java.lang.Object invokeSuspend(java.lang.Object r11) {
                                /*
                                    r10 = this;
                                    kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                                    int r1 = r10.label
                                    r2 = 1
                                    if (r1 == 0) goto L1f
                                    if (r1 != r2) goto L17
                                    kotlin.jvm.internal.Ref$ObjectRef r1 = r10.L$1
                                    java.lang.Object r3 = r10.L$0
                                    androidx.compose.foundation.gestures.ScrollDraggableState r3 = (androidx.compose.foundation.gestures.ScrollDraggableState) r3
                                    kotlin.ResultKt.throwOnFailure(r11)
                                    r4 = r3
                                    r3 = r1
                                    r1 = r0
                                    r0 = r10
                                    goto L75
                                L17:
                                    java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                                    r11.<init>(r0)
                                    throw r11
                                L1f:
                                    kotlin.ResultKt.throwOnFailure(r11)
                                    java.lang.Object r11 = r10.L$0
                                    androidx.compose.foundation.gestures.ScrollDraggableState r11 = (androidx.compose.foundation.gestures.ScrollDraggableState) r11
                                    r3 = r11
                                    r11 = r10
                                L28:
                                    kotlin.jvm.internal.Ref$ObjectRef r1 = r11.$event
                                    java.lang.Object r4 = r1.element
                                    boolean r5 = r4 instanceof androidx.compose.foundation.gestures.DragEvent$DragStopped
                                    if (r5 != 0) goto L7b
                                    boolean r5 = r4 instanceof androidx.compose.foundation.gestures.DragEvent$DragCancelled
                                    if (r5 != 0) goto L7b
                                    boolean r5 = r4 instanceof androidx.compose.foundation.gestures.DragEvent$DragDelta
                                    if (r5 == 0) goto L3b
                                    androidx.compose.foundation.gestures.DragEvent$DragDelta r4 = (androidx.compose.foundation.gestures.DragEvent$DragDelta) r4
                                    goto L3c
                                L3b:
                                    r4 = 0
                                L3c:
                                    if (r4 == 0) goto L60
                                    androidx.compose.foundation.gestures.Orientation r5 = androidx.compose.foundation.gestures.Orientation.Vertical
                                    androidx.compose.foundation.gestures.Orientation r6 = r11.$orientation
                                    long r7 = r4.delta
                                    if (r6 != r5) goto L4b
                                    float r4 = androidx.compose.ui.geometry.Offset.m204getYimpl(r7)
                                    goto L4f
                                L4b:
                                    float r4 = androidx.compose.ui.geometry.Offset.m203getXimpl(r7)
                                L4f:
                                    androidx.compose.runtime.State r5 = r3.scrollLogic
                                    java.lang.Object r5 = r5.getValue()
                                    androidx.compose.foundation.gestures.ScrollingLogic r5 = (androidx.compose.foundation.gestures.ScrollingLogic) r5
                                    androidx.compose.foundation.gestures.ScrollScope r6 = r3.latestScrollScope
                                    long r7 = r5.m45toOffsettuRUvjQ(r4)
                                    r5.m41dispatchScroll3eAAhYA(r6, r7, r2)
                                L60:
                                    r11.L$0 = r3
                                    r11.L$1 = r1
                                    r11.label = r2
                                    kotlinx.coroutines.channels.Channel r4 = r11.$channel
                                    java.lang.Object r4 = r4.receive(r11)
                                    if (r4 != r0) goto L6f
                                    return r0
                                L6f:
                                    r9 = r0
                                    r0 = r11
                                    r11 = r4
                                    r4 = r3
                                    r3 = r1
                                    r1 = r9
                                L75:
                                    r3.element = r11
                                    r11 = r0
                                    r0 = r1
                                    r3 = r4
                                    goto L28
                                L7b:
                                    kotlin.Unit r11 = kotlin.Unit.INSTANCE
                                    return r11
                                */
                                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.DraggableKt$draggable$9.AnonymousClass2.C00042.invokeSuspend(java.lang.Object):java.lang.Object");
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass2(Channel channel, ScrollDraggableState scrollDraggableState, State state, Orientation orientation, Continuation continuation) {
                            super(2, continuation);
                            this.$channel = channel;
                            this.$state = scrollDraggableState;
                            this.$dragLogic$delegate = state;
                            this.$orientation = orientation;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation create(Object obj, Continuation continuation) {
                            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$channel, this.$state, this.$dragLogic$delegate, this.$orientation, continuation);
                            anonymousClass2.L$0 = obj;
                            return anonymousClass2;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                        }

                        /* JADX WARN: Can't wrap try/catch for region: R(8:27|(1:29)|54|30|(1:32)(1:33)|(1:35)|36|(2:41|(2:43|(1:45)))(2:38|(1:40))) */
                        /* JADX WARN: Removed duplicated region for block: B:21:0x0069  */
                        /* JADX WARN: Removed duplicated region for block: B:27:0x008d  */
                        /* JADX WARN: Removed duplicated region for block: B:32:0x00d2  */
                        /* JADX WARN: Removed duplicated region for block: B:33:0x00d3  */
                        /* JADX WARN: Removed duplicated region for block: B:35:0x00d6 A[RETURN] */
                        /* JADX WARN: Removed duplicated region for block: B:38:0x00e5 A[Catch: CancellationException -> 0x010c, TryCatch #1 {CancellationException -> 0x010c, blocks: (B:30:0x00a9, B:36:0x00d7, B:38:0x00e5, B:41:0x00f5, B:43:0x00f9), top: B:54:0x00a9 }] */
                        /* JADX WARN: Removed duplicated region for block: B:41:0x00f5 A[Catch: CancellationException -> 0x010c, TryCatch #1 {CancellationException -> 0x010c, blocks: (B:30:0x00a9, B:36:0x00d7, B:38:0x00e5, B:41:0x00f5, B:43:0x00f9), top: B:54:0x00a9 }] */
                        /* JADX WARN: Removed duplicated region for block: B:49:0x0121 A[RETURN] */
                        /* JADX WARN: Removed duplicated region for block: B:50:0x0122 A[RETURN] */
                        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x0107 -> B:19:0x0063). Please report as a decompilation issue!!! */
                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct code enable 'Show inconsistent code' option in preferences
                        */
                        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
                            /*
                                Method dump skipped, instruction units count: 310
                                To view this dump change 'Code comments level' option to 'DEBUG'
                            */
                            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.DraggableKt$draggable$9.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
                        }
                    }

                    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.DraggableKt$draggable$9$3, reason: invalid class name */
                    public final class AnonymousClass3 extends SuspendLambda implements Function2 {
                        public final /* synthetic */ State $canDragState;
                        public final /* synthetic */ Channel $channel;
                        public final /* synthetic */ boolean $enabled;
                        public final /* synthetic */ Orientation $orientation;
                        public final /* synthetic */ boolean $reverseDirection;
                        public final /* synthetic */ State $startImmediatelyState;
                        public /* synthetic */ Object L$0;
                        public int label;

                        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.DraggableKt$draggable$9$3$1, reason: invalid class name */
                        public final class AnonymousClass1 extends SuspendLambda implements Function2 {
                            public final /* synthetic */ PointerInputScope $$this$pointerInput;
                            public final /* synthetic */ State $canDragState;
                            public final /* synthetic */ Channel $channel;
                            public final /* synthetic */ Orientation $orientation;
                            public final /* synthetic */ boolean $reverseDirection;
                            public final /* synthetic */ State $startImmediatelyState;
                            public /* synthetic */ Object L$0;
                            public int label;

                            /* JADX INFO: renamed from: androidx.compose.foundation.gestures.DraggableKt$draggable$9$3$1$1, reason: invalid class name and collision with other inner class name */
                            public final class C00051 extends RestrictedSuspendLambda implements Function2 {
                                public final /* synthetic */ CoroutineScope $$this$coroutineScope;
                                public final /* synthetic */ State $canDragState;
                                public final /* synthetic */ Channel $channel;
                                public final /* synthetic */ Orientation $orientation;
                                public final /* synthetic */ boolean $reverseDirection;
                                public final /* synthetic */ State $startImmediatelyState;
                                public /* synthetic */ Object L$0;
                                public VelocityTracker L$1;
                                public Channel L$2;
                                public CoroutineScope L$3;
                                public boolean Z$0;
                                public int label;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                public C00051(CoroutineScope coroutineScope, State state, State state2, Orientation orientation, Channel channel, boolean z, Continuation continuation) {
                                    super(2, continuation);
                                    this.$$this$coroutineScope = coroutineScope;
                                    this.$canDragState = state;
                                    this.$startImmediatelyState = state2;
                                    this.$orientation = orientation;
                                    this.$channel = channel;
                                    this.$reverseDirection = z;
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Continuation create(Object obj, Continuation continuation) {
                                    C00051 c00051 = new C00051(this.$$this$coroutineScope, this.$canDragState, this.$startImmediatelyState, this.$orientation, this.$channel, this.$reverseDirection, continuation);
                                    c00051.L$0 = obj;
                                    return c00051;
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return ((C00051) create((SuspendingPointerInputFilter.PointerEventHandlerCoroutine) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                                }

                                /* JADX WARN: Can't wrap try/catch for region: R(7:25|72|26|27|70|28|(1:30)(8:31|74|32|(0)(0)|40|58|17|(2:66|67)(0))) */
                                /* JADX WARN: Code restructure failed: missing block: B:45:0x0100, code lost:
                                
                                    r0 = th;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:47:0x0102, code lost:
                                
                                    r0 = e;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:53:0x010f, code lost:
                                
                                    r14 = r19;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:54:0x0112, code lost:
                                
                                    r9 = r2;
                                    r2 = r3;
                                    r3 = r16;
                                    r15 = r17;
                                    r7 = r19;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:57:0x0120, code lost:
                                
                                    r7.mo581trySendJP2dKIU(r3);
                                    r0 = r9;
                                 */
                                /* JADX WARN: Code restructure failed: missing block: B:59:0x0127, code lost:
                                
                                    throw r0;
                                 */
                                /* JADX WARN: Removed duplicated region for block: B:19:0x0057  */
                                /* JADX WARN: Removed duplicated region for block: B:25:0x0081  */
                                /* JADX WARN: Removed duplicated region for block: B:34:0x00c8  */
                                /* JADX WARN: Removed duplicated region for block: B:39:0x00f3  */
                                /* JADX WARN: Removed duplicated region for block: B:57:0x0120  */
                                /* JADX WARN: Removed duplicated region for block: B:59:0x0127 A[Catch: all -> 0x0128, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x0128, blocks: (B:55:0x011a, B:59:0x0127), top: B:68:0x011a }] */
                                /* JADX WARN: Removed duplicated region for block: B:65:0x0133  */
                                /* JADX WARN: Removed duplicated region for block: B:66:0x013d  */
                                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00b5 -> B:74:0x00c0). Please report as a decompilation issue!!! */
                                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x0120 -> B:58:0x0124). Please report as a decompilation issue!!! */
                                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:65:0x0133 -> B:17:0x004f). Please report as a decompilation issue!!! */
                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                                */
                                public final java.lang.Object invokeSuspend(java.lang.Object r21) throws java.lang.Throwable {
                                    /*
                                        Method dump skipped, instruction units count: 320
                                        To view this dump change 'Code comments level' option to 'DEBUG'
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.DraggableKt$draggable$9.AnonymousClass3.AnonymousClass1.C00051.invokeSuspend(java.lang.Object):java.lang.Object");
                                }
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public AnonymousClass1(PointerInputScope pointerInputScope, State state, State state2, Orientation orientation, Channel channel, boolean z, Continuation continuation) {
                                super(2, continuation);
                                this.$$this$pointerInput = pointerInputScope;
                                this.$canDragState = state;
                                this.$startImmediatelyState = state2;
                                this.$orientation = orientation;
                                this.$channel = channel;
                                this.$reverseDirection = z;
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Continuation create(Object obj, Continuation continuation) {
                                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$$this$pointerInput, this.$canDragState, this.$startImmediatelyState, this.$orientation, this.$channel, this.$reverseDirection, continuation);
                                anonymousClass1.L$0 = obj;
                                return anonymousClass1;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                            }

                            /* JADX WARN: Removed duplicated region for block: B:22:0x0050  */
                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct code enable 'Show inconsistent code' option in preferences
                            */
                            public final java.lang.Object invokeSuspend(java.lang.Object r14) {
                                /*
                                    r13 = this;
                                    kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                                    int r1 = r13.label
                                    r2 = 1
                                    if (r1 == 0) goto L1b
                                    if (r1 != r2) goto L13
                                    java.lang.Object r0 = r13.L$0
                                    kotlinx.coroutines.CoroutineScope r0 = (kotlinx.coroutines.CoroutineScope) r0
                                    kotlin.ResultKt.throwOnFailure(r14)     // Catch: java.util.concurrent.CancellationException -> L11
                                    goto L4d
                                L11:
                                    r14 = move-exception
                                    goto L47
                                L13:
                                    java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
                                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                                    r14.<init>(r0)
                                    throw r14
                                L1b:
                                    kotlin.ResultKt.throwOnFailure(r14)
                                    java.lang.Object r14 = r13.L$0
                                    kotlinx.coroutines.CoroutineScope r14 = (kotlinx.coroutines.CoroutineScope) r14
                                    androidx.compose.ui.input.pointer.PointerInputScope r1 = r13.$$this$pointerInput     // Catch: java.util.concurrent.CancellationException -> L43
                                    androidx.compose.foundation.gestures.DraggableKt$draggable$9$3$1$1 r11 = new androidx.compose.foundation.gestures.DraggableKt$draggable$9$3$1$1     // Catch: java.util.concurrent.CancellationException -> L43
                                    androidx.compose.runtime.State r5 = r13.$canDragState     // Catch: java.util.concurrent.CancellationException -> L43
                                    androidx.compose.runtime.State r6 = r13.$startImmediatelyState     // Catch: java.util.concurrent.CancellationException -> L43
                                    androidx.compose.foundation.gestures.Orientation r7 = r13.$orientation     // Catch: java.util.concurrent.CancellationException -> L43
                                    kotlinx.coroutines.channels.Channel r8 = r13.$channel     // Catch: java.util.concurrent.CancellationException -> L43
                                    boolean r9 = r13.$reverseDirection     // Catch: java.util.concurrent.CancellationException -> L43
                                    r10 = 0
                                    r3 = r11
                                    r4 = r14
                                    r3.<init>(r4, r5, r6, r7, r8, r9, r10)     // Catch: java.util.concurrent.CancellationException -> L43
                                    r13.L$0 = r14     // Catch: java.util.concurrent.CancellationException -> L43
                                    r13.label = r2     // Catch: java.util.concurrent.CancellationException -> L43
                                    androidx.compose.ui.input.pointer.SuspendingPointerInputFilter r1 = (androidx.compose.ui.input.pointer.SuspendingPointerInputFilter) r1     // Catch: java.util.concurrent.CancellationException -> L43
                                    java.lang.Object r14 = r1.awaitPointerEventScope(r11, r13)     // Catch: java.util.concurrent.CancellationException -> L43
                                    if (r14 != r0) goto L4d
                                    return r0
                                L43:
                                    r0 = move-exception
                                    r12 = r0
                                    r0 = r14
                                    r14 = r12
                                L47:
                                    boolean r0 = kotlin.UnsignedKt.isActive(r0)
                                    if (r0 == 0) goto L50
                                L4d:
                                    kotlin.Unit r14 = kotlin.Unit.INSTANCE
                                    return r14
                                L50:
                                    throw r14
                                */
                                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.DraggableKt$draggable$9.AnonymousClass3.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass3(boolean z, State state, State state2, Orientation orientation, Channel channel, boolean z2, Continuation continuation) {
                            super(2, continuation);
                            this.$enabled = z;
                            this.$canDragState = state;
                            this.$startImmediatelyState = state2;
                            this.$orientation = orientation;
                            this.$channel = channel;
                            this.$reverseDirection = z2;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation create(Object obj, Continuation continuation) {
                            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$enabled, this.$canDragState, this.$startImmediatelyState, this.$orientation, this.$channel, this.$reverseDirection, continuation);
                            anonymousClass3.L$0 = obj;
                            return anonymousClass3;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ((AnonymousClass3) create((PointerInputScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                            int i = this.label;
                            Unit unit = Unit.INSTANCE;
                            if (i == 0) {
                                ResultKt.throwOnFailure(obj);
                                PointerInputScope pointerInputScope = (PointerInputScope) this.L$0;
                                if (!this.$enabled) {
                                    return unit;
                                }
                                AnonymousClass1 anonymousClass1 = new AnonymousClass1(pointerInputScope, this.$canDragState, this.$startImmediatelyState, this.$orientation, this.$channel, this.$reverseDirection, null);
                                this.label = 1;
                                if (UnsignedKt.coroutineScope(anonymousClass1, this) == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                            } else {
                                if (i != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                ResultKt.throwOnFailure(obj);
                            }
                            return unit;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj4, Object obj5, Object obj6) {
                        ((Number) obj6).intValue();
                        ComposerImpl composerImpl2 = (ComposerImpl) ((Composer) obj5);
                        Object objM0m = _BOUNDARY$$ExternalSyntheticOutline0.m0m(composerImpl2, 597193710, -492369756);
                        ArtificialStackFrames artificialStackFrames2 = Alignment.Companion.Empty;
                        if (objM0m == artificialStackFrames2) {
                            objM0m = _UtilKt.mutableStateOf$default(null);
                            composerImpl2.updateValue(objM0m);
                        }
                        composerImpl2.end(false);
                        MutableState mutableState2 = (MutableState) objM0m;
                        composerImpl2.startReplaceableGroup(511388516);
                        boolean zChanged5 = composerImpl2.changed(mutableState2);
                        MutableInteractionSourceImpl mutableInteractionSourceImpl3 = mutableInteractionSourceImpl2;
                        boolean zChanged6 = zChanged5 | composerImpl2.changed(mutableInteractionSourceImpl3);
                        Object objNextSlot8 = composerImpl2.nextSlot();
                        if (zChanged6 || objNextSlot8 == artificialStackFrames2) {
                            objNextSlot8 = new FocusableKt$focusable$2$1$1(mutableState2, mutableInteractionSourceImpl3, 2);
                            composerImpl2.updateValue(objNextSlot8);
                        }
                        composerImpl2.end(false);
                        UnsignedKt.DisposableEffect(mutableInteractionSourceImpl3, (Function1) objNextSlot8, composerImpl2);
                        composerImpl2.startReplaceableGroup(-492369756);
                        Object objNextSlot9 = composerImpl2.nextSlot();
                        if (objNextSlot9 == artificialStackFrames2) {
                            objNextSlot9 = UnsignedKt.Channel$default(Integer.MAX_VALUE, null, 6);
                            composerImpl2.updateValue(objNextSlot9);
                        }
                        composerImpl2.end(false);
                        Channel channel = (Channel) objNextSlot9;
                        MutableState mutableStateRememberUpdatedState2 = _UtilKt.rememberUpdatedState(function0, composerImpl2);
                        MutableState mutableStateRememberUpdatedState3 = _UtilKt.rememberUpdatedState(this.$canDrag, composerImpl2);
                        MutableState mutableStateRememberUpdatedState4 = _UtilKt.rememberUpdatedState(new DragLogic(draggableKt$draggable$6, function3, mutableState2, mutableInteractionSourceImpl3), composerImpl2);
                        ScrollDraggableState scrollDraggableState2 = scrollDraggableState;
                        UnsignedKt.LaunchedEffect(scrollDraggableState2, new AnonymousClass2(channel, scrollDraggableState2, mutableStateRememberUpdatedState4, orientation3, null), composerImpl2);
                        Modifier.Companion companion3 = Modifier.Companion.$$INSTANCE;
                        Object[] objArr2 = {orientation3, Boolean.valueOf(z6), Boolean.valueOf(z7)};
                        AnonymousClass3 anonymousClass3 = new AnonymousClass3(z6, mutableStateRememberUpdatedState3, mutableStateRememberUpdatedState2, orientation3, channel, z7, null);
                        PointerEvent pointerEvent = SuspendingPointerInputFilterKt.EmptyPointerEvent;
                        Modifier modifierComposed2 = _UtilKt.composed(companion3, SaversKt$ColorSaver$2.INSTANCE$3, new ComposerImpl$recordInsert$1(objArr2, 9, anonymousClass3));
                        composerImpl2.end(false);
                        return modifierComposed2;
                    }
                });
                ScrollableKt$mouseWheelScroll$1 scrollableKt$mouseWheelScroll$1 = new ScrollableKt$mouseWheelScroll$1(companion2, mutableStateRememberUpdatedState, null);
                PointerEvent pointerEvent = SuspendingPointerInputFilterKt.EmptyPointerEvent;
                Modifier modifierComposed2 = _UtilKt.composed(_UtilKt.composed(modifierComposed, saversKt$ColorSaver$2, new ComposerImpl$recordInsert$2(mutableStateRememberUpdatedState, companion2, scrollableKt$mouseWheelScroll$1, 1)), saversKt$ColorSaver$2, new ComposerImpl$recordInsert$1((NestedScrollDispatcher) mutableState.getValue(), 8, nestedScrollConnection));
                composerImpl.end(false);
                Modifier modifierThen2 = modifierComposed2.then(z ? ModifierLocalScrollableContainerProvider.INSTANCE : companion);
                composerImpl.end(false);
                return modifierThen2;
            }
        });
    }

    public static Modifier scrollable$default(ScrollableState scrollableState, Orientation orientation, boolean z, boolean z2, MutableInteractionSourceImpl mutableInteractionSourceImpl, int i) {
        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
        if ((i & 4) != 0) {
            z = true;
        }
        boolean z3 = z;
        if ((i & 8) != 0) {
            z2 = false;
        }
        boolean z4 = z2;
        if ((i & 32) != 0) {
            mutableInteractionSourceImpl = null;
        }
        return scrollable(companion, scrollableState, orientation, null, z3, z4, null, mutableInteractionSourceImpl);
    }
}
