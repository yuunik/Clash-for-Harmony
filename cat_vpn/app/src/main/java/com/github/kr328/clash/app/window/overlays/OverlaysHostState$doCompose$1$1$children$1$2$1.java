package com.github.kr328.clash.app.window.overlays;

import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.ui.input.pointer.PointerInputScope;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.AbstractMap;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final class OverlaysHostState$doCompose$1$1$children$1$2$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ OverlayState $overlay;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OverlaysHostState$doCompose$1$1$children$1$2$1(OverlayState overlayState, Continuation continuation) {
        super(2, continuation);
        this.$overlay = overlayState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        OverlaysHostState$doCompose$1$1$children$1$2$1 overlaysHostState$doCompose$1$1$children$1$2$1 = new OverlaysHostState$doCompose$1$1$children$1$2$1(this.$overlay, continuation);
        overlaysHostState$doCompose$1$1$children$1$2$1.L$0 = obj;
        return overlaysHostState$doCompose$1$1$children$1$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OverlaysHostState$doCompose$1$1$children$1$2$1) create((PointerInputScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            PointerInputScope pointerInputScope = (PointerInputScope) this.L$0;
            AbstractMap.AnonymousClass1 anonymousClass1 = new AbstractMap.AnonymousClass1(1, this.$overlay);
            this.label = 1;
            if (TapGestureDetectorKt.detectTapGestures$default(pointerInputScope, anonymousClass1, this) == coroutineSingletons) {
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
