package androidx.compose.foundation;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import androidx.compose.foundation.gestures.DraggableKt$draggable$6;
import androidx.compose.foundation.gestures.PressGestureScopeImpl;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.ui.ActualKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputFilter;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import com.github.kr328.clash.app.pref.ColorMode;
import com.github.kr328.clash.misc.Logger$log$builder$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes.dex */
public final class ClickableKt$clickable$4$gesture$1$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ MutableState $centreOffset;
    public final /* synthetic */ State $delayPressInteraction;
    public final /* synthetic */ boolean $enabled;
    public final /* synthetic */ MutableInteractionSourceImpl $interactionSource;
    public final /* synthetic */ State $onClickState;
    public final /* synthetic */ MutableState $pressedInteraction;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX INFO: renamed from: androidx.compose.foundation.ClickableKt$clickable$4$gesture$1$1$1, reason: invalid class name */
    public final class AnonymousClass1 extends SuspendLambda implements Function3 {
        public final /* synthetic */ State $delayPressInteraction;
        public final /* synthetic */ boolean $enabled;
        public final /* synthetic */ MutableInteractionSourceImpl $interactionSource;
        public final /* synthetic */ MutableState $pressedInteraction;
        public /* synthetic */ long J$0;
        public /* synthetic */ PressGestureScopeImpl L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(boolean z, MutableInteractionSourceImpl mutableInteractionSourceImpl, MutableState mutableState, State state, Continuation continuation) {
            super(3, continuation);
            this.$enabled = z;
            this.$interactionSource = mutableInteractionSourceImpl;
            this.$pressedInteraction = mutableState;
            this.$delayPressInteraction = state;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            long j = ((Offset) obj2).packedValue;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$enabled, this.$interactionSource, this.$pressedInteraction, this.$delayPressInteraction, (Continuation) obj3);
            anonymousClass1.L$0 = (PressGestureScopeImpl) obj;
            anonymousClass1.J$0 = j;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            Unit unit = Unit.INSTANCE;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PressGestureScopeImpl pressGestureScopeImpl = this.L$0;
                long j = this.J$0;
                if (this.$enabled) {
                    MutableInteractionSourceImpl mutableInteractionSourceImpl = this.$interactionSource;
                    MutableState mutableState = this.$pressedInteraction;
                    State state = this.$delayPressInteraction;
                    this.label = 1;
                    Object objCoroutineScope = UnsignedKt.coroutineScope(new ClickableKt$handlePressInteraction$2(pressGestureScopeImpl, j, mutableInteractionSourceImpl, mutableState, state, null), this);
                    if (objCoroutineScope != coroutineSingletons) {
                        objCoroutineScope = unit;
                    }
                    if (objCoroutineScope == coroutineSingletons) {
                        return coroutineSingletons;
                    }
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

    /* JADX INFO: renamed from: androidx.compose.foundation.ClickableKt$clickable$4$gesture$1$1$2, reason: invalid class name */
    public final class AnonymousClass2 extends Lambda implements Function1 {
        public final /* synthetic */ boolean $enabled;
        public final /* synthetic */ Object $onClickState;
        public final /* synthetic */ int $r8$classId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass2(Object obj, boolean z, int i) {
            super(1);
            this.$r8$classId = i;
            this.$onClickState = obj;
            this.$enabled = z;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Unit unit = Unit.INSTANCE;
            int i = this.$r8$classId;
            Object obj2 = this.$onClickState;
            boolean z = this.$enabled;
            switch (i) {
                case 0:
                    long j = ((Offset) obj).packedValue;
                    if (z) {
                        ((Function0) ((State) obj2).getValue()).invoke();
                    }
                    return unit;
                case 1:
                    _BOUNDARY$$ExternalSyntheticOutline0.m(obj);
                    invoke$2();
                    throw null;
                case 2:
                    _BOUNDARY$$ExternalSyntheticOutline0.m(obj);
                    invoke$2();
                    throw null;
                case 3:
                    _BOUNDARY$$ExternalSyntheticOutline0.m(obj);
                    invoke$2();
                    throw null;
                case 4:
                    SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj;
                    if (z) {
                        KProperty[] kPropertyArr = SemanticsPropertiesKt.$$delegatedProperties;
                        SemanticsConfiguration semanticsConfiguration = (SemanticsConfiguration) semanticsPropertyReceiver;
                        semanticsConfiguration.set(SemanticsProperties.Error, (String) obj2);
                    }
                    return unit;
                case 5:
                case 6:
                default:
                    if (z != ((Boolean) obj).booleanValue()) {
                        ((Function0) obj2).invoke();
                    }
                    return unit;
                case 7:
                    Logger$log$builder$1 logger$log$builder$1 = (Logger$log$builder$1) obj;
                    logger$log$builder$1.value((ColorMode) obj2, "mode");
                    logger$log$builder$1.value(Boolean.valueOf(z), "isNight");
                    return unit;
            }
        }

        public final void invoke$2() {
            switch (this.$r8$classId) {
                case 1:
                    throw null;
                case 2:
                    throw null;
                case 3:
                    throw null;
                default:
                    throw null;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass2(boolean z, Object obj, int i) {
            super(1);
            this.$r8$classId = i;
            this.$enabled = z;
            this.$onClickState = obj;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClickableKt$clickable$4$gesture$1$1(MutableState mutableState, boolean z, MutableInteractionSourceImpl mutableInteractionSourceImpl, MutableState mutableState2, State state, State state2, Continuation continuation) {
        super(2, continuation);
        this.$centreOffset = mutableState;
        this.$enabled = z;
        this.$interactionSource = mutableInteractionSourceImpl;
        this.$pressedInteraction = mutableState2;
        this.$delayPressInteraction = state;
        this.$onClickState = state2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ClickableKt$clickable$4$gesture$1$1 clickableKt$clickable$4$gesture$1$1 = new ClickableKt$clickable$4$gesture$1$1(this.$centreOffset, this.$enabled, this.$interactionSource, this.$pressedInteraction, this.$delayPressInteraction, this.$onClickState, continuation);
        clickableKt$clickable$4$gesture$1$1.L$0 = obj;
        return clickableKt$clickable$4$gesture$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ClickableKt$clickable$4$gesture$1$1) create((PointerInputScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        Unit unit = Unit.INSTANCE;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            PointerInputScope pointerInputScope = (PointerInputScope) this.L$0;
            LayoutCoordinates layoutCoordinates = ((PointerInputFilter) pointerInputScope).layoutCoordinates;
            long jMo335getSizeYbymL2g = layoutCoordinates != null ? layoutCoordinates.mo335getSizeYbymL2g() : 0L;
            long jIntOffset = ResultKt.IntOffset(((int) (jMo335getSizeYbymL2g >> 32)) / 2, IntSize.m468getHeightimpl(jMo335getSizeYbymL2g) / 2);
            this.$centreOffset.setValue(new Offset(ActualKt.Offset((int) (jIntOffset >> 32), IntOffset.m464getYimpl(jIntOffset))));
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$enabled, this.$interactionSource, this.$pressedInteraction, this.$delayPressInteraction, null);
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$enabled, this.$onClickState, 0);
            this.label = 1;
            DraggableKt$draggable$6 draggableKt$draggable$6 = TapGestureDetectorKt.NoPressGesture;
            Object objCoroutineScope = UnsignedKt.coroutineScope(new TapGestureDetectorKt$detectTapAndPress$2(pointerInputScope, anonymousClass1, anonymousClass2, new PressGestureScopeImpl(pointerInputScope), null), this);
            if (objCoroutineScope != coroutineSingletons) {
                objCoroutineScope = unit;
            }
            if (objCoroutineScope == coroutineSingletons) {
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
