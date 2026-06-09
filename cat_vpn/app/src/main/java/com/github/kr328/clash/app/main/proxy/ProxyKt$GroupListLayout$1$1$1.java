package com.github.kr328.clash.app.main.proxy;

import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.ui.input.pointer.PointerInputScope;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.internal.ExceptionsConstructorKt$safeCtor$1;

/* JADX INFO: loaded from: classes.dex */
public final class ProxyKt$GroupListLayout$1$1$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Function1 $setVisible;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProxyKt$GroupListLayout$1$1$1(Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.$setVisible = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ProxyKt$GroupListLayout$1$1$1 proxyKt$GroupListLayout$1$1$1 = new ProxyKt$GroupListLayout$1$1$1(this.$setVisible, continuation);
        proxyKt$GroupListLayout$1$1$1.L$0 = obj;
        return proxyKt$GroupListLayout$1$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ProxyKt$GroupListLayout$1$1$1) create((PointerInputScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            PointerInputScope pointerInputScope = (PointerInputScope) this.L$0;
            ExceptionsConstructorKt$safeCtor$1 exceptionsConstructorKt$safeCtor$1 = new ExceptionsConstructorKt$safeCtor$1(16, this.$setVisible);
            this.label = 1;
            if (TapGestureDetectorKt.detectTapGestures$default(pointerInputScope, exceptionsConstructorKt$safeCtor$1, this) == coroutineSingletons) {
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
