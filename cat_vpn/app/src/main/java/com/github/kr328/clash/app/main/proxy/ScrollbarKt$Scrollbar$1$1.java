package com.github.kr328.clash.app.main.proxy;

import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.foundation.gestures.DragGestureDetectorKt$VerticalPointerDirectionConfig$1;
import androidx.compose.foundation.gestures.DragGestureDetectorKt$detectVerticalDragGestures$5;
import androidx.compose.material3.ShapesKt$LocalShapes$1;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.ui.ActualKt;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.window.AndroidPopup_androidKt;
import com.github.kr328.clash.app.AppKt$App$1$2$1;
import com.github.kr328.clash.app.component.PagerKt$Pager$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$FloatRef;

/* JADX INFO: loaded from: classes.dex */
public final class ScrollbarKt$Scrollbar$1$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ State $currentOffset$delegate;
    public final /* synthetic */ State $currentSetOffset$delegate;
    public final /* synthetic */ MutableState $dragging$delegate;
    public final /* synthetic */ MutableState $scrollScale$delegate;
    public final /* synthetic */ MutableState $sliderRect$delegate;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScrollbarKt$Scrollbar$1$1(MutableState mutableState, State state, MutableState mutableState2, State state2, MutableState mutableState3, Continuation continuation) {
        super(2, continuation);
        this.$sliderRect$delegate = mutableState;
        this.$currentOffset$delegate = state;
        this.$dragging$delegate = mutableState2;
        this.$currentSetOffset$delegate = state2;
        this.$scrollScale$delegate = mutableState3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ScrollbarKt$Scrollbar$1$1 scrollbarKt$Scrollbar$1$1 = new ScrollbarKt$Scrollbar$1$1(this.$sliderRect$delegate, this.$currentOffset$delegate, this.$dragging$delegate, this.$currentSetOffset$delegate, this.$scrollScale$delegate, continuation);
        scrollbarKt$Scrollbar$1$1.L$0 = obj;
        return scrollbarKt$Scrollbar$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScrollbarKt$Scrollbar$1$1) create((PointerInputScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        Unit unit = Unit.INSTANCE;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            PointerInputScope pointerInputScope = (PointerInputScope) this.L$0;
            Ref$FloatRef ref$FloatRef = new Ref$FloatRef();
            Ref$FloatRef ref$FloatRef2 = new Ref$FloatRef();
            MutableState mutableState = this.$sliderRect$delegate;
            State state = this.$currentOffset$delegate;
            MutableState mutableState2 = this.$dragging$delegate;
            AndroidPopup_androidKt.AnonymousClass2 anonymousClass2 = new AndroidPopup_androidKt.AnonymousClass2(ref$FloatRef, ref$FloatRef2, mutableState, state, mutableState2, 2);
            AppKt$App$1$2$1 appKt$App$1$2$1 = new AppKt$App$1$2$1(mutableState2, 14);
            PagerKt$Pager$1.AnonymousClass1 anonymousClass1 = new PagerKt$Pager$1.AnonymousClass1(ref$FloatRef2, ref$FloatRef, mutableState2, this.$currentSetOffset$delegate, this.$scrollScale$delegate);
            this.label = 1;
            DragGestureDetectorKt$VerticalPointerDirectionConfig$1 dragGestureDetectorKt$VerticalPointerDirectionConfig$1 = DragGestureDetectorKt.HorizontalPointerDirectionConfig;
            Object objAwaitEachGesture = ActualKt.awaitEachGesture(pointerInputScope, new DragGestureDetectorKt$detectVerticalDragGestures$5(null, appKt$App$1$2$1, ShapesKt$LocalShapes$1.INSTANCE$5, anonymousClass2, anonymousClass1), this);
            if (objAwaitEachGesture != coroutineSingletons) {
                objAwaitEachGesture = unit;
            }
            if (objAwaitEachGesture == coroutineSingletons) {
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
