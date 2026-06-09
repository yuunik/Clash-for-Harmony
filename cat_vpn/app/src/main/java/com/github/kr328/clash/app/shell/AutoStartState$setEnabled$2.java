package com.github.kr328.clash.app.shell;

import android.content.ComponentName;
import com.github.kr328.clash.BootReceiver;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: loaded from: classes.dex */
public final class AutoStartState$setEnabled$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ boolean $enabled;
    public final /* synthetic */ AutoStartState this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoStartState$setEnabled$2(AutoStartState autoStartState, boolean z, Continuation continuation) {
        super(2, continuation);
        this.this$0 = autoStartState;
        this.$enabled = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AutoStartState$setEnabled$2(this.this$0, this.$enabled, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        AutoStartState$setEnabled$2 autoStartState$setEnabled$2 = (AutoStartState$setEnabled$2) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        autoStartState$setEnabled$2.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        StateFlowImpl stateFlowImpl;
        Object value;
        ResultKt.throwOnFailure(obj);
        AutoStartState autoStartState = this.this$0;
        autoStartState.context.getPackageManager().setComponentEnabledSetting(new ComponentName(autoStartState.context, (Class<?>) BootReceiver.class), this.$enabled ? 1 : 0, 1);
        do {
            stateFlowImpl = autoStartState.reloadId;
            value = stateFlowImpl.getValue();
        } while (!stateFlowImpl.compareAndSet(value, new Integer(((Number) value).intValue() + 1)));
        return Unit.INSTANCE;
    }
}
