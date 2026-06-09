package com.github.kr328.clash.app.main.proxy.layout;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.SpringSpec;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Okio;

/* JADX INFO: loaded from: classes.dex */
public final class LayoutHolder$animateHeight$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ LayoutHints $hints;
    public final /* synthetic */ boolean $visible;
    public int label;
    public final /* synthetic */ LayoutHolder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LayoutHolder$animateHeight$1(LayoutHolder layoutHolder, LayoutHints layoutHints, boolean z, Continuation continuation) {
        super(2, continuation);
        this.this$0 = layoutHolder;
        this.$hints = layoutHints;
        this.$visible = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new LayoutHolder$animateHeight$1(this.this$0, this.$hints, this.$visible, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LayoutHolder$animateHeight$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            LayoutHolder layoutHolder = this.this$0;
            Animatable animatable = layoutHolder.animatableHeight;
            Integer num = new Integer(layoutHolder.calculateHeight(this.$hints, this.$visible));
            SpringSpec springSpecSpring$default = Okio.spring$default(400.0f, null, 5);
            this.label = 1;
            if (Animatable.animateTo$default(animatable, num, springSpecSpring$default, this) == coroutineSingletons) {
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
