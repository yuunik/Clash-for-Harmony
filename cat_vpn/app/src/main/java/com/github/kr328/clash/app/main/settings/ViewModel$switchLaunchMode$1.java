package com.github.kr328.clash.app.main.settings;

import com.github.kr328.clash.app.pref.LaunchMode;
import com.github.kr328.clash.app.pref.PropertiesKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
public final class ViewModel$switchLaunchMode$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ LaunchMode $mode;
    public final /* synthetic */ ViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewModel$switchLaunchMode$1(ViewModel viewModel, LaunchMode launchMode, Continuation continuation) {
        super(2, continuation);
        this.this$0 = viewModel;
        this.$mode = launchMode;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ViewModel$switchLaunchMode$1(this.this$0, this.$mode, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ViewModel$switchLaunchMode$1 viewModel$switchLaunchMode$1 = (ViewModel$switchLaunchMode$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        viewModel$switchLaunchMode$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ResultKt.throwOnFailure(obj);
        PropertiesKt.PropLaunchMode.put(this.this$0.context.store, this.$mode);
        return Unit.INSTANCE;
    }
}
