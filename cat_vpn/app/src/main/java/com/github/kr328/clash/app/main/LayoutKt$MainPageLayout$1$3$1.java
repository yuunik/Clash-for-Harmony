package com.github.kr328.clash.app.main;

import _COROUTINE.ArtificialStackFrames;
import android.os.Build;
import android.view.View;
import android.widget.Magnifier;
import androidx.compose.animation.core.AnimationVector4D;
import androidx.compose.animation.core.Transition;
import androidx.compose.foundation.MagnifierKt;
import androidx.compose.foundation.MagnifierKt$magnifier$1;
import androidx.compose.foundation.MagnifierKt$magnifier$4$4$1;
import androidx.compose.foundation.MagnifierStyle;
import androidx.compose.foundation.PlatformMagnifierFactory;
import androidx.compose.foundation.PlatformMagnifierFactoryApi29Impl;
import androidx.compose.foundation.gestures.ContentInViewModifier;
import androidx.compose.foundation.lazy.LazyListLayoutInfo;
import androidx.compose.foundation.lazy.LazyListPositionedItem;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.grid.LazyGridLayoutInfo;
import androidx.compose.foundation.lazy.grid.LazyGridPositionedItem;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.foundation.lazy.grid.LineIndex;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider;
import androidx.compose.foundation.lazy.layout.LazyLayoutPinnableItem;
import androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState;
import androidx.compose.foundation.text.TextFieldScrollerPosition;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.Composition;
import androidx.compose.runtime.DerivedSnapshotState;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.State;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.snapshots.SnapshotStateObserver;
import androidx.compose.ui.ActualKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.focus.FocusModifierKt;
import androidx.compose.ui.focus.FocusProperties;
import androidx.compose.ui.focus.FocusTargetModifierNode;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.graphics.colorspace.ColorSpace;
import androidx.compose.ui.graphics.colorspace.ColorSpaces;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.vector.VectorComponent;
import androidx.compose.ui.input.InputMode;
import androidx.compose.ui.input.InputModeManager;
import androidx.compose.ui.input.InputModeManagerImpl;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilter;
import androidx.compose.ui.layout.AlignmentLine;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.Remeasurement;
import androidx.compose.ui.node.AlignmentLines;
import androidx.compose.ui.node.AlignmentLinesOwner;
import androidx.compose.ui.node.LookaheadAlignmentLines;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.state.ToggleableState;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpSize;
import androidx.compose.ui.unit.IntSize;
import com.github.kr328.clash.MainActivity$onCreate$2$1$invoke$$inlined$onDispose$1;
import com.github.kr328.clash.util.ContentsKt$subscribe$$inlined$map$1;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$LongRef;
import kotlin.reflect.KProperty;
import kotlin.sequences.SequencesKt__SequencesKt$generateSequence$1;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.FlowKt__CollectKt$launchIn$1;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.SharedFlowImpl;
import kotlinx.coroutines.flow.internal.NopCollector;
import okhttp3.CertificatePinner$check$1;
import okio.Utf8;
import okio._UtilKt;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class LayoutKt$MainPageLayout$1$3$1 extends Lambda implements Function1 {
    public final /* synthetic */ MutableState $bottomOverlayHeight$delegate;
    public final /* synthetic */ Density $density;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LayoutKt$MainPageLayout$1$3$1(Density density, MutableState mutableState, int i) {
        super(1);
        this.$r8$classId = i;
        this.$density = density;
        this.$bottomOverlayHeight$delegate = mutableState;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Modifier modifierComposed$default;
        Unit unit = Unit.INSTANCE;
        int i = this.$r8$classId;
        MutableState mutableState = this.$bottomOverlayHeight$delegate;
        Density density = this.$density;
        switch (i) {
            case 0:
                mutableState.setValue(new Dp(density.mo33toDpu2uoSUM(IntSize.m468getHeightimpl(((IntSize) obj).packedValue))));
                return unit;
            case 1:
                long j = ((DpSize) obj).packedValue;
                mutableState.setValue(new IntSize(UnsignedKt.IntSize(density.mo30roundToPx0680j_4(DpSize.m460getWidthD9Ej5fM(j)), density.mo30roundToPx0680j_4(DpSize.m459getHeightD9Ej5fM(j)))));
                return unit;
            default:
                Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                final MagnifierStyle magnifierStyle = MagnifierStyle.TextDefault;
                final SequencesKt__SequencesKt$generateSequence$1 sequencesKt__SequencesKt$generateSequence$1 = new SequencesKt__SequencesKt$generateSequence$1((Function0) obj, 1);
                final LayoutKt$MainPageLayout$1$3$1 layoutKt$MainPageLayout$1$3$1 = new LayoutKt$MainPageLayout$1$3$1(density, mutableState, 1);
                SemanticsPropertyKey semanticsPropertyKey = MagnifierKt.MagnifierPositionInRoot;
                final MagnifierKt$magnifier$1 magnifierKt$magnifier$1 = MagnifierKt$magnifier$1.INSTANCE;
                final float f = Float.NaN;
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 28) {
                    if ((i2 < 28 ? 0 : 1) == 0) {
                        throw new UnsupportedOperationException("Magnifier is only supported on API level 28 and higher.");
                    }
                    final PlatformMagnifierFactory platformMagnifierFactory = i2 == 28 ? Alignment.Companion.INSTANCE$1 : PlatformMagnifierFactoryApi29Impl.INSTANCE;
                    modifierComposed$default = _UtilKt.composed$default(companion, new Function3() { // from class: androidx.compose.foundation.MagnifierKt$magnifier$4

                        /* JADX INFO: renamed from: androidx.compose.foundation.MagnifierKt$magnifier$4$1, reason: invalid class name */
                        public final class AnonymousClass1 extends SuspendLambda implements Function2 {
                            public final /* synthetic */ MutableState $anchorPositionInRoot$delegate;
                            public final /* synthetic */ Density $density;
                            public final /* synthetic */ State $isMagnifierShown$delegate;
                            public final /* synthetic */ MutableSharedFlow $onNeedsUpdate;
                            public final /* synthetic */ PlatformMagnifierFactory $platformMagnifierFactory;
                            public final /* synthetic */ State $sourceCenterInRoot$delegate;
                            public final /* synthetic */ MagnifierStyle $style;
                            public final /* synthetic */ State $updatedMagnifierCenter$delegate;
                            public final /* synthetic */ State $updatedOnSizeChanged$delegate;
                            public final /* synthetic */ State $updatedZoom$delegate;
                            public final /* synthetic */ View $view;
                            public final /* synthetic */ float $zoom;
                            public /* synthetic */ Object L$0;
                            public int label;

                            /* JADX INFO: renamed from: androidx.compose.foundation.MagnifierKt$magnifier$4$1$1, reason: invalid class name and collision with other inner class name */
                            public final class C00011 extends SuspendLambda implements Function2 {
                                public final /* synthetic */ PlatformMagnifier $magnifier;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                public C00011(PlatformMagnifier platformMagnifier, Continuation continuation) {
                                    super(2, continuation);
                                    this.$magnifier = platformMagnifier;
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Continuation create(Object obj, Continuation continuation) {
                                    return new C00011(this.$magnifier, continuation);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    C00011 c00011 = (C00011) create((Unit) obj, (Continuation) obj2);
                                    Unit unit = Unit.INSTANCE;
                                    c00011.invokeSuspend(unit);
                                    return unit;
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object obj) {
                                    ResultKt.throwOnFailure(obj);
                                    ((PlatformMagnifierFactoryApi28Impl$PlatformMagnifierImpl) this.$magnifier).magnifier.update();
                                    return Unit.INSTANCE;
                                }
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public AnonymousClass1(PlatformMagnifierFactory platformMagnifierFactory, MagnifierStyle magnifierStyle, View view, Density density, float f, MutableSharedFlow mutableSharedFlow, State state, State state2, State state3, State state4, MutableState mutableState, State state5, Continuation continuation) {
                                super(2, continuation);
                                this.$platformMagnifierFactory = platformMagnifierFactory;
                                this.$style = magnifierStyle;
                                this.$view = view;
                                this.$density = density;
                                this.$zoom = f;
                                this.$onNeedsUpdate = mutableSharedFlow;
                                this.$updatedOnSizeChanged$delegate = state;
                                this.$isMagnifierShown$delegate = state2;
                                this.$sourceCenterInRoot$delegate = state3;
                                this.$updatedMagnifierCenter$delegate = state4;
                                this.$anchorPositionInRoot$delegate = mutableState;
                                this.$updatedZoom$delegate = state5;
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Continuation create(Object obj, Continuation continuation) {
                                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$platformMagnifierFactory, this.$style, this.$view, this.$density, this.$zoom, this.$onNeedsUpdate, this.$updatedOnSizeChanged$delegate, this.$isMagnifierShown$delegate, this.$sourceCenterInRoot$delegate, this.$updatedMagnifierCenter$delegate, this.$anchorPositionInRoot$delegate, this.$updatedZoom$delegate, continuation);
                                anonymousClass1.L$0 = obj;
                                return anonymousClass1;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) throws Throwable {
                                PlatformMagnifier platformMagnifier;
                                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                                int i = this.label;
                                Unit unit = Unit.INSTANCE;
                                if (i != 0) {
                                    if (i != 1) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    platformMagnifier = (PlatformMagnifier) this.L$0;
                                    try {
                                        ResultKt.throwOnFailure(obj);
                                        ((PlatformMagnifierFactoryApi28Impl$PlatformMagnifierImpl) platformMagnifier).magnifier.dismiss();
                                        return unit;
                                    } catch (Throwable th) {
                                        th = th;
                                        ((PlatformMagnifierFactoryApi28Impl$PlatformMagnifierImpl) platformMagnifier).magnifier.dismiss();
                                        throw th;
                                    }
                                }
                                ResultKt.throwOnFailure(obj);
                                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                                PlatformMagnifierFactory platformMagnifierFactory = this.$platformMagnifierFactory;
                                MagnifierStyle magnifierStyle = this.$style;
                                View view = this.$view;
                                Density density = this.$density;
                                PlatformMagnifier platformMagnifierCreate = platformMagnifierFactory.create(magnifierStyle, view, density, this.$zoom);
                                final Ref$LongRef ref$LongRef = new Ref$LongRef();
                                final PlatformMagnifierFactoryApi28Impl$PlatformMagnifierImpl platformMagnifierFactoryApi28Impl$PlatformMagnifierImpl = (PlatformMagnifierFactoryApi28Impl$PlatformMagnifierImpl) platformMagnifierCreate;
                                Magnifier magnifier = platformMagnifierFactoryApi28Impl$PlatformMagnifierImpl.magnifier;
                                long jIntSize = UnsignedKt.IntSize(magnifier.getWidth(), magnifier.getHeight());
                                Function1 function1 = (Function1) this.$updatedOnSizeChanged$delegate.getValue();
                                if (function1 != null) {
                                    function1.invoke(new DpSize(density.mo34toDpSizekrfVVM(UnsignedKt.m567toSizeozmzZPI(jIntSize))));
                                }
                                ref$LongRef.element = jIntSize;
                                Sui.launch$default(coroutineScope, null, 0, new FlowKt__CollectKt$launchIn$1(new ContentsKt$subscribe$$inlined$map$1(this.$onNeedsUpdate, new C00011(platformMagnifierFactoryApi28Impl$PlatformMagnifierImpl, null), 2), null), 3);
                                try {
                                    final Density density2 = this.$density;
                                    final State state = this.$isMagnifierShown$delegate;
                                    final State state2 = this.$sourceCenterInRoot$delegate;
                                    final State state3 = this.$updatedMagnifierCenter$delegate;
                                    final MutableState mutableState = this.$anchorPositionInRoot$delegate;
                                    final State state4 = this.$updatedZoom$delegate;
                                    final State state5 = this.$updatedOnSizeChanged$delegate;
                                    SafeFlow safeFlowSnapshotFlow = _UtilKt.snapshotFlow(new Function0() { // from class: androidx.compose.foundation.MagnifierKt.magnifier.4.1.2
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(0);
                                        }

                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            boolean zBooleanValue = ((Boolean) state.getValue()).booleanValue();
                                            PlatformMagnifier platformMagnifier2 = platformMagnifierFactoryApi28Impl$PlatformMagnifierImpl;
                                            if (zBooleanValue) {
                                                long j = ((Offset) state2.getValue()).packedValue;
                                                Function1 function12 = (Function1) state3.getValue();
                                                Density density3 = density2;
                                                long j2 = ((Offset) function12.invoke(density3)).packedValue;
                                                platformMagnifier2.mo17updateWko1d7g(((Number) state4.getValue()).floatValue(), j, ActualKt.m171isSpecifiedk4lQ0M(j2) ? Offset.m206plusMKHz9U(((Offset) mutableState.getValue()).packedValue, j2) : Offset.Unspecified);
                                                Magnifier magnifier2 = ((PlatformMagnifierFactoryApi28Impl$PlatformMagnifierImpl) platformMagnifier2).magnifier;
                                                long jIntSize2 = UnsignedKt.IntSize(magnifier2.getWidth(), magnifier2.getHeight());
                                                Ref$LongRef ref$LongRef2 = ref$LongRef;
                                                if (!IntSize.m467equalsimpl0(jIntSize2, ref$LongRef2.element)) {
                                                    ref$LongRef2.element = jIntSize2;
                                                    Function1 function13 = (Function1) state5.getValue();
                                                    if (function13 != null) {
                                                        function13.invoke(new DpSize(density3.mo34toDpSizekrfVVM(UnsignedKt.m567toSizeozmzZPI(jIntSize2))));
                                                    }
                                                }
                                            } else {
                                                ((PlatformMagnifierFactoryApi28Impl$PlatformMagnifierImpl) platformMagnifier2).magnifier.dismiss();
                                            }
                                            return Unit.INSTANCE;
                                        }
                                    });
                                    this.L$0 = platformMagnifierFactoryApi28Impl$PlatformMagnifierImpl;
                                    this.label = 1;
                                    Object objCollect = safeFlowSnapshotFlow.collect(NopCollector.INSTANCE, this);
                                    if (objCollect != coroutineSingletons) {
                                        objCollect = unit;
                                    }
                                    if (objCollect == coroutineSingletons) {
                                        return coroutineSingletons;
                                    }
                                    platformMagnifier = platformMagnifierFactoryApi28Impl$PlatformMagnifierImpl;
                                    ((PlatformMagnifierFactoryApi28Impl$PlatformMagnifierImpl) platformMagnifier).magnifier.dismiss();
                                    return unit;
                                } catch (Throwable th2) {
                                    th = th2;
                                    platformMagnifier = platformMagnifierFactoryApi28Impl$PlatformMagnifierImpl;
                                    ((PlatformMagnifierFactoryApi28Impl$PlatformMagnifierImpl) platformMagnifier).magnifier.dismiss();
                                    throw th;
                                }
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r1v4 */
                        /* JADX WARN: Type inference failed for: r1v5, types: [boolean, int] */
                        /* JADX WARN: Type inference failed for: r1v6 */
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj2, Object obj3, Object obj4) {
                            ?? r1;
                            Object obj5;
                            Modifier modifier = (Modifier) obj2;
                            ((Number) obj4).intValue();
                            ComposerImpl composerImpl = (ComposerImpl) ((Composer) obj3);
                            composerImpl.startReplaceableGroup(-454877003);
                            View view = (View) composerImpl.consume(AndroidCompositionLocals_androidKt.LocalView);
                            Density density2 = (Density) composerImpl.consume(CompositionLocalsKt.LocalDensity);
                            composerImpl.startReplaceableGroup(-492369756);
                            Object objNextSlot = composerImpl.nextSlot();
                            ArtificialStackFrames artificialStackFrames = Alignment.Companion.Empty;
                            Object obj6 = objNextSlot;
                            if (objNextSlot == artificialStackFrames) {
                                ParcelableSnapshotMutableState parcelableSnapshotMutableStateMutableStateOf$default = _UtilKt.mutableStateOf$default(new Offset(Offset.Unspecified));
                                composerImpl.updateValue(parcelableSnapshotMutableStateMutableStateOf$default);
                                obj6 = parcelableSnapshotMutableStateMutableStateOf$default;
                            }
                            composerImpl.end(false);
                            MutableState mutableState2 = (MutableState) obj6;
                            MutableState mutableStateRememberUpdatedState = _UtilKt.rememberUpdatedState(sequencesKt__SequencesKt$generateSequence$1, composerImpl);
                            MutableState mutableStateRememberUpdatedState2 = _UtilKt.rememberUpdatedState(magnifierKt$magnifier$1, composerImpl);
                            float f2 = f;
                            MutableState mutableStateRememberUpdatedState3 = _UtilKt.rememberUpdatedState(Float.valueOf(f2), composerImpl);
                            MutableState mutableStateRememberUpdatedState4 = _UtilKt.rememberUpdatedState(layoutKt$MainPageLayout$1$3$1, composerImpl);
                            composerImpl.startReplaceableGroup(-492369756);
                            Object objNextSlot2 = composerImpl.nextSlot();
                            int i3 = 1;
                            Object obj7 = objNextSlot2;
                            if (objNextSlot2 == artificialStackFrames) {
                                DerivedSnapshotState derivedSnapshotStateDerivedStateOf = _UtilKt.derivedStateOf(new CertificatePinner$check$1(density2, mutableStateRememberUpdatedState, mutableState2, i3));
                                composerImpl.updateValue(derivedSnapshotStateDerivedStateOf);
                                obj7 = derivedSnapshotStateDerivedStateOf;
                            }
                            composerImpl.end(false);
                            State state = (State) obj7;
                            composerImpl.startReplaceableGroup(-492369756);
                            Object objNextSlot3 = composerImpl.nextSlot();
                            Object obj8 = objNextSlot3;
                            if (objNextSlot3 == artificialStackFrames) {
                                DerivedSnapshotState derivedSnapshotStateDerivedStateOf2 = _UtilKt.derivedStateOf(new MagnifierKt$magnifier$4$4$1.AnonymousClass1(state, i3));
                                composerImpl.updateValue(derivedSnapshotStateDerivedStateOf2);
                                obj8 = derivedSnapshotStateDerivedStateOf2;
                            }
                            composerImpl.end(false);
                            State state2 = (State) obj8;
                            composerImpl.startReplaceableGroup(-492369756);
                            Object objNextSlot4 = composerImpl.nextSlot();
                            Object obj9 = objNextSlot4;
                            if (objNextSlot4 == artificialStackFrames) {
                                SharedFlowImpl sharedFlowImplMutableSharedFlow = Sui.MutableSharedFlow(1, 0, BufferOverflow.DROP_OLDEST);
                                composerImpl.updateValue(sharedFlowImplMutableSharedFlow);
                                obj9 = sharedFlowImplMutableSharedFlow;
                            }
                            composerImpl.end(false);
                            MutableSharedFlow mutableSharedFlow = (MutableSharedFlow) obj9;
                            if (platformMagnifierFactory.getCanUpdateZoom()) {
                                f2 = 0.0f;
                            }
                            MagnifierStyle magnifierStyle2 = magnifierStyle;
                            UnsignedKt.LaunchedEffect(new Object[]{view, density2, Float.valueOf(f2), magnifierStyle2, Boolean.valueOf(UnsignedKt.areEqual(magnifierStyle2, MagnifierStyle.TextDefault))}, (Function2) new AnonymousClass1(platformMagnifierFactory, magnifierStyle, view, density2, f, mutableSharedFlow, mutableStateRememberUpdatedState4, state2, state, mutableStateRememberUpdatedState2, mutableState2, mutableStateRememberUpdatedState3, null), (Composer) composerImpl);
                            composerImpl.startReplaceableGroup(1157296644);
                            boolean zChanged = composerImpl.changed(mutableState2);
                            Object objNextSlot5 = composerImpl.nextSlot();
                            if (zChanged || objNextSlot5 == artificialStackFrames) {
                                r1 = 0;
                                MagnifierKt$magnifier$4$2$1 magnifierKt$magnifier$4$2$1 = new MagnifierKt$magnifier$4$2$1(mutableState2, false ? 1 : 0);
                                composerImpl.updateValue(magnifierKt$magnifier$4$2$1);
                                obj5 = magnifierKt$magnifier$4$2$1;
                            } else {
                                r1 = 0;
                                obj5 = objNextSlot5;
                            }
                            composerImpl.end(r1);
                            Modifier modifierDrawBehind = ClipKt.drawBehind(LayoutKt.onGloballyPositioned(modifier, (Function1) obj5), new AnonymousClass3(r1, mutableSharedFlow));
                            composerImpl.startReplaceableGroup(1157296644);
                            boolean zChanged2 = composerImpl.changed(state);
                            Object objNextSlot6 = composerImpl.nextSlot();
                            Object obj10 = objNextSlot6;
                            if (zChanged2 || objNextSlot6 == artificialStackFrames) {
                                MagnifierKt$magnifier$4$4$1 magnifierKt$magnifier$4$4$1 = new MagnifierKt$magnifier$4$4$1(state, r1);
                                composerImpl.updateValue(magnifierKt$magnifier$4$4$1);
                                obj10 = magnifierKt$magnifier$4$4$1;
                            }
                            composerImpl.end(r1);
                            Modifier modifierSemantics = ResultKt.semantics(modifierDrawBehind, r1, (Function1) obj10);
                            composerImpl.end(r1);
                            return modifierSemantics;
                        }

                        /* JADX INFO: renamed from: androidx.compose.foundation.MagnifierKt$magnifier$4$3, reason: invalid class name */
                        public final class AnonymousClass3 extends Lambda implements Function1 {
                            public final /* synthetic */ Object $onNeedsUpdate;
                            public final /* synthetic */ int $r8$classId;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public /* synthetic */ AnonymousClass3(int i, Object obj) {
                                super(1);
                                this.$r8$classId = i;
                                this.$onNeedsUpdate = obj;
                            }

                            /* JADX WARN: Removed duplicated region for block: B:14:0x0033 A[PHI: r6
  0x0033: PHI (r6v16 androidx.compose.animation.ChangeSize) = (r6v15 androidx.compose.animation.ChangeSize), (r6v23 androidx.compose.animation.ChangeSize) binds: [B:13:0x0031, B:8:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
                            /* JADX WARN: Removed duplicated region for block: B:15:0x0036  */
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct code enable 'Show inconsistent code' option in preferences
                            */
                            public final androidx.compose.animation.core.FiniteAnimationSpec invoke(androidx.compose.animation.core.Transition.SegmentImpl r6) {
                                /*
                                    r5 = this;
                                    androidx.compose.animation.EnterExitState r0 = androidx.compose.animation.EnterExitState.PostExit
                                    androidx.compose.animation.EnterExitState r1 = androidx.compose.animation.EnterExitState.Visible
                                    androidx.compose.animation.EnterExitState r2 = androidx.compose.animation.EnterExitState.PreEnter
                                    int r3 = r5.$r8$classId
                                    java.lang.Object r4 = r5.$onNeedsUpdate
                                    switch(r3) {
                                        case 2: goto Le;
                                        default: goto Ld;
                                    }
                                Ld:
                                    goto L3f
                                Le:
                                    boolean r2 = r6.isTransitioningTo(r2, r1)
                                    if (r2 == 0) goto L21
                                    androidx.compose.animation.ExpandShrinkModifier r4 = (androidx.compose.animation.ExpandShrinkModifier) r4
                                    androidx.compose.runtime.State r6 = r4.expand
                                    java.lang.Object r6 = r6.getValue()
                                    androidx.compose.animation.ChangeSize r6 = (androidx.compose.animation.ChangeSize) r6
                                    if (r6 == 0) goto L36
                                    goto L33
                                L21:
                                    boolean r6 = r6.isTransitioningTo(r1, r0)
                                    if (r6 == 0) goto L38
                                    androidx.compose.animation.ExpandShrinkModifier r4 = (androidx.compose.animation.ExpandShrinkModifier) r4
                                    androidx.compose.runtime.State r6 = r4.shrink
                                    java.lang.Object r6 = r6.getValue()
                                    androidx.compose.animation.ChangeSize r6 = (androidx.compose.animation.ChangeSize) r6
                                    if (r6 == 0) goto L36
                                L33:
                                    androidx.compose.animation.core.FiniteAnimationSpec r6 = r6.animationSpec
                                    goto L3a
                                L36:
                                    r6 = 0
                                    goto L3a
                                L38:
                                    androidx.compose.animation.core.SpringSpec r6 = androidx.compose.animation.EnterExitTransitionKt.DefaultSizeAnimationSpec
                                L3a:
                                    if (r6 != 0) goto L3e
                                    androidx.compose.animation.core.SpringSpec r6 = androidx.compose.animation.EnterExitTransitionKt.DefaultSizeAnimationSpec
                                L3e:
                                    return r6
                                L3f:
                                    boolean r2 = r6.isTransitioningTo(r2, r1)
                                    if (r2 == 0) goto L56
                                    androidx.compose.animation.SlideModifier r4 = (androidx.compose.animation.SlideModifier) r4
                                    androidx.compose.runtime.State r6 = r4.slideIn
                                    java.lang.Object r6 = r6.getValue()
                                    androidx.compose.animation.Slide r6 = (androidx.compose.animation.Slide) r6
                                    if (r6 == 0) goto L6c
                                    androidx.compose.animation.core.FiniteAnimationSpec r6 = r6.animationSpec
                                    if (r6 != 0) goto L6e
                                    goto L6c
                                L56:
                                    boolean r6 = r6.isTransitioningTo(r1, r0)
                                    if (r6 == 0) goto L6c
                                    androidx.compose.animation.SlideModifier r4 = (androidx.compose.animation.SlideModifier) r4
                                    androidx.compose.runtime.State r6 = r4.slideOut
                                    java.lang.Object r6 = r6.getValue()
                                    androidx.compose.animation.Slide r6 = (androidx.compose.animation.Slide) r6
                                    if (r6 == 0) goto L6c
                                    androidx.compose.animation.core.FiniteAnimationSpec r6 = r6.animationSpec
                                    if (r6 != 0) goto L6e
                                L6c:
                                    androidx.compose.animation.core.SpringSpec r6 = androidx.compose.animation.EnterExitTransitionKt.DefaultOffsetAnimationSpec
                                L6e:
                                    return r6
                                */
                                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.MagnifierKt$magnifier$4.AnonymousClass3.invoke(androidx.compose.animation.core.Transition$SegmentImpl):androidx.compose.animation.core.FiniteAnimationSpec");
                            }

                            public final DisposableEffectResult invoke() {
                                int i = this.$r8$classId;
                                Object obj = this.$onNeedsUpdate;
                                switch (i) {
                                    case 14:
                                        return new MainActivity$onCreate$2$1$invoke$$inlined$onDispose$1(2, (LazyLayoutItemContentFactory.CachedItemContent) obj);
                                    case 15:
                                        return new MainActivity$onCreate$2$1$invoke$$inlined$onDispose$1(3, (LazyLayoutPinnableItem) obj);
                                    case 20:
                                        return new MainActivity$onCreate$2$1$invoke$$inlined$onDispose$1(5, (TextFieldSelectionManager) obj);
                                    default:
                                        return new MainActivity$onCreate$2$1$invoke$$inlined$onDispose$1(6, (Composition) obj);
                                }
                            }

                            public final Float invoke(float f) {
                                int i;
                                LazyLayoutPrefetchState.PrefetchHandle prefetchHandle;
                                int i2;
                                int i3;
                                int i4;
                                int i5;
                                int i6;
                                int i7 = this.$r8$classId;
                                float f2 = 0.0f;
                                Object obj = this.$onNeedsUpdate;
                                switch (i7) {
                                    case 5:
                                        ScrollState scrollState = (ScrollState) obj;
                                        float value = scrollState.getValue() + f + scrollState.accumulator;
                                        float fCoerceIn = Utf8.coerceIn(value, 0.0f, ((Number) scrollState._maxValueState.getValue()).intValue());
                                        int i8 = (value == fCoerceIn ? 1 : 0) ^ 1;
                                        float value2 = fCoerceIn - scrollState.getValue();
                                        int iRoundToInt = ResultKt.roundToInt(value2);
                                        scrollState.value$delegate.setValue(Integer.valueOf(scrollState.getValue() + iRoundToInt));
                                        scrollState.accumulator = value2 - iRoundToInt;
                                        if (i8 != 0) {
                                            f = value2;
                                        }
                                        return Float.valueOf(f);
                                    case 12:
                                        LazyListState lazyListState = (LazyListState) obj;
                                        float f3 = -f;
                                        if ((f3 >= 0.0f || lazyListState.getCanScrollForward()) && (f3 <= 0.0f || lazyListState.getCanScrollBackward())) {
                                            if (!(Math.abs(lazyListState.scrollToBeConsumed) <= 0.5f)) {
                                                throw new IllegalStateException(("entered drag with non-zero pending scroll: " + lazyListState.scrollToBeConsumed).toString());
                                            }
                                            float f4 = lazyListState.scrollToBeConsumed + f3;
                                            lazyListState.scrollToBeConsumed = f4;
                                            if (Math.abs(f4) > 0.5f) {
                                                float f5 = lazyListState.scrollToBeConsumed;
                                                Remeasurement remeasurement = (Remeasurement) lazyListState.remeasurement$delegate.getValue();
                                                if (remeasurement != null) {
                                                    remeasurement.forceRemeasure();
                                                }
                                                boolean z = lazyListState.prefetchingEnabled;
                                                if (z) {
                                                    float f6 = f5 - lazyListState.scrollToBeConsumed;
                                                    if (z) {
                                                        LazyListLayoutInfo lazyListLayoutInfo = (LazyListLayoutInfo) lazyListState.layoutInfoState.getValue();
                                                        if (!lazyListLayoutInfo.getVisibleItemsInfo().isEmpty()) {
                                                            boolean z2 = f6 < 0.0f;
                                                            List visibleItemsInfo = lazyListLayoutInfo.getVisibleItemsInfo();
                                                            if (z2) {
                                                                i = ((LazyListPositionedItem) CollectionsKt___CollectionsKt.last(visibleItemsInfo)).index + 1;
                                                            } else {
                                                                i = ((LazyListPositionedItem) CollectionsKt___CollectionsKt.first(visibleItemsInfo)).index - 1;
                                                            }
                                                            if (i != lazyListState.indexToPrefetch) {
                                                                if (i >= 0 && i < lazyListLayoutInfo.getTotalItemsCount()) {
                                                                    i = 1;
                                                                }
                                                                if (i != 0) {
                                                                    if (lazyListState.wasScrollingForward != z2 && (prefetchHandle = lazyListState.currentPrefetchHandle) != null) {
                                                                        prefetchHandle.cancel();
                                                                    }
                                                                    lazyListState.wasScrollingForward = z2;
                                                                    lazyListState.indexToPrefetch = i;
                                                                    lazyListState.currentPrefetchHandle = lazyListState.prefetchState.m77schedulePrefetch0kLqBqw(((Constraints) lazyListState.premeasureConstraints$delegate.getValue()).value, i);
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            if (Math.abs(lazyListState.scrollToBeConsumed) > 0.5f) {
                                                f3 -= lazyListState.scrollToBeConsumed;
                                                lazyListState.scrollToBeConsumed = 0.0f;
                                            }
                                            f2 = f3;
                                        }
                                        return Float.valueOf(-f2);
                                    case 13:
                                        LazyGridState lazyGridState = (LazyGridState) obj;
                                        float f7 = -f;
                                        if ((f7 >= 0.0f || lazyGridState.getCanScrollForward()) && (f7 <= 0.0f || lazyGridState.getCanScrollBackward())) {
                                            if (!(Math.abs(lazyGridState.scrollToBeConsumed) <= 0.5f)) {
                                                throw new IllegalStateException(("entered drag with non-zero pending scroll: " + lazyGridState.scrollToBeConsumed).toString());
                                            }
                                            float f8 = lazyGridState.scrollToBeConsumed + f7;
                                            lazyGridState.scrollToBeConsumed = f8;
                                            if (Math.abs(f8) > 0.5f) {
                                                float f9 = lazyGridState.scrollToBeConsumed;
                                                Remeasurement remeasurement2 = (Remeasurement) lazyGridState.remeasurement$delegate.getValue();
                                                if (remeasurement2 != null) {
                                                    remeasurement2.forceRemeasure();
                                                }
                                                boolean z3 = lazyGridState.prefetchingEnabled;
                                                if (z3) {
                                                    float f10 = f9 - lazyGridState.scrollToBeConsumed;
                                                    if (z3) {
                                                        LazyGridLayoutInfo lazyGridLayoutInfo = (LazyGridLayoutInfo) lazyGridState.layoutInfoState.getValue();
                                                        if (!lazyGridLayoutInfo.getVisibleItemsInfo().isEmpty()) {
                                                            boolean z4 = f10 < 0.0f;
                                                            List visibleItemsInfo2 = lazyGridLayoutInfo.getVisibleItemsInfo();
                                                            if (z4) {
                                                                LazyGridPositionedItem lazyGridPositionedItem = (LazyGridPositionedItem) CollectionsKt___CollectionsKt.last(visibleItemsInfo2);
                                                                if (lazyGridState.isVertical$foundation_release()) {
                                                                    i6 = lazyGridPositionedItem.row;
                                                                } else {
                                                                    i6 = lazyGridPositionedItem.column;
                                                                }
                                                                i3 = i6 + 1;
                                                                i4 = ((LazyGridPositionedItem) CollectionsKt___CollectionsKt.last(lazyGridLayoutInfo.getVisibleItemsInfo())).index + 1;
                                                            } else {
                                                                LazyGridPositionedItem lazyGridPositionedItem2 = (LazyGridPositionedItem) CollectionsKt___CollectionsKt.first(visibleItemsInfo2);
                                                                if (lazyGridState.isVertical$foundation_release()) {
                                                                    i2 = lazyGridPositionedItem2.row;
                                                                } else {
                                                                    i2 = lazyGridPositionedItem2.column;
                                                                }
                                                                i3 = i2 - 1;
                                                                i4 = ((LazyGridPositionedItem) CollectionsKt___CollectionsKt.first(lazyGridLayoutInfo.getVisibleItemsInfo())).index - 1;
                                                            }
                                                            if (i3 != lazyGridState.lineToPrefetch) {
                                                                if (i4 >= 0 && i4 < lazyGridLayoutInfo.getTotalItemsCount()) {
                                                                    boolean z5 = lazyGridState.wasScrollingForward;
                                                                    MutableVector mutableVector = lazyGridState.currentLinePrefetchHandles;
                                                                    if (z5 != z4 && (i5 = mutableVector.size) > 0) {
                                                                        Object[] objArr = mutableVector.content;
                                                                        int i9 = 0;
                                                                        do {
                                                                            ((LazyLayoutPrefetchState.PrefetchHandle) objArr[i9]).cancel();
                                                                            i9++;
                                                                        } while (i9 < i5);
                                                                    }
                                                                    lazyGridState.wasScrollingForward = z4;
                                                                    lazyGridState.lineToPrefetch = i3;
                                                                    mutableVector.clear();
                                                                    List list = (List) ((Function1) lazyGridState.prefetchInfoRetriever$delegate.getValue()).invoke(new LineIndex(i3));
                                                                    int size = list.size();
                                                                    while (i < size) {
                                                                        Pair pair = (Pair) list.get(i);
                                                                        mutableVector.add(lazyGridState.prefetchState.m77schedulePrefetch0kLqBqw(((Constraints) pair.second).value, ((Number) pair.first).intValue()));
                                                                        i++;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            if (Math.abs(lazyGridState.scrollToBeConsumed) > 0.5f) {
                                                f7 -= lazyGridState.scrollToBeConsumed;
                                                lazyGridState.scrollToBeConsumed = 0.0f;
                                            }
                                            f2 = f7;
                                        }
                                        return Float.valueOf(-f2);
                                    default:
                                        TextFieldScrollerPosition textFieldScrollerPosition = (TextFieldScrollerPosition) obj;
                                        float offset = textFieldScrollerPosition.getOffset() + f;
                                        if (offset > textFieldScrollerPosition.getMaximum()) {
                                            f = textFieldScrollerPosition.getMaximum() - textFieldScrollerPosition.getOffset();
                                        } else if (offset < 0.0f) {
                                            f = -textFieldScrollerPosition.getOffset();
                                        }
                                        textFieldScrollerPosition.offset$delegate.setValue(Float.valueOf(textFieldScrollerPosition.getOffset() + f));
                                        return Float.valueOf(f);
                                }
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                int i;
                                switch (this.$r8$classId) {
                                    case 0:
                                        invoke((DrawScope) obj);
                                        return Unit.INSTANCE;
                                    case 1:
                                        AnimationVector4D animationVector4D = (AnimationVector4D) obj;
                                        double d = 3.0f;
                                        float fPow = (float) Math.pow(animationVector4D.v2, d);
                                        float fPow2 = (float) Math.pow(animationVector4D.v3, d);
                                        float fPow3 = (float) Math.pow(animationVector4D.v4, d);
                                        float[] fArr = ActualKt.InverseM1;
                                        return new Color(Color.m250convertvNxB06k(Matrix.Color(Utf8.coerceIn(ActualKt.access$multiplyColumn(0, fPow, fPow2, fPow3, fArr), -2.0f, 2.0f), Utf8.coerceIn(ActualKt.access$multiplyColumn(1, fPow, fPow2, fPow3, fArr), -2.0f, 2.0f), Utf8.coerceIn(ActualKt.access$multiplyColumn(2, fPow, fPow2, fPow3, fArr), -2.0f, 2.0f), Utf8.coerceIn(animationVector4D.v1, 0.0f, 1.0f), ColorSpaces.CieXyz), (ColorSpace) this.$onNeedsUpdate));
                                    case 2:
                                        return invoke((Transition.SegmentImpl) obj);
                                    case 3:
                                        return invoke((Transition.SegmentImpl) obj);
                                    case 4:
                                        ((FocusProperties) obj).setCanFocus((((InputMode) ((InputModeManagerImpl) ((InputModeManager) this.$onNeedsUpdate)).inputMode$delegate.getValue()).value == 1 ? 1 : 0) ^ 1);
                                        return Unit.INSTANCE;
                                    case 5:
                                        return invoke(((Number) obj).floatValue());
                                    case 6:
                                        ((ContentInViewModifier) this.$onNeedsUpdate).focusedChild = (LayoutCoordinates) obj;
                                        return Unit.INSTANCE;
                                    case 7:
                                    case 8:
                                    case 9:
                                    case 10:
                                    case 11:
                                    case 17:
                                    case 18:
                                    case 22:
                                    case 25:
                                    default:
                                        AlignmentLinesOwner alignmentLinesOwner = (AlignmentLinesOwner) obj;
                                        if (alignmentLinesOwner.isPlaced()) {
                                            if (alignmentLinesOwner.getAlignmentLines().dirty) {
                                                alignmentLinesOwner.layoutChildren();
                                            }
                                            HashMap map = alignmentLinesOwner.getAlignmentLines().alignmentLineMap;
                                            AlignmentLines alignmentLines = (AlignmentLines) this.$onNeedsUpdate;
                                            for (Map.Entry entry : map.entrySet()) {
                                                AlignmentLines.access$addAlignmentLine(alignmentLines, (AlignmentLine) entry.getKey(), ((Number) entry.getValue()).intValue(), alignmentLinesOwner.getInnerCoordinator());
                                            }
                                            for (NodeCoordinator nodeCoordinator = alignmentLinesOwner.getInnerCoordinator().wrappedBy; !UnsignedKt.areEqual(nodeCoordinator, alignmentLines.alignmentLinesOwner.getInnerCoordinator()); nodeCoordinator = nodeCoordinator.wrappedBy) {
                                                for (AlignmentLine alignmentLine : alignmentLines.getAlignmentLinesMap(nodeCoordinator).keySet()) {
                                                    switch (((LookaheadAlignmentLines) alignmentLines).$r8$classId) {
                                                        case 0:
                                                            i = nodeCoordinator.lookaheadDelegate.get(alignmentLine);
                                                            break;
                                                        default:
                                                            i = nodeCoordinator.get(alignmentLine);
                                                            break;
                                                    }
                                                    AlignmentLines.access$addAlignmentLine(alignmentLines, alignmentLine, i, nodeCoordinator);
                                                }
                                            }
                                        }
                                        return Unit.INSTANCE;
                                    case 12:
                                        return invoke(((Number) obj).floatValue());
                                    case 13:
                                        return invoke(((Number) obj).floatValue());
                                    case 14:
                                        return invoke();
                                    case 15:
                                        return invoke();
                                    case 16:
                                        LazyLayoutItemProvider lazyLayoutItemProvider = (LazyLayoutItemProvider) this.$onNeedsUpdate;
                                        int itemCount = lazyLayoutItemProvider.getItemCount();
                                        while (true) {
                                            if (i >= itemCount) {
                                                i = -1;
                                            } else if (!UnsignedKt.areEqual(lazyLayoutItemProvider.getKey(i), obj)) {
                                                i++;
                                            }
                                        }
                                        return Integer.valueOf(i);
                                    case 19:
                                        ToggleableState toggleableState = (ToggleableState) this.$onNeedsUpdate;
                                        KProperty[] kPropertyArr = SemanticsPropertiesKt.$$delegatedProperties;
                                        SemanticsPropertyKey semanticsPropertyKey = SemanticsProperties.ToggleableState;
                                        KProperty kProperty = SemanticsPropertiesKt.$$delegatedProperties[16];
                                        semanticsPropertyKey.setValue((SemanticsPropertyReceiver) obj, toggleableState);
                                        return Unit.INSTANCE;
                                    case 20:
                                        return invoke();
                                    case 21:
                                        return invoke(((Number) obj).floatValue());
                                    case 23:
                                        SnapshotStateObserver snapshotStateObserver = (SnapshotStateObserver) this.$onNeedsUpdate;
                                        if (!snapshotStateObserver.isPaused) {
                                            synchronized (snapshotStateObserver.observedScopeMaps) {
                                                snapshotStateObserver.currentMap.recordRead(obj);
                                            }
                                        }
                                        return Unit.INSTANCE;
                                    case 24:
                                        FocusTargetModifierNode focusTargetModifierNode = (FocusTargetModifierNode) obj;
                                        if (UnsignedKt.areEqual(focusTargetModifierNode, (FocusTargetModifierNode) this.$onNeedsUpdate)) {
                                            return Boolean.FALSE;
                                        }
                                        Modifier.Node nodeNearestAncestor = Sui.nearestAncestor(focusTargetModifierNode, 1024);
                                        if (((FocusTargetModifierNode) (nodeNearestAncestor instanceof FocusTargetModifierNode ? nodeNearestAncestor : null)) != null) {
                                            return Boolean.valueOf(FocusModifierKt.requestFocus(focusTargetModifierNode));
                                        }
                                        throw new IllegalStateException("Focus search landed at the root.".toString());
                                    case 26:
                                        invoke((DrawScope) obj);
                                        return Unit.INSTANCE;
                                    case 27:
                                        return invoke();
                                    case 28:
                                        Throwable th = (Throwable) obj;
                                        SuspendingPointerInputFilter.PointerEventHandlerCoroutine pointerEventHandlerCoroutine = (SuspendingPointerInputFilter.PointerEventHandlerCoroutine) this.$onNeedsUpdate;
                                        CancellableContinuation cancellableContinuation = pointerEventHandlerCoroutine.pointerAwaiter;
                                        if (cancellableContinuation != null) {
                                            cancellableContinuation.cancel(th);
                                        }
                                        pointerEventHandlerCoroutine.pointerAwaiter = null;
                                        return Unit.INSTANCE;
                                }
                            }

                            public final void invoke(DrawScope drawScope) {
                                int i = this.$r8$classId;
                                Object obj = this.$onNeedsUpdate;
                                switch (i) {
                                    case 0:
                                        ((MutableSharedFlow) obj).tryEmit(Unit.INSTANCE);
                                        break;
                                    default:
                                        ((VectorComponent) obj).root.draw(drawScope);
                                        break;
                                }
                            }
                        }
                    });
                } else {
                    modifierComposed$default = companion;
                }
                return InspectableValueKt.inspectableWrapper(companion, modifierComposed$default);
        }
    }
}
